package hn.com.tigo.invoice;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.core.invoice.pdf.PdfInvoice;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.invoice.dto.AddProcessFileExoDTO;
import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.GetCaisFindByCriteriaModel;
import hn.com.tigo.invoice.dto.ListenerDistFileExoneradosDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.OceProcessDTO;
import hn.com.tigo.invoice.dto.UpdateListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.UsersProcessOceDTO;
import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.invoice.swaggerResponses.AddListenerProcessFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ListenerDistFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ListenerProcessFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ResponseAllPerCycles;
import hn.com.tigo.invoice.swaggerResponses.ResponseCainsFindByCriteria;
import hn.com.tigo.invoice.swaggerResponses.ResponseOceProcess;
import hn.com.tigo.invoice.swaggerResponses.ResponseOceProcessDetail;
import hn.com.tigo.invoice.utils.InvoiceSwaggerConstant;
import hn.com.tigo.invoice.utils.SingletonInvoiceLocal;
import hn.com.tigo.invoice.utils.ValidateParam;
import hn.com.tigo.invoice.utils.VoucherConfigServiceProvider;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;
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
import javax.xml.namespace.QName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import request.service.config.voucher.rfac.tigo.com.hn.GetCaisFindByCriteria;
import request.service.config.voucher.rfac.tigo.com.hn.GetCaisFindByCriteriaResponse;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfig;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfigException_Exception;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfigService;
import tigo.com.invoice.utils.GenericException;

/**
 *
 * @author Maria Fernanda
 */
