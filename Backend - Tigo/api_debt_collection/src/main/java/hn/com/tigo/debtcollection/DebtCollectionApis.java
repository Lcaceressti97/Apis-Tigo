package hn.com.tigo.debtcollection;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.debtcollection.dto.ProcessLogDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogFilesDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogsDTO;
import hn.com.tigo.debtcollection.dto.ResponseByFileName;
import hn.com.tigo.debtcollection.dto.ResponseDebtGetFile;
import hn.com.tigo.debtcollection.manager.DebtCollectionManager;
import hn.com.tigo.debtcollection.utils.DbtCollectionSwaggerConstant;
import hn.com.tigo.debtcollection.utils.InvoiceConstantListener;
import hn.com.tigo.debtcollection.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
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

/**
 * REST Web Service
 *
 * @author Kerim Fortin
 */
@Path("debtcollection")
@Api(value="ApiDebtCollection", produces = MediaType.APPLICATION_JSON,description="ApiDebtCollection api configuration" )
public class DebtCollectionApis {

    @Context
    private UriInfo context;
    private static final Logger LOGGER = LoggerFactory.getLogger(DebtCollectionApis.class);
    private final ValidateParam validateParam;
    /**
     * Creates a new instance of GenericResource
     */
    public DebtCollectionApis() {
        validateParam = new ValidateParam();
    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/getFilename/{cycle}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = DbtCollectionSwaggerConstant.GET_FILENAME_BY_CYCLE_200, response = ResponseDebtGetFile.class)
        ,
    @ApiResponse(code = 400, message = DbtCollectionSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = DbtCollectionSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = DbtCollectionSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = DbtCollectionSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value=DbtCollectionSwaggerConstant.GET_FILENAME_BY_CYCLE_VALUE,response = ResponseDebtGetFile.class)
    public Response getFilename(@ApiParam(name = DbtCollectionSwaggerConstant.CYCLE, required = true,example="20200907", value = DbtCollectionSwaggerConstant.VALID_NUMERIC) @PathParam(DbtCollectionSwaggerConstant.CYCLE) Long cycle) throws PersistenceException {
        DebtCollectionManager manager = null;
        List<ProcessLogFilesDTO> response = null;
        ResponseDebtGetFile responseGetFile = new ResponseDebtGetFile();
        try {
            ServiceSessionEJBLocal<DebtCollectionManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (DebtCollectionManager) serviceSession.getSessionDataSource(DebtCollectionManager.class, "debtcollection");
            response = manager.getFileName(cycle);
            if (response.isEmpty()) {
                responseGetFile.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseGetFile.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("DebtCollectionApis/getFilename:  response is empty with value "+cycle);
                responseGetFile.setResponseFileName(response);
            } else {
                responseGetFile.setCode(InvoiceConstantListener.CODE_EXITO);
                responseGetFile.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseGetFile.setResponseFileName(response);
            }
            return Response.ok(responseGetFile).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            responseGetFile.setCode(InvoiceConstantListener.MESSAGE_ERROR_DB);
            responseGetFile.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(responseGetFile).build();
        } finally {
            NewRelicImpl.addNewRelicGetFilename("getFilename", cycle, responseGetFile);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.NO_CLOSE_DB);
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getByFileName/{fileName}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = DbtCollectionSwaggerConstant.GET_FILENAME_200, response = ResponseByFileName.class)
        ,
    @ApiResponse(code = 400, message = DbtCollectionSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = DbtCollectionSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = DbtCollectionSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = DbtCollectionSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value=DbtCollectionSwaggerConstant.GET_FILENAME_VALUE,response = ResponseByFileName.class)
    public Response getByFileName(@ApiParam(name = DbtCollectionSwaggerConstant.FILENAME, required = true,example="DEACTIVATION_101_20200907_1349.txt",value = DbtCollectionSwaggerConstant.VALID_STRING) @PathParam(DbtCollectionSwaggerConstant.FILENAME) String fileName) throws PersistenceException {
        DebtCollectionManager manager = null;
        List<ProcessLogsDTO> response = null;
        ResponseByFileName responseByFileName = new ResponseByFileName();
        try {
            ServiceSessionEJBLocal<DebtCollectionManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (DebtCollectionManager) serviceSession.getSessionDataSource(DebtCollectionManager.class, "debtcollection");
            response = manager.getByfileName(fileName);
            if (response.isEmpty()) {
                responseByFileName.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseByFileName.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("DebtCollectionApis/getByFileName:  response is empty with value "+fileName);
            } else {
                responseByFileName.setCode(InvoiceConstantListener.CODE_EXITO);
                responseByFileName.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseByFileName.setResponseLogs(response);
            }
            return Response.ok(responseByFileName).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            responseByFileName.setCode(InvoiceConstantListener.MESSAGE_ERROR_DB);
            responseByFileName.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(responseByFileName).build();
        } finally {
            NewRelicImpl.addNewRelicGetByFileName("getByFileName", fileName, responseByFileName);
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
    @Path("/getCycleSubs/{cycle}/{subs}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = DbtCollectionSwaggerConstant.GET_CYCLE_SUBS_200, response = ResponseByFileName.class)
        ,
    @ApiResponse(code = 400, message = DbtCollectionSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = DbtCollectionSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = DbtCollectionSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = DbtCollectionSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value=DbtCollectionSwaggerConstant.GET_CYCLE_SUBS_VALUE,response = ResponseByFileName.class)
    public Response getCycleSubs(@ApiParam(name = DbtCollectionSwaggerConstant.CYCLE, required = true,example="20200907", value = DbtCollectionSwaggerConstant.VALID_NUMERIC) @PathParam(DbtCollectionSwaggerConstant.CYCLE) long cycle,@ApiParam(name = DbtCollectionSwaggerConstant.SUBS, required = true,example="94893932",value = DbtCollectionSwaggerConstant.VALID_NUMERIC) @PathParam(DbtCollectionSwaggerConstant.SUBS) String subs) throws PersistenceException {
        DebtCollectionManager manager = null;
        List<ProcessLogsDTO> response = null;
        ResponseByFileName responseByFileName = new ResponseByFileName();
        try {
            ServiceSessionEJBLocal<DebtCollectionManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (DebtCollectionManager) serviceSession.getSessionDataSource(DebtCollectionManager.class, "debtcollection");
            response = manager.getCycleSubs(cycle, subs);
            if (response.isEmpty()) {
                responseByFileName.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseByFileName.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("DebtCollectionApis/getCycleSubs:  response is empty with value "+cycle+","+ subs);
                responseByFileName.setResponseLogs(response);
            } else {
                responseByFileName.setCode(InvoiceConstantListener.CODE_EXITO);
                responseByFileName.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseByFileName.setResponseLogs(response);
            }
            return Response.ok(responseByFileName).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            responseByFileName.setCode(InvoiceConstantListener.MESSAGE_ERROR_DB);
            responseByFileName.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(responseByFileName).build();
        } finally {
            NewRelicImpl.addNewRelicGetCycleSubs("getCycleSubs", cycle,subs, responseByFileName);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.NO_CLOSE_DB);
                }
            }
        }
    }
}
