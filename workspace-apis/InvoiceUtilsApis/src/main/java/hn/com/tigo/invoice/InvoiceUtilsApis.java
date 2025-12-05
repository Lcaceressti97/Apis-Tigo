package hn.com.tigo.invoice;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.invoice.dto.AcuseAllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AprobacionCiclosDTO;
import hn.com.tigo.invoice.dto.AprobadoresCiclosDTO;
import hn.com.tigo.invoice.dto.ConfigDashboardDTO;
import hn.com.tigo.invoice.dto.CorreosAprobadoresDTO;
import hn.com.tigo.invoice.dto.CyclesCompaniesDTO;
import hn.com.tigo.invoice.dto.CyclesDTO;
import hn.com.tigo.invoice.dto.FilesCycleDTO;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.GrafStatsCycleDTO;
import hn.com.tigo.invoice.dto.InvoiceNotifyStatusDTO;
import hn.com.tigo.invoice.dto.InvoiceNotifyStatusExoDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileErrorDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ProcessEmailNotifyCycleDTO;
import hn.com.tigo.invoice.dto.ProcessEmailNotifyDTO;
import hn.com.tigo.invoice.dto.ReProcessDTO;
import hn.com.tigo.invoice.dto.ReProcessHistoryDTO;
import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UpdateNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UpdateNotifyStatusExoDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileExoDTO;
import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.invoice.service.EmailServiceProvider;
import hn.com.tigo.invoice.swaggerResponses.AcusesAllPerCiclosResponse;
import hn.com.tigo.invoice.swaggerResponses.CyclesCompaniesResponse;
import hn.com.tigo.invoice.swaggerResponses.EmailsNotifyResponse;
import hn.com.tigo.invoice.swaggerResponses.GrafStatsCycleResponse;
import hn.com.tigo.invoice.swaggerResponses.InvoiceNotifyStatusExoResponse;
import hn.com.tigo.invoice.swaggerResponses.InvoiceNotifyStatusResponse;
import hn.com.tigo.invoice.swaggerResponses.ReportNotifyResponse;
import hn.com.tigo.invoice.swaggerResponses.ResponseAllPerCycles;
import hn.com.tigo.invoice.swaggerResponses.ResponseAprobacionCiclos;
import hn.com.tigo.invoice.swaggerResponses.ResponseConfig;
import hn.com.tigo.invoice.swaggerResponses.ResponseCycles;
import hn.com.tigo.invoice.swaggerResponses.ResponseFilesCycle;
import hn.com.tigo.invoice.swaggerResponses.ResponseListenerProcess;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsNotify;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsResume;
import hn.com.tigo.invoice.swaggerResponses.ShowButonResponse;
import hn.com.tigo.invoice.swaggerResponses.XMLResponse;
import hn.com.tigo.invoice.swaggerResponses.XmlByIdResponse;
import hn.com.tigo.invoice.utils.InvoiceSwaggerConstant;
import hn.com.tigo.invoice.utils.SingletonInvoiceLocal;
import hn.com.tigo.invoice.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.resources.emailservice.SentDTO;
import hn.com.tigo.resources.emailservice.ToDto;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import javax.ejb.EJB;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;

/**
 *
 * @author Maria Fernanda
 */
