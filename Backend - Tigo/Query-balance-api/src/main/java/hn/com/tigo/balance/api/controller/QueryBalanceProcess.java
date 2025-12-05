package hn.com.tigo.balance.api.controller;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;

import hn.com.tigo.balance.api.dto.ErrorDTO;
import hn.com.tigo.balance.api.manager.QueryBalanceManager;
import hn.com.tigo.balance.api.modelresponse.QueryBalanceResponse;
import hn.com.tigo.balance.api.modelresponse.ResponseApi;
import hn.com.tigo.balance.api.util.Constants;
import hn.com.tigo.balance.api.util.GeneralException;
import hn.com.tigo.balance.api.util.GeneralResponse;
import hn.com.tigo.balance.api.util.Utils;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.cbs2.task.CBSQueryBalanceTask;
import hn.com.tigo.josm.orchestrator.adapter.cbs2.task.CBSQueryBalanceTaskService;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

public class QueryBalanceProcess {

	private static final Logger LOGGER = LogManager.getLogger(QueryBalanceProcess.class.getName());

	private static Map<String, String> params = new HashMap<>();

	protected ResponseApi respuestaApi = new ResponseApi();

	public Response queryBalanceProcess(String reload, String primaryId) throws Exception {
		Response response = null;
		ResponseApi respuestaError = new ResponseApi();
		String uti = UUID.randomUUID().toString();
		String entity = "";

		try {
			loadConfig(reload);
			validateParam(primaryId);

			String urlBD = params.get(Constants.URL_QUERY_BALANCE);
			LOGGER.info(urlBD);
			if (urlBD != null) {

				URL url = new URL(urlBD);
				CBSQueryBalanceTask queryBalance = new CBSQueryBalanceTaskService(url).getCBSQueryBalanceTaskPort();

				TaskRequestType request = getRequestCBSQueryBalance(primaryId);
				TaskResponseType taskResponseType = queryBalance.executeTask(request);
				int totalAmount = 0;
				boolean flag = false;

				if (taskResponseType != null) {
					String responseService = taskResponseType.getParameters().getParameter().get(0).getValue();

					try {
						Gson gson = new Gson();
						QueryBalanceResponse balanceResponse = gson.fromJson(responseService,
								QueryBalanceResponse.class);
						if (balanceResponse.getQueryBalanceResult() != null) {
							totalAmount = balanceResponse.getQueryBalanceResult().getAcctList().get(0)
									.getBalanceResult().get(0).getTotalAmount();
							flag = true;
						}
					} catch (Exception ex) {
					}
				}

				if (flag) {

					long finalBlance = totalAmount / 1000000;
					respuestaApi.setGeneralResponse(generateGeneralResponse(Constants.CONFIG_ERROR_CODE_HTTP,
							"Su saldo es de: " + finalBlance, "OK", uti, null));
					entity = toJson(respuestaApi);

				} else {

					ErrorDTO error = new ErrorDTO();
					error.setCode(Constants.ERROR_CODE_RESPONSE);
					error.setUserMessage(Constants.ERROR_MESSAGE_RESPONSE);
					error.setInternalMessage(Constants.ERROR_MESSAGE_RESPONSE);

					List<ErrorDTO> list = new ArrayList<ErrorDTO>();
					list.add(error);

					respuestaApi.setGeneralResponse(generateGeneralResponse(
							String.valueOf(Constants.ERROR_CODE_RESPONSE), "Su saldo es de: 0", "ERROR", uti, list));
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
	@Trace(metricName = "/Query-balance-api/v1", dispatcher = true)
	public static void loadConfig(String reload) throws GeneralException {
		QueryBalanceManager manager = null;

		try {
			if ("true".equals(reload) || params.isEmpty()) {
				ServiceSessionEJBLocal<QueryBalanceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (QueryBalanceManager) serviceSession.getSessionDataSource(QueryBalanceManager.class, "OCEP");

				params = manager.listAllParam();
			}
		} catch (Exception e) {
			LOGGER.error("ERROR: en consumo de parametros: " + Utils.getMessageCause(e));
			throw new GeneralException(Constants.PARAMETER_ERROR_CODE_RESPONSE, Constants.PARAMETER_ERROR_CODE_HTTP,
					Constants.PARAMETER_ERROR_STATUS_DATA, Constants.PARAMETER_ERROR_REJECTCODE,
					Constants.PARAMETER_ERROR_MESSAGE, Constants.PARAMETER_ERROR_MESSAGE, e);

		}
	}

	public void validateParam(String param) throws GeneralException {
		try {
			if (param != null) {
				validateInput(param, "PrimaryId es requerido", "400", "06");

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

	private TaskRequestType getRequestCBSQueryBalance(final String accountCode) {

		TaskRequestType taskRequestType = new TaskRequestType();
		ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = new ParameterType();

		parameterType.setName(Constants.JSON);
		parameterType.setValue("{\"queryObj\": {\"acctAccessCode\": {\"primaryIdentity\": \"" + accountCode + "\"}}}");

		parameterArray.getParameter().add(parameterType);
		taskRequestType.setParameters(parameterArray);

		return taskRequestType;
	}

}
