package hn.com.tigo.ussd.api.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.LongSerializationPolicy;
import com.newrelic.api.agent.Trace;

import hn.com.tigo.ussd.api.modelrequest.RequestOrder;
import hn.com.tigo.ussd.api.modelresponse.ResponseApi;
import hn.com.tigo.ussd.api.util.GeneralException;
import hn.com.tigo.ussd.api.util.GeneralResponse;
import hn.com.tigo.ussd.api.util.Utils;
import hn.com.tigo.ussd.api.util.Constants;
import hn.com.tigo.ussd.api.dto.ConfigAssesmentUssdDTO;
import hn.com.tigo.ussd.api.dto.ErrorDTO;
import hn.com.tigo.ussd.api.dto.ResponseMethodDTO;
import hn.com.tigo.ussd.api.manager.AssesmentManager;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class AssesmentUSSDProcess {

    private static final Logger LOGGER = LogManager.getLogger(AssesmentUSSDProcess.class.getName());

    private static List<ConfigAssesmentUssdDTO> params;

    protected ResponseApi respuestaApi = new ResponseApi();

    public Response assesmentUSSDProcess(ConfigAssesmentUssdDTO body) throws Exception {
        Response response = null;
        ResponseApi respuestaError = new ResponseApi();
        String uti = UUID.randomUUID().toString();
        String entity = "";

        try {
            //loadConfig();
            //validateBody(body);

            if (body != null) {
                ResponseMethodDTO responseMethod = methodRest(body);

                if (responseMethod.getResponseCode() == 200) {
                    respuestaApi.setGeneralResponse(
                            generateGeneralResponse(String.valueOf(responseMethod.getResponseCode()),
                                    responseMethod.getMessage(), "OK", uti, null));
                    entity = toJson(respuestaApi);

                } else {

                    ErrorDTO error = new ErrorDTO();
                    error.setCode(responseMethod.getResponseCode());
                    error.setUserMessage(responseMethod.getMessage());
                    error.setInternalMessage(responseMethod.getMessage());

                    List<ErrorDTO> list = new ArrayList<ErrorDTO>();
                    list.add(error);

                    respuestaApi.setGeneralResponse(generateGeneralResponse(
                            String.valueOf(responseMethod.getResponseCode()), "Not Successful", "ERROR", uti, list));
                    entity = toJson(respuestaApi);
                }
            } else {
                throw new GeneralException(Constants.CONFIG_ERROR_CODE_RESPONSE, Constants.CONFIG_ERROR_CODE_HTTP,
                        Constants.PARAMETER_ERROR_STATUS_DATA, Constants.CONFIG_ERROR_REJECTCODE,
                        Constants.CONFIG_ERROR_MESSAGE, Constants.CONFIG_ERROR_MESSAGE, null);
            }

            response = Response.status(200).entity(entity).build();
        } catch (GeneralException e) {
            LOGGER.error("Error " + e.getLocalizedMessage(), e);

            ErrorDTO error = new ErrorDTO();
            error.setCode(Integer.parseInt(e.getCodeStatus()));
            error.setUserMessage(e.getMessage());
            error.setInternalMessage(e.getMessage());

            List<ErrorDTO> list = new ArrayList<ErrorDTO>();
            list.add(error);

            respuestaError.setGeneralResponse(generateGeneralResponse(e.getCodeStatus(), e.getMessage(),
                    Constants.CODE_DATA_NOT_FOUND.equalsIgnoreCase(e.getCodeStatus()) ? Constants.STATUS_OK
                    : Constants.STATUS_ERROR,
                    uti, list));
            entity = toJson(respuestaError);
            response = Response.status(Integer.parseInt(e.getCodeHttp())).entity(entity).build();
        }

        return response;

    }

    @SuppressWarnings("unchecked")
    @Trace(metricName = "/Assesment-ussd-api/v1", dispatcher = true)
    public static void loadConfig() throws GeneralException {
        AssesmentManager manager = null;

        try {
            if (params.isEmpty()) {
                ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
                manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");

                //params = manager.listAllConfig();
            }
        } catch (Exception e) {
            LOGGER.error("ERROR: en consumo de parametros: " + Utils.getMessageCause(e));
            throw new GeneralException(Constants.PARAMETER_ERROR_CODE_RESPONSE, Constants.PARAMETER_ERROR_CODE_HTTP,
                    Constants.PARAMETER_ERROR_STATUS_DATA, Constants.PARAMETER_ERROR_REJECTCODE,
                    Constants.PARAMETER_ERROR_MESSAGE, Constants.PARAMETER_ERROR_MESSAGE, e);

        }
    }

    public void validateBody(RequestOrder body) throws GeneralException {
        try {
            if (body != null) {
                validateInput(String.valueOf(body.getShortCode()), "ShortCode es requerido", "400", "06");

                validateInput(body.getSubscriberId(), "SubscriberId es requerido", "400", "06");
            } else {
                throw new GeneralException("03", "400", "-1", "03", StringUtils.EMPTY, "Request invalido");
            }
        } catch (GeneralException e) {
            throw new GeneralException("06", "400", "-1", "06", StringUtils.EMPTY, e.getLocalizedMessage(), e);
        }
    }

    public static void validateInput(String value, String errorMessage, String httpErrorCode, String grerrorCode)
            throws GeneralException {
        if (StringUtils.isEmpty(StringUtils.trimToEmpty(value))) {
            throw new GeneralException(grerrorCode, httpErrorCode, StringUtils.EMPTY, StringUtils.EMPTY,
                    StringUtils.EMPTY, errorMessage);
        }
    }

    public static String toJson(Object obj) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Double.class, new JsonSerializer<Double>() {

            public JsonElement serialize(final Double src, final Type typeOfSrc,
                    final JsonSerializationContext context) {
                BigDecimal value = BigDecimal.valueOf(src);
                try {
                    value = new BigDecimal(value.toBigIntegerExact());
                } catch (ArithmeticException e) {
                    // ignore
                }
                return new JsonPrimitive(value);
            }
        });
        Gson gson = gsonBuilder.setLongSerializationPolicy(LongSerializationPolicy.STRING).setPrettyPrinting().create();
        return gson.toJson(obj);
    }

    public static GeneralResponse generateGeneralResponse(String code, String message, String status, String uti,
            List<ErrorDTO> errors) {
        GeneralResponse gr = new GeneralResponse();
        gr.setCode(code);
        gr.setMessage(message);
        gr.setStatus(status);
        gr.setUti(uti);
        gr.setErrors(errors);
        return gr;
    }

    private ResponseMethodDTO methodRest(ConfigAssesmentUssdDTO body) throws PersistenceException {

        StringBuffer content = null;
        ResponseMethodDTO response = new ResponseMethodDTO();
        try {

            URL urlFinal = new URL(body.getEndpoint());
            HttpURLConnection con = (HttpURLConnection) urlFinal.openConnection();
            con.setRequestMethod(body.getMethod());
            con.setConnectTimeout(5000);
            con.setReadTimeout(5000);
            
            if(body.getMethod().equals("POST")) {
            	
                con.setRequestProperty("Content-Type", body.getTypeEjec().equals("CPE")?"text/xml":"application/json");
                
                con.setDoOutput(true);
                OutputStream outStream = con.getOutputStream();
                OutputStreamWriter outStreamWriter = new OutputStreamWriter(outStream, "UTF-8");
                outStreamWriter.write(body.getRequest());
                outStreamWriter.flush();
                outStreamWriter.close();
                outStream.close();
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            content = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();

            response.setMessage(content.toString());
            response.setResponseCode(con.getResponseCode());

            LOGGER.info(content.toString());
            con.disconnect();
        } catch (IOException e) {
            LOGGER.error("ERROR: en la ejecucion del servicio: " + e.getMessage());
            e.printStackTrace();

            response.setMessage("ERROR: en la ejecucion del servicio: " + e.getMessage());
            response.setResponseCode(500);
            return response;
        }
        return response;
    }

    public String getUrl(RequestOrder body) {
        try {
            if (body.getType() != null) {
                for (int i = 0; i < params.size(); i++) {
                    if (params.get(i).getProductId() == body.getShortCode()
                            && params.get(i).getTypeEjec().equalsIgnoreCase(body.getType())) {
                        return params.get(i).getEndpoint();
                    }
                }
            } else {
                for (int i = 0; i < params.size(); i++) {
                    if (params.get(i).getProductId() == body.getShortCode()) {
                        return params.get(i).getEndpoint();
                    }
                }
            }
        } catch (Exception e) {
            return null;
        }

        return null;
    }

}