@Path("invoice")
@Api(value = "InvoiceUtilsApis", produces = MediaType.APPLICATION_JSON, description = "InvoiceUtilsApis api configuration")
public class InvoiceUtilsApis {

    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceUtilsApis.class);
    private final ValidateParam validateParam;

    @EJB
    SingletonInvoiceLocal sLInvoice;

    public InvoiceUtilsApis() {
        validateParam = new ValidateParam();
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getXmlByCycleSubsInternal/{ciclo}/{subscriber}", project = "InvoiceUtilsApis")
    @Path("/getXmlByCycleSubsInternal/{ciclo}/{subscriber}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_XML_DATABASE_FILE_200, response = XMLResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_XML_FILE_VAL, response = XMLResponse.class)
    public Response geXmlByCycleSubs(
            @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true, value = "20210126")
            @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo,
            @ApiParam(name = InvoiceSwaggerConstant.SUBSCRIBER, required = true, value = "94606422")
            @PathParam(InvoiceSwaggerConstant.SUBSCRIBER) String subscriber) {

        InvoiceManager manager = null;
        List<ListenerDistPreDTO> response = null;
        final XMLResponse generalResponse = new XMLResponse();
        try {
            try {
                validateParam.validateGetListenerDistFile("1", ciclo, subscriber);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/getXmlByCycleSubsInternal: " + e.getMessage() + " Values:" + ciclo + "," + subscriber);
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.geXmlByCycleSubs(ciclo, subscriber);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/getXmlByCycleSubsInternal:  response is empty with value " + ciclo + ", " + subscriber);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setXml(response.get(0).getXml());
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelic("getXmlByCycleSubsInternal", ciclo, subscriber, generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/geXmlById/{id}", project = "InvoiceUtilsApis")
    @Path("/geXmlById/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_XML_DATABASE_FILE_200, response = XmlByIdResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_XML_FILE_VALUE, response = XmlByIdResponse.class)
    public Response geXmlByCycleSubs(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true, value = "3610528")
            @PathParam(InvoiceSwaggerConstant.ID) String id) {
        /**
         * SELECT en tabla LISTENER_DIST_FILE
         *
         * @param query puede ser custcode - primaryidentity
         * @param ciclo ciclo de facturación
         * @param param parametro a buscar en base de datos
         */
        InvoiceManager manager = null;
        List<ListenerDistPreDTO> response = null;
        final XmlByIdResponse generalResponse = new XmlByIdResponse();
        try {
            try {
                validateParam.validateGeXmlByCycleSubs(id);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/geXmlById: " + e.getMessage() + " Values:" + id);
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.geXmlById(id);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/geXmlById:  response is empty with value " + id);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setXml(response.get(0).getXml());
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicXmlById("geXmlById", id, generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getCompanies/", project = "InvoiceUtilsApis")
    @Path("/getCompanies/")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_COMPANIES_200, response = CyclesCompaniesResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_COMPANIES_VALUE, response = CyclesCompaniesResponse.class)
    public Response getCompanies() {
        InvoiceManager manager = null;
        List<CyclesCompaniesDTO> response = null;
        final CyclesCompaniesResponse generalResponse = new CyclesCompaniesResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getCompanies();
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/getCompanies:  response is empty");
                generalResponse.setCompanies(response);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setCompanies(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicCompanies("getCompanies", generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllPerCiclos/", project = "InvoiceUtilsApis")
    @Path("/getAllPerCiclos/")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_PER_CYCLES_200, response = AcusesAllPerCiclosResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_PER_CYCLES_VALUE, response = AcusesAllPerCiclosResponse.class)
    public Response getPerCiclos() {
        InvoiceManager manager = null;
        List<AcuseAllPerCiclosDTO> response = null;
        final AcusesAllPerCiclosResponse generalResponse = new AcusesAllPerCiclosResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllPerCiclos();
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/getAllPerCiclos:  response is empty");
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponseAll(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicAllPerCiclos("getAllPerCiclos", generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/createProcessEmailNotify")
    @Log(value = Constants.DATASOURCE, valueMethod = "/createProcessEmailNotify/", project = "InvoiceUtilsApis")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_PROCESS_200, response = GeneralResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.RE_PROCESS_FILE, response = GeneralResponse.class)
    public Response createProcessEmailNotify(ProcessEmailNotifyDTO request) throws IOException {
        final GeneralResponse responsePostMethod = new GeneralResponse();
        InvoiceManager manager = null;
        try {
            validateParam.validateProcessEmailNotify(request.getId(), request.getCycle(), request.getEmail(), request.getType_());
        } catch (GenericException e) {
            e.printStackTrace();
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/createProcessEmailNotify " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.insertProcessEmailNotify(request);
            responsePostMethod.setCode(InvoiceConstantListener.CODE_EXITO);
            responsePostMethod.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            e.printStackTrace();
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responsePostMethod).build();
        } finally {
            //NewRelicImpl.addNewRelicReProcessInvoice("reProcessInvoice",id,responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/reProcessCycle")
    @Log(value = Constants.DATASOURCE, valueMethod = "/reProcessCycle/", project = "InvoiceUtilsApis")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.RE_PROCESS_FILE_200, response = GeneralResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.RE_PROCESS_FILE, response = GeneralResponse.class)
    public Response reProcessCycle(ReProcessDTO request) throws IOException {
        final GeneralResponse responsePostMethod = new GeneralResponse();
        InvoiceManager manager = null;
        try {

            validateParam.validateIdProcessCycle(request.getId(), request.getTypeProcess(), request.getUser(), request.getComment());
        } catch (GenericException e) {
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/reProcessCycle" + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            // EXISTE REPROCESO ACTUAL PARA ESTE CICLO
            ReProcessHistoryDTO dto = manager.getHistoryReProcess(request.getId(), request.getTypeProcess());
            if (dto != null) {
                responsePostMethod.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responsePostMethod.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            } else {
                manager.reProcessCycle(request.getId(), request.getTypeProcess(), request.getUser(), request.getComment());
                responsePostMethod.setCode(InvoiceConstantListener.CODE_EXITO);
                responsePostMethod.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            }
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessCycle("reProcessCycle", String.valueOf(request.getTypeProcess()), String.valueOf(request.getId()), responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getGrafCycle/{id}", project = "InvoiceUtilsApis")
    @Path("/getGrafCycle/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_COMPANIES_200, response = CyclesCompaniesResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_GRAFT_VALUE, response = CyclesCompaniesResponse.class)
    public Response getGrafCycle(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true, value = "2100")
            @PathParam(InvoiceSwaggerConstant.ID) String id) {
        InvoiceManager manager = null;
        List<GrafStatsCycleDTO> response = null;
        final GrafStatsCycleResponse generalResponse = new GrafStatsCycleResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getGrafStatsCycle(id);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getGrafCycle/id:  response is empty");
                generalResponse.setGrafStatsCycle(response);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);

                generalResponse.setGrafStatsCycle(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicGrafStats("getGrafCycle", generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getEmailsNotify/", project = "InvoiceUtilsApis")
    @Path("/getEmailsNotify")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.EMAILS_NOTIFY_200, response = EmailsNotifyResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.EMAILS_NOTIFY_200, response = EmailsNotifyResponse.class)
    public Response getAllProcessFile() throws IOException {
        final EmailsNotifyResponse generalResponse = new EmailsNotifyResponse();
        InvoiceManager manager = null;
        try {
            String emails = sLInvoice.getParams().get("EMAILS_REPORT_INVOICING");
            generalResponse.setEmailsNotify(emails);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicEmailsNotify("getEmailsNotify", generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsNotifyStatusByCycle/{cycle}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getStatsNotifyStatusByCycle/{cycle}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.STATS_BY_CYCLE_200, response = ResponseStatsNotify.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.STATS_BY_CYCLE_VALUE, response = ResponseStatsNotify.class)
    public Response getStatsNotifyStatusByCycle(@ApiParam(name = InvoiceSwaggerConstant.CYCLE, example = "1122", required = true, value = InvoiceSwaggerConstant.FORMAT_PATH) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE
         *
         * @param cycle
         */
        InvoiceManager manager = null;
        List<StatsNotifyStatusDTO> response = null;
        ListenerProcessFileDTO response2 = null;
        final ResponseStatsNotify responseStatsNotify = new ResponseStatsNotify();
        try {
            try {
                validateParam.validateGetStatsByCycle(cycle);
            } catch (GenericException e) {
                responseStatsNotify.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatsNotify.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getStatsNotifyStatusByCycle " + e.getMessage());
                return Response.ok(responseStatsNotify).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response2 = manager.getCycleByIdProcess(cycle);
            if (response2 != null) {
                response = manager.getStatsNotifyStatusByCycle(response2.getId());
                if (response.isEmpty()) {
                    responseStatsNotify.setCode(InvoiceConstantListener.CODE_NO_DATA);
                    responseStatsNotify.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                    responseStatsNotify.setResponseStatsNotify(response);
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getStatsNotifyStatusByCycle " + cycle);
                } else {
                    responseStatsNotify.setCode(InvoiceConstantListener.CODE_EXITO);
                    responseStatsNotify.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    responseStatsNotify.setResponseStatsNotify(response);
                }
            } else {
                responseStatsNotify.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsNotify.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsNotify.setResponseStatsNotify(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getStatsNotifyStatusByCycle " + cycle);
            }
            return Response.ok(responseStatsNotify).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsNotify.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsNotify.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsNotify).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsListenerDistFileResume/{id}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getStatsListenerDistFileResume/{id}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_STATS_RESUME_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_STATS_RESUME_VALUE, response = ResponseStatsResume.class)
    public Response getStatsListenerDistFile(@ApiParam(name = InvoiceSwaggerConstant.ID, example = "1122", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        final ResponseAllPerCycles responseAllStats = new ResponseAllPerCycles();
        try {
            try {
                validateParam.validateGetStatsByCycle(id);
            } catch (GenericException e) {
                responseAllStats.setCode(InvoiceConstantListener.CODE_ERROR);
                responseAllStats.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getStatsListenerDistFileResume " + e.getMessage());
                return Response.ok(responseAllStats).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getStatsCiclos(id);
            if (response.isEmpty()) {
                responseAllStats.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseAllStats.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseAllStats.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getStatsListenerDistFileResume " + id);
            } else {
                responseAllStats.setCode(InvoiceConstantListener.CODE_EXITO);
                responseAllStats.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseAllStats.setResponseAll(response);
            }
            return Response.ok(responseAllStats).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseAllStats.setCode(InvoiceConstantListener.CODE_ERROR);
            responseAllStats.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseAllStats).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFileReprocess/{type}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getListenerProcessFileReprocess", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response getListenerProcessFile(@ApiParam(name = InvoiceSwaggerConstant.ID, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) String type) {
        InvoiceManager manager = null;
        List<ListenerProcessFileDTO> response = null;
        final ResponseListenerProcess responseListenerProcess = new ResponseListenerProcess();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.ListenerProcessFile(type);
            if (response.isEmpty()) {
                responseListenerProcess.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseListenerProcess.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getListenerProcessFileReprocess " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseListenerProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                responseListenerProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseListenerProcess.setListenerProcessFile(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode(InvoiceConstantListener.CODE_ERROR);
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseListenerProcess).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFileError/{type}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getListenerProcessFileError/{type}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response getListenerProcessFileError(@ApiParam(name = InvoiceSwaggerConstant.ID, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) String type) {
        InvoiceManager manager = null;
        List<ListenerProcessFileErrorDTO> response = null;
        final ResponseListenerProcess responseListenerProcess = new ResponseListenerProcess();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.listenerProcessFileError(type);
            if (response.isEmpty()) {
                responseListenerProcess.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseListenerProcess.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getListenerProcessFileReprocess " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseListenerProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                responseListenerProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseListenerProcess.setListenerProcessFileError(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode(InvoiceConstantListener.CODE_ERROR);
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseListenerProcess).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getSolicitudAprobacionCiclo/{cycle}/{type}/{user}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getSolicitudAprobacionCiclo/{cycle}/{type}/{user}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response getSolicitudAprobacionCiclo(@ApiParam(name = InvoiceSwaggerConstant.CYCLE, example = "1001", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle, @ApiParam(name = InvoiceSwaggerConstant.TYPE, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) String type, @ApiParam(name = InvoiceSwaggerConstant.USER, example = "userName", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.USER) String user) {
        InvoiceManager manager = null;
        AprobacionCiclosDTO dto = null;
        final ResponseAprobacionCiclos response = new ResponseAprobacionCiclos();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            AprobadoresCiclosDTO dtoAprobador = manager.existAprobadorCiclo(user);
            if (dtoAprobador != null) {
                response.setPermiso(true);
                dto = manager.getSolicitudAprobacion(Integer.valueOf(cycle), Integer.valueOf(type));
                if (dto == null) {
                    response.setCode(InvoiceConstantListener.CODE_NO_DATA);
                    response.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApi/getSolicitudAprobacionCiclo " + InvoiceConstantListener.MESSAGE_NO_DATA);
                } else {
                    response.setCode(InvoiceConstantListener.CODE_EXITO);
                    response.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    response.setSolicitudAprobacion(dto);
                }
            } else {
                response.setCode(InvoiceConstantListener.CODE_NO_DATA);
                response.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                response.setPermiso(false);
            }

            return Response.ok(response).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            response.setCode(InvoiceConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(response).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/setAprobacion/{typeAprobacion}/{idProcess}/{cycle}/{type}/{user}/{comment}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/setAprobacion/{typeAprobacion}/{idProcess}/{cycle}/{type}/{user}/{comment}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response setAprobacion(@ApiParam(name = InvoiceSwaggerConstant.TYPE_APROBACION, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE_APROBACION) String typeAprobacion, @ApiParam(name = InvoiceSwaggerConstant.ID_PROCESS, example = "1001", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID_PROCESS) String idProcess, @ApiParam(name = InvoiceSwaggerConstant.CYCLE, example = "20221226", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle, @ApiParam(name = InvoiceSwaggerConstant.TYPE, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) String type, @ApiParam(name = InvoiceSwaggerConstant.USER, example = "userName", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.USER) String user, @ApiParam(name = InvoiceSwaggerConstant.COMMENT, example = "Creacion de ciclo a peticion de...", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.COMMENT) String comment) throws MalformedURLException {
        InvoiceManager manager = null;
        final GeneralResponse responsePostMethod = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);

            if ("1".equalsIgnoreCase(typeAprobacion)) {
                // INSERT
                manager.insertAprobacionCiclo(idProcess, type, user, comment);
                CorreosAprobadoresDTO dtoCorreos = manager.getCorreosAprobadores();
                this.sendMessage(dtoCorreos.getCorreos(), typeAprobacion, idProcess, cycle, type, user, comment);
            } else {
                // ACTUALIZACION
                manager.updateAprobacionCiclo(idProcess, type, user, comment);
                CorreosAprobadoresDTO dtoCorreos = manager.getCorreosAprobadores();
                this.sendMessage(dtoCorreos.getCorreos(), typeAprobacion, idProcess, cycle, type, user, comment);
            }

            responsePostMethod.setCode(InvoiceConstantListener.CODE_EXITO);
            responsePostMethod.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException | MalformedURLException e) {
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responsePostMethod).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getFilesCycle/{idCycle}/{tCycle}/{tBusqueda}/{param}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getFilesCycle/{idCycle}/{tCycle}/{tBusqueda}/{param}", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response getFilesCycle(@ApiParam(name = InvoiceSwaggerConstant.ID_CICLE, example = "19129", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID_CICLE) long idCycle, @ApiParam(name = InvoiceSwaggerConstant.TYPE_CICLE, example = "N", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE_CICLE) String tCycle, @ApiParam(name = InvoiceSwaggerConstant.TYPE_BUSQUEDA, example = "custCode", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE_BUSQUEDA) String tBusqueda, @ApiParam(name = InvoiceSwaggerConstant.PARAM, example = "1", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.PARAM) String param) throws MalformedURLException {
        InvoiceManager manager = null;
        List<FilesCycleDTO> files = null;
        final ResponseFilesCycle responseFilesCycle = new ResponseFilesCycle();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            files = manager.getFilesCycle(idCycle, tCycle, tBusqueda, param);
            if (files.isEmpty()) {
                responseFilesCycle.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseFilesCycle.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseFilesCycle.setCode(InvoiceConstantListener.CODE_EXITO);
                responseFilesCycle.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseFilesCycle.setFilesCycle(files);
            }
            return Response.ok(responseFilesCycle).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            responseFilesCycle.setCode(InvoiceConstantListener.CODE_ERROR);
            responseFilesCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseFilesCycle).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getCycles/{tCycle}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getCycles/tCycle", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response getCycles(@ApiParam(name = InvoiceSwaggerConstant.TYPE_CICLE, example = "N", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE_CICLE) String tCycle) throws MalformedURLException {
        InvoiceManager manager = null;
        List<CyclesDTO> cycles = null;
        final ResponseCycles responseCycles = new ResponseCycles();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            cycles = manager.getCycles(tCycle);
            if (cycles.isEmpty()) {
                responseCycles.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseCycles.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseCycles.setCode(InvoiceConstantListener.CODE_EXITO);
                responseCycles.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseCycles.setCycles(cycles);
            }
            return Response.ok(responseCycles).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            responseCycles.setCode(InvoiceConstantListener.CODE_ERROR);
            responseCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseCycles).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/configReportParams/{idCycle}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/configReportParams/tCycle", project = "InvoiceUtilsApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response configReportParams(@ApiParam(name = InvoiceSwaggerConstant.ID_CICLE, example = "19129", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID_CICLE) long idCycle) throws MalformedURLException {
        final ReportNotifyResponse generalResponse = new ReportNotifyResponse();
        InvoiceManager manager = null;
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            //List<ProcessEmailNotifyCycleDTO> reports = manager.getInfoReportInvoice(idCycle);
           // if (reports.isEmpty()) {
                //generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                //generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                //ProcessEmailNotifyCycleDTO reportEmty = new ProcessEmailNotifyCycleDTO();
                //reportEmty.setReportInvoice(true);
                //reportEmty.setReportNotify(true);
                //generalResponse.setConfigNotify(reportEmty);
            //} else {
                ProcessEmailNotifyCycleDTO reportEmty = new ProcessEmailNotifyCycleDTO();
                reportEmty.setReportInvoice(true);
                reportEmty.setReportNotify(true);
                generalResponse.setConfigNotify(reportEmty);
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            //}
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    private void sendMessage(String correosAprobadores, final String typeAprobacion, final String idProcess, final String cycle, final String type, final String user, final String comment) throws MalformedURLException {
        EmailServiceProvider serviceEmail = null;
        String tipoFacturas = ("1".equalsIgnoreCase(type)) ? "Bill Run Normal" : "Bill Run Exonerados";
        try {
            serviceEmail = new EmailServiceProvider("http://192.168.185.90:7006/EmailService/EmailService");
            SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
            SentDTO sendTo = new SentDTO();
            String[] emails = correosAprobadores.split(";");
            for (String ml : emails) {
                ToDto email = new ToDto();
                email.setTo(ml);
                sendTo.getSend().add(email);
            }
            if ("1".equalsIgnoreCase(typeAprobacion)) {
                serviceEmail.sendMessage("Solicitud de creación de facturas.", sendTo, "", "Solicitud de creación de facturas", "<h4 style=\"color: #003b8d;\">Se ha realizado la solicitud de creación de facturas, a continuaci&oacute;n los detalles:</h4><ul><li>Ciclo:&nbsp;" + cycle + "</li><li>Tipo Ciclo:&nbsp;" + tipoFacturas + "</li><li>Usuario Solicitante:&nbsp;" + user + "</li><li>Fecha Solicitud:&nbsp;" + df.format(Calendar.getInstance().getTime()) + "</li><li>Comentario:&nbsp;" + comment + "</li></ul>", null);
            } else if ("2".equalsIgnoreCase(typeAprobacion)) {
                serviceEmail.sendMessage("Aprobación de solicitud de creación de facturas.", sendTo, "", "Aprobación de solicitud de creación de facturas", "<h4 style=\"color: #003b8d;\">Se ha aprobado la solicitud de creación de facturas, a continuaci&oacute;n los detalles:</h4><ul><li>Ciclo:&nbsp;" + cycle + "</li><li>Tipo Ciclo:&nbsp;" + tipoFacturas + "</li><li>Usuario aprob&oacute;:&nbsp;" + user + "</li><li>Fecha Aprobación:&nbsp;" + df.format(Calendar.getInstance().getTime()) + "</li><li>Comentario:&nbsp;" + comment + "</li></ul>", null);
            }
        } catch (MalformedURLException ex) {
            throw new MalformedURLException();
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateNotifyStatus", project = "InvoiceUtilsApis")
    @Path("/updateNotifyStatus")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = InvoiceNotifyStatusResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = InvoiceNotifyStatusResponse.class)
    public Response updateNotifyStatus(final UpdateNotifyStatusDTO request) {

        /**
         * UPDATE en tabla INVOICE_NOTIFY_STATUS
         *
         * @param cycle
         */
        final InvoiceNotifyStatusResponse responseNotifyStatus = new InvoiceNotifyStatusResponse();
        InvoiceManager manager = null;

        try {
            try {
                validateParam.validateUpdateNotifyStatus(request.getCycle());
            } catch (GenericException e) {
                responseNotifyStatus.setCode(InvoiceConstantListener.CODE_ERROR);
                responseNotifyStatus.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/updateNotifyStatus " + e.getMessage());
                return Response.ok(responseNotifyStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateStatusNotify(request);
            responseNotifyStatus.setCode(InvoiceConstantListener.CODE_EXITO);
            responseNotifyStatus.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responseNotifyStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseNotifyStatus.setCode(InvoiceConstantListener.CODE_ERROR);
            responseNotifyStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseNotifyStatus).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateStatus", project = "InvoiceUtilsApis")
    @Path("/updateStatus")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcess.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcess.class)
    public Response updateStatus(final UpdateProcessFileDTO request) {

        /**
         * UPDATE en tabla LISTENER_PROCESS_FILE
         *
         * @param id
         */
        final ResponseListenerProcess responseStatus = new ResponseListenerProcess();
        InvoiceManager manager = null;

        try {
            try {
                validateParam.validateUpdateStatus(Long.toString(request.getId()));
            } catch (GenericException e) {
                responseStatus.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatus.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/updateStatus " + e.getMessage());
                return Response.ok(responseStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateStatus(request);
            responseStatus.setCode(InvoiceConstantListener.CODE_EXITO);
            responseStatus.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responseStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatus.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatus).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateNotifyStatusExo", project = "InvoiceUtilsApis")
    @Path("/updateNotifyStatusExo")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = InvoiceNotifyStatusExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = InvoiceNotifyStatusExoResponse.class)
    public Response updateNotifyStatusExo(final UpdateNotifyStatusExoDTO request) {

        /**
         * UPDATE en tabla INVOICE_NOTIFY_STATUS_EXO
         *
         * @param cycle
         */
        final InvoiceNotifyStatusExoResponse responseNotifyStatusExo = new InvoiceNotifyStatusExoResponse();
        InvoiceManager manager = null;

        try {
            try {
                validateParam.validateUpdateNotifyStatusExo(request.getCycle());
            } catch (GenericException e) {
                responseNotifyStatusExo.setCode(InvoiceConstantListener.CODE_ERROR);
                responseNotifyStatusExo.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/updateNotifyStatusExo " + e.getMessage());
                return Response.ok(responseNotifyStatusExo).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateStatusNotifyExo(request);
            responseNotifyStatusExo.setCode(InvoiceConstantListener.CODE_EXITO);
            responseNotifyStatusExo.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responseNotifyStatusExo).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseNotifyStatusExo.setCode(InvoiceConstantListener.CODE_ERROR);
            responseNotifyStatusExo.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseNotifyStatusExo).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateStatusExo", project = "InvoiceUtilsApis")
    @Path("/updateStatusExo")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcessExo.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcessExo.class)
    public Response updateStatusExo(final UpdateProcessFileExoDTO request) {

        /**
         * UPDATE en tabla LISTENER_PROCESS_FILE
         *
         * @param id
         */
        final ResponseListenerProcessExo responseStatus = new ResponseListenerProcessExo();
        InvoiceManager manager = null;

        try {
            try {
                validateParam.validateUpdateStatusExo(Long.toString(request.getId()));
            } catch (GenericException e) {
                responseStatus.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatus.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceUtilsApis/updateStatusExo " + e.getMessage());
                return Response.ok(responseStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateStatusExo(request);
            responseStatus.setCode(InvoiceConstantListener.CODE_EXITO);
            responseStatus.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responseStatus).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatus.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatus).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
}
