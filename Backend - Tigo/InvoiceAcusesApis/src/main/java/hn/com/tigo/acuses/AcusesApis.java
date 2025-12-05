
package hn.com.tigo.acuses;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.acuses.dto.AcuseAllMensajerosDTO;
import hn.com.tigo.acuses.dto.AcuseAllMotivosDTO;
import hn.com.tigo.acuses.dto.AcuseAllStatsDTO;
import hn.com.tigo.acuses.dto.AcuseBycicloPerClienteDTO;
import hn.com.tigo.acuses.dto.AcuseListDTO;
import hn.com.tigo.acuses.dto.AcuseLocalidadDTO;
import hn.com.tigo.acuses.dto.AcuseRowDTO;
import hn.com.tigo.acuses.dto.AllstatsMensByPerCicloDTO;
import hn.com.tigo.acuses.dto.DeleteAcuseDTO;
import hn.com.tigo.acuses.dto.GeneralResponse;
import hn.com.tigo.acuses.manager.InvoiceManager;
import hn.com.tigo.acuses.swaggerResponses.ResponseAllMotivos;
import hn.com.tigo.acuses.swaggerResponses.ResponseExisteCliente;
import hn.com.tigo.acuses.swaggerResponses.ResponseFullRowAcuses;
import hn.com.tigo.acuses.swaggerResponses.ResponseLocalidades;
import hn.com.tigo.acuses.swaggerResponses.ResponseMensajeros;
import hn.com.tigo.acuses.swaggerResponses.ResponsePost;
import hn.com.tigo.acuses.swaggerResponses.ResponseRowAcuses;
import hn.com.tigo.acuses.swaggerResponses.ResponseStatsAcuses;
import hn.com.tigo.acuses.swaggerResponses.ResponseStatsMensajeros;
import hn.com.tigo.acuses.utils.InvoiceConstantListener;
import hn.com.tigo.acuses.utils.InvoiceSwaggerConstant;
import hn.com.tigo.acuses.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Produces;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.GenericException;

/**
 * @author Kerim Fortin
*/
@Path("invoice")
@Api(value = "AcusesApis", produces = MediaType.APPLICATION_JSON, description = "AcusesApis api configuration")
public class AcusesApis {