@Path("invoice")
@Api(value = "InvoiceExoneradosApis", produces = MediaType.APPLICATION_JSON, description = "InvoiceExoneradosApis api configuration")
public class InvoiceExoneradosApis {
    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceExoneradosApis.class);
    private final ValidateParam validateParam;
    
    @EJB
    SingletonInvoiceLocal sLInvoice;

    public InvoiceExoneradosApis() {
        validateParam = new ValidateParam();
    }
    
    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getListenerProcessFileExo/",project="InvoiceExoneradosApis")
    @Path("/getListenerProcessFileExo")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ListenerProcessFileExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ListenerProcessFileExoResponse.class)
    public Response getListenerProcessFileExo() {
        InvoiceManager manager = null;
        List<ListenerProcessFileExoDTO> response = null;
        final ListenerProcessFileExoResponse generalResponse = new ListenerProcessFileExoResponse();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.ListenerProcessFileExo();
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setListenerProcessFileExo(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getListenerProcessFileExo " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setListenerProcessFileExo(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelic("getListenerProcessFileExo", generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getListenerDistFileExo/{query}/{ciclo}/{param}",project="InvoiceExoneradosApis")
    @Path("/getListenerDistFileExo/{query}/{ciclo}/{param}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_DIST_FILE_200, response = ListenerDistFileExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_DIST_FILE_VALUE, response = ListenerDistFileExoResponse.class)
    public Response getListenerDistFileExo(
    @ApiParam(name = InvoiceSwaggerConstant.QUERY, required = true, allowableValues = "custcode, primaryidentity",example = "custcode") 
    @PathParam(InvoiceSwaggerConstant.QUERY) String query, 
    @ApiParam(name = InvoiceSwaggerConstant.CICLO, required = true, example = "33") 
    @PathParam(InvoiceSwaggerConstant.CICLO) String ciclo, 
    @ApiParam(name = InvoiceSwaggerConstant.PARAM, required = true, example = "94816242") 
    @PathParam(InvoiceSwaggerConstant.PARAM) String param) {
        /**
         * SELECT en tabla LISTENER_DIST_FILE_EXONERADOS
         *
         * @param query puede ser custcode - primaryidentity
         * @param ciclo ciclo de facturación
         * @param param parametro a buscar en base de datos
         */
        InvoiceManager manager = null;
        List<ListenerDistFileExoneradosDTO> response = null;
        final ListenerDistFileExoResponse generalResponse = new ListenerDistFileExoResponse();
        try {
            try {
                validateParam.validateGetListenerDistFile(query, ciclo, param);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getListenerDistFileExo " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.ListenerDistFileExo(query, ciclo, param);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setListenerDistFileExo(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getListenerDistFileExo " + query+InvoiceConstantListener.PLECA+ciclo+InvoiceConstantListener.PLECA+param);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setListenerDistFileExo(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicListenerDistFileExo("getListenerDistFileExo", ciclo, param, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/updateListProcessFileExo/",project="InvoiceExoneradosApis")
    @Path("/updateListProcessFileExo")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_200, response = ListenerProcessFileExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_VALUE, response = ListenerProcessFileExoResponse.class)
    public Response updateListProcessFileExo(final UpdateListenerProcessFileExoDTO request) {
        /**
         * UPDATE en tabla LISTENER_PROCESS_FILE_EXO
         *
         * @param id
         * @param status
         */
        InvoiceManager manager = null;
        final ListenerProcessFileExoResponse generalResponse = new ListenerProcessFileExoResponse();
        try {
            try {
                validateParam.validateUpdateListProcessFile(Long.toString(request.getId()), String.valueOf(request.getStatus()));
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/updateListProcessFileExo " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            int r = manager.updateListProcessFileExoStatus(request);
            if(r==1){
                if(request.getStatus()==100){
                    ListenerProcessFileExoDTO oldDto=manager.getListProcessFileExoById(request.getId());
                    ListenerProcessFileExoDTO setDto=new ListenerProcessFileExoDTO();
                    ListenerProcessFileResumeDTO dtoResume = new ListenerProcessFileResumeDTO();
                    setDto.setCycle( oldDto.getCycle() );
                    setDto.setStatus(0);
                    setDto.setIdCompany(oldDto.getIdCompany());
                    setDto.setPath(oldDto.getPath());
                    setDto.setAutomaticProcess(1);
                    setDto.setCreatedBy(request.getCreatedBy());
                    manager.insertNewCicloExo(setDto);
                    
                    dtoResume.setCycle(oldDto.getCycle());
                    dtoResume.setIdCompany(oldDto.getIdCompany());
                    dtoResume.setRecurrent(0);
                    dtoResume.setProcessResume(1);
                    dtoResume.setProcessDate( oldDto.getProcessDate());
                    dtoResume.setCreatedBy(request.getCreatedBy());
                    manager.insertNewCicloResume(dtoResume);
                }
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            }else{
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/updateListProcessFileExo " + request.getId());
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicUpdateListProcessFileExo("updateListProcessFileExo", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/addNewCycleExo/",project="InvoiceExoneradosApis")
    @Path("/addNewCycleExo")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ADD_NEW_CYCLE_200, response=AddListenerProcessFileExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.ADD_NEW_CYCLE_VALUE, response = AddListenerProcessFileExoResponse.class)
    public Response addNewCycleExo(final AddProcessFileExoDTO request) {
        /**
         * INSERT en tabla LISTENER_PROCESS_FILE
         *
         * @param path
         * @param cycle
         * @param company
         * @param processDate
         */
        InvoiceManager manager = null;
        final AddListenerProcessFileExoResponse generalResponse = new AddListenerProcessFileExoResponse();
        try {
            try {
                validateParam.validateAddNewCycle(request.getPath(), request.getCycle(), request.getCompany());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/addNewCycleExo " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.insertNewCicloExo(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicNewCycleExo("addNewCycleExo", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getPreInvoicePDFExo/{id}",project="InvoiceExoneradosApis")
    @Path("/getPreInvoicePDFExo/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.PRE_INVOICE_PDF_BY_ID_200, response = String.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.PRE_INVOICE_PDF_BY_ID_VALUE, response = String.class)
    public Response getPreInvoicePDFExo(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) 
    @PathParam(InvoiceSwaggerConstant.ID) String id) {
        /**
         * @param id
         */
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        List<ListenerDistFileExoneradosDTO> dto = null;
        try {
            try {
                validateParam.validateGetByUUID(id);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getPreInvoicePDFExo " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            LOGGER.info(InvoiceConstantListener.INIT_PROCESS_LOGER + Calendar.getInstance().getTime());
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            dto = manager.selectExoById(id);
            if (dto.isEmpty()) {
                invoiceBase64 = InvoiceConstantListener.PREINVOICE_NOT_FOUND;
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getPreInvoicePDFExo " + id);
            } else {
                InvoiceUtils utils = new InvoiceUtils();
                final PdfInvoice pdfInvoice = new PdfInvoice(utils);
                BILLINFO response = utils.getResult(dto.get(0).getXml());
                String sumSpecialRental="";
                for (DISPFEECATEGORY objDif : response.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
                    for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
                        if ("C_SPEC_RENTAL".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                                sumSpecialRental=objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
                        }
                    }
                }
                if(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE().equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getSPECIALCHARGES()) && response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTSUMFEE().get(0).getCHGFEE().equalsIgnoreCase(sumSpecialRental)) {
                    invoiceBase64 = InvoiceConstantListener.NEW_CHARGE_AND_ACCOUNT_TOTAL_EQUALS_SPECIAL_CHARGES;
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getPreInvoicePDF " + id);
                }else{
                    invoiceBase64 = pdfInvoice.pdf(0, response, sLInvoice.getParams().get("LABEL_PREFACT"), sLInvoice.getParams().get("LABEL_PREFACT"), "", "", "",sLInvoice.getParams());
                }
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicPreInvoicePDFExo("getPreInvoicePDFExo", id, invoiceBase64);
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
    @Path("/getStatsListenerDistFileExo/{id}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getStatsListenerDistFileExo/{id}",project="InvoiceExoneradosApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_EXO_CYCLE_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_CYCLE_VALUE, response = ResponseAllPerCycles.class)
    public Response getStatsListenerDistFile(@ApiParam(name = InvoiceSwaggerConstant.ID,example="1122",required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        final ResponseAllPerCycles responseAllStats = new ResponseAllPerCycles();
        try {
            try {
                validateParam.validateGetStatsByCycle(id);
            } catch (GenericException e) {
                responseAllStats.setCode(InvoiceConstantListener.CODE_ERROR);
                responseAllStats.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getStatsListenerDistFileExo " + e.getMessage());
                return Response.ok(responseAllStats).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getStatsCiclos(id);
            if (response.isEmpty()) {
                responseAllStats.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseAllStats.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseAllStats.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getStatsListenerDistFileExo " + id);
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
            NewRelicImpl.addNewRelicGetStatsListenerDistFileExo("getStatsListenerDistFileExo",id,responseAllStats);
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
    @Path("/uploadCsvOce/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response uploadCsvOce(final OceProcessDTO request){
        InvoiceManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try{
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            String idProcess=UUID.randomUUID().toString();
            request.setId(idProcess);
            manager.setProcessOce(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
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
    
    @GET
    @Trace(dispatcher = true)
    @Path("/getOceProcessByCycle/{cycle}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getOceProcessByCycle/{cycle}",project="InvoiceExoneradosApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_EXO_CYCLE_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_CYCLE_VALUE, response = ResponseAllPerCycles.class)
    public Response getOceProcessByCycle(@ApiParam(name = InvoiceSwaggerConstant.CYCLE,example="20220294",required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle) {
        InvoiceManager manager = null;
        List<OceProcessDTO> response = null;
        final ResponseOceProcess responseOceProcess = new ResponseOceProcess();
        try {
            try {
                validateParam.validateGetStatsByCycle(cycle);
            } catch (GenericException e) {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
                responseOceProcess.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getOceProcessByCycle " + e.getMessage());
                return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getProcessByCycle(cycle);
            if (response.isEmpty()) {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getStatsListenerDistFileExo " + cycle);
            } else {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseOceProcess.setResponseProcessOce(response);
            }
            return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
            responseOceProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseOceProcess).build();
        } finally {
            //NewRelicImpl.addNewRelicGetStatsListenerDistFileExo("getStatsListenerDistFileExo",id,responseAllStats);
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
    @Path("/getDetailOceProcessById/{id}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getDetailOceProcessById/{cycle}",project="InvoiceExoneradosApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_EXO_CYCLE_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_CYCLE_VALUE, response = ResponseAllPerCycles.class)
    public Response getDetailOceProcessById(@ApiParam(name = InvoiceSwaggerConstant.ID,example="0e1b268f-fd7c-418f-936e-022c544637bc",required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        InvoiceManager manager = null;
        ArrayList<String> response = null;
        final ResponseOceProcessDetail responseOceProcessDetail = new ResponseOceProcessDetail();
        try {
            try {
                validateParam.validateIdOceProcess(id);
            } catch (GenericException e) {
                responseOceProcessDetail.setCode(InvoiceConstantListener.CODE_ERROR);
                responseOceProcessDetail.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getDetailOceProcessById " + e.getMessage());
                return Response.ok(responseOceProcessDetail).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getDetailOceProcessById2(id);
            if (response.isEmpty()) {
                responseOceProcessDetail.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseOceProcessDetail.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getStatsListenerDistFileExo " + id);
            } else {
                responseOceProcessDetail.setCode(InvoiceConstantListener.CODE_EXITO);
                responseOceProcessDetail.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseOceProcessDetail.setResponseProcessOceDetail2(response);
            }
            return Response.ok(responseOceProcessDetail).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseOceProcessDetail.setCode(InvoiceConstantListener.CODE_ERROR);
            responseOceProcessDetail.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseOceProcessDetail).build();
        } finally {
            //NewRelicImpl.addNewRelicGetStatsListenerDistFileExo("getStatsListenerDistFileExo",id,responseAllStats);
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
    @Path("/findFileNameOce/{user}/{type}/{cycle}/{fileName}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/findFileNameOce/{cycle}",project="InvoiceExoneradosApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_EXO_CYCLE_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_CYCLE_VALUE, response = ResponseAllPerCycles.class)
    public Response findFileNameOce(@ApiParam(name = InvoiceSwaggerConstant.USER,example="Edwin.Zambrano",required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.USER) String user,@ApiParam(name = InvoiceSwaggerConstant.TYPE,example="1",required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) String type,@ApiParam(name = InvoiceSwaggerConstant.CYCLE,example="20220294",required = true, value = InvoiceSwaggerConstant.FORMAT_CYCLE) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle,@ApiParam(name = InvoiceSwaggerConstant.FILENAME,example="OCE_20220294_001.csv",required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.FILENAME) String fileName) {
        InvoiceManager manager = null;
        List<OceProcessDTO> response = null;
        final ResponseOceProcess responseOceProcess = new ResponseOceProcess();
        try {
            try {
                validateParam.validateOceFileName(cycle,fileName);
            } catch (GenericException e) {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
                responseOceProcess.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/findFileNameOce " + e.getMessage());
                return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            if("1".equals(type)){
                List<UsersProcessOceDTO> dto = manager.getUserProcessOce(user);
                if(dto.isEmpty()){
                    responseOceProcess.setPermiso(false);
                    responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                    responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                }else{
                    responseOceProcess.setPermiso(true);
                    response = manager.getLastProcessByCycle(cycle);
                    if (response.isEmpty()) {
                        responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                        responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                        responseOceProcess.setFileName("OCE_"+cycle+"_001");
                    } else {
                        int num = Integer.parseInt(response.get(0).getFileName().substring(13,16));
                        String fileN="OCE_"+cycle+"_"+String.format("%3s",(num+1)).replace(' ','0');
                        responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                        responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                        responseOceProcess.setFileName(fileN);
                    }
                }
            }else{
                response = manager.findFileNameOce(cycle, fileName);
                if (response.isEmpty()) {
                    responseOceProcess.setCode(InvoiceConstantListener.CODE_NO_DATA);
                    responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                } else {
                    responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                    responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    responseOceProcess.setResponseProcessOce(response);
                }
            }
            
            return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
            responseOceProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseOceProcess).build();
        } finally {
            //NewRelicImpl.addNewRelicGetStatsListenerDistFileExo("getStatsListenerDistFileExo",id,responseAllStats);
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
    @Path("/updateOceProcess/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateOceProcess(final OceProcessDTO request){
        InvoiceManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try{
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateStatusOceProcess(request);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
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
    
    @GET
    @Trace(dispatcher = true)
    @Path("/getCsvOceProcessById/{id}")
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getCsvOceProcessById/{cycle}",project="InvoiceExoneradosApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LISTENER_EXO_CYCLE_200, response = ResponseAllPerCycles.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LISTENER_CYCLE_VALUE, response = ResponseAllPerCycles.class)
    public Response getCsvOceProcessById(@ApiParam(name = InvoiceSwaggerConstant.ID,example="0e1b268f-fd7c-418f-936e-022c544637bc",required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        InvoiceManager manager = null;
        List<OceProcessDTO> response = null;
        final ResponseOceProcess responseOceProcess = new ResponseOceProcess();
        try {
            try {
                validateParam.validateIdOceProcess(id);
            } catch (GenericException e) {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
                responseOceProcess.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getCsvOceProcessById " + e.getMessage());
                return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getCsvProcessById(id);
            if (response.isEmpty()) {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/getCsvOceProcessById " + id);
            } else {
                responseOceProcess.setCode(InvoiceConstantListener.CODE_EXITO);
                responseOceProcess.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseOceProcess.setCsv(response.get(0).getCsv());
            }
            return Response.ok(responseOceProcess).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseOceProcess.setCode(InvoiceConstantListener.CODE_ERROR);
            responseOceProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseOceProcess).build();
        } finally {
            //NewRelicImpl.addNewRelicGetStatsListenerDistFileExo("getStatsListenerDistFileExo",id,responseAllStats);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getCaisFindByCriteria/",project="InvoiceExoneradosApis")
    @Path("/getCaisFindByCriteria")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ADD_NEW_CYCLE_200, response=AddListenerProcessFileExoResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.ADD_NEW_CYCLE_VALUE, response = AddListenerProcessFileExoResponse.class)
    public Response caisFindByCriteria(final GetCaisFindByCriteriaModel request) throws MalformedURLException {
        /**
         * INSERT en tabla LISTENER_PROCESS_FILE
         *
         * @param path
         * @param cycle
         * @param company
         * @param processDate
         */
        InvoiceManager manager = null;
        final ResponseCainsFindByCriteria getCaisFindByCriteriaResponse = new ResponseCainsFindByCriteria();
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateCaisFindByCriteria(String.valueOf(request.getGetCaisFindByCriteria().getIdsystem()), String.valueOf(request.getGetCaisFindByCriteria().getIdpoint()), String.valueOf(request.getGetCaisFindByCriteria().getDocumenttype()), request.getGetCaisFindByCriteria().getDeleted(), String.valueOf(request.getGetCaisFindByCriteria().getFirst()), String.valueOf(request.getGetCaisFindByCriteria().getPageSize()),request.getGetCaisFindByCriteria().getUsert(), request.getGetCaisFindByCriteria().getTerminal());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceExoneradosApis/addNewCycleExo " + e.getMessage());
                return Response.ok(getCaisFindByCriteriaResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            VoucherConfigServiceProvider service = null;
            service = new VoucherConfigServiceProvider(sLInvoice.getParams().get("VOUCHER_CONFIG_SERVICE"));
            GetCaisFindByCriteria request_= new GetCaisFindByCriteria();
            request_.setIdsystem((short)request.getGetCaisFindByCriteria().getIdsystem());
            request_.setIdpoint(BigInteger.valueOf(request.getGetCaisFindByCriteria().getIdpoint()));
            request_.setDocumenttype((short)request.getGetCaisFindByCriteria().getDocumenttype());
            request_.setDeleted(request.getGetCaisFindByCriteria().getDeleted());
            request_.setFirst((int)request.getGetCaisFindByCriteria().getFirst());
            request_.setPageSize((int)request.getGetCaisFindByCriteria().getPageSize());
            request_.setUsert(request.getGetCaisFindByCriteria().getUsert());
            request_.setTerminal(request.getGetCaisFindByCriteria().getTerminal());
            GetCaisFindByCriteriaResponse response = service.execute(request_);
            getCaisFindByCriteriaResponse.setGetCaisFindByCriteriaResponse(response);
            return Response.ok(getCaisFindByCriteriaResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (MalformedURLException | VoucherConfigException_Exception e) {
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(getCaisFindByCriteriaResponse).build();
        }
    }
}
