package hn.com.tigo.invoice;

import org.glassfish.jersey.media.multipart.FormDataParam;
import com.newrelic.api.agent.Trace;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import hn.com.tigo.core.invoice.pdf.PdfInvoice;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.InvoiceStats;
import hn.com.tigo.invoice.dto.InvoiceStatusModel;
import hn.com.tigo.invoice.dto.ConfigAccountModel;
import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
import hn.com.tigo.core.invoice.model.DetailInvoiceResponseModel;
import hn.com.tigo.core.invoice.model.DetailInvoiceResponseModelApi;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.invoice.dta.CreateNormalSp;
import hn.com.tigo.invoice.dto.CreatedProcessFileDTO;
import hn.com.tigo.invoice.dto.CyclesListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ExistCyclesDTO;
import hn.com.tigo.invoice.dto.GeneralResponseNotes;
import hn.com.tigo.invoice.dto.InfoNotifyStatusDTO;
import hn.com.tigo.invoice.dto.InvoiceConfigSDTO;
import hn.com.tigo.invoice.dto.InvoiceListResponseModel;
import hn.com.tigo.invoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerDistFilePrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTOUnified;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.LogAnnotationDTO;
import hn.com.tigo.invoice.dto.NotasModel;
import hn.com.tigo.invoice.dto.NotifyModel;
import hn.com.tigo.invoice.dto.ProcessCycleAndSubscriber;
import hn.com.tigo.invoice.dto.QueryGeneralInvoiceModel;
import hn.com.tigo.invoice.dto.QueryGeneralInvoiceResponseModel;
import hn.com.tigo.invoice.dto.ReExclusionMassiveFileModel;
import hn.com.tigo.invoice.dto.ReProcessFileModel;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyBody;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDetailModel;
import hn.com.tigo.invoice.dto.ReProcessFileNotifySinInvoiceDTO;
import hn.com.tigo.invoice.dto.ReProcessModel;
import hn.com.tigo.invoice.dto.ReProcessNotifyDetailDTO;
import hn.com.tigo.invoice.dto.ReProcessNotifyDetailValidateRequest;
import hn.com.tigo.invoice.dto.ReProcessNotifyModel;
import hn.com.tigo.invoice.dto.ReprocessFileNotifyUpdate;
import hn.com.tigo.invoice.dto.RequestHistoryPrint;
import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UUIDModel;
import hn.com.tigo.invoice.dto.UpdatedProcessFileDTO;
import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyDetailResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyDetailValidateResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifySinInvoiceResponse;
import hn.com.tigo.invoice.responses.ResponseAllPerCycles;
import hn.com.tigo.invoice.responses.ResponseAllStats;
import hn.com.tigo.invoice.responses.ResponseConfigAccount;
import hn.com.tigo.invoice.responses.ResponseConfigStatus;
import hn.com.tigo.invoice.responses.ResponseCreateInvoiceProcessPrint;
import hn.com.tigo.invoice.responses.ResponseCyclesListenerProcess;
import hn.com.tigo.invoice.responses.ResponseExistCycle;
import hn.com.tigo.invoice.responses.ResponseHistoryPrint;
import hn.com.tigo.invoice.responses.ResponseInfoNotifyStatus;
import hn.com.tigo.invoice.responses.ResponseInvoiceList;
import hn.com.tigo.invoice.responses.ResponseInvoiceStatus;
import hn.com.tigo.invoice.responses.ResponseListenerDistFile;
import hn.com.tigo.invoice.responses.ResponseListenerDistFilePre;
import hn.com.tigo.invoice.responses.ResponseListenerDistFileUnified;
import hn.com.tigo.invoice.responses.ResponseListenerProcess;
import hn.com.tigo.invoice.responses.ResponseListenerProcessCycle;
import hn.com.tigo.invoice.responses.ResponseLogAnnotation;
import hn.com.tigo.invoice.responses.ResponseLogAnnotationData;
import hn.com.tigo.invoice.responses.ResponseNotifyPrint;
import hn.com.tigo.invoice.responses.ResponseNotifySmsEmail;
import hn.com.tigo.invoice.responses.ResponsePostMethod;
import hn.com.tigo.invoice.responses.ResponseQueryDetail;
import hn.com.tigo.invoice.responses.ResponseQueryDetailApi;
import hn.com.tigo.invoice.responses.ResponseQueryGeneralInvoice;
import hn.com.tigo.invoice.responses.ResponseReenvio;
import hn.com.tigo.invoice.responses.ResponseStatsCycle;
import hn.com.tigo.invoice.responses.ResponseStatsFtp;
import hn.com.tigo.invoice.responses.ResponseStatsNotify;
import hn.com.tigo.invoice.responses.ResponseStatusModel;
import hn.com.tigo.invoice.service.EmailServiceProvider;
import hn.com.tigo.invoice.service.KannelAdapterServiceProvider;
import hn.com.tigo.invoice.utils.InvoiceSwaggerConstant;
import hn.com.tigo.invoice.utils.SFtpDriverPrint;
import hn.com.tigo.invoice.utils.SendSmsEmails;
import hn.com.tigo.invoice.utils.SingletonInvoiceLocal;
//import hn.com.tigo.invoice.utils.UtilsInvoiceStatus;
import hn.com.tigo.invoice.utils.ValidateParam;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.MalformedURLException;
import java.sql.Clob;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import javax.ejb.EJB;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import tigo.com.invoice.utils.GenericException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.Constants;

/**
 * REST Web Service
 *
 * @author Leovijil
 * @author Kerim Fortin
 */