    @Context
    private UriInfo context;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AcusesApis.class);
    private final ValidateParam validateParam;

    public AcusesApis() {
        validateParam = new ValidateParam();
    }

    @POST
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/addAcuse/",project="AcusesApis")
    @Path("/addAcuse")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ADD_ACUSE_200, response = ResponsePost.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.ADD_ACUSE_VALUE, response = ResponsePost.class)
    public Response postAddAcuse(final AcuseListDTO request) throws ParseException {
        /**
         * INSERT en tabla REGISTRO_ACUSES
         *
         * @param idPeriodo
         * @param idCiclo
         * @param fecha
         * @param cliente
         * @param idMensajero
         * @param entregado
         * @param idMotivo
         * @param msgEntregado
         */
        InvoiceManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.DATE_FORMAT);
            Date fechaAcuse = df.parse(request.getFecha());
            request.setFechaParse(fechaAcuse);
            try {
                validateParam.validateAddAcuse(Long.toString(request.getIdPeriodo()), Long.toString(request.getIdCiclo()), request.getCliente(), Long.toString(request.getIdMotivoFinal()), Long.toString(request.getIdMensajero()), request.getObservacion(), Long.toString(request.getEntregado()));
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/addAcuse " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.insertAcuseForm(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (ParseException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(InvoiceConstantListener.DATE_INVALID);
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.DATE_INVALID);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelic("addAcuse", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateAcuse/",project="AcusesApis")
    @Path("/updateAcuse")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.UPDATE_ACUSE_200, response = ResponsePost.class)
    ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.UPDATE_ACUSE_VALUE, response = ResponsePost.class)
    public Response postUpAcuse(final AcuseListDTO request) {
        /**
         * UPDATE en tabla REGISTRO_ACUSES
         *
         * @param id
         * @param idPeriodo
         * @param idCiclo
         * @param fecha
         * @param cliente
         * @param idMensajero
         * @param entregado
         * @param idMotivo
         * @param msgEntregado
         */
        InvoiceManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.DATE_FORMAT);
            Date fechaAcuse = df.parse(request.getFecha());
            request.setFechaParse(fechaAcuse);
            try {
                validateParam.validateUpdAcuse(Long.toString(request.getId()), Long.toString(request.getIdPeriodo()), Long.toString(request.getIdPeriodo()), request.getCliente(), Long.toString(request.getIdMotivoFinal()), Long.toString(request.getIdMensajero()), request.getObservacion(), Long.toString(request.getEntregado()));
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/updateAcuse " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateAcuseForm(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (ParseException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(InvoiceConstantListener.DATE_INVALID);
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.DATE_INVALID);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicUpdateAcuse("updateAcuse", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/deleteAcuse/",project="AcusesApis")
    @Path("/deleteAcuse")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.DELETE_ACUSE_200, response = ResponsePost.class)
       ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.DELETE_ACUSE_VALUE, response = ResponsePost.class)
    public Response deleteAcuse(final DeleteAcuseDTO request) {
        /**
         * DELETE en tabla REGISTRO_ACUSES
         *
         * @param id
         */
        InvoiceManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateDeleteAcuse(Long.toString(request.getId()));
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/deleteAcuse " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.deleteAcuseForm(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicDeleteAcuse("deleteAcuse", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/findMensajero/{nombreMen}",project="AcusesApis")
    @Path("/findMensajero/{nombreMen}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_FIND_MESSENGER_200, response = ResponseMensajeros.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_FIND_MESSENGER, response = ResponseMensajeros.class)
    public Response findMensajero(@ApiParam(name = InvoiceSwaggerConstant.NOMBRE_M,example = "Heriberto Fortin", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.NOMBRE_M) String nombreMen) {
        InvoiceManager manager = null;
        List<AcuseAllMensajerosDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getMensajeroByName(nombreMen);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/findMensajero " + nombreMen);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponseMensajeros(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicFindMensajero("findMensajero", nombreMen, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getExisteCliente/{periodo}/{ciclo}/{cliente}/{id}",project="AcusesApis")
    @Path("/getExisteCliente/{periodo}/{ciclo}/{cliente}/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_EXIST_CLIENT_200, response = ResponseExisteCliente.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_EXIST_CLIENT_VALUE, response = ResponseExisteCliente.class)
    public Response getExisteCliente(@ApiParam(name = InvoiceSwaggerConstant.PERIODO,example = "201901", required = true, value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.PERIODO) String periodo, @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true,example = "16", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo, @ApiParam(name = InvoiceSwaggerConstant.CLIENTE,example = "CLIENTE001", required = true, value = InvoiceSwaggerConstant.VALUE_CLIENTE) @PathParam(InvoiceSwaggerConstant.CLIENTE) String cliente, @ApiParam(name = InvoiceSwaggerConstant.ID,example = "0", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        /**
         * SELECT en tabla REGISTRO_ACUSES
         *
         * @param periodo
         * @param ciclo
         * @param cliente
         * @param id
         */
        InvoiceManager manager = null;
        List<AcuseBycicloPerClienteDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetExisteCliente(periodo, ciclo, cliente, id);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getExisteCliente " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getExisteCliente(periodo, ciclo, cliente, id);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setExiste(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getExisteCliente " + periodo+InvoiceConstantListener.PLECA+ciclo+InvoiceConstantListener.PLECA+cliente+InvoiceConstantListener.PLECA+id);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setExiste(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicExisteCliente("getExisteCliente", periodo, ciclo, cliente, id, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllAcusesFull/{periodo}/{ciclo}/{tipo}",project="AcusesApis")
    @Path("/getAllAcusesFull/{periodo}/{ciclo}/{tipo}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ACUSES_FULL_200, response = ResponseFullRowAcuses.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ACUSES_FULL_VALUE, response = ResponseFullRowAcuses.class)
    public Response getAllRowAcuses(@ApiParam(name = InvoiceSwaggerConstant.PERIODO,example = "201901", required = true, value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.PERIODO) String periodo, @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true,example = "01", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo, @ApiParam(name = InvoiceSwaggerConstant.TIPO,example = "all", required = true, value = InvoiceSwaggerConstant.TIPO_VALUE_ALL_ID) @PathParam(InvoiceSwaggerConstant.TIPO) String tipo) {
        /**
         * SELECT en tabla REGISTRO_ACUSES
         *
         * @param periodo
         * @param ciclo ciclo de facturación
         * @param tipo
         */
        InvoiceManager manager = null;
        List<AcuseRowDTO> response = null;
        final ResponseFullRowAcuses generalResponse = new ResponseFullRowAcuses();
        try {
            try {
                validateParam.validateGetAllAcuses(periodo, ciclo, tipo);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllAcusesFull " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllRowAcuses(periodo, ciclo, tipo);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setFullRowAcuses(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllAcusesFull " + periodo+InvoiceConstantListener.PLECA+ciclo+InvoiceConstantListener.PLECA+tipo);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setFullRowAcuses(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicAllAcusesFull("getAllAcusesFull", periodo, ciclo, tipo, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllAcuses/{periodo}/{ciclo}/{tipo}",project="AcusesApis")
    @Path("/getAllAcuses/{periodo}/{ciclo}/{tipo}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ACUSES_200, response = ResponseRowAcuses.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ACUSES_VALUE, response = ResponseRowAcuses.class)
    public Response getAllAcuses(@ApiParam(name = InvoiceSwaggerConstant.PERIODO, required = true,example = "201901", value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.PERIODO) String periodo, @ApiParam(name = InvoiceSwaggerConstant.CICLO,example = "16", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo, @ApiParam(name = InvoiceSwaggerConstant.TIPO, required = true,example = "all(todos)", value = InvoiceSwaggerConstant.TIPO_VALUE_ALL_ID) @PathParam(InvoiceSwaggerConstant.TIPO) String tipo) {
        /**
         * SELECT en tabla REGISTRO_ACUSES
         *
         * @param periodo
         * @param ciclo
         * @param tipo
         */
        InvoiceManager manager = null;
        List<AcuseListDTO> response = null;
        final ResponseRowAcuses responseRowAcuses = new ResponseRowAcuses();
        try {
            try {
                validateParam.validateGetAllAcuses(periodo, ciclo, tipo);
            } catch (GenericException e) {
                responseRowAcuses.setCode(InvoiceConstantListener.CODE_ERROR);
                responseRowAcuses.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllAcuses " + e.getMessage());
                return Response.ok(responseRowAcuses).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAcuses(periodo, ciclo, tipo);
            if (response.isEmpty()) {
                responseRowAcuses.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseRowAcuses.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllAcuses " + periodo+InvoiceConstantListener.PLECA+ciclo+InvoiceConstantListener.PLECA+tipo);
            } else {
                responseRowAcuses.setCode(InvoiceConstantListener.CODE_EXITO);
                responseRowAcuses.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseRowAcuses.setResponseAcuses(response);
            }
            return Response.ok(responseRowAcuses).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseRowAcuses.setCode(InvoiceConstantListener.CODE_ERROR);
            responseRowAcuses.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseRowAcuses).build();
        } finally {
            NewRelicImpl.addNewRelicAllAcuses("getAllAcuses", periodo, ciclo, tipo, responseRowAcuses);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getStatsMensajerosByPerCycle/{periodo}/{ciclo}",project="AcusesApis")
    @Path("/getStatsMensajerosByPerCycle/{periodo}/{ciclo}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_STATS_MESS_200, response = ResponseStatsMensajeros.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_STATS_MESS_VALUE, response = ResponseStatsMensajeros.class)
    public Response getStatsMensajerosByPerCycle(@ApiParam(name = InvoiceSwaggerConstant.PERIODO, required = true,example = "1", value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.PERIODO) String periodo, @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true,example = "201901", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo) {
        /**
         * SELECT en tabla V_STATS_MENSAJEROS
         *
         * @param periodo
         * @param ciclo
         * @param tipo
         */
        InvoiceManager manager = null;
        List<AllstatsMensByPerCicloDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetStatsMensajerosByPerCycle(periodo, ciclo);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getStatsMensajerosByPerCycle " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllStatsMensajeros(periodo, ciclo);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponseStatsMensajeros(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getStatsMensajerosByPerCycle " + periodo+InvoiceConstantListener.PLECA+ciclo);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponseStatsMensajeros(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicStatsMensajerosByPerCycle("getStatsMensajerosByPerCycle", periodo, ciclo, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getStatsAcusesByPerCycle/{periodo}/{ciclo}",project="AcusesApis")
    @Path("/getStatsAcusesByPerCycle/{periodo}/{ciclo}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_STATS_ACUSES_200, response = ResponseStatsAcuses.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_STATS_ACUSES_VALUE, response = ResponseStatsAcuses.class)
    public Response getStatsAcusesByPerCycle(@ApiParam(name = InvoiceSwaggerConstant.PERIODO, required = true,example = "1", value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.PERIODO) String periodo, @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true,example = "201901", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo) {
        /**
         * SELECT en tabla REGISTRO_ACUSES
         *
         * @param periodo
         * @param ciclo
         */
        InvoiceManager manager = null;
        List<AcuseAllStatsDTO> response = null;
        final ResponseStatsAcuses responseStatsAcuses = new ResponseStatsAcuses();
        try {
            try {
                validateParam.validateGetStatsAcusesByPerCycle(periodo, ciclo);
            } catch (GenericException e) {
                responseStatsAcuses.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatsAcuses.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getStatsAcusesByPerCycle " + e.getMessage());
                return Response.ok(responseStatsAcuses).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllStatsAcuses(periodo, ciclo);
            AcuseAllStatsDTO dto = (AcuseAllStatsDTO) response.get(0);
            if (response.isEmpty()) {
                responseStatsAcuses.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsAcuses.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsAcuses.setResponseStatsAcuses(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getStatsAcusesByPerCycle " + periodo+InvoiceConstantListener.PLECA+ciclo);
            } else {
                if (response.size() > 1) {
                    responseStatsAcuses.setCode(InvoiceConstantListener.CODE_EXITO);
                    responseStatsAcuses.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    responseStatsAcuses.setResponseStatsAcuses(response);
                } else {
                    if (dto.getCount() > 0) {
                        responseStatsAcuses.setCode(InvoiceConstantListener.CODE_EXITO);
                        responseStatsAcuses.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                        responseStatsAcuses.setResponseStatsAcuses(response);
                    } else {
                        responseStatsAcuses.setCode(InvoiceConstantListener.CODE_NO_DATA);
                        responseStatsAcuses.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                        NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getStatsAcusesByPerCycle " + periodo+InvoiceConstantListener.PLECA+ciclo);
                    }
                }
            }
            return Response.ok(responseStatsAcuses).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsAcuses.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsAcuses.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsAcuses).build();
        } finally {
            NewRelicImpl.addNewRelicStatsAcusesByPerCycle("getStatsAcusesByPerCycle", periodo, ciclo, responseStatsAcuses);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllMensajeros/",project="AcusesApis")
    @Path("/getAllMensajeros/")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_MESS_200, response = ResponseMensajeros.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_MESS_VALUE, response = ResponseMensajeros.class)
    public Response getAllMensajeros() {
        InvoiceManager manager = null;
        List<AcuseAllMensajerosDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllMensajeros();
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponseMensajeros(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllMensajeros " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponseMensajeros(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicAllMensajeros("getAllMensajeros", generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getLocalidadesAcuses/{status}",project="AcusesApis")
    @Path("/getLocalidadesAcuses/{status}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LOCALIDADES_VALUE_200, response = ResponseLocalidades.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LOCALIDADES_VALUE, response = ResponseLocalidades.class)
    public Response getLocalidadesAcuses(@ApiParam(name = InvoiceSwaggerConstant.STATUS, required = true,example = "1", value = InvoiceSwaggerConstant.FORMAT_STATUS) @PathParam(InvoiceSwaggerConstant.STATUS) String status) {
        InvoiceManager manager = null;
        List<AcuseLocalidadDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllLocalidadesAcuses(status);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setLocalidadesAcuses(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getLocalidadesAcuses " + status);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setLocalidadesAcuses(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicLocalidadesAcuses("getLocalidadesAcuses", status, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllMotivos/",project="AcusesApis")
    @Path("/getAllMotivos/")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_MOTIVOS_200, response = ResponseAllMotivos.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_MOTIVOS_VALUE, response = ResponseAllMotivos.class)
    public Response getAllMotivos() {
        InvoiceManager manager = null;
        List<AcuseAllMotivosDTO> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllMotivos();
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponseMotivos(response);
                NewRelicImpl.addNewRelicErrorMessage("AcusesApis/getAllMotivos " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponseMotivos(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicAllMotivos("getAllMotivos", generalResponse);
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
