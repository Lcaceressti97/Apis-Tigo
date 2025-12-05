package hn.com.tigo.ussd.api.controller;

import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ussd.api.dto.ConfigAssesmentUssdDTO;
import hn.com.tigo.ussd.api.dto.LogActivationUssdDTO;
import hn.com.tigo.ussd.api.manager.AssesmentManager;
import hn.com.tigo.ussd.api.modelrequest.RequestOrder;
import hn.com.tigo.ussd.api.modelresponse.ResponseApi;
import hn.com.tigo.ussd.api.modelresponse.ResponseConfigAssesmentUssd;
import hn.com.tigo.ussd.api.modelresponse.ResponseLogActivationUssd;
import hn.com.tigo.ussd.api.util.Constants;
import hn.com.tigo.ussd.api.util.GeneralResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Info;
import io.swagger.annotations.SwaggerDefinition;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SwaggerDefinition(info = @Info(description = " ## Assesment USSD project \n\n ### Release : 1.0.0 \n\n  "
        + "Api responsable de gestionar los Short Code de USSD  \n\n ", title = "AssesmentUSSD", version = "1.0.0"))
@Api(value = "", tags = "AssesmentUSSD")

@Path("")
public class AssesmentUSSDController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AssesmentUSSDController.class);

    @Trace(metricName = "/Assesment-ussd-api/v1", dispatcher = true)
    @POST
    @Path("/v1")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(produces = "application/json;charset=UTF-8", value = "Api responsable de gestionar los Short Code de USSD", tags = "AssesmentUSSD")
    @ApiResponses(value = {
        @ApiResponse(code = 200, response = ResponseApi.class, message = "Success Response")
        ,
			@ApiResponse(code = 400, response = GeneralResponse.class, message = "Error Response")
        ,
			@ApiResponse(code = 401, response = GeneralResponse.class, message = "Error Response")
        ,
			@ApiResponse(code = 500, response = GeneralResponse.class, message = "Error Response")})

    public Response assesmentUSSDController(@ApiParam(value = "Actualizar parámetros, ejemplo: reload=true", required = false, name = "reload") @HeaderParam("reload") String reload,
            @ApiParam(value = "Body del API", required = true) ConfigAssesmentUssdDTO body) throws Exception {

        AssesmentUSSDProcess process = new AssesmentUSSDProcess();
        return process.assesmentUSSDProcess(body);
    }

    @GET
    @Trace(metricName = "/Assesment-ussd-api/v1/getAllConfigAssesmentUssd/{id}", dispatcher = true)
    @Path("/v1/getAllConfigAssesmentUssd/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = Constants.GET_CONFIG_USSD_200, response = ResponseConfigAssesmentUssd.class)
        ,
    @ApiResponse(code = 400, message = Constants.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = Constants.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = Constants.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = Constants.ERROR_500_MESSAGE)})
    @ApiOperation(value = Constants.GET_GRAFT_VALUE, response = ResponseConfigAssesmentUssd.class)
    public Response getAllConfigAssesmentUssd(@ApiParam(name = "id", example = "1122", required = false, value = "Numeric type") @PathParam("id") long id) {
        AssesmentManager manager = null;
        List<ConfigAssesmentUssdDTO> response = null;
        final ResponseConfigAssesmentUssd generalResponse = new ResponseConfigAssesmentUssd();
        try {
            ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");
            response = manager.listAllConfig(id);
            if (response.isEmpty()) {
                generalResponse.setCode(Constants.CODE_NO_DATA);
                generalResponse.setDescription(Constants.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("Assesment-ussd-api/getAllConfigAssesmentUssd: response is empty");
            } else {
                generalResponse.setCode(Constants.CODE_EXITO);
                generalResponse.setDescription(Constants.MESSAGE_SUCESS);
                generalResponse.setResponseAll(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(Constants.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(Constants.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(metricName = "/Assesment-ussd-api/v1/getConfigAssesmentUssd/{id}", dispatcher = true)
    @Path("/v1/getConfigAssesmentUssd/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = Constants.GET_CONFIG_USSD_200, response = ResponseConfigAssesmentUssd.class)
        ,
    @ApiResponse(code = 400, message = Constants.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = Constants.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = Constants.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = Constants.ERROR_500_MESSAGE)})
    @ApiOperation(value = Constants.GET_GRAFT_VALUE, response = ResponseConfigAssesmentUssd.class)
    public Response getConfigAssesmentUssdById(@ApiParam(name = "id", example = "1122", required = true, value = "Numeric type") @PathParam("id") long id) {
        AssesmentManager manager = null;
        List<ConfigAssesmentUssdDTO> response = null;
        final ResponseConfigAssesmentUssd generalResponse = new ResponseConfigAssesmentUssd();
        try {
            ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");
            response = manager.getConfigAssesmentUssdById(id);
            if (response.isEmpty()) {
                generalResponse.setCode(Constants.CODE_NO_DATA);
                generalResponse.setDescription(Constants.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("Assesment-ussd-api/getConfigAssesmentUssd:  response is empty with value " + id);
            } else {
                generalResponse.setCode(Constants.CODE_EXITO);
                generalResponse.setDescription(Constants.MESSAGE_SUCESS);
                generalResponse.setResponseAll(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(Constants.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(Constants.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(metricName = "/Assesment-ussd-api/v1/configAssesmentUssd", dispatcher = true)
    @Path("/v1/configAssesmentUssd")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = Constants.LOG_ACTIVATION_USSD_200, response = ResponseConfigAssesmentUssd.class)
        ,
    @ApiResponse(code = 400, message = Constants.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = Constants.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = Constants.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = Constants.ERROR_500_MESSAGE)})
    @ApiOperation(value = Constants.LOG_ACTIVATION_USSD_VALUE, response = ResponseConfigAssesmentUssd.class)
    public Response saveConfigAssesmentUssd(final ConfigAssesmentUssdDTO request) {

        final ResponseConfigAssesmentUssd generalResponse = new ResponseConfigAssesmentUssd();
        AssesmentManager manager = null;

        try {
            ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");
            manager.saveConfigAssesmentUssd(request);
            generalResponse.setCode(Constants.CODE_EXITO);
            generalResponse.setDescription(Constants.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(Constants.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(metricName = "/Assesment-ussd-api/v1/updateConfigAssesmentUssd", dispatcher = true)
    @Path("/v1/updateConfigAssesmentUssd")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = Constants.LOG_ACTIVATION_USSD_200, response = ResponseConfigAssesmentUssd.class)
        ,
    @ApiResponse(code = 400, message = Constants.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = Constants.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = Constants.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = Constants.ERROR_500_MESSAGE)})
    @ApiOperation(value = Constants.UPDATE_ACTIVATION_USSD_VALUE, response = ResponseConfigAssesmentUssd.class)
    public Response updateConfigAssesmentUssd(final ConfigAssesmentUssdDTO request) {

        final ResponseConfigAssesmentUssd generalResponse = new ResponseConfigAssesmentUssd();
        AssesmentManager manager = null;
        try {
            ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");
            manager.updateConfigAssesmentUssd(request);
            generalResponse.setCode(Constants.CODE_EXITO);
            generalResponse.setDescription(Constants.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(Constants.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(metricName = "/Assesment-ussd-api/v1/logActivationUssd", dispatcher = true)
    @Path("/v1/logActivationUssd")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = Constants.LOG_ACTIVATION_USSD_200, response = ResponseLogActivationUssd.class)
        ,
    @ApiResponse(code = 400, message = Constants.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = Constants.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = Constants.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = Constants.ERROR_500_MESSAGE)})
    @ApiOperation(value = Constants.LOG_ACTIVATION_USSD_VALUE, response = ResponseLogActivationUssd.class)
    public Response saveLogActivationUssd(final LogActivationUssdDTO request) {

        final ResponseLogActivationUssd responseLogActivationUssd = new ResponseLogActivationUssd();
        AssesmentManager manager = null;

        try {
            ServiceSessionEJBLocal<AssesmentManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (AssesmentManager) serviceSession.getSessionDataSource(AssesmentManager.class, "OCEP");
            manager.saveLogUssd(request);
            responseLogActivationUssd.setCode(Constants.CODE_EXITO);
            responseLogActivationUssd.setDescription(Constants.TRANSACTION_COMPLETE);
            return Response.ok(responseLogActivationUssd).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseLogActivationUssd.setCode(Constants.CODE_ERROR);
            responseLogActivationUssd.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseLogActivationUssd).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
}