@Path("invoice")
@Api(value = "InvoiceApis", produces = MediaType.APPLICATION_JSON, description = "InvoiceApis api configuration")
public class InvoiceApis {

    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceApis.class);
    private final ValidateParam validateParam;

    @EJB
    SingletonInvoiceLocal sLInvoice;

    /**
     * Creates a new instance of GenericResource
     */
    public InvoiceApis() {
        validateParam = new ValidateParam();
    }

    /*
	 * APIS POST 1 - queryGeneralInvoice 2 - insertLogInvoiceProcess 3 - addNewCycle
	 * 4 - updateListProcessFile 5 - notify
     */
    /**
     * Retrieves representation of an instance of
     * hn.com.tigo.invoice.InvoiceApis
     *
     * @param uuid
     * @return
     */
    @POST
    @Trace(dispatcher = true)
    @Path("/queryGeneralInvoice")
    @Log(value = Constants.DATASOURCE, valueMethod = "/queryGeneralInvoice/", project = "InvoiceApis")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GENERAL_INVOICE_200, response = ResponseQueryGeneralInvoice.class)
        ,
			@ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
			@ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
			@ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
			@ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GENERAL_INVOICE_VALUE, response = ResponseQueryGeneralInvoice.class)
    public Response queryGeneralInvoice(final QueryGeneralInvoiceModel request) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        final ResponseQueryGeneralInvoice generalResponse = new ResponseQueryGeneralInvoice();
        final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DARE_FORMAT);
        try {
            try {
                validateParam.validateQueryGeneralInvoice(request.getIntegrationId(), request.getDocumento(),
                        request.getFechaInicio(), request.getFechaFin());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryGeneralInvoice " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                        .build();
            }
            if (df.parse(request.getFechaInicio() + InvoiceConstantListener.ZERO_HOUR)
                    .after(df.parse(request.getFechaFin() + InvoiceConstantListener.HOUR_2359))) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.MAJOR_START_DATE);
            } else {
                int dias = (int) ((df.parse(request.getFechaFin() + InvoiceConstantListener.HOUR_2359).getTime()
                        - df.parse(request.getFechaInicio() + InvoiceConstantListener.ZERO_HOUR).getTime()) / 86400000);
                if (dias > 180) {
                    generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                    generalResponse.setDescription(InvoiceConstantListener.LIMIT_DAYS);
                } else {
                    ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
                            InvoiceConstantListener.DATASOURCE_CPE);
                    AccountBillDTO accountBill = manager.selectByIdIntegration(request.getIntegrationId());
                    if (accountBill == null) {
                        generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                        generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                        NewRelicImpl.addNewRelicErrorMessage(
                                "InvoiceApi/queryGeneralInvoice " + request.getIntegrationId());
                        generalResponse.setResponseQueryGeneralInvoice(null);
                    } else {
                        response = manager.getInvoiceAcctCodeDate(InvoiceConstantListener.LABEL_BILLING,
                                accountBill.getIntegrationid(),
                                df.parse(request.getFechaInicio() + InvoiceConstantListener.ZERO_HOUR),
                                df.parse(request.getFechaFin() + InvoiceConstantListener.HOUR_2359));
                        QueryGeneralInvoiceResponseModel resp = new QueryGeneralInvoiceResponseModel();
                        resp.setCuenta(accountBill.getIdaccount());
                        resp.setIdCuentaFacturacion(accountBill.getIdaccount());
                        List<InvoiceListResponseModel> facturas = new ArrayList<>();
                        for (InvoiceList invoiceList : response) {
                            InvoiceListResponseModel detailInvoice = new InvoiceListResponseModel();
                            detailInvoice.setCai(invoiceList.getCai());
                            detailInvoice.setImpuesto(invoiceList.getTax());
                            detailInvoice.setInvoiceDate(invoiceList.getInvoiceDate());
                            detailInvoice.setInvoiceId(invoiceList.getInvoiceid());
                            detailInvoice.setInvoiceNo(invoiceList.getInvoiceNo());
                            detailInvoice.setInvoicingCreate(invoiceList.getCreated());
                            detailInvoice.setSubTotal(invoiceList.getSubTotal());
                            detailInvoice.setNroFactura(invoiceList.getIdVoucherService());
                            detailInvoice.setPrevBalance(invoiceList.getPrevbalance());
                            detailInvoice.setTasaCambio(invoiceList.getExchangerate());
                            detailInvoice.setDateCbs(invoiceList.getDateCbs());
                            facturas.add(detailInvoice);
                        }
                        resp.setFacturas(facturas);
                        generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                        generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                        generalResponse.setResponseQueryGeneralInvoice(resp);
                    }
                }
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (ParseException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.FORMAT_DATE_INVALID);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (Exception ex) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID + ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicQueryGeneral("queryGeneralInvoice", request, generalResponse);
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
    @Path("/addNewCycle")
    @Log(value = Constants.DATASOURCE, valueMethod = "/addNewCycle/", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ADD_NEW_CYCLE_200, response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
			@ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
			@ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
			@ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.ADD_NEW_CYCLE_VALUE, response = ResponsePostMethod.class)
    public Response addNewCycle(final CreatedProcessFileDTO request) throws ParseException {
        /**
         * INSERT en tabla LOG_INVOICE_PROCESS
         *
         * @param path
         * @param cycle
         * @param company
         * @param processDate
         */
        InvoiceManager manager = null;
        final ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        try {
            try {
                validateParam.validateAddNewCycle(request.getPath(), request.getCycle());
            } catch (GenericException e) {
                responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
                responsePostMethod.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/addNewCycle " + e.getMessage());
                return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
                    InvoiceConstantListener.DATASOURCE_CPE);
            if (request.isMultiple()) {
                String idCycle = request.getCycle().substring(6, 8);
                ListenerProcessFileResumeDTO dtoResume = new ListenerProcessFileResumeDTO();
                ListenerProcessFileExoDTO dtoExo = new ListenerProcessFileExoDTO();

                if (InvoiceConstantListener.STATUS_BILL_NORMAL_01.equalsIgnoreCase(idCycle)
                        || InvoiceConstantListener.STATUS_BILL_NORMAL_05.equalsIgnoreCase(idCycle)
                        || InvoiceConstantListener.STATUS_BILL_NORMAL_25.equalsIgnoreCase(idCycle)) {
                    if (request.isNormal()) {
                        manager.insertNewCiclo(request);
                    }
                } else if (InvoiceConstantListener.STATUS_BILL_NORMAL_04.equalsIgnoreCase(idCycle)
                        || InvoiceConstantListener.STATUS_BILL_NORMAL_16.equalsIgnoreCase(idCycle)
                        || InvoiceConstantListener.STATUS_BILL_NORMAL_26.equalsIgnoreCase(idCycle)) {
                    if (request.isNormal()) {
                        if (request.isNormal()) {
                            manager.insertNewCiclo(request);
                        }
                    }
                    if (request.isResumen()) {
                        dtoResume.setCycle(request.getCycle());
                        dtoResume.setCompany(request.getCompany());
                        dtoResume.setRecurrent(0);
                        dtoResume.setProcessResume(1);
                        dtoResume.setProcessDate(request.getProcessDate());
                        dtoResume.setCreatedBy(request.getCreatedBy());
                        manager.insertNewCicloResume(dtoResume);
                    }
                } else if (InvoiceConstantListener.STATUS_BILL_EXO_94.equalsIgnoreCase(idCycle)) {
                    if (request.isExo()) {
                        List<ListenerProcessFileResumeDTO> profExist = manager.existResume(request.getCycle(), 0);
                        if (!profExist.isEmpty()) {
                            dtoExo.setAutomaticProcess(0);
                            dtoExo.setCompany(profExist.get(0).getIdCompany());
                            dtoExo.setCycle(request.getCycle());
                            dtoExo.setPath(sLInvoice.getParams().get("PATH_EXONERADOS"));
                            dtoExo.setCreatedBy(request.getCreatedBy());
                            dtoExo.setStatus(0);
                            manager.insertNewCicloExo(dtoExo);
                        }
                    }
                    if (request.isProforma()) {
                        dtoResume.setCycle(request.getCycle());
                        dtoResume.setCompany(request.getCompany());
                        dtoResume.setRecurrent(0);
                        dtoResume.setProcessResume(0);
                        dtoResume.setProcessDate(request.getProcessDate());
                        dtoResume.setPath(request.getPath());
                        dtoResume.setCreatedBy(request.getCreatedBy());
                        manager.insertNewCicloResume(dtoResume);
                    }
                }
            } else {
                if (request.isNormal()) {
                    if (request.isNormal()) {
                        manager.insertNewCiclo(request);
                    }
                }
            }
            responsePostMethod.setCode(InvoiceConstantListener.CODE_EXITO);
            responsePostMethod.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicAddNewCycle("addNewCycle", request, responsePostMethod);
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
    @Path("/updateListProcessFile")
    @Log(value = Constants.DATASOURCE, valueMethod = "/updateListProcessFile/", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_200, response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
			@ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
			@ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
			@ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_VALUE, response = ResponsePostMethod.class)
    public Response updateListProcessFile(final UpdatedProcessFileDTO request) {
        /**
         * UPDATE en tabla LISTENER_PROCESS_FILE
         *
         * @param id
         * @param status
         */
        InvoiceManager manager = null;
        final ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        try {
            try {
                validateParam.validateUpdateListProcessFile(Long.toString(request.getId()), request.getStatus());
            } catch (GenericException e) {
                responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
                responsePostMethod.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/updateListProcessFile " + e.getMessage());
                return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
                    InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateListProcessFile(request);
            responsePostMethod.setCode(InvoiceConstantListener.CODE_EXITO);
            responsePostMethod.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode(InvoiceConstantListener.CODE_ERROR);
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicUpdateListProcessFile("updateListProcessFile", request, responsePostMethod);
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
    @Path("/notify")
    @Log(value = Constants.DATASOURCE, valueMethod = "/notify/", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_NOTIFY_POST_200, response = ResponseReenvio.class)
        ,
			@ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
			@ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
			@ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
			@ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.CREATE_NOTIFY_POST_VALUE, response = ResponseReenvio.class)
    public Response getNotify(final NotifyModel request)
            throws ParseException, TransformerConfigurationException, JAXBException, Exception {
        InvoiceManager manager = null;
        List<InvoiceList> response;
        final ResponseReenvio responseReenvio = new ResponseReenvio();
        KannelAdapterServiceProvider service = null;
        EmailServiceProvider serviceEmail = null;
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
        SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
                    InvoiceConstantListener.DATASOURCE_CPE);
            for (UUIDModel uuid : request.getUuids()) {
                response = manager.getInvoiceUuid(uuid.getUuid());
                if (response.isEmpty()) {
                    uuid.setStatus(0);
                } else {
                    AccountBillDTO responseAccountBill = manager.selectByIdIntegration(response.get(0).getAcctCode());
                    if (responseAccountBill == null) {
                        uuid.setStatus(0);
                    } else {
                        if (uuid.getReenvio() == 0) {
                            switch (responseAccountBill.getBillmedium()) {
                                case InvoiceConstantListener.SOLO_FISICA:
                                    if (responseAccountBill.getSelected() == 1) {
                                        // ENVIA LA FACTURA PARA IMPRESION
                                        sendPrint(response, manager, ftpDriver);
                                        uuid.setStatus(1);
                                    } else {
                                        uuid.setStatus(0);
                                    }
                                    break;
                                case InvoiceConstantListener.SOLO_ECO:
                                    uuid.setStatus(0);
                                    break;
                                case InvoiceConstantListener.ECO_FISICA:
                                    if (responseAccountBill.getSelected() == 1) {
                                        // ENVIA LA FACTURA PARA IMPRESION
                                        sendPrint(response, manager, ftpDriver);
                                    }
                                    uuid.setStatus(1);
                                    break;
                                default:
                            }
                        } else {
                            SendSmsEmails sendSmsEmails = new SendSmsEmails();
                            switch (responseAccountBill.getBillmedium()) {
                                case InvoiceConstantListener.SOLO_FISICA:
                                    uuid.setStatus(0);
                                    break;
                                case InvoiceConstantListener.SOLO_ECO:
                                    // ENVIA LA FACTURA POR CORREO
                                    sendSmsEmails.sendEmails(responseAccountBill, response.get(0),
                                            manager.getInvoiceB64(response.get(0).getUuid())
                                                    .replace("data:application/pdf;base64,", ""));
                                    uuid.setStatus(1);
                                    break;
                                case InvoiceConstantListener.ECO_FISICA:
                                    sendSmsEmails.sendEmails(responseAccountBill, response.get(0),
                                            manager.getInvoiceB64(response.get(0).getUuid())
                                                    .replace("data:application/pdf;base64,", ""));
                                    uuid.setStatus(1);
                                    break;
                                default:
                            }
                        }
                    }
                }
            }
            responseReenvio.setCode(InvoiceConstantListener.CODE_EXITO);
            responseReenvio.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
            responseReenvio.setResponseReenvio(request.getUuids());
            return Response.ok(responseReenvio).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException | MalformedURLException e) {
            responseReenvio.setCode(InvoiceConstantListener.CODE_ERROR);
            responseReenvio.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(responseReenvio).build();
        } finally {
            ftpDriver.disconet();
            NewRelicImpl.addNewRelicGetNotify("notify", request, responseReenvio);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    private hn.com.tigo.core.invoice.dto.ListenerDistFileDTO contructDistDTO(Long id, Date createdDate,
            Date processDate, String fileName, int idDist, String xml, String custCode, String invoiceId,
            String primaryIdentity) {
        hn.com.tigo.core.invoice.dto.ListenerDistFileDTO dto = new hn.com.tigo.core.invoice.dto.ListenerDistFileDTO();
        dto.setIdProcessFile(id);
        dto.setIdDist(idDist);
        dto.setCreatedDate(createdDate);
        dto.setFileName(fileName);
        dto.setProcessDate(processDate);
        dto.setStatus(0L);
        dto.setIdDist(idDist);
        dto.setXml(xml);
        dto.setCustCode(custCode);
        dto.setInvoiceId(invoiceId);
        dto.setPrimaryIdentity(primaryIdentity);
        return dto;
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsNotifyStatusByCycle/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getStatsNotifyStatusByCycle/{cycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "All stats errors, completed successfully", response = ResponseStatsNotify.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all stats errors by cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseStatsNotify.class)
    public Response getStatsNotifyStatusByCycle(
            @ApiParam(name = "cycle", example = "1122", required = true, value = "format value /path/to/xm/file/") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        List<StatsNotifyStatusDTO> response = null;
        ListenerProcessFileDTO response2 = null;
        ResponseStatsNotify responseStatsNotify = new ResponseStatsNotify();
        try {
            try {
                this.validateParam.validateGetStatsByCycle(cycle);
            } catch (GenericException e) {
                responseStatsNotify.setCode("-1");
                responseStatsNotify.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsNotifyStatusByCycle " + e.getMessage());
                return Response.ok(responseStatsNotify).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response2 = manager.getCycleByIdProcess(cycle);
            if (response2 != null) {
                response = manager.getStatsNotifyStatusByCycle(response2.getId());
                if (response.isEmpty()) {
                    responseStatsNotify.setCode("100");
                    responseStatsNotify.setDescription("No data found.");
                    responseStatsNotify.setResponseStatsNotify(response);
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsNotifyStatusByCycle " + cycle);
                } else {
                    responseStatsNotify.setCode("0");
                    responseStatsNotify.setDescription("Operation successful.");
                    responseStatsNotify.setResponseStatsNotify(response);
                }
            } else {
                responseStatsNotify.setCode("100");
                responseStatsNotify.setDescription("No data found.");
                responseStatsNotify.setResponseStatsNotify(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsNotifyStatusByCycle " + cycle);
            }
            return Response.ok(responseStatsNotify).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseStatsNotify.setCode("-1");
            responseStatsNotify.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseStatsNotify).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsNotifyStatusByCycle("getStatsNotifyStatusByCycle", cycle,
                    responseStatsNotify);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsListenerDistFile/{id}")
    @Log(value = "Invoice", valueMethod = "/getStatsListenerDistFile/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get invoices for a given cycle, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Get all stats process invoice, table LISTENER_PROCESS_FILE db INVOICE_CONFIG")})
    @ApiOperation(value = "Get invoices for a given cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getStatsListenerDistFile(
            @ApiParam(name = "id", example = "1122", required = true, value = "Numeric type") @PathParam("id") String id) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllStats = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetStatsByCycle(id);
            } catch (GenericException e) {
                responseAllStats.setCode("-1");
                responseAllStats.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsListenerDistFile " + e.getMessage());
                return Response.ok(responseAllStats).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsCiclos(id);
            if (response.isEmpty()) {
                responseAllStats.setCode("100");
                responseAllStats.setDescription("No data found.");
                responseAllStats.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsListenerDistFile " + id);
            } else {
                responseAllStats.setCode("0");
                responseAllStats.setDescription("Operation successful.");
                responseAllStats.setResponseAll(response);
            }
            return Response.ok(responseAllStats).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllStats.setCode("-1");
            responseAllStats.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllStats).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsListenerDistFile("getStatsListenerDistFile", id, responseAllStats);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getInvoiceConfigStatus/")
    @Log(value = "Invoice", valueMethod = "/getInvoiceConfigStatus/", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all invoice status, completed successfully", response = ResponseConfigStatus.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all invoice status, table INVOICE_CONFIG_STATUS db INVOICE_CONFIG", response = ResponseConfigStatus.class)
    public Response getAllStatusInvoices() {
        InvoiceManager manager = null;
        List<InvoiceConfigSDTO> response = null;
        ResponseConfigStatus responseConfigStatus = new ResponseConfigStatus();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getAllStatusInvoices();
            if (response.isEmpty()) {
                responseConfigStatus.setCode("100");
                responseConfigStatus.setDescription("No data found.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceConfigStatus No data found.");
            } else {
                responseConfigStatus.setCode("0");
                responseConfigStatus.setDescription("Operation successful.");
                responseConfigStatus.setStatus(response);
            }
            return Response.ok(responseConfigStatus).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseConfigStatus.setCode("-1");
            responseConfigStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseConfigStatus).build();
        } finally {
            NewRelicImpl.addNewRelicGetAllStatusInvoices("getInvoiceConfigStatus", responseConfigStatus);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerDistFile/{query}/{ciclo}/{param}")
    @Log(value = "Invoice", valueMethod = "/getListenerDistFile/{query}/{ciclo}/{param}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Distribution of files by cycle and parameter to search, completed successfully", response = ResponseListenerDistFile.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get distribution of files by cycle and parameter to search, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseListenerDistFile.class)
    public Response getListenerDistFile(
            @ApiParam(name = "query", allowableValues = "custcode,primaryidentity", required = true, example = "custcode", value = "valid parameters custcode - primaryidentity") @PathParam("query") String query,
            @ApiParam(name = "ciclo", required = true, example = "20210316", value = "Numeric type") @PathParam("ciclo") String ciclo,
            @ApiParam(name = "param", example = "1423878ASHN", required = true, value = "value reference custcode or primaryidentity") @PathParam("param") String param) {
        InvoiceManager manager = null;
        List<ListenerDistPreDTOUnified> response = null;
        ResponseListenerDistFileUnified responseListenerDistFile = new ResponseListenerDistFileUnified();
        try {
            try {
                this.validateParam.validateGetListenerDistFile(query, ciclo, param);
            } catch (GenericException e) {
                responseListenerDistFile.setCode("-1");
                responseListenerDistFile.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerDistFile " + e.getMessage());
                return Response.ok(responseListenerDistFile).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.ListenerDistFile(query, ciclo, param);
            if (response.isEmpty()) {
                responseListenerDistFile.setCode("100");
                responseListenerDistFile.setDescription("No data found.");
                responseListenerDistFile.setListenerDistFile(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerDistFile No data found.");
            } else {
                responseListenerDistFile.setCode("0");
                responseListenerDistFile.setDescription("Operation successful.");
                responseListenerDistFile.setListenerDistFile(response);
            }
            return Response.ok(responseListenerDistFile).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerDistFile.setCode("-1");
            responseListenerDistFile.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerDistFile).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerDistFileUnified("getListenerDistFile", query, ciclo, param,
                    responseListenerDistFile);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerDistFilePreFactura/{query}/{param}/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getListenerDistFilePreFactura/{query}/{param}/{cycle}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get pre-invoice records, completed successfully", response = ResponseListenerDistFilePre.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get pre-invoice records, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseListenerDistFilePre.class)
    public Response getListenerDistFilePreFactura(
            @ApiParam(name = "query", example = "custcode", allowableValues = "custcode,primaryidentity", required = true, value = "valid parameters custcode - primaryidentity") @PathParam("query") String query,
            @ApiParam(name = "param", example = "1423878ASHN", required = true, value = "value reference custcode or primaryidentity") @PathParam("param") String param,
            @ApiParam(name = "cycle", example = "20210121", required = true, value = "Numeric type") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        List<ListenerDistFileParamDTO> response = null;
        ResponseListenerDistFilePre responseListenerDistFilePre = new ResponseListenerDistFilePre();
        try {
            try {
                this.validateParam.validateGetListenerDistFilePrefactura(query, param);
            } catch (GenericException e) {
                responseListenerDistFilePre.setCode("-1");
                responseListenerDistFilePre.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerDistFilePreFactura " + e.getMessage());
                return Response.ok(responseListenerDistFilePre).cacheControl(new CacheControl())
                        .type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.ListenerDistFileParam(query, param, cycle);
            if (response.isEmpty()) {
                responseListenerDistFilePre.setCode("100");
                responseListenerDistFilePre.setDescription("No data found.");
                responseListenerDistFilePre.setListenerDistFilePreFactura(response);
                NewRelicImpl.addNewRelicErrorMessage(
                        "InvoiceApi/getListenerDistFilePreFactura " + query + "/" + param + "/" + cycle);
            } else {
                responseListenerDistFilePre.setCode("0");
                responseListenerDistFilePre.setDescription("Operation successful.");
                responseListenerDistFilePre.setListenerDistFilePreFactura(response);
            }
            return Response.ok(responseListenerDistFilePre).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerDistFilePre.setCode("-1");
            responseListenerDistFilePre.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerDistFilePre).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerDistFilePreFactura("getListenerDistFilePreFactura", query, param,
                    responseListenerDistFilePre);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/existListenerDistFile/{subscriber}")
    @Log(value = "Invoice", valueMethod = "/existListenerDistFile/{subscriber}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get records by primaryidentity, completed successfully", response = ResponseListenerDistFile.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get records by primaryidentity, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseListenerDistFile.class)
    public Response existListenerDistFile(
            @ApiParam(name = "subscriber", example = "97553344", required = true, value = "subscriber") @PathParam("subscriber") String subscriber) {
        InvoiceManager manager = null;
        List<ListenerDistFileParamDTO> response = null;
        GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                this.validateParam.validateExistListenerDistFile(subscriber);
            } catch (GenericException e) {
                generalResponse.setCode("-1");
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/existListenerDistFile " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getDistBySms(subscriber);
            if (response.isEmpty()) {
                generalResponse.setCode("100");
                generalResponse.setDescription("No data found.");
                generalResponse.setListenerDistFilePreFactura(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/existListenerDistFile " + subscriber);
            } else {
                for (ListenerDistFileParamDTO listenerDistFileParamDTO : response) {
                    listenerDistFileParamDTO.setCustCod(null);
                    listenerDistFileParamDTO.setDateEnd(null);
                    listenerDistFileParamDTO.setDateInit(null);
                    listenerDistFileParamDTO.setFileName(null);
                    listenerDistFileParamDTO.setError(null);
                    listenerDistFileParamDTO.setStatus(null);
                    listenerDistFileParamDTO.setSuscriptor(null);
                    listenerDistFileParamDTO.setHilo(null);
                }
                generalResponse.setCode("0");
                generalResponse.setDescription("Operation successful.");
                generalResponse.setListenerDistFilePreFactura(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            generalResponse.setCode("-1");
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicExistListenerDistFile("existListenerDistFile", subscriber, generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFile")
    @Log(value = "Invoice", valueMethod = "/getListenerProcessFile/", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all processed files completed successfully", response = ResponseListenerProcess.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all processed files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseListenerProcess.class)
    public Response getListenerProcessFile() {
        InvoiceManager manager = null;
        List<ListenerProcessFileDTO> response = null;
        ResponseListenerProcess responseListenerProcess = new ResponseListenerProcess();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.ListenerProcessFile();
            if (response.isEmpty()) {
                responseListenerProcess.setCode("100");
                responseListenerProcess.setDescription("No data found.");
                responseListenerProcess.setListenerProcessFile(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFile No data found.");
            } else {
                responseListenerProcess.setCode("0");
                responseListenerProcess.setDescription("Operation successful.");
                responseListenerProcess.setListenerProcessFile(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode("-1");
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerProcess).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerProcessFile("getListenerProcessFile", responseListenerProcess);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFileByCycle/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getListenerProcessFileByCycle/{cycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all processed files completed successfully", response = ResponseListenerProcess.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all processed files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseListenerProcess.class)
    public Response getListenerProcessFileByCycle(
            @ApiParam(name = "cycle", example = "1122", required = true, value = "cycle") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        List<ListenerProcessFileDTO> response = null;
        ResponseListenerProcess responseListenerProcess = new ResponseListenerProcess();
        try {
            try {
                this.validateParam.validateGetStatsByCycle(cycle);
            } catch (GenericException e) {
                responseListenerProcess.setCode("-1");
                responseListenerProcess.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileByCycle " + e.getMessage());
                return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getListenerProcessFileByCycle(cycle);
            if (response.isEmpty()) {
                responseListenerProcess.setCode("100");
                responseListenerProcess.setDescription("No data found.");
                responseListenerProcess.setListenerProcessFile(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileByCycle " + cycle);
            } else {
                responseListenerProcess.setCode("0");
                responseListenerProcess.setDescription("Operation successful.");
                responseListenerProcess.setListenerProcessFile(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode("-1");
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerProcess).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerProcessFileByCycle("getListenerProcessFileByCycle", cycle,
                    responseListenerProcess);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFileByCyclePro/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getListenerProcessFileByCyclePro/{cycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all processed files completed successfully", response = ResponseListenerProcess.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all processed files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseListenerProcess.class)
    public Response getListenerProcessFileByCyclePro(
            @ApiParam(name = "cycle", example = "1122", required = true, value = "cycle") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        List<ListenerProcessFileDTO> response = null;
        ResponseListenerProcess responseListenerProcess = new ResponseListenerProcess();
        try {
            try {
                this.validateParam.validateGetStatsByCycle(cycle);
            } catch (GenericException e) {
                responseListenerProcess.setCode("-1");
                responseListenerProcess.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileByCyclePro " + e.getMessage());
                return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getListenerProcessFileByCyclePro(cycle);
            if (response.isEmpty()) {
                responseListenerProcess.setCode("100");
                responseListenerProcess.setDescription("No data found.");
                responseListenerProcess.setListenerProcessFile(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileByCyclePro " + cycle);
            } else {
                responseListenerProcess.setCode("0");
                responseListenerProcess.setDescription("Operation successful.");
                responseListenerProcess.setListenerProcessFile(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode("-1");
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerProcess).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerProcessFileByCycle("getListenerProcessFileByCycle", cycle,
                    responseListenerProcess);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getInvoicePDF/{subscriber}/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getInvoicePDF/{subscriber}/{cycle}", project = "InvoiceApis")
    @Produces({"text/plain"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice PDF, completed successfully", response = String.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get Invoice PDF by subscriber and cycle, table INVOICE_LIST db INVOICE_CONFIG", response = String.class)
    public Response getBySubsCycle(
            @ApiParam(name = "subscriber", required = true, example = "99770170", value = "Numeric type") @PathParam("subscriber") String subscriber,
            @ApiParam(name = "cycle", example = "202105", required = true, value = "format value yyyyMMdd") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        try {
            try {
                this.validateParam.validateGetInvoicePDF(subscriber, cycle);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoicePDF " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            SimpleDateFormat df = new SimpleDateFormat("yyyyMM");
            Calendar fechaCiclo = Calendar.getInstance();
            fechaCiclo.setTime(df.parse(cycle));
            fechaCiclo.add(2, -1);
            String strCycle = df.format(fechaCiclo.getTime());
            invoiceBase64 = manager.getInvoice(subscriber, strCycle);
            if (invoiceBase64 == null) {
                invoiceBase64 = "No data Invoice";
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoicePDF " + subscriber + "/" + cycle);
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } catch (NumberFormatException | ParseException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicGetBySubsCycle("getInvoicePDF", subscriber, cycle, invoiceBase64);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getInvoiceB64PDF/{uuid}")
    @Log(value = "Invoice", valueMethod = "/getInvoiceB64PDF/{uuid}", project = "InvoiceApis")
    @Produces({"text/plain"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice PDF by uuid, completed successfully", response = String.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get Invoice PDF by uuid, table INVOICE_LIST db INVOICE_CONFIG", response = String.class)
    public Response getpdfByUUID(
            @ApiParam(name = "uuid", example = "f9cf07a6-778a-4e65-b9b9-95ffaaf129d8", required = true, value = "format UUID") @PathParam("uuid") String uuid) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        try {
            try {
                this.validateParam.validateGetpdfByUUID(uuid);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceB64PDF " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            invoiceBase64 = manager.getInvoiceB64(uuid);
            if (invoiceBase64 == null) {
                invoiceBase64 = "No data Invoice";
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceB64PDF " + uuid);
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicGetpdfByUUID("getInvoiceB64PDF", uuid, invoiceBase64);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsByCycleFtp/{id}")
    @Log(value = "Invoice", valueMethod = "/getStatsByCycleFtp/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Ftp errors stats, completed successfully", response = ResponseStatsFtp.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get ftp errors stats, tables LISTENER_DIST_FILE,LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseStatsFtp.class)
    public Response getStatsByCycleFtp(
            @ApiParam(name = "id", example = "1124", required = true, value = "Numeric type") @PathParam("id") String id) {
        InvoiceManager manager = null;
        List<CycleStatsFtpDTO> response = null;
        ResponseStatsFtp responseStatsFtp = new ResponseStatsFtp();
        try {
            try {
                this.validateParam.validateGetStatsByCycleFtp(id);
            } catch (GenericException e) {
                responseStatsFtp.setCode("-1");
                responseStatsFtp.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsByCycleFtp" + e.getMessage());
                return Response.ok(responseStatsFtp).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsByCycleFtp(id);
            if (response.isEmpty()) {
                responseStatsFtp.setCode("100");
                responseStatsFtp.setDescription("No data found.");
                responseStatsFtp.setResponseStatsFtp(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsByCycleFtp " + id);
            } else {
                responseStatsFtp.setCode("0");
                responseStatsFtp.setDescription("Operation successful.");
                responseStatsFtp.setResponseStatsFtp(response);
            }
            return Response.ok(responseStatsFtp).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseStatsFtp.setCode("-1");
            responseStatsFtp.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseStatsFtp).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsByCycleFtp("getStatsByCycleFtp", id, responseStatsFtp);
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
    @Path("/getStatsByCycle/{id}")
    @Log(value = "Invoice", valueMethod = "/getStatsByCycle/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "All stats errors, completed successfully", response = ResponseStatsCycle.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all stats errors by cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseStatsCycle.class)
    public Response getStatsByCycle(
            @ApiParam(name = "id", example = "1124", required = true, value = "Numeric type") @PathParam("id") String id) {
        InvoiceManager manager = null;
        List<InvoiceStats> response = null;
        ResponseStatsCycle responseStatsCycle = new ResponseStatsCycle();
        try {
            try {
                this.validateParam.validateGetStatsByCycle(id);
            } catch (GenericException e) {
                responseStatsCycle.setCode("-1");
                responseStatsCycle.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsByCycle " + e.getMessage());
                return Response.ok(responseStatsCycle).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsCycle(id);
            if (response.isEmpty()) {
                responseStatsCycle.setCode("100");
                responseStatsCycle.setDescription("No data found.");
                responseStatsCycle.setResponseStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsByCycle " + id);
            } else {
                responseStatsCycle.setCode("0");
                responseStatsCycle.setDescription("Operation successful.");
                responseStatsCycle.setResponseStats(response);
            }
            return Response.ok(responseStatsCycle).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseStatsCycle.setCode("-1");
            responseStatsCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseStatsCycle).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsByCycle("getStatsByCycle", id, responseStatsCycle);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getAllStats/")
    @Log(value = "Invoice", valueMethod = "/getAllStats/", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all stats process invoice, completed successfully", response = ResponseAllStats.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all stats process invoice, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseAllStats.class)
    public Response getAllStats() {
        InvoiceManager manager = null;
        List<AllStatsDTO> response = null;
        ResponseAllStats responseAllStats = new ResponseAllStats();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getAllStats();
            if (response.isEmpty()) {
                responseAllStats.setCode("100");
                responseAllStats.setDescription("No data found.");
                responseAllStats.setResponseAllStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getAllStats No data found.");
            } else {
                responseAllStats.setCode("0");
                responseAllStats.setDescription("Operation successful.");
                responseAllStats.setResponseAllStats(response);
            }
            return Response.ok(responseAllStats).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllStats.setCode("-1");
            responseAllStats.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllStats).build();
        } finally {
            NewRelicImpl.addNewRelicGetAllStats("getAllStats", responseAllStats);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/lastStatsCycles/")
    @Log(value = "Invoice", valueMethod = "/lastStatsCycles/", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get last stats process invoice, completed successfully", response = ResponseAllStats.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get last stats process invoice, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseAllStats.class)
    public Response lastStatsCycles() {
        InvoiceManager manager = null;
        List<AllStatsDTO> response = null;
        ResponseAllStats responseAllStats = new ResponseAllStats();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.lastStatsCycles();
            if (response.isEmpty()) {
                responseAllStats.setCode("100");
                responseAllStats.setDescription("No data found.");
                responseAllStats.setResponseAllStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/lastStatsCycles No data found.");
            } else {
                responseAllStats.setCode("0");
                responseAllStats.setDescription("Operation successful.");
                responseAllStats.setResponseAllStats(response);
            }
            return Response.ok(responseAllStats).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllStats.setCode("-1");
            responseAllStats.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllStats).build();
        } finally {
            NewRelicImpl.addNewRelicLastStatsCycles("lastStatsCycles", responseAllStats);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }


    @GET
    @Trace(dispatcher = true)
    @Path("/queryByCustCode/{custCode}/{cycle}")
    @Log(value = "Invoice", valueMethod = "/queryByCustCode/{custCode}/{cycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by custCode, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getCustCode(
            @ApiParam(name = "custCode", example = "00008008192235NIHN", required = true, value = "only format ID-RTN") @PathParam("custCode") String custCode,
            @ApiParam(name = "cycle", example = "202105", required = true, value = "format value yyyyMMdd") @PathParam("cycle") String cycle) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetCustCode(custCode, cycle);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustCode " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceCustCode(custCode, cycle);
            if (response.isEmpty()) {
                responseInvoiceList.setCode("100");
                responseInvoiceList.setDescription("No data found.");
                responseInvoiceList.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustCode " + custCode);
            } else {
                for (InvoiceList list : response) {
                    if (list.getAccountInfo5() != null) {
                        if (list.getAccountInfo5().contains("Unificada")) {
                            list.setInvoiceType("Unificada");
                        } else {
                            list.setInvoiceType("Normal");
                        }
                    } else {
                        list.setInvoiceType("Normal");
                    }
                }
                responseInvoiceList.setCode("0");
                responseInvoiceList.setDescription("Operation successful.");
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetCustCode("queryByCustCode", custCode, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    
    /*
    @GET
    @Trace(dispatcher = true)
    @Path("/queryByCustCode/{custCode}")
    @Log(value = "Invoice", valueMethod = "/queryByCustCode/{custCode}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponseInvoiceList.class)
        , @ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 404, message = "Not Found")
        , @ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by custCode, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getCustCode(@ApiParam(name = "custCode", example = "00008008192235NIHN", required = true, value = "only format ID-RTN") @PathParam("custCode") String custCode) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetCustCode(custCode);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustCode " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceCustCode(custCode);
            if (response.isEmpty()) {
                responseInvoiceList.setCode("100");
                responseInvoiceList.setDescription("No data found.");
                responseInvoiceList.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustCode " + custCode);
            } else {
                for (InvoiceList list : response) {
                    if (list.getAccountInfo5() != null) {
                        if (list.getAccountInfo5().contains("Unificada")) {
                            list.setInvoiceType("Unificada");
                        } else {
                            list.setInvoiceType("Normal");
                        }
                    } else {
                        list.setInvoiceType("Normal");
                    }
                }
                responseInvoiceList.setCode("0");
                responseInvoiceList.setDescription("Operation successful.");
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetCustCode("queryByCustCode", custCode, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }
*/

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByCustId/{custId}")
    @Log(value = "Invoice", valueMethod = "/queryByCustId/{custId}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custId, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by custId, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getCustId(
            @ApiParam(name = "custId", required = true, example = "105610000120584761", value = "Numeric type") @PathParam("custId") String custId) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetCustId(custId);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustId " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceCustId(custId);
            if (response.isEmpty()) {
                responseInvoiceList.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseInvoiceList.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseInvoiceList.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustId " + custId);
            } else {
                responseInvoiceList.setCode(InvoiceConstantListener.CODE_EXITO);
                responseInvoiceList.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode(InvoiceConstantListener.CODE_ERROR);
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetCustId("queryByCustId", custId, responseInvoiceList);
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
    @Path("/queryByCustCodeAndBillCycle/{custCode}/{billCycle}")
    @Log(value = "Invoice", valueMethod = "/queryByCustCodeAndBillCycle/{custCode}/{billCycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice by custCode completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by custCode and billCycle, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getCustCodeAndBillCycle(
            @ApiParam(name = "custCode", example = "08019003000364NIHN", required = true, value = "only format ID-RTN") @PathParam("custCode") String custCode,
            @ApiParam(name = "billCycle", required = true, example = "20210126", value = "format value yyyyMMdd") @PathParam("billCycle") String billCycle) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        String rtn = custCode;
        try {
            try {
                this.validateParam.validateGetCustCodeAndBillCycle(custCode, billCycle);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustCodeAndBillCycle " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceCustCodeAndBillCycle(custCode, billCycle);
            if (response.isEmpty()) {
                responseInvoiceList.setCode("100");
                responseInvoiceList.setDescription("No data found.");
                responseInvoiceList.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage(
                        "InvoiceApi/queryByCustCodeAndBillCycle " + custCode + "/" + billCycle);
            } else {
                responseInvoiceList.setCode("0");
                responseInvoiceList.setDescription("Operation successful.");
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            LOGGER.error("Error ocurred in data base");
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetCustCodeAndBillCycle("queryByCustCodeAndBillCycle", custCode, billCycle,
                    responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByCustIdAndBillCycle/{custId}/{billCycle}")
    @Log(value = "Invoice", valueMethod = "/queryByCustIdAndBillCycle/{custId}/{billCycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice by custId and billCycle completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by custId and billCycle, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getCustIdAndBillCycle(
            @ApiParam(name = "custId", example = "105610000120584761", required = true, value = "Numeric type") @PathParam("custId") String custId,
            @ApiParam(name = "billCycle", required = true, example = "20210126", value = "format value yyyyMMdd") @PathParam("billCycle") String billCycle) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetCustIdAndBillCycle(custId, billCycle);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByCustIdAndBillCycle " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceCustIdAndBillCycle(custId, billCycle);
            if (response.isEmpty()) {
                responseInvoiceList.setCode("100");
                responseInvoiceList.setDescription("No data found.");
                responseInvoiceList.setResponse(response);
                NewRelicImpl
                        .addNewRelicErrorMessage("InvoiceApi/queryByCustIdAndBillCycle " + custId + "/" + billCycle);
            } else {
                responseInvoiceList.setCode("0");
                responseInvoiceList.setDescription("Operation successful.");
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetCustIdAndBillCycle("queryByCustIdAndBillCycle", custId, billCycle,
                    responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryBySubscriber/{subscriber}/{current}")
    @Log(value = "Invoice", valueMethod = "/queryBySubscriber/{subscriber}/{current}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by subscriber, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by subscriber, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getBySubscriber(
            @ApiParam(name = "subscriber", example = "99770170", required = true, value = "Numeric type") @PathParam("subscriber") String subscriber,
            @ApiParam(name = "current", required = true, example = "0", value = "Numeric type") @PathParam("current") String current) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetBySubscriber(subscriber, String.valueOf(current));
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryGeneralInvoice " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            if ("0".equalsIgnoreCase(current) || "1".equalsIgnoreCase(current)) {
                response = manager.getInvoiceSubscriber(subscriber, current);
                if (response.isEmpty()) {
                    responseInvoiceList.setCode("-1");
                    responseInvoiceList.setDescription("No data found.");
                    responseInvoiceList.setResponse(response);
                    NewRelicImpl.addNewRelicErrorMessage(
                            "InvoiceApi/queryByCustIdAndBillCycle " + subscriber + "/" + current);
                } else {
                    for (InvoiceList list : response) {
                        if (list.getAccountInfo5() != null) {
                            if (list.getAccountInfo5().contains("Unificada")) {
                                list.setInvoiceType("Unificada");
                            } else {
                                list.setInvoiceType("Normal");
                            }
                        } else {
                            list.setInvoiceType("Normal");
                        }
                    }
                    responseInvoiceList.setCode("0");
                    responseInvoiceList.setDescription("Operation successful.");
                    responseInvoiceList.setResponse(response);
                }
            } else {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription("current no valid.");
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (NumberFormatException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid format number. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetBySubscriber("queryBySubscriber", String.valueOf(subscriber), current,
                    responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getInvoiceStatus/{subscriber}/{current}")
    @Log(value = "Invoice", valueMethod = "/getInvoiceStatus/{subscriber}/{current}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice status by subscriber, completed successfully", response = ResponseStatusModel.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice status by subscriber, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseStatusModel.class)
    public Response getInvoiceStatus(
            @ApiParam(name = "subscriber", example = "95580528", required = true, value = "Numeric type") @PathParam("subscriber") String subscriber,
            @ApiParam(name = "current", required = true, example = "0", value = "Numeric type") @PathParam("current") String current) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseStatusModel responseStatusModel = new ResponseStatusModel();
        try {
            try {
                this.validateParam.validateGetInvoiceStatus(subscriber, current);
            } catch (GenericException e) {
                responseStatusModel.setCode("-1");
                responseStatusModel.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceStatus " + e.getMessage());
                return Response.ok(responseStatusModel).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            if ("0".equalsIgnoreCase(current) || "1".equalsIgnoreCase(current)) {
                response = manager.getInvoiceSubscriber(subscriber, current);
                if (response.isEmpty()) {
                    responseStatusModel.setCode("-1");
                    responseStatusModel.setDescription("No data found.");
                    responseStatusModel.setResponse(response);
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceStatus " + subscriber + "/" + current);
                } else {
                    responseStatusModel.setCode("0");
                    responseStatusModel.setDescription("Operation successful.");
                    List<InvoiceStatusModel> detailInvoice = new ArrayList<>();
                    for (InvoiceList detail : response) {
                        InvoiceStatusModel model = new InvoiceStatusModel();
                        model.setId(detail.getUuid());
                        model.setPrintedInvoiceDetails((detail.getInvoicebase64() != null) ? "SI" : "NO");
                        model.setPrintedInvoiceStatus((detail.getInvoicebase64() != null) ? "SI" : "NO");
                        model.setElectronicInvoiceStatus((detail.getInvoicebase64() != null) ? "SI" : "NO");
                        model.setElectronicInvoiceDetails((detail.getInvoicebase64() != null) ? "SI" : "NO");
                        detailInvoice.add(model);
                    }
                    responseStatusModel.setResponseStatus(detailInvoice);
                }
            } else {
                responseStatusModel.setCode("-1");
                responseStatusModel.setDescription("current no valid.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceStatus " + subscriber + "/" + current);
            }
            return Response.ok(responseStatusModel).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseStatusModel.setCode("-1");
            responseStatusModel.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseStatusModel).build();
        } catch (NumberFormatException e) {
            responseStatusModel.setCode("-1");
            responseStatusModel.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid format number. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseStatusModel).build();
        } finally {
            NewRelicImpl.addNewRelicGetInvoiceStatus("getInvoiceStatus", String.valueOf(subscriber), current,
                    responseStatusModel);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByAcctCode/{acctCode}/{dateInit}/{dateEnd}")
    @Log(value = "Invoice", valueMethod = "/queryByAcctCode/{acctCode}/{dateInit}/{dateEnd}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "invoice by acctCode and start and end dates, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by acctCode and start and end dates, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getacctCode(
            @ApiParam(name = "acctCode", example = "4069808123", required = true, value = "Numeric type") @PathParam("acctCode") String acctCode,
            @ApiParam(name = "dateInit", example = "20200701", required = true, value = "format value yyyyMMdd") @PathParam("dateInit") String dateInit,
            @ApiParam(name = "dateEnd", example = "20200801", required = true, value = "format value yyyyMMdd") @PathParam("dateEnd") String dateEnd) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddhhmmss");
        try {
            try {
                this.validateParam.validateGetAcctCode(acctCode, dateInit, dateEnd);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByAcctCode " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            if (df.parse(dateInit + "000000").after(df.parse(dateEnd + "235959"))) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription("Start date cannot be greater than the end date.");
                NewRelicImpl.addNewRelicErrorMessage(
                        "InvoiceApi/queryByAcctCode " + acctCode + "/" + dateInit + "/" + dateEnd);
            } else {
                int dias = (int) ((df.parse(dateEnd + "235959").getTime() - df.parse(dateInit + "000000").getTime())
                        / 86400000L);
                if (dias > 180) {
                    responseInvoiceList.setCode("-1");
                    responseInvoiceList.setDescription("The search limit cannot be more than 180 days.");
                    NewRelicImpl.addNewRelicErrorMessage(
                            "InvoiceApi/queryByAcctCode " + acctCode + "/" + dateInit + "/" + dateEnd);
                } else {
                    ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
                    response = manager.getInvoiceAcctCode(acctCode, df.parse(dateInit + "000000"),
                            df.parse(dateEnd + "235959"));
                    if (response.isEmpty()) {
                        responseInvoiceList.setCode("100");
                        responseInvoiceList.setDescription("No data found.");
                        responseInvoiceList.setResponse(response);
                        NewRelicImpl.addNewRelicErrorMessage(
                                "InvoiceApi/queryByAcctCode " + acctCode + "/" + dateInit + "/" + dateEnd);
                    } else {
                        responseInvoiceList.setCode("0");
                        responseInvoiceList.setDescription("Operation successful.");
                        responseInvoiceList.setResponse(response);
                    }
                }
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (ParseException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid date format.");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (Exception ex) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error("Invalid parameter. " + ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetacctCode("queryByAcctCode", acctCode, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getPreInvoicePDF/{id}")
    @Log(value = "Invoice", valueMethod = "/getPreInvoicePDF/{id}", project = "InvoiceApis")
    @Produces({"text/plain"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Prefactura by id, completed successfully", response = String.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get Prefactura by id, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = String.class)
    public Response getByUUID(
            @ApiParam(name = "id", example = "7116029", required = true, value = "Numeric type") @PathParam("id") String id) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        ListenerDistFileParamDTO dto = null;
        try {
            try {
                this.validateParam.validateGetByUUID(id);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getPreInvoicePDF " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            LOGGER.info("Init process: " + Calendar.getInstance().getTime());
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            dto = manager.selectById(Long.valueOf(id).longValue(), false);
            if (dto == null) {
                invoiceBase64 = "No Pre-invoice found";
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getPreInvoicePDF " + id);
            } else {
                InvoiceUtils utils = new InvoiceUtils();
                PdfInvoice pdfInvoice = new PdfInvoice(utils);
                BILLINFO response = utils.getResult(dto.getXml());
                String sumSpecialRental = "";
                for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY objDif : ((BILLINFO.BILLRUN.ACCTINFO) ((BILLINFO.BILLRUN) response
                        .getBILLRUN().get(0)).getACCTINFO().get(0)).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
                    for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM obj : objDif
                            .getCATEGORYCHARGESUMM()) {
                        if ("C_SPEC_RENTAL".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                            sumSpecialRental = objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
                        }
                    }
                }
                if (((BILLINFO.BILLRUN.ACCTINFO) ((BILLINFO.BILLRUN) response.getBILLRUN().get(0)).getACCTINFO().get(0))
                        .getCURBILL().getNEWCHARGE()
                        .equalsIgnoreCase(((BILLINFO.BILLRUN.ACCTINFO) ((BILLINFO.BILLRUN) response.getBILLRUN().get(0))
                                .getACCTINFO().get(0)).getCURBILL().getSPECIALCHARGES())
                        && ((BILLINFO.BILLRUN.ACCTINFO.ACCTSUMFEE) ((BILLINFO.BILLRUN.ACCTINFO) ((BILLINFO.BILLRUN) response
                                .getBILLRUN().get(0)).getACCTINFO().get(0)).getACCTSUMFEE().get(0)).getCHGFEE()
                                .equalsIgnoreCase(sumSpecialRental)) {
                    invoiceBase64 = "New Charge and Account Total equals Special Rental";
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getPreInvoicePDF " + id);
                } else {
                    invoiceBase64 = pdfInvoice.pdf(0L, response,
                            (String) this.sLInvoice.getParams().get("LABEL_PREFACT"),
                            (String) this.sLInvoice.getParams().get("LABEL_PREFACT"), "", "", "");
                }
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicGetByUUID("getPreInvoicePDF", id, invoiceBase64);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Ejemplo 2
    @GET
    @Trace(dispatcher = true)
    @Path("/getUpdateInvoicePDF/{idProcess}/{processUpdate}")
    @Log(value = "Invoice", valueMethod = "/getUpdateInvoicePDF/{idProcess}/{processUpdate}", project = "InvoiceApis")
    @Produces({"text/plain"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Base64 by idProcess, completed successfully", response = String.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get base64 from invoice_list and update if updateProcess is 1, table INVOICE_LIST db INVOICE_CONFIG", response = String.class)
    public Response getUpdateInvoicePDF(
            @ApiParam(name = "idProcess", example = "7116029", required = true, value = "Numeric type") @PathParam("idProcess") String idProcess,
            @ApiParam(name = "processUpdate", example = "7116029", required = true, value = "Numeric type") @PathParam("processUpdate") String processUpdate) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        ListenerDistFileParamDTO dto = null;
        try {
            try {
                this.validateParam.validateUpdatePreInvoicePDF(idProcess, processUpdate);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getUpdateInvoicePDF " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            LOGGER.info("Init process: " + Calendar.getInstance().getTime());
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            dto = manager.selectById(Long.valueOf(idProcess).longValue(), false);
            if (dto == null) {
                invoiceBase64 = "No Pre-invoice found";
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getUpdateInvoicePDF " + idProcess);
            } else {
                InvoiceUtils utils = new InvoiceUtils();
                PdfInvoice pdfInvoice = new PdfInvoice(utils);
                BILLINFO response = utils.getResult(dto.getXml());
                ListenerDistFilePrintDTO printDto = manager
                        .ListenerDistNormalPrintByIdProcess(Long.valueOf(idProcess).longValue());
                invoiceBase64 = pdfInvoice.pdf(0L, response,
                        (printDto.getNoFactura() != null) ? printDto.getNoFactura() : "",
                        (printDto.getCai() != null) ? printDto.getCai() : "",
                        (printDto.getDeadLine() != null) ? printDto.getDeadLine() : "",
                        (printDto.getDeiNumberStart() != null) ? printDto.getDeiNumberStart() : "",
                        (printDto.getDeiNumberEnd() != null) ? printDto.getDeiNumberEnd() : "");
                if (processUpdate.equals("1")) {
                    manager.updateBase64ByIdProcess(invoiceBase64, Long.valueOf(idProcess).longValue());
                }
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicGetUpdateInvoicePDF("getUpdateInvoicePDF", idProcess, processUpdate, invoiceBase64);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/configAccount/{msisdn}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/configAccount/{msisdn}", project = "InvoiceApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_CONFIG_STATUS_200, response = ResponseConfigAccount.class)
        ,
			@ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
			@ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
			@ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
			@ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_CONFIG_STATUS_VALUE, response = ResponseConfigAccount.class)
    public Response configAccount(
            @ApiParam(name = InvoiceSwaggerConstant.MSISDN, required = true, example = "95580528", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.MSISDN) String msisdn)
            throws PersistenceException {
        /**
         * @param msisdn
         */
        InvoiceManager manager = null;
        String resp = null;
        final ResponseConfigAccount responseConfigAccount = new ResponseConfigAccount();
        List<InvoiceList> dtoList = null;
        try {
            LOGGER.info(InvoiceConstantListener.INIT_PROCESS_LOGER + Calendar.getInstance().getTime());
            try {
                validateParam.validateConfigAccount(msisdn);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/configAccount " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
                    InvoiceConstantListener.DATASOURCE_CPE);
            dtoList = manager.getInvoiceMsisdn(msisdn);
            if (dtoList.isEmpty()) {
                responseConfigAccount.setCode(InvoiceConstantListener.CODE_ERROR);
                responseConfigAccount.setDescription(InvoiceConstantListener.INVOICE_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/configAccount " + msisdn);
            } else {
                AccountBillDTO dto = null;
                dto = manager.selectByIdIntegration(dtoList.get(0).getAcctCode());
                if (dto == null) {
                    responseConfigAccount.setCode(InvoiceConstantListener.CODE_ERROR);
                    responseConfigAccount.setDescription(InvoiceConstantListener.INVOICE_NOT_FOUND);
                } else {
                    ConfigAccountModel config = new ConfigAccountModel();
                    config.setSmsContact(dto.getPhone());
                    config.setEmailContact(dto.getEmail());
                    config.setCustomerCode(dto.getClient());
                    config.setDetail(true);
                    if ("Solo Ecofactura".equalsIgnoreCase(dto.getBillmedium())) {
                        config.setEmail(true);
                        config.setSms(true);
                        config.setPrinting(false);
                    } else if ("Solo física".equalsIgnoreCase(dto.getBillmedium())) {
                        config.setEmail(false);
                        config.setSms(false);
                        config.setPrinting(true);
                    }
                    responseConfigAccount.setCode(InvoiceConstantListener.CODE_EXITO);
                    responseConfigAccount.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    responseConfigAccount.setConfig(config);
                }
            }
            return Response.ok(responseConfigAccount).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON)
                    .build();
        } catch (PersistenceException e) {
            resp = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(resp).build();
        } catch (Exception e) {
            resp = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type(MediaType.APPLICATION_JSON).entity(resp).build();
        } finally {
            NewRelicImpl.addNewRelicConfigAccount("configAccount", msisdn, responseConfigAccount);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    //////////////////////////////////////////// ECOFACTURA/////////////////////////////////////
    @GET
    @Trace(dispatcher = true)
    @Path("/QueryByNoInvoice/{id}")
    @Log(value = "Invoice", valueMethod = "/QueryByNoInvoice/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice by id, completed successfully", response = ResponseQueryDetail.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by id, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseQueryDetail.class)
    public Response getByNoInvoice(
            @ApiParam(name = "id", example = "000-999-01-04842389", required = true, value = "format 000-000-00-00000000 OR 00000000") @PathParam("id") String id) {
        InvoiceManager manager = null;
        ResponseQueryDetail responseQueryDetail = new ResponseQueryDetail();
        ResponseQueryDetailApi responseApi = new ResponseQueryDetailApi();
        List<InvoiceList> dto = null;
        try {
            try {
                this.validateParam.validateGetByNoInvoice(id);
            } catch (GenericException e) {
                responseQueryDetail.setCode("-1");
                responseQueryDetail.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/QueryByNoInvoice " + e.getMessage());
                return Response.ok(responseQueryDetail).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            dto = manager.getInvoiceNoFactura(id);
            if (dto.isEmpty()) {
                responseQueryDetail.setCode("-1");
                responseQueryDetail.setDescription("No data Invoice");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/QueryByNoInvoice " + id);
                return Response.ok(responseQueryDetail).cacheControl(new CacheControl()).type("application/json")
                        .build();
            } else {
                DetailInvoiceResponseModel response = new DetailInvoiceResponseModel();
                DetailInvoiceResponseModelApi response2 = new DetailInvoiceResponseModelApi();

                response.setCuenta(((InvoiceList) dto.get(0)).getAcctCode());
                response.setNroFactura(((InvoiceList) dto.get(0)).getIdVoucherService());
                response.setCai(((InvoiceList) dto.get(0)).getCai());
                response.setInvoiceId(((InvoiceList) dto.get(0)).getInvoiceid());
                response.setInvoiceNo(((InvoiceList) dto.get(0)).getInvoiceNo());
                response.setInvoiceDate(((InvoiceList) dto.get(0)).getCreatedString());
                response.setInvoicingCreate(((InvoiceList) dto.get(0)).getCreated());
                response.setSubTotal(((InvoiceList) dto.get(0)).getSubTotal());
                response.setPrevBalance(((InvoiceList) dto.get(0)).getPrevbalance());
                response.setImpuesto(((InvoiceList) dto.get(0)).getTax());
                response.setTasaCambio(((InvoiceList) dto.get(0)).getExchangerate());
                response.setInvoiceType("Normal");

                boolean unified = false;

                if (((InvoiceList) dto.get(0)).getAccountInfo5() != null) {
                    if (((InvoiceList) dto.get(0)).getAccountInfo5().contains("Unificada")) {

                        response2.setCuenta(((InvoiceList) dto.get(0)).getAcctCode());
                        response2.setNroFactura(((InvoiceList) dto.get(0)).getIdVoucherService());
                        response2.setCai(((InvoiceList) dto.get(0)).getCai());
                        response2.setInvoiceId(((InvoiceList) dto.get(0)).getInvoiceid());
                        response2.setInvoiceNo(((InvoiceList) dto.get(0)).getInvoiceNo());
                        response2.setInvoiceDate(((InvoiceList) dto.get(0)).getCreatedString());
                        response2.setInvoicingCreate(((InvoiceList) dto.get(0)).getCreated());
                        response2.setSubTotal(((InvoiceList) dto.get(0)).getSubTotal());
                        response2.setPrevBalance(((InvoiceList) dto.get(0)).getPrevbalance());
                        response2.setImpuesto(((InvoiceList) dto.get(0)).getTax());
                        response2.setTasaCambio(((InvoiceList) dto.get(0)).getExchangerate());
                        response2.setInvoiceType("Unificada");
                        ListenerDistFileParamDTO dtoDist = manager.selectById(((InvoiceList) dto.get(0)).getIdprocess(),
                                false);
                        if (dtoDist != null) {
                            InvoiceUtils utils = new InvoiceUtils();
                            BILLINFO xml = utils.getResult(dtoDist.getXml());
                            if (xml != null) {
                                response2.setItemsUnified(utils.getItemsUnified(xml));
                            }
                        }
                        unified = true;
                    }
                }

                if (unified) {
                    responseQueryDetail.setCode("0");
                    responseQueryDetail.setDescription("Operation successful.");

                    responseApi.setCode("0");
                    responseApi.setDescription("Operation successful.");
                    responseApi.setResponseQueryDetailnvoice(response2);
                    return Response.ok(responseApi).cacheControl(new CacheControl()).type("application/json").build();
                } else {
                    boolean isExo = false;
                    if (((InvoiceList) dto.get(0)).getBillingcycleid().contains("94")) {
                        isExo = true;
                    }
                    ListenerDistFileParamDTO dtoDist = manager.selectById(((InvoiceList) dto.get(0)).getIdprocess(),
                            isExo);
                    if (dtoDist != null) {
                        InvoiceUtils utils = new InvoiceUtils();
                        PdfInvoice pdfInvoice = new PdfInvoice(utils);
                        BILLINFO xml = utils.getResult(dtoDist.getXml());
                        response.setItems(pdfInvoice.getItems(xml));
                    }
                    responseQueryDetail.setCode("0");
                    responseQueryDetail.setDescription("Operation successful.");
                    responseQueryDetail.setResponseQueryDetailnvoice(response);
                    return Response.ok(responseQueryDetail).cacheControl(new CacheControl()).type("application/json")
                            .build();
                }
            }

        } catch (PersistenceException e) {
            responseQueryDetail.setCode("-1");
            responseQueryDetail.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseQueryDetail).build();
        } catch (Exception e) {
            responseQueryDetail.setCode("-1");
            responseQueryDetail.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseQueryDetail).build();
        } finally {
            NewRelicImpl.addNewRelicGetByNoInvoice("QueryByNoInvoice", id, responseQueryDetail);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/QueryByNoAndVoucherInvoice/{type}/{id}")
    @Log(value = "Invoice", valueMethod = "/QueryByNoAndVoucherInvoice/{type}/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice by id and voucher, completed successfully", response = ResponseQueryDetail.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by id and voucher, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseQueryDetail.class)
    public Response queryByNoAndVoucherInvoice(
            @ApiParam(name = "type", allowableValues = "invoiceno,idvoucherservice", example = "idvoucherservice", required = true, value = "Valid: invoiceno - idvoucherservice") @PathParam("type") String type,
            @ApiParam(name = "id", example = "000-999-01-04631052", required = true, value = "format 000-000-00-00000000 OR 00000000") @PathParam("id") String id,
            @ApiParam(name = "QueryType", example = "AS400", required = true, value = "Valid: AS400, EBS") @QueryParam("QueryType") String QueryType) {
        InvoiceManager manager = null;
        ResponseQueryDetail responseQueryDetail = new ResponseQueryDetail();
        List<InvoiceList> dto = null;
        try {
            if (QueryType != null && (QueryType.equalsIgnoreCase("AS400") || QueryType.equalsIgnoreCase("EBS"))) {
                ServiceSessionEJBLocal<InvoiceManager> serviceSessionEJBLocal = ServiceSessionEJB.getInstance();
                manager = (InvoiceManager) serviceSessionEJBLocal.getSessionDataSource(InvoiceManager.class,
                        "AS400_DS");
                DetailInvoiceResponseModel detailInvoiceResponseModel = null;
                if (type.equalsIgnoreCase("invoiceno")) {
                    if (QueryType.equalsIgnoreCase("AS400")) {
                        String[] queryParameters = id.split("_");
                        String CCTIPD = queryParameters[0];
                        String CCLDOC = Character.toString((char) Integer.parseInt(queryParameters[1]));
                        String CCNDOC = queryParameters[2];
                        String TCNFOL = queryParameters[3];
                        if (queryParameters.length != 4) {
                            return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl())
                                    .type("application/json").entity(responseQueryDetail).build();
                        }
                        detailInvoiceResponseModel = manager.getInvoiceNoAS400(CCTIPD, CCLDOC, CCNDOC, TCNFOL);
                    } else if (QueryType.equalsIgnoreCase("EBS")) {
                        detailInvoiceResponseModel = manager.getInvoiceNoAS400ByNoEBS(id);
                    }
                } else if (type.equalsIgnoreCase("idvoucherservice")) {
                    detailInvoiceResponseModel = manager.getInvoiceNoAS400ById(id);
                }
                if (detailInvoiceResponseModel == null) {
                    responseQueryDetail.setCode("-1");
                    responseQueryDetail.setDescription("No data Invoice");
                    NewRelicImpl
                            .addNewRelicErrorMessage("QueryByNoAndVoucherInvoice/QueryByNoInvoice " + type + "/" + id);
                } else {
                    responseQueryDetail.setCode("0");
                    responseQueryDetail.setDescription("Operation successful.");
                    responseQueryDetail.setResponseQueryDetailnvoice(detailInvoiceResponseModel);
                }
                return Response.ok(responseQueryDetail).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            try {
                this.validateParam.validateGetByNoInvoice(id);
            } catch (GenericException e) {
                responseQueryDetail.setCode("-1");
                responseQueryDetail.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/QueryByNoAndVoucherInvoice " + e.getMessage());
                return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl())
                        .type("application/json").entity(responseQueryDetail).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            dto = manager.NoAndVoucherInvoice(type, id, QueryType);
            if (dto.isEmpty()) {
                responseQueryDetail.setCode("-1");
                responseQueryDetail.setDescription("No data Invoice");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/QueryByNoAndVoucherInvoice " + type + "/" + id);
            } else {
                AccountBillDTO account = manager.selectByIdIntegration(((InvoiceList) dto.get(0)).getAcctCode());
                DetailInvoiceResponseModel response = new DetailInvoiceResponseModel();
                if (account == null) {
                    response.setCuenta("");
                } else {
                    response.setCuenta(account.getIdaccount());
                }
                response.setNroFactura(((InvoiceList) dto.get(0)).getIdVoucherService());
                response.setCai(((InvoiceList) dto.get(0)).getCai());
                response.setInvoiceId(((InvoiceList) dto.get(0)).getInvoiceid());
                response.setInvoiceNo(((InvoiceList) dto.get(0)).getInvoiceNo());
                response.setInvoiceDate(((InvoiceList) dto.get(0)).getCreatedString());
                response.setInvoicingCreate(((InvoiceList) dto.get(0)).getCreated());
                response.setSubTotal(((InvoiceList) dto.get(0)).getSubTotal());
                response.setPrevBalance(((InvoiceList) dto.get(0)).getPrevbalance());
                response.setImpuesto(((InvoiceList) dto.get(0)).getTax());
                response.setTasaCambio(((InvoiceList) dto.get(0)).getExchangerate());
                if (((InvoiceList) dto.get(0)).getAccountCategory() != null) {
                    if ("0".equalsIgnoreCase(((InvoiceList) dto.get(0)).getAccountCategory())) {
                        response.setCompany("TelefCelular S.A. de C.V.");
                    } else {
                        response.setCompany("NAVEGA S.A. de C.V.");
                    }
                }
                boolean isExo = false;
                if (((InvoiceList) dto.get(0)).getBillingcycleid().contains("94") && ((InvoiceList) dto.get(0)).getBillingtype().equals("Normal Bill Run")) {
                    isExo = true;
                }
                ListenerDistFileParamDTO dtoDist = manager.selectById(((InvoiceList) dto.get(0)).getIdprocess(), isExo);
                if (dtoDist != null) {
                    InvoiceUtils utils = new InvoiceUtils();
                    PdfInvoice pdfInvoice = new PdfInvoice(utils);
                    BILLINFO xml = utils.getResult(dtoDist.getXml());
                    response.setItems(pdfInvoice.getItems(xml));
                    response.setDateCbs(dtoDist.getDateCbs());
                }
                responseQueryDetail.setCode("0");
                responseQueryDetail.setDescription("Operation successful.");
                responseQueryDetail.setResponseQueryDetailnvoice(response);
            }
            return Response.ok(responseQueryDetail).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseQueryDetail.setCode("-1");
            responseQueryDetail.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseQueryDetail).build();
        } catch (Exception e) {
            responseQueryDetail.setCode("-1");
            responseQueryDetail.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseQueryDetail).build();
        } finally {
            NewRelicImpl.addNewRelicQueryByNoAndVoucherInvoice("QueryByNoAndVoucherInvoice", id, type,
                    responseQueryDetail);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Ejemplo 1
    @GET
    @Trace(dispatcher = true)
    @Path("/getInvoiceByNoPDF/{id}")
    @Log(value = "Invoice", valueMethod = "/getInvoiceByNoPDF/{id}", project = "InvoiceApis")
    @Produces({"text/plain"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice PDF by id, completed successfully", response = String.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice PDF by id, table INVOICE_LIST db INVOICE_CONFIG", response = String.class)
    public Response getByNoInvoicePDF(
            @ApiParam(name = "id", example = "000-999-01-04631074", required = true, value = "format 000-000-00-00000000 OR 00000000") @PathParam("id") String id) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        String resLog = null;
        try {
            try {
                this.validateParam.validateGetByNoInvoicePDF(id);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceByNoPDF " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            invoiceBase64 = manager.getInvoiceB64ByNo(id);
            resLog = "Invoice found.";
            if (invoiceBase64 == null) {
                invoiceBase64 = "No data Invoice";
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getInvoiceByNoPDF " + id);
                resLog = invoiceBase64;
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid parameter. ");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicGetByNoInvoicePDF("getInvoiceByNoPDF", id, invoiceBase64);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByIntegrationId/{integrationId}/{dateInit}/{dateEnd}")
    @Log(value = "Invoice", valueMethod = "/queryByIntegrationId/{integrationId}/{dateInit}/{dateEnd}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Information from accountBill, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Information from accountBill, table ACCOUNT_BILL db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response queryByIntegrationId(
            @ApiParam(name = "integrationId", example = "4069808123", required = true, value = "Numeric type") @PathParam("integrationId") String integrationId,
            @ApiParam(name = "dateInit", required = true, example = "20200701", value = "format value yyyyMMdd") @PathParam("dateInit") String dateInit,
            @ApiParam(name = "dateEnd", required = true, example = "20200801", value = "format value yyyyMMdd") @PathParam("dateEnd") String dateEnd) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddhhmmss");
        try {
            try {
                this.validateParam.validateGetIntegrationId(integrationId, dateInit, dateEnd);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByIntegrationId" + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            if (df.parse(dateInit + "000000").after(df.parse(dateEnd + "235959"))) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription("Start date cannot be greater than the end date.");
            } else {
                int dias = (int) ((df.parse(dateEnd + "235959").getTime() - df.parse(dateInit + "000000").getTime())
                        / 86400000L);
                if (dias > 180) {
                    responseInvoiceList.setCode("-1");
                    responseInvoiceList.setDescription("The search limit cannot be more than 180 days.");
                } else {
                    ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
                    AccountBillDTO dtoAccount = manager.selectByIdIntegration(integrationId);
                    if (dtoAccount == null) {
                        responseInvoiceList.setCode("-1");
                        responseInvoiceList.setDescription("No information was found in AccountBill");
                        NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByIntegrationId " + integrationId);
                        return Response.ok(responseInvoiceList).cacheControl(new CacheControl())
                                .type("application/json").build();
                    }
                    response = manager.getInvoiceCustCodeDate("billing", dtoAccount.getClient(),
                            df.parse(dateInit + "000000"), df.parse(dateEnd + "235959"));
                    if (response.isEmpty()) {
                        responseInvoiceList.setCode("100");
                        responseInvoiceList.setDescription("No data found.");
                        responseInvoiceList.setResponse(response);
                    } else {
                        responseInvoiceList.setCode("0");
                        responseInvoiceList.setDescription("Operation successful.");
                        responseInvoiceList.setResponse(response);
                    }
                }
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (ParseException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid date format.");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (Exception ex) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error("Invalid parameter. " + ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicQueryByIntegrationId("queryByIntegrationId", integrationId, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getByIntegrationId/{type}/{integrationId}/{dateInit}/{dateEnd}")
    @Log(value = "Invoice", valueMethod = "/getByIntegrationId/{type}/{integrationId}/{dateInit}/{dateEnd}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoice by custId and billCycle completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoice by custId and billCycle, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getByIntegrationId(
            @ApiParam(name = "type", allowableValues = "billing,Debit Note,Credit Note, all", example = "Debit Note", required = true, value = "Valid: billing - payable - receibable") @PathParam("type") String type,
            @ApiParam(name = "integrationId", required = true, value = "Numeric type") @PathParam("integrationId") String integrationId,
            @ApiParam(name = "dateInit", required = true, value = "format value yyyyMMdd") @PathParam("dateInit") String dateInit,
            @ApiParam(name = "dateEnd", required = true, value = "format value yyyyMMdd") @PathParam("dateEnd") String dateEnd) {
        InvoiceManager manager = null;
        List<InvoiceList> response = new ArrayList<>();
        List<NotasModel> responseNote = new ArrayList<>();
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        GeneralResponseNotes generalResponseNotes = new GeneralResponseNotes();
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddhhmmss");
        try {
            try {
                this.validateParam.validateGetIntegrationId2(type, integrationId, dateInit, dateEnd);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getByIntegrationId " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            if (df.parse(dateInit + "000000").after(df.parse(dateEnd + "235959"))) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription("Start date cannot be greater than the end date.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getByIntegrationId " + dateInit + "/" + dateEnd);
            } else {
                int dias = (int) ((df.parse(dateEnd + "235959").getTime() - df.parse(dateInit + "000000").getTime())
                        / 86400000L);
                if (dias > 180) {
                    responseInvoiceList.setCode("-1");
                    responseInvoiceList.setDescription("The search limit cannot be more than 180 days.");
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getByIntegrationId " + dateInit + "/" + dateEnd);
                } else {
                    ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
                    AccountBillDTO dtoAccount = manager.selectByIdIntegration(integrationId);
                    if (dtoAccount == null) {
                        responseInvoiceList.setCode("-1");
                        responseInvoiceList.setDescription("No information was found in AccountBill");
                        NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getByIntegrationId " + integrationId);
                        return Response.ok(responseInvoiceList).cacheControl(new CacheControl())
                                .type("application/json").build();
                    }
                    if ("billing".equalsIgnoreCase(type)) {
                        response = manager.getInvoiceAcctCodeDate(type, dtoAccount.getIntegrationid(),
                                df.parse(dateInit + "000000"), df.parse(dateEnd + "235959"));
                        if (response.isEmpty()) {
                            responseInvoiceList.setCode("100");
                            responseInvoiceList.setDescription("No data found.");
                            responseInvoiceList.setResponse(response);
                            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getByIntegrationId " + integrationId);
                        } else {
                            responseInvoiceList.setCode("0");
                            responseInvoiceList.setDescription("Operation successful.");
                            responseInvoiceList.setResponse(response);
                        }
                    } else {
                        responseNote = manager.getInvoiceCustCodeDateNote(type, integrationId,
                                df.parse(dateInit + "000000"), df.parse(dateEnd + "235959"));
                        if (responseNote.isEmpty()) {
                            generalResponseNotes.setCode("100");
                            generalResponseNotes.setDescription("No data found.");
                            generalResponseNotes.setResponse(responseNote);
                        } else {
                            for (NotasModel notasModel : responseNote) {
                                notasModel.setNoteB64(null);
                                notasModel.setJson(null);
                                notasModel.setPrimaryidentity(dtoAccount.getPhone());
                            }
                            generalResponseNotes.setCode("0");
                            generalResponseNotes.setDescription("Operation successful.");
                            generalResponseNotes.setResponse(responseNote);
                        }
                    }
                }
            }
            return Response.ok((responseInvoiceList.getResponse() == null) ? generalResponseNotes : responseInvoiceList)
                    .cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (ParseException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error("Invalid date format.");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } catch (Exception ex) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error("Invalid parameter. " + ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetByIntegrationId("getByIntegrationId", integrationId, type, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getListenerProcessFileCycle/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getListenerProcessFileCycle/{cycle}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get status process file, completed successfully", response = ResponseListenerProcessCycle.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get status process file", response = ResponseListenerProcessCycle.class)
    public Response getListenerProcessFileCycle(
            @ApiParam(name = "cycle", required = true, value = "format value yyyyMMdd") @PathParam("cycle") String cycle)
            throws IOException {
        ResponseListenerProcessCycle responseListenerProcessCycle = new ResponseListenerProcessCycle();
        InvoiceManager manager = null;
        String msg = "";
        ListenerDistFileParamDTO distFileParamDto = null;
        try {
            this.validateParam.validateGetStatsByCycleFtp(cycle);
        } catch (GenericException e) {
            responseListenerProcessCycle.setCode("-1");
            responseListenerProcessCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileCycle " + e.getMessage());
            return Response.ok(responseListenerProcessCycle).cacheControl(new CacheControl()).type("application/json")
                    .build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            List<ListenerProcessFileDTO> processDto = manager.getListenerProcessFileCycle(cycle);
            if (processDto.isEmpty()) {
                responseListenerProcessCycle.setCode("0");
                responseListenerProcessCycle.setDescription("No data found.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFileCycle " + cycle);
                return Response.ok(responseListenerProcessCycle).cacheControl(new CacheControl())
                        .type("application/json").build();
            }
            String status = ((ListenerProcessFileDTO) processDto.get(0)).getStatus();
            if (status.equals("12")) {
                msg = "Pending generate invoice.";
            } else if (status.equals("13") || status.equals("4")) {
                distFileParamDto = manager
                        .getListenerDistFileByIdProcessFile(((ListenerProcessFileDTO) processDto.get(0)).getId());
                msg = "Invoice generated.";
                responseListenerProcessCycle
                        .setAutomaticProcess(((ListenerProcessFileDTO) processDto.get(0)).getAutomaticProcess());
            }
            if (distFileParamDto != null) {
                responseListenerProcessCycle.setPrimaryIdentity(distFileParamDto.getSuscriptor());
            }
            responseListenerProcessCycle.setCode("0");
            responseListenerProcessCycle.setDescription(msg);
            return Response.ok(responseListenerProcessCycle).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerProcessCycle.setCode("-1");
            responseListenerProcessCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerProcessCycle).build();
        } finally {
            NewRelicImpl.addNewRelicGetListenerProcessFileCycle("getListenerProcessFileCycle", cycle,
                    responseListenerProcessCycle);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/existCycles/{cycle}")
    @Log(value = "Invoice", valueMethod = "/existCycles/{cycle}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Verifies the existence of cycles, completed successfully", response = ResponseExistCycle.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Verifies the existence of cycles, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseExistCycle.class)
    public Response existCycles(
            @ApiParam(name = "id", required = true, value = "String allowed") @PathParam("cycle") String cycle)
            throws IOException {
        ResponseExistCycle responseExistCycle = new ResponseExistCycle();
        InvoiceManager manager = null;
        try {
            this.validateParam.validateGetStatsByCycleFtp(cycle);
        } catch (GenericException e) {
            responseExistCycle.setCode("-1");
            responseExistCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryGeneralInvoice" + e.getMessage());
            return Response.ok(responseExistCycle).cacheControl(new CacheControl()).type("application/json").build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            String idCycle = cycle.substring(6, 8);
            List<ListenerProcessFileDTO> processDto = null;
            List<ListenerProcessFileResumeDTO> resumeDto = null;
            List<ListenerProcessFileExoDTO> exoDto = null;
            boolean existNormal = true;
            boolean existResume = true;
            boolean existExo = true;
            boolean existProforma = true;
            switch (idCycle) {
                case "01":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    existExo = false;
                    existProforma = false;
                    existResume = false;
                    break;
                case "04":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    resumeDto = manager.existResume(cycle, 1L);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    if (resumeDto.isEmpty()) {
                        existResume = false;
                    }
                    existExo = false;
                    existProforma = false;
                    break;
                case "05":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    existExo = false;
                    existProforma = false;
                    existResume = false;
                    break;
                case "16":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    resumeDto = manager.existResume(cycle, 1L);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    if (resumeDto.isEmpty()) {
                        existResume = false;
                    }
                    existExo = false;
                    existProforma = false;
                    break;
                case "25":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    existExo = false;
                    existProforma = false;
                    existResume = false;
                    break;
                case "26":
                    processDto = manager.getListenerProcessFileCycle(cycle);
                    resumeDto = manager.existResume(cycle, 1L);
                    if (processDto.isEmpty()) {
                        existNormal = false;
                    }
                    if (resumeDto.isEmpty()) {
                        existResume = false;
                    }
                    existExo = false;
                    existProforma = false;
                    break;
                case "94":
                    exoDto = manager.existExo(cycle);
                    if (exoDto.isEmpty()) {
                        existExo = false;
                    }
                    resumeDto = manager.existResume(cycle, 0L);
                    if (resumeDto.isEmpty()) {
                        existProforma = false;
                    }
                    existNormal = false;
                    existResume = false;
                    break;
            }
            ExistCyclesDTO existCycles = new ExistCyclesDTO();
            existCycles.setExistExo(existExo);
            existCycles.setExistNormal(existNormal);
            existCycles.setExistResume(existResume);
            existCycles.setExistProforma(existProforma);
            responseExistCycle.setCode("0");
            responseExistCycle.setDescription("Operation successful.");
            responseExistCycle.setExistCycles(existCycles);
            return Response.ok(responseExistCycle).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseExistCycle.setCode("-1");
            responseExistCycle.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseExistCycle).build();
        } finally {
            NewRelicImpl.addNewRelicExistCycles("existCycles", cycle, responseExistCycle);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/reProcessInvoice/{id}")
    @Log(value = "Invoice", valueMethod = "/reProcessInvoice/{id}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process a specific invoice for a specific cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response reProcessInvoice(
            @ApiParam(name = "id", example = "1239", required = true, value = "Numeric type") @PathParam("id") String id)
            throws IOException {
        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;
        try {
            this.validateParam.validateIdProcessFile(id);
        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/reProcessInvoice " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            List<ListenerDistFileParamDTO> dto = manager.getDistParamBySubs(id, "");
            if (dto.isEmpty()) {
                responsePostMethod.setCode("-1");
                responsePostMethod.setDescription("No data invoice for: " + id);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/reProcessInvoice " + id);
            } else {
                manager.updateDistStatus(0L, ((ListenerDistFileParamDTO) dto.get(0)).getId());
                UpdatedProcessFileDTO droProcess = new UpdatedProcessFileDTO();
                droProcess.setId(((ListenerDistFileParamDTO) dto.get(0)).getIdProceso());
                droProcess.setStatus("3");
                manager.updateListProcessFile(droProcess);
                responsePostMethod.setCode("0");
                responsePostMethod.setDescription("Operation successful.");
            }
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("reProcessInvoice", id, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsPrintListenerDistFile/{id}/{type}/{routeId}/{company}")
    @Log(value = "Invoice", valueMethod = "/getStatsPrintListenerDistFile/{id}/{type}/{routeId}/{company}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getStatsPrintListenerDistFile(
            @ApiParam(name = "id", required = true, example = "2240", value = "Numeric type") @PathParam("id") String id,
            @ApiParam(name = "type", allowableValues = "0,1", example = "0", required = true, value = "format value 1 - 0") @PathParam("type") String type,
            @ApiParam(name = "routeId", allowableValues = "01,02,03,all", example = "01", required = true, value = "String allowed") @PathParam("routeId") String routeId,
            @ApiParam(name = "company", allowableValues = "0,2", example = "2", required = true, value = "Numeric type") @PathParam("company") long company) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllPerCycles = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetStatsPrintByCycle(id, type);
            } catch (GenericException e) {
                responseAllPerCycles.setCode("-1");
                responseAllPerCycles.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsPrintListenerDistFile " + e.getMessage());
                return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsPrintCiclos(id, type, routeId, company);
            if (response.isEmpty()) {
                responseAllPerCycles.setCode("100");
                responseAllPerCycles.setDescription("No data found.");
                NewRelicImpl.addNewRelicErrorMessage(
                        "InvoiceApi/getStatsPrintListenerDistFile " + id + "/" + type + "/" + routeId + "/" + company);
                responseAllPerCycles.setResponseAll(response);
            } else {
                responseAllPerCycles.setCode("0");
                responseAllPerCycles.setDescription("Operation successful.");
                responseAllPerCycles.setResponseAll(response);
            }
            return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllPerCycles.setCode("-1");
            responseAllPerCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllPerCycles).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsPrintListenerDistFile("getStatsPrintListenerDistFile", id, type, routeId,
                    String.valueOf(company), responseAllPerCycles);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsPrintListenerDistFileExo/{id}/{type}/{routeId}/{company}")
    @Log(value = "Invoice", valueMethod = "/getStatsPrintListenerDistFileExo/{id}/{type}/{routeId}/{company}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File_Exonerado, table LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getStatsPrintListenerDistFileExo(
            @ApiParam(name = "id", required = true, example = "2240", value = "Numeric type") @PathParam("id") String id,
            @ApiParam(name = "type", allowableValues = "0,1", example = "0", required = true, value = "format value 1 - 0") @PathParam("type") String type,
            @ApiParam(name = "routeId", allowableValues = "01,02,03,all", example = "01", required = true, value = "String allowed") @PathParam("routeId") String routeId,
            @ApiParam(name = "company", allowableValues = "0,2", example = "2", required = true, value = "Numeric type") @PathParam("company") long company) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllPerCycles = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetStatsPrintByCycle(id, type);
            } catch (GenericException e) {
                responseAllPerCycles.setCode("-1");
                responseAllPerCycles.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsPrintListenerDistFileExo" + e.getMessage());
                return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsPrintExo(id, type, routeId, company);
            if (response.isEmpty()) {
                responseAllPerCycles.setCode("100");
                responseAllPerCycles.setDescription("No data found.");
                responseAllPerCycles.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsPrintListenerDistFileExo " + id + "/" + type
                        + "/" + routeId + "/" + company);
            } else {
                responseAllPerCycles.setCode("0");
                responseAllPerCycles.setDescription("Operation successful.");
                responseAllPerCycles.setResponseAll(response);
            }
            return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllPerCycles.setCode("-1");
            responseAllPerCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllPerCycles).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsPrintListenerDistFileExo("getStatsPrintListenerDistFileExo", id, type,
                    routeId, String.valueOf(company), responseAllPerCycles);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsPrintListenerDistFileResume/{id}/{type}/{routeId}")
    @Log(value = "Invoice", valueMethod = "/getStatsPrintListenerDistFileResume/{id}/{type}/{routeId}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File_Resume, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getStatsPrintListenerDistFileResume(
            @ApiParam(name = "id", required = true, example = "2240", value = "Numeric type") @PathParam("id") String id,
            @ApiParam(name = "type", allowableValues = "0,1", example = "0", required = true, value = "format value 1 - 0") @PathParam("type") String type,
            @ApiParam(name = "routeId", allowableValues = "01,02,03,all", example = "01", required = true, value = "String allowed") @PathParam("routeId") String routeId) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllPerCycles = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetStatsPrintByCycle(id, type);
            } catch (GenericException e) {
                responseAllPerCycles.setCode("-1");
                responseAllPerCycles.setDescription(e.getMessage());
                NewRelicImpl
                        .addNewRelicErrorMessage("InvoiceApi/getStatsPrintListenerDistFileResume " + e.getMessage());
                return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsPrintResume(id, type, routeId);
            if (response.isEmpty()) {
                responseAllPerCycles.setCode("100");
                responseAllPerCycles.setDescription("No data found.");
                responseAllPerCycles.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage(
                        "InvoiceApi/getStatsPrintListenerDistFileResume " + id + "/" + type + "/" + routeId);
            } else {
                responseAllPerCycles.setCode("0");
                responseAllPerCycles.setDescription("Operation successful.");
                responseAllPerCycles.setResponseAll(response);
            }
            return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllPerCycles.setCode("-1");
            responseAllPerCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllPerCycles).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsPrintListenerDistFileResume("getStatsPrintListenerDistFileResume", id, type,
                    routeId, responseAllPerCycles);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getStatsPrintClientGroups/{uuid}/{type}")
    @Log(value = "Invoice", valueMethod = "/getStatsPrintClientGroups/{uuid}/{type}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File_Resume by ClientGroups, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getStatsPrintClientGroups(
            @ApiParam(name = "uuid", required = true, example = "bc3b65f2-75df-466c-9e24-7a7dea70dd6d", value = "format UUID") @PathParam("uuid") String uuid,
            @ApiParam(name = "type", required = true, example = "5", allowableValues = "5,7", value = "Numeric type") @PathParam("type") String type) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllPerCycles = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetpdfByUUID(uuid);
            } catch (GenericException e) {
                responseAllPerCycles.setCode("-1");
                responseAllPerCycles.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsPrintClientGroups " + e.getMessage());
                return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsClientGroups(uuid, type);
            if (response.isEmpty()) {
                responseAllPerCycles.setCode("100");
                responseAllPerCycles.setDescription("No data found.");
                responseAllPerCycles.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getStatsPrintClientGroups  " + uuid + "/" + type);
            } else {
                responseAllPerCycles.setCode("0");
                responseAllPerCycles.setDescription("Operation successful.");
                responseAllPerCycles.setResponseAll(response);
            }
            return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllPerCycles.setCode("-1");
            responseAllPerCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllPerCycles).build();
        } finally {
            NewRelicImpl.addNewRelicGetStatsPrintClientGroups("getStatsPrintClientGroups", uuid, type,
                    responseAllPerCycles);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getAllStatsPrintByGroupClientResume/{id}/{type}/{client}/{group}")
    @Log(value = "Invoice", valueMethod = "/getAllStatsPrintByGroupClientResume/{id}/{type}/{client}/{group}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseAllPerCycles.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponseAllPerCycles.class)
    public Response getAllStatsPrintByGroupClientResume(
            @ApiParam(name = "id", required = true, example = "2240", value = "Numeric type") @PathParam("id") String id,
            @ApiParam(name = "type", allowableValues = "0,1", example = "0", required = true, value = "format value 1 - 0") @PathParam("type") String type,
            @ApiParam(name = "client", required = true, example = "2240", value = "Numeric type") @PathParam("client") String client,
            @ApiParam(name = "group", required = true, example = "2240", value = "Numeric type") @PathParam("group") String group) {
        InvoiceManager manager = null;
        List<AllPerCiclosDTO> response = null;
        ResponseAllPerCycles responseAllPerCycles = new ResponseAllPerCycles();
        try {
            try {
                this.validateParam.validateGetStatsPrintByCycle(id, type);
            } catch (GenericException e) {
                responseAllPerCycles.setCode("-1");
                responseAllPerCycles.setDescription(e.getMessage());
                NewRelicImpl
                        .addNewRelicErrorMessage("InvoiceApi/getAllStatsPrintByGroupClientResume " + e.getMessage());
                return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getStatsPrintResumeGroups(id, type, client, group);
            if (response.isEmpty()) {
                responseAllPerCycles.setCode("100");
                responseAllPerCycles.setDescription("No data found.");
                responseAllPerCycles.setResponseAll(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getAllStatsPrintByGroupClientResume  " + id + "/"
                        + type + "/" + client + "/" + group);
            } else {
                responseAllPerCycles.setCode("0");
                responseAllPerCycles.setDescription("Operation successful.");
                responseAllPerCycles.setResponseAll(response);
            }
            return Response.ok(responseAllPerCycles).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAllPerCycles.setCode("-1");
            responseAllPerCycles.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAllPerCycles).build();
        } finally {
            NewRelicImpl.addNewRelicGetAllStatsPrintByGroupClientResume("getAllStatsPrintByGroupClientResume", id, type,
                    client, group, responseAllPerCycles);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/createInvoiceProcessPrint")
    @Log(value = "Invoice", valueMethod = "/createInvoiceProcessPrint/", project = "InvoiceApis")
    @Produces({"application/json"})
    @Consumes({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Create new Process Invoice Printing", response = ResponseCreateInvoiceProcessPrint.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Create new Process Invoice Printing", response = ResponseCreateInvoiceProcessPrint.class)
    public Response createInvoiceProcessPrint(InvoiceProcessPrintDTO request) {
        InvoiceManager manager = null;
        ResponseCreateInvoiceProcessPrint generalResponse = new ResponseCreateInvoiceProcessPrint();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            manager.saveInvoiceProcessPrint(request);
            generalResponse.setCode("0");
            generalResponse.setDescription("Operation successful.");
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            generalResponse.setCode("-1");
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(generalResponse).build();
        } catch (Exception ex) {
            generalResponse.setCode("-1");
            generalResponse.setDescription(ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error("Invalid parameter. " + ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicCreateInvoiceProcessPrint("createInvoiceProcessPrint", request, generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/getHistoryPrint/")
    @Log(value = "Invoice", valueMethod = "/getHistoryPrint/", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get stats process print invoice, completed successfully", response = ResponseHistoryPrint.class)
        ,
			@ApiResponse(code = 302, message = "Found")
        , @ApiResponse(code = 400, message = "Bad request")
        ,
			@ApiResponse(code = 401, message = "Unauthorized")
        , @ApiResponse(code = 403, message = "Forbidden")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get stats process print for Listener_Dist_File by Process ID, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG", response = ResponseHistoryPrint.class)
    public Response getHistoryPrint(RequestHistoryPrint request) {
        InvoiceManager manager = null;
        List<InvoiceProcessPrintDTO> response = null;
        ResponseHistoryPrint responseHistoryPrint = new ResponseHistoryPrint();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getHistoryPrintById(request.getIdProcess(), request.getTypeProcess(),
                    request.getBillType(), request.getClient(), request.getGroup(), request.isReprocess());
            if (response.isEmpty()) {
                responseHistoryPrint.setCode("100");
                responseHistoryPrint.setDescription("No data found.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getHistoryPrint " + request.getIdProcess() + "/"
                        + request.getTypeProcess() + "/" + request.getBillType() + "/" + request.getClient() + "/"
                        + request.getGroup() + "/" + request.isReprocess());
            } else {
                responseHistoryPrint.setCode("0");
                responseHistoryPrint.setDescription("Operation successful.");
                responseHistoryPrint.setResponse(response);
            }
            return Response.ok(responseHistoryPrint).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseHistoryPrint.setCode("-1");
            responseHistoryPrint.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseHistoryPrint).build();
        } finally {
            NewRelicImpl.addNewRelicGetHistoryPrint("getHistoryPrint", request, responseHistoryPrint);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/logAnnotation/{dateInit}/{dateEnd}/{api}")
    @Log(value = "Invoice", valueMethod = "/logAnnotation/{dateInit}/{dateEnd}/{api}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponseLogAnnotation.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process a specific invoice for a specific cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseLogAnnotation.class)
    public Response getLogAnnotation(
            @ApiParam(name = "dateInit", example = "1", required = true, value = "Numeric type") @PathParam("dateInit") String dateInit,
            @ApiParam(name = "dateEnd", example = "2", required = true, value = "Numeric type") @PathParam("dateEnd") String dateEnd,
            @ApiParam(name = "api", example = "2", required = true, value = "Numeric type") @PathParam("api") String api)
            throws IOException, ParseException {
        ResponseLogAnnotation responseAnnotation = new ResponseLogAnnotation();
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddhhmmss");
        InvoiceManager manager = null;
        try {
            this.validateParam.validateGetLogAnnotation(api, dateInit, dateEnd);
        } catch (GenericException e) {
            responseAnnotation.setCode("-1");
            responseAnnotation.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/logAnnotation " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAnnotation).build();
        }
        try {
            if (df.parse(dateInit).after(df.parse(dateEnd))) {
                responseAnnotation.setCode("-1");
                responseAnnotation.setDescription("Start date cannot be greater than the end date.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/logAnnotation  " + dateInit + "/" + dateEnd);
            } else {
                ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
                List<LogAnnotationDTO> list = manager.getLogAnnotationByDate(api, df.parse(dateInit),
                        df.parse(dateEnd));
                responseAnnotation.setResponseAnnotation(list);
                responseAnnotation.setCode("0");
                responseAnnotation.setDescription("Operation successful.");
            }
            return Response.ok(responseAnnotation).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException | ParseException e) {
            responseAnnotation.setCode("-1");
            responseAnnotation.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAnnotation).build();
        } finally {
            NewRelicImpl.addNewRelicLogAnnotation("reProcessCycle", dateInit, dateInit, api, responseAnnotation);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/logAnnotationData/{idapp}/{type}")
    @Log(value = "Invoice", valueMethod = "/logAnnotationData/{idapp}/{type}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponseLogAnnotationData.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process a specific invoice for a specific cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseLogAnnotationData.class)
    public Response getLogAnnotationData(
            @ApiParam(name = "idapp", example = "1", required = true, value = "Numeric type") @PathParam("idapp") String idapp,
            @ApiParam(name = "type", example = "response", required = true, value = "Numeric type") @PathParam("type") String type)
            throws IOException, ParseException {
        ResponseLogAnnotationData responseAnnotation = new ResponseLogAnnotationData();
        InvoiceManager manager = null;
        try {
            this.validateParam.validateGetLogAnnotationData(idapp, type);
        } catch (GenericException e) {
            responseAnnotation.setCode("-1");
            responseAnnotation.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/logAnnotationData " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAnnotation).build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            LogAnnotationDTO logAnnotation = manager.getLogAnnotationByIdApp(idapp);
            if (logAnnotation != null) {
                if (type.equalsIgnoreCase("response")) {
                    responseAnnotation.setData(clobToString(logAnnotation.getResponse()));
                } else if (type.equalsIgnoreCase("request")) {
                    responseAnnotation.setData(clobToString(logAnnotation.getRequest()));
                }
            } else {
                responseAnnotation.setData("");
            }
            responseAnnotation.setCode("0");
            responseAnnotation.setDescription("Operation successful.");
            return Response.ok(responseAnnotation).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseAnnotation.setCode("-1");
            responseAnnotation.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseAnnotation).build();
        } finally {
            NewRelicImpl.addNewRelicLogAnnotationData("logAnnotationData", idapp, type, responseAnnotation);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/notifyStatusDetail/{subscriber}/{cycle}")
    @Log(value = "Invoice", valueMethod = "/notifyStatusDetail/{subscriber}/{cycle}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponseLogAnnotationData.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process a specific invoice for a specific cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponseInfoNotifyStatus.class)
    public Response notifyStatusDetail(
            @ApiParam(name = "subscriber", example = "95964649", required = true, value = "Numeric type") @PathParam("subscriber") String subscriber,
            @ApiParam(name = "cycle", example = "20210704", required = true, value = "Numeric type") @PathParam("cycle") String cycle)
            throws IOException, ParseException {
        ResponseInfoNotifyStatus responseInfoNotifyStatus = new ResponseInfoNotifyStatus();
        InvoiceManager manager = null;
        try {
            this.validateParam.validateGetLogAnnotationData(subscriber, cycle);
        } catch (GenericException e) {
            responseInfoNotifyStatus.setCode("-1");
            responseInfoNotifyStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/notifyStatusDetail " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInfoNotifyStatus).build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            InfoNotifyStatusDTO dtoNotify = manager.getInfoNotifyStatus(subscriber, cycle);
            if (dtoNotify != null) {
                ResponseNotifyPrint rNotifyPrint = new ResponseNotifyPrint();
                ResponseNotifySmsEmail rNotifySmsEmail = new ResponseNotifySmsEmail();
                if ("1".equals(dtoNotify.getNotifyStatus())) {
                    String[] detailNotify = dtoNotify.getResponseNotifyStatus().split("-");
                    String[] accountBill = dtoNotify.getAccountBill().split("-");
                    String[] emails = accountBill[1].split(";");
                    String[] detailSmsEmail = detailNotify[0].split(",");
                    rNotifySmsEmail.setInfoBillMedium(accountBill[0]);
                    if ("1".equals(detailSmsEmail[0])) {
                        rNotifySmsEmail.setSendEmail(true);
                    }
                    if ("1".equals(detailSmsEmail[1])) {
                        rNotifySmsEmail.setSendSms(true);
                    }
                    rNotifySmsEmail.setErrorEmail(detailNotify[2]);
                    rNotifySmsEmail.setErrorSms(detailNotify[3]);
                    rNotifySmsEmail.setResponseServiceEmail(detailNotify[4]);
                    rNotifySmsEmail.setResponseServiceSms(detailNotify[5]);
                    rNotifySmsEmail.setEmailsAccountBill(emails);
                }
                if (!"0".equals(dtoNotify.getNotifyPrint())) {
                    rNotifyPrint.setSendNotify(true);
                    rNotifyPrint.setFileNameDTA(dtoNotify.getNameDta());
                    rNotifyPrint.setErrorNotifyPrint(dtoNotify.getErrorPrint());
                }
                responseInfoNotifyStatus.setResponseNotifyPrint(rNotifyPrint);
                responseInfoNotifyStatus.setResponseNotifySmsEmail(rNotifySmsEmail);
                responseInfoNotifyStatus.setCode("0");
                responseInfoNotifyStatus.setDescription("Operation successful.");
            } else {
                responseInfoNotifyStatus.setCode("100");
                responseInfoNotifyStatus.setDescription("No data found.");
            }
            return Response.ok(responseInfoNotifyStatus).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseInfoNotifyStatus.setCode("-1");
            responseInfoNotifyStatus.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInfoNotifyStatus).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    private TaskRequestType constructKannelRequest(final String msisdn, final String beginInit, final String beginEnd,
            final String dueDate, final String amount) {
        TaskRequestType request = new TaskRequestType();
        request.setTransactionId(UUID.randomUUID().toString());
        ParameterArray params = new ParameterArray();
        ParameterType param = new ParameterType();
        param.setName("FROM");
        param.setValue("FACTURA");
        params.getParameter().add(param);
        param = new ParameterType();
        param.setName("TO");
        param.setValue(msisdn);
        params.getParameter().add(param);
        param = new ParameterType();
        param.setName("MESSAGE");
        param.setValue("Tu factura postpago del " + beginInit + " al " + beginEnd + " se emitio por $. " + amount
                + ", vence el " + dueDate + ". Haz tu pago en b.tigo.com/py70biqybg o en puntos Tigo Money");
        params.getParameter().add(param);
        request.setParameters(params);
        return request;
    }

    private String clobToString(Clob data) {
        final StringBuilder sb = new StringBuilder();
        try {
            final Reader reader = data.getCharacterStream();
            final BufferedReader br = new BufferedReader(reader);
            int b;
            while (-1 != (b = br.read())) {
                sb.append((char) b);
            }
            br.close();
        } catch (SQLException e) {
            return e.toString();
        } catch (IOException e) {
            return e.toString();
        }
        return sb.toString();
    }

    private void sendPrint(List<InvoiceList> invoice, InvoiceManager manager, SFtpDriverPrint ftpDriver)
            throws FileNotFoundException, IOException, PersistenceException, ParseException,
            TransformerConfigurationException, JAXBException, Exception, TransformerConfigurationException,
            TransformerConfigurationException {
        ftpDriver.conection(sLInvoice.getParams().get("FTP_IP_PRINT"),
                Integer.valueOf(sLInvoice.getParams().get("FTP_PORT_PRINT")),
                sLInvoice.getParams().get("FTP_USER_PRINT"), sLInvoice.getParams().get("FTP_PASS_PRINT"));
        InvoiceUtils utilsInvoice = new InvoiceUtils();
        ListenerDistFilePrintDTO dtoDist = null;
        CreateNormalSp createSP = new CreateNormalSp();
        String[] nDocument = new String[2];
        String fileName = "";
        if (invoice.get(0).getBillingcycleid().substring(6, 8).contains("94")) {
            dtoDist = manager.ListenerDistExoPrintByIdProcess(invoice.get(0).getIdprocess());
            try (FileInputStream template = new FileInputStream("./properties/PrintInvoice/PlantillaIndiCoorp.DTA")) {
                nDocument = createSP.createSp(utilsInvoice.returnText(template, true),
                        utilsInvoice.getResultNormal(dtoDist.getXml()), dtoDist, true, sLInvoice.getParams(),
                        utilsInvoice);
                fileName = "SP" + dtoDist.getId() + ".DTA";
                ftpDriver.saveFileEcoFactura(nDocument[0].getBytes(), fileName, true,
                        invoice.get(0).getBillingcycleid(), dtoDist.getRouteId(), 1);
            }
        } else {
            dtoDist = manager.ListenerDistNormalPrintByIdProcess(invoice.get(0).getIdprocess());
            try (FileInputStream template = new FileInputStream("./properties/PrintInvoice/PlantillaIndiCoorp.DTA")) {
                nDocument = createSP.createSp(utilsInvoice.returnText(template, true),
                        utilsInvoice.getResultNormal(dtoDist.getXml()), dtoDist, false, sLInvoice.getParams(),
                        utilsInvoice);
                fileName = "SP" + dtoDist.getId() + ".DTA";
                ftpDriver.saveFileEcoFactura(nDocument[0].getBytes(), fileName, true,
                        invoice.get(0).getBillingcycleid(), dtoDist.getRouteId(), 1);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByAcctCode/{acctCode}")
    @Log(value = "Invoice", valueMethod = "/queryByAcctCode/{acctCode}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by custCode, table INVOICE_LIST db INVOICE_CONFIG", response = ResponseInvoiceList.class)
    public Response getAcctCode(
            @ApiParam(name = "acctCode", example = "9000253360", required = true, value = "acct code") @PathParam("acctCode") String acctCode) {
        InvoiceManager manager = null;
        List<InvoiceList> response = null;
        ResponseInvoiceList responseInvoiceList = new ResponseInvoiceList();
        try {
            try {
                this.validateParam.validateGetAcctCode(acctCode);
            } catch (GenericException e) {
                responseInvoiceList.setCode("-1");
                responseInvoiceList.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByAcctCode " + e.getMessage());
                return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json")
                        .build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getInvoiceAcctCode(acctCode);
            if (response.isEmpty()) {
                responseInvoiceList.setCode("100");
                responseInvoiceList.setDescription("No data found.");
                responseInvoiceList.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/queryByAcctCode " + acctCode);
            } else {
                for (InvoiceList list : response) {
                    if (list.getAccountInfo5() != null) {
                        if (list.getAccountInfo5().contains("Unificada")) {
                            list.setInvoiceType("Unificada");
                        } else {
                            list.setInvoiceType("Normal");
                        }
                    } else {
                        list.setInvoiceType("Normal");
                    }
                }

                responseInvoiceList.setCode("0");
                responseInvoiceList.setDescription("Operation successful.");
                responseInvoiceList.setResponse(response);
            }
            return Response.ok(responseInvoiceList).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseInvoiceList.setCode("-1");
            responseInvoiceList.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseInvoiceList).build();
        } finally {
            NewRelicImpl.addNewRelicGetAcctCode("queryByAcctCode", acctCode, responseInvoiceList);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Nuevos endpoint
    // TABLE LISTENER_PROCESS_FILE
    // Listo
    @GET
    @Trace(dispatcher = true)
    @Path("/getCycleValidation/{cycle}")
    @Log(value = "Invoice", valueMethod = "/getCycleValidation/{cycle}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by cycle, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get cycle validation by id, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response getCycleValidationFromListenerProcessFile(
            @ApiParam(name = "cycle", example = "20230805", required = true, value = "cycle") @PathParam("cycle") String cycle) {

        InvoiceManager manager = null;
        ResponsePostMethod responseRE = new ResponsePostMethod();

        try {
            try {
                this.validateParam.validateCycle(cycle);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getCycleValidation " + e.getMessage());
                return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            int response = manager.validateCycleFromListenerProcessFile(cycle);
            if (response != 0) {
                responseRE.setCode("1");
                responseRE.setDescription("The cycle is not in state 8.");
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getCycleValidation " + cycle);
            } else {

                responseRE.setCode("0");
                responseRE.setDescription("Operation successful.");
            }
            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("getCycleValidation", cycle, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/updateNotifyStatusByIdProcessFile/{id}")
    @Log(value = "Invoice", valueMethod = "/updateNotifyStatusByIdProcessFile/{id}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process update notify_status of -1 a 0 by id_process_file, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateNotifyStatusByIdProcessFileFromListenerDistFile(
            @ApiParam(name = "id", example = "2662", required = true, value = "Numeric type") @PathParam("id") String id)
            throws IOException {

        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            this.validateParam.validateIdProcessFileNotEmpty(id);

        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/test " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            int countNotify = manager.getInvoiceNotifyStatudByIdProcessFile(Long.parseLong(id));

            // Validamos si existe se actuaizo el dato o no
            if (countNotify == 0) {
                responsePostMethod.setCode("1");
                responsePostMethod.setDescription("Not data found of listener_dist_process by id_process_file");

            } else {

                manager.updateStatus(Long.parseLong(id));

                responsePostMethod.setCode("0");
                responsePostMethod.setDescription("Operation successful.");

            }
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("test", id, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/updateNotifyStatusAndStatusByIdProcessFile/{id}")
    @Log(value = "Invoice", valueMethod = "/updateNotifyStatusAndStatusByIdProcessFile/{id}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process update notify_status by id_process_file, table LISTENER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateNotifyStatusAndStatusByIdProcessFile(
            @ApiParam(name = "id", example = "2662", required = true, value = "Numeric type") @PathParam("id") String id)
            throws IOException {

        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            this.validateParam.validateIdProcessFileNotEmpty(id);

        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/test " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            int countNotify = manager.getInvoiceNotifyStatudByIdProcessFile(Long.parseLong(id));

            // Validamos si existe se actuaizo el dato o no
            if (countNotify == 0) {
                responsePostMethod.setCode("1");
                responsePostMethod.setDescription("Not data found of listener_dist_process by id_process_file");

            } else {

                manager.updateStatus(Long.parseLong(id));

                int result = manager.updatetInvoiceStatus(Long.parseLong(id));

                if (result == -1) {
                    responsePostMethod.setCode("1");
                    responsePostMethod.setDescription("The id not found.");

                } else {
                    responsePostMethod.setCode("0");
                    responsePostMethod.setDescription("Operation successful.");

                }

            }
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("test", id, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/updateStatusByIdProcessFile/{id}")
    @Log(value = "Invoice", valueMethod = "/updateStatusByIdProcessFile/{id}/status/{status}", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific cycle, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process update status by id, table LISTENER_PROCESS_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateStatusByIdProcessFileFromListnerProcessFile(
            @ApiParam(name = "id", example = "2662", required = true, value = "Numeric type") @PathParam("id") String id) {
        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            this.validateParam.validateIdProcessFileNotEmpty(id);
        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/test " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            int retorno = manager.updatetInvoiceStatus(Long.parseLong(id));

            if (retorno == -1) {
                responsePostMethod.setCode("1");
                responsePostMethod.setDescription("The id not found.");

            } else {
                responsePostMethod.setCode("0");
                responsePostMethod.setDescription("Operation successful.");

            }

            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("updateStatusByIdProcessFile", id, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Endpoint para los datos RE_PROCESS_FILE_NOTIFY
    // Listo
    @POST
    @Trace(dispatcher = true)
    @Path("/insertReProcessFileNotify")
    @Log(value = "Invoice", valueMethod = "/insertReProcessFileNotify", project = "InvoiceApis")
    @Consumes({MediaType.MULTIPART_FORM_DATA, MediaType.APPLICATION_JSON})
    @Produces({MediaType.MULTIPART_FORM_DATA, MediaType.APPLICATION_JSON})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for insert one, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process insert, table RE_PROCESS_FILE_NOTIFY db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response insertReProcessFileNotifyOnce(final ReProcessFileModel request, @QueryParam("cycle") String cycle,
            @QueryParam("processUser") String processUser, @QueryParam("fileName") String fileName) {
        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            this.validateParam.validateCycle(cycle);
            // this.validateParam.validateProcessUser(processUser);
            // this.validateParam.validateFileName(fileName);
        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/insertReProcessFileNotify " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            String data = "data:application/excel;base64," + request.getFileBase64();

            long retorno = manager.insertReProcessFileNotify(cycle, processUser, fileName, data);

            if (retorno == -1) {
                responsePostMethod.setCode("1");
                responsePostMethod.setDescription("The id not found.");

            } else {

                responsePostMethod.setCode(String.valueOf(retorno));
                responsePostMethod.setDescription("Operation successful.");
            }

            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("insertReProcessFileNotify", cycle, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }

    } // Final endpoint

    // Endpoitn RE_PROCESS_NOTIFY_DETAIL
    @POST
    @Trace(dispatcher = true)
    @Path("/insertReProcessNotifyDetail/{id}")
    @Log(value = "Invoice", valueMethod = "/insertReProcessNotifyDetail", project = "InvoiceApis")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for a specific id, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process insert by id, table RE_PROCESS_NOTIFY_DETAIL db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response insertSReProcessNotifyDetail(
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id,
            final ReProcessNotifyModel data) {
        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);
        } catch (GenericException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/insertReProcessNotifyDetail " + e.getMessage());
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        }

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            manager.insertReProcessNotifyDeatail(Long.parseLong(id), data);

            responsePostMethod.setCode("0");
            responsePostMethod.setDescription("Operation successful.");
            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("insertReProcessNotifyDetail", id, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getReProcessNotifyDetailById/{id}")
    @Log(value = "Invoice", valueMethod = "/getReProcessNotifyDetailById/{id}", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponseInvoiceList.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices by id, table RE_PROCESS_NOTIFY_DETAIL db INVOICE_CONFIG", response = ReProcessFileNotifyDetailResponse.class)
    public Response getReProcessNotifyDetail(
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id) {
        InvoiceManager manager = null;
        List<ReProcessNotifyDetailDTO> response = null;
        ReProcessFileNotifyDetailResponse responseRE = new ReProcessFileNotifyDetailResponse();
        try {
            try {
                this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getReProcessNotifyDetailById " + e.getMessage());
                return Response.ok(response).cacheControl(new CacheControl()).type("application/json").build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getReProcessNotifyDetailById(Long.parseLong(id));
            if (response == null) {
                responseRE.setCode("1");
                responseRE.setDescription("No data found.");
                // responseRE.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getReProcessNotifyDetailById " + id);
            } else {

                responseRE.setCode("0");
                responseRE.setDescription("Operation successful.");
                responseRE.setResponse(response);
            }
            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicGetNotifyDetail("getReProcessNotifyDetailById", id, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Listo
    @GET
    @Trace(dispatcher = true)
    @Path("/getReProcessNotifyAll")
    @Log(value = "Invoice", valueMethod = "/getReProcessNotifyAll", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ReProcessFileNotifyResponse.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices, table RE_PROCESS_FILE_NOTIFY db INVOICE_CONFIG", response = ReProcessFileNotifySinInvoiceResponse.class)
    public Response getAllReProcessNotify() {

        InvoiceManager manager = null;
        List<ReProcessFileNotifySinInvoiceDTO> response = null;
        ReProcessFileNotifySinInvoiceResponse responseRE = new ReProcessFileNotifySinInvoiceResponse();
        try {

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getAllReProcessFileNotifySinInvoice();
            if (response.isEmpty()) {
                responseRE.setCode("1");
                responseRE.setDescription("No data found.");
                responseRE.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getReProcessNotifyAll");
            } else {

                responseRE.setCode("0");
                responseRE.setDescription("Operation successful.");
                responseRE.setResponse(response);
            }
            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicGetReProcessFileNotifySinInvoice("getReProcessNotifyAll", "0", responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/validateReProcessNotifyDetail/{id}")
    @Log(value = "Invoice", valueMethod = "/validateReProcessNotifyDetail/{id}", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ReProcessFileNotifyDetailValidateResponse.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get invoices, table RE_PROCESS_FILE_NOTIFY db INVOICE_CONFIG", response = ReProcessFileNotifyDetailValidateResponse.class)
    public Response saveReProcessNotifyDetail(final ReProcessNotifyModel data,
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id) {

        InvoiceManager manager = null;
        ReProcessFileNotifyDetailValidateResponse responseRE = new ReProcessFileNotifyDetailValidateResponse();
        try {
            try {
                this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/validateReProcessNotifyDetail " + e.getMessage());
                return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
            }

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            List<ReProcessModel> data2 = manager.validateTramaReprocessNotifyDetail(Long.parseLong(id), data);

            responseRE.setCode("0");
            responseRE.setDescription("Operation successfull");
            responseRE.setResponse(data2);

            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicGetReProcessFileNotifyValidate("/validateReProcessNotifyDetail", id, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/processingNotifyAndUpdating/{id}/cycle/{cycle}")
    @Log(value = "Invoice", valueMethod = "/processingNotifyAndUpdating/{id}", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Update invoices, tables LISTENER_PROCESS_FILE AND LISTNER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateNotifyStatusAndStatus(final ReProcessFileNotifyDetailModel data,
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id,
            @ApiParam(name = "cycle", example = "1", required = true, value = "cycle") @PathParam("cycle") String cycle) {

        InvoiceManager manager = null;
        ResponsePostMethod responseRE = new ResponsePostMethod();
        try {
            try {
                this.validateParam.validateCycleFromReProcessNotifyDetail(cycle);
                this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/validateReProcessNotifyDetail " + e.getMessage());
                return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
            }

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            long retorno = manager.updateNotifyStatusAndStatusAll(Long.parseLong(id), cycle, data);

            if (retorno == 1) {
                responseRE.setCode("1");
                responseRE.setDescription("Operation fail");
            }

            if (retorno == 0 || retorno != 1) {
                // TODO
                responseRE.setCode(String.valueOf(retorno));
                responseRE.setDescription("Operation successfull");
            }

            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("/processingNotifyAndUpdating", cycle, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    // Working
    @POST
    @Trace(dispatcher = true)
    @Path("/processingNotifyAndUpdate/{id}/cycle/{cycle}")
    @Log(value = "Invoice", valueMethod = "/processingNotifyAndUpdate/{id}", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Update invoices, tables LISTENER_PROCESS_FILE AND LISTNER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateNotifyStatusAndStatusIn(final ReprocessFileNotifyUpdate data,
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id,
            @ApiParam(name = "cycle", example = "1", required = true, value = "cycle") @PathParam("cycle") String cycle) {

        InvoiceManager manager = null;
        ResponsePostMethod responseRE = new ResponsePostMethod();
        try {
            try {
                this.validateParam.validateCycleFromReProcessNotifyDetail(cycle);
                this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/processingNotifyAndUpdate " + e.getMessage());
                return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
            }

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            long retorno = manager.updateNotifyStatusAndStatusReprocessFile(Long.parseLong(id), cycle,
                    data.getPrimaryIdentities());

            responseRE.setCode(String.valueOf(retorno));
            responseRE.setDescription("Operation successfull");

            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("/processingNotifyAndUpdating", cycle, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/updateReProcessFileNotify/id/{id}")
    @Log(value = "Invoice", valueMethod = "/updateReProcessFileNotify/id/{id}", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Update invoices, tables LISTENER_PROCESS_FILE AND LISTNER_DIST_FILE db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateStatusReProcessFileNotify(
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id) {

        InvoiceManager manager = null;
        ResponsePostMethod responseRE = new ResponsePostMethod();
        try {
            try {
                this.validateParam.validateIdProcessFileFromReProcessNotifyDetail(id);

            } catch (GenericException e) {
                responseRE.setCode("-1");
                responseRE.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/updateReProcessFileNotify " + e.getMessage());
                return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
            }

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            manager.updateReProcessFileNotifyColumnStatusById(Long.parseLong(id));

            responseRE.setCode("0");
            responseRE.setDescription("Operation successfull");

            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("/updateReProcessFileNotify/id", id, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/insertReExclusionMassFile")
    @Log(value = "Invoice", valueMethod = "/insertReProcessFileNotify", project = "InvoiceApis")
    @Consumes({MediaType.MULTIPART_FORM_DATA, MediaType.APPLICATION_JSON})
    @Produces({MediaType.MULTIPART_FORM_DATA, MediaType.APPLICATION_JSON})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Process a specific invoice for insert one, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Process insert, table RE_PROCESS_FILE_NOTIFY db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response insertReProcessFileNotifyOnce(final ReExclusionMassiveFileModel request,
            @QueryParam("processUser") String processUser, @QueryParam("fileName") String fileName) {
        ResponsePostMethod responsePostMethod = new ResponsePostMethod();
        InvoiceManager manager = null;

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            String data = "data:application/excel;base64," + request.getFileBase64();

            long retorno = manager.insertReExclusionMassiveFile(processUser, fileName, data);

            if (retorno == -1) {
                responsePostMethod.setCode("1");
                responsePostMethod.setDescription("The id not found.");

            } else {

                responsePostMethod.setCode(String.valueOf(retorno));
                responsePostMethod.setDescription("Operation successful.");
            }

            return Response.ok(responsePostMethod).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responsePostMethod.setCode("-1");
            responsePostMethod.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responsePostMethod).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("insertReProcessFileNotify", fileName, responsePostMethod);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }

    } // Final endpoint

    @GET
    @Trace(dispatcher = true)
    @Path("/updateReportById/{id}")
    @Log(value = "Invoice", valueMethod = "/updateReportById/{id}", project = "InvoiceApis")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses({
        @ApiResponse(code = 200, message = "Invoices by custCode, completed successfully", response = ResponsePostMethod.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Update invoices, tables INVOICE_PROCESS_PRINT db INVOICE_CONFIG", response = ResponsePostMethod.class)
    public Response updateReportById(
            @ApiParam(name = "id", example = "1", required = true, value = "id") @PathParam("id") String id) {

        InvoiceManager manager = null;
        ResponsePostMethod responseRE = new ResponsePostMethod();
        try {

            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");

            long retorno = manager.updateReportById(id);

            responseRE.setCode(String.valueOf(retorno));
            responseRE.setDescription(retorno == 0 ? "Operation successfull" : "Not data found");

            return Response.ok(responseRE).cacheControl(new CacheControl()).type("application/json").build();
        } catch (PersistenceException e) {
            responseRE.setCode("-1");
            responseRE.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseRE).build();
        } finally {
            NewRelicImpl.addNewRelicReProcessInvoice("/updateReportById/{id}", id, responseRE);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getCycles")
    @Log(value = "Invoice", valueMethod = "/getCycles/", project = "InvoiceApis")
    @Produces({"application/json"})
    @ApiResponses({
        @ApiResponse(code = 200, message = "Get all processed files completed successfully", response = ResponseCyclesListenerProcess.class)
        ,
			@ApiResponse(code = 400, message = "Bad request")
        , @ApiResponse(code = 401, message = "Unauthorized")
        ,
			@ApiResponse(code = 404, message = "Not Found")
        ,
			@ApiResponse(code = 500, message = "Internal server error")})
    @ApiOperation(value = "Get all cycles, table LISTENER_PROCESS_FILE AND LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG", response = ResponseCyclesListenerProcess.class)
    public Response getCycles() {
        InvoiceManager manager = null;
        List<CyclesListenerProcessFileDTO> response = null;
        ResponseCyclesListenerProcess responseListenerProcess = new ResponseCyclesListenerProcess();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
            response = manager.getCycles();
            if (response.isEmpty()) {
                responseListenerProcess.setCode("100");
                responseListenerProcess.setDescription("No data found.");
                responseListenerProcess.setCycleListenerProcessFile(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceApi/getListenerProcessFile No data found.");
            } else {
                responseListenerProcess.setCode("0");
                responseListenerProcess.setDescription("Operation successful.");
                responseListenerProcess.setCycleListenerProcessFile(response);
            }
            return Response.ok(responseListenerProcess).cacheControl(new CacheControl()).type("application/json")
                    .build();
        } catch (PersistenceException e) {
            responseListenerProcess.setCode("-1");
            responseListenerProcess.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError((Throwable) e);
            LOGGER.error("Error ocurred in data base");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl())
                    .type("application/json").entity(responseListenerProcess).build();
        } finally {
            NewRelicImpl.addNewRelicGetCycleListenerProcessFile("getCycles", responseListenerProcess);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("InvoiceConstantListener.MESSAGE_CLOSE_DB");
                }
            }
        }
    }

}
