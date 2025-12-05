package hn.com.tigo.invoice;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.GeneralResponseProforma;
import hn.com.tigo.invoice.dto.GruposResumeDTO;
import hn.com.tigo.invoice.dto.InvoiceListResume;
import hn.com.tigo.invoice.dto.InvoiceListResumeAccountsDTO;
import hn.com.tigo.invoice.dto.InvoiceStats;
import hn.com.tigo.invoice.dto.ListGroupFilesPrintDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.NotifyEmailResumeModel;
import hn.com.tigo.invoice.dto.RequestProforma;
import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.invoice.service.EmailServiceProvider;
import hn.com.tigo.invoice.utils.InvoiceSwaggerConstant;
import hn.com.tigo.invoice.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.resources.emailservice.AttachmentsDTO;
import hn.com.tigo.resources.emailservice.SentDTO;
import hn.com.tigo.resources.emailservice.AttachmentDto;
import hn.com.tigo.resources.emailservice.ToDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import hn.com.tigo.invoice.dto.UpdateProcessFileResumeDTO;
import hn.com.tigo.invoice.swaggerResponses.ResponseEmailsResumeProf;
import hn.com.tigo.invoice.swaggerResponses.ResponseGruposResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseListGroupFilesPrint;
import hn.com.tigo.invoice.swaggerResponses.ResponseListenerProcessFileResume;
import hn.com.tigo.invoice.swaggerResponses.ResponsePost;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsByCycleResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsFtpByCycleResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsResume;
import hn.com.tigo.invoice.utils.SingletonInvoiceLocal;
import hn.com.tigo.tool.annotations.api.Log;
import java.net.MalformedURLException;
import java.util.List;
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
@Api(value = "InvoiceResumeApis", produces = MediaType.APPLICATION_JSON, description = "InvoiceResumeApis api configuration")
public class InvoiceResumeApis {

    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceResumeApis.class);
    private final ValidateParam validateParam;
    
    @EJB
    SingletonInvoiceLocal sLInvoice;

    public InvoiceResumeApis() {
        validateParam = new ValidateParam();
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryBySubscriberResume/{type}/{subscriber}/{current}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/queryBySubscriberResume/{type}/{subscriber}/{current}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.QUERY_BY_SUBS_200, response = InvoiceListResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.QUERY_BY_SUBS_VALUE, response = InvoiceListResume.class)
    public Response getBySubscriberResume(@ApiParam(name = InvoiceSwaggerConstant.TYPE, required = true,example = "1",allowableValues ="0,1",value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.TYPE) int type, @ApiParam(name = InvoiceSwaggerConstant.SUBSCRIBER, required = true,example = "95964649", value = InvoiceSwaggerConstant.VALID_NUMERIC_RES_PROF) @PathParam(InvoiceSwaggerConstant.SUBSCRIBER) String subscriber, @ApiParam(name = InvoiceSwaggerConstant.CURRENT, required = true,example = "1", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.CURRENT) String current) {
        /**
         * SELECT en tabla INVOICE_LIST_RESUME
         *
         * @param type
         * @param subscriber
         * @param current
         */
        InvoiceManager manager = null;
        List<InvoiceListResume> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetBySubscriber(subscriber, current);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/queryBySubscriberResume " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            if ("0".equalsIgnoreCase(current) || "1".equalsIgnoreCase(current)) {
                ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
                response = manager.getInvoiceResumeSubscriber(type, String.valueOf(subscriber), current);
                if (response.isEmpty()) {
                    generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                    generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                    generalResponse.setResponse(response);
                    NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/queryBySubscriberResume  " + subscriber+InvoiceConstantListener.PLECA+current);
                } else {
                    generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                    generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                    generalResponse.setResponse(response);
                }
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.CURRENT_INVALID);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/queryBySubscriberResume " + subscriber+InvoiceConstantListener.PLECA+current);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (NumberFormatException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.INVALID_FORMAT_NUMBER);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelic("queryBySubscriberResume", String.valueOf(type), subscriber, current, generalResponse);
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
    @Path("/queryByCustCodeResume/{type}/{custCode}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/queryByCustCodeResume/{type}/{custCode}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.QUERY_BY_CUSTCODE_200, response = InvoiceListResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.QUERY_BY_CUSTCODE_VALUE, response = InvoiceListResume.class)
    public Response getCustCodeResume(@ApiParam(name = InvoiceSwaggerConstant.TYPE, required = true,example = "1",allowableValues ="0,1", value = InvoiceSwaggerConstant.VALID_NUMERIC_RES_PROF) @PathParam(InvoiceSwaggerConstant.TYPE) int type, @ApiParam(name = InvoiceSwaggerConstant.CUSTCODE, required = true,example = "08011990152544NIHN", value = InvoiceSwaggerConstant.FORMAT_CUSTCODE) @PathParam(InvoiceSwaggerConstant.CUSTCODE) String custCode) {
        /**
         * SELECT en tabla INVOICE_LIST_RESUME
         *
         * @param type
         * @param custCode
         */
        InvoiceManager manager = null;
        List<InvoiceListResume> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetCustCode(custCode);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/queryByCustCodeResume " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getInvoiceCustCodeResume(type, custCode);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/queryByCustCodeResume " + type+InvoiceConstantListener.PLECA+custCode);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponse(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicByCustCodeResume("queryByCustCodeResume", String.valueOf(type), custCode, generalResponse);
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
    @Path("/getInvoiceB64PDFResume/{uuid}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getInvoiceB64PDFResume/{uuid}",project="InvoiceResumeApis")
    @Produces(MediaType.TEXT_PLAIN)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_INVOICE_PDF_UUID_200, response = String.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_INVOICE_PDF_UUID_VALUE, response = String.class)
    public Response getpdfByUUIDResume(@ApiParam(name = InvoiceSwaggerConstant.UUID, required = true,example = "4dce908a-ba3a-4f23-b459-e4750f91e054", value = InvoiceSwaggerConstant.FORMAT_UUID) @PathParam(InvoiceSwaggerConstant.UUID) String uuid) {
        /**
         * SELECT en tabla INVOICE_LIST_RESUME
         *
         * @param uuid
         */
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        try {
            try {
                validateParam.validateGetpdfByUUID(uuid);
            } catch (GenericException e) {
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getInvoiceB64PDFResume " + e.getMessage());
                return Response.ok(e.getMessage()).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            invoiceBase64 = manager.getInvoiceB64Resume(uuid);
            if (invoiceBase64 == null) {
                invoiceBase64 = InvoiceConstantListener.INVOICE_NOT_FOUND;
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getInvoiceB64PDFResume " + uuid);
            }
            return Response.ok(invoiceBase64).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(invoiceBase64).build();
        } catch (Exception e) {
            invoiceBase64 = e.getMessage();
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(invoiceBase64).build();
        } finally {
            NewRelicImpl.addNewRelicB64PDFResume("getInvoiceB64PDFResume", uuid, invoiceBase64);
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
    @Path("notifyResume/")
    @Log(value = Constants.DATASOURCE, valueMethod = "/notifyResume/",project="InvoiceResumeApis")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.NOTIFY_RESUMEN_200, response = ResponsePost.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.NOTIFY_RESUMEN, response = ResponsePost.class)
    public Response notify(final NotifyEmailResumeModel request) {
        InvoiceManager manager = null;
        String invoiceBase64 = null;
        final ResponsePost genericPostResponse = new ResponsePost();
        EmailServiceProvider serviceEmail = null;
        SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_YYYMMDD);
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            invoiceBase64 = manager.getInvoiceB64Resume(request.getUuidResume());
            if (invoiceBase64 == null) {
                genericPostResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                genericPostResponse.setDescription(InvoiceConstantListener.INVOICE_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/notifyResume " + request.getUuidResume());
            } else {
                if (request.getEmails() != null || !"".equalsIgnoreCase(request.getEmails())) {
                    String title = InvoiceConstantListener.LABEL_INVOICE_PROFORMA;

                    if (request.isResume()) {
                        title = InvoiceConstantListener.LABEL_INVOICE_RESUMEN;
                    }
                    String archivo = title + InvoiceConstantListener.EXTENSION_PDF;
                    if (!"".equalsIgnoreCase(request.getPeriodoFacturado())) {
                        archivo = request.getPeriodoFacturado() + InvoiceConstantListener.EXTENSION_PDF;
                    }
                    serviceEmail = new EmailServiceProvider(sLInvoice.getParams().get("EMAIL_SERVICE_PROVIDER"));
                    SentDTO sendTo = new SentDTO();
                    String[] emails = request.getEmails().split(",");
                    for (String ml : emails) {
                        ToDto email = new ToDto();
                        email.setTo(ml);
                        sendTo.getSend().add(email);
                    }
                    AttachmentsDTO attachments = new AttachmentsDTO();
                    AttachmentDto file = new AttachmentDto();
                    file.setAttachContent(invoiceBase64.replace(InvoiceConstantListener.MIME_TYPE_PDF, ""));
                    file.setAttachName(archivo);
                    file.setMimeType(InvoiceConstantListener.MYME_TYPE_PDF2);
                    attachments.getAttachments().add(file);
                    serviceEmail.sendMessage(InvoiceConstantListener.EMAIL_CHAR_EMOJI+ title + df.format(Calendar.getInstance().getTime()), sendTo, "",
                            title, title + InvoiceConstantListener.LABEL_FILE + archivo, attachments);
                    genericPostResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                    genericPostResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                }

            }

            return Response.ok(genericPostResponse).build();
        } catch (PersistenceException | MalformedURLException e) {
            genericPostResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            genericPostResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(genericPostResponse).build();
        } finally {
            NewRelicImpl.addNewRelicNotifyResume("notifyResume", request, genericPostResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.QUERYERROR + e.getMessage());
                }
            }
        }
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/updateListProcessFileResume")
    @Log(value = Constants.DATASOURCE, valueMethod = "/updateListProcessFileResume/",project="InvoiceResumeApis")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_200, response = ResponsePost.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.UPDATE_LISTENER_PROCESS_VALUE, response = ResponsePost.class)
    public Response updateListProcessFileResume(final UpdateProcessFileResumeDTO request) {
        /**
         * UPDATE en tabla LISTENER_PROCESS_FILE_RESUMEN
         *
         * @param id
         * @param status
         */
        InvoiceManager manager = null;
        final ResponsePost genericPostResponse = new ResponsePost();
        try {
            try {
                validateParam.validateUpdateListProcessFile(Long.toString(request.getId()), Long.toString(request.getStatus()));
            } catch (GenericException e) {
                genericPostResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                genericPostResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/updateListProcessFileResume " + e.getMessage());
                return Response.ok(genericPostResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            manager.updateListProcessFileResume(request);
            genericPostResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            genericPostResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            return Response.ok(genericPostResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            genericPostResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            genericPostResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(genericPostResponse).build();
        } finally {
            NewRelicImpl.addNewRelicUpdateFileResume("updateListProcessFileResume", request, genericPostResponse);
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
    @Path("/getEmailsResumeProf/{id}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getEmailsResumeProf/{id}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_EMAILS_RESUME_200, response = ResponseEmailsResumeProf.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_EMAILS_RESUME_VALUE, response = ResponseEmailsResumeProf.class)
    public Response getEmailsResumeProf(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "9000245325", value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID) String id){
        /**
         * SELECT en tabla ACCOUNT_BILL
         * 
         * @param id
        */
        InvoiceManager manager=null;
        final ResponseEmailsResumeProf response = new ResponseEmailsResumeProf();
        try{
            try {
                validateParam.validateGetByNoInvoicePDF(id);
            } catch (GenericException e) {
                response.setCode(InvoiceConstantListener.CODE_ERROR);
                response.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getEmailsResumeProf " + e.getMessage());
                return Response.ok(response).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            
            AccountBillDTO responseAccountBill = manager.selectByIdIntegration(id);
            
            if (responseAccountBill == null) {
                response.setCode(InvoiceConstantListener.CODE_NO_DATA);
                response.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getEmailsResumeProf " + id);
            }else{
                response.setCode(InvoiceConstantListener.CODE_EXITO);
                response.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                response.setEmailsResumen(null);
                if(responseAccountBill.getEmail()!=null){
                    String[] emails = responseAccountBill.getEmail().split(";");
                    response.setEmailsResumen(emails);
                }
            }       
        return Response.ok(response).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            response.setCode(InvoiceConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(response).build();
        }
        finally {
            NewRelicImpl.addNewRelicEmailsResumeProf("getEmailsResumeProf", id, response);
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
    @Path("/getListenerProcessFileResume/")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getListenerProcessFileResume/",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcessFileResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcessFileResume.class)
    public Response getListenerProcessResume() {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
        InvoiceManager manager = null;
        List<ListenerProcessFileResumeDTO> response = null;
        final ResponseListenerProcessFileResume responseListenerProcessFileResume = new ResponseListenerProcessFileResume();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.ListenerProcessFileResume(0);
            if (response.isEmpty()) {
                responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseListenerProcessFileResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseListenerProcessFileResume.setListenerDistFileResum(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getListenerProcessFileResume " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseListenerProcessFileResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseListenerProcessFileResume.setListenerDistFileResum(response);
            }
            return Response.ok(responseListenerProcessFileResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseListenerProcessFileResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseListenerProcessFileResume).build();
        } finally {
            NewRelicImpl.addNewRelicListenerProcessFileResume("getListenerProcessFileResume", responseListenerProcessFileResume);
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
    @Path("/getStatsByCycleFtpResume/{cycle}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getStatsByCycleFtpResume/{cycle}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.STATS_CYCLE_FTP_200, response = ResponseStatsFtpByCycleResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.STATS_CYCLE_FTP_VALUE, response = ResponseStatsFtpByCycleResume.class)
    public Response getStatsByCycleFtpResume(@ApiParam(name = InvoiceSwaggerConstant.CYCLE, required = true,example = "2530", value = InvoiceSwaggerConstant.FORMAT_PERIODO) @PathParam(InvoiceSwaggerConstant.CYCLE) String cycle) {
        /**
         * SELECT en tabla LOG_INVOICE_PROCESS_RESUME
         *
         * @param cycle
         */
        InvoiceManager manager = null;
        List<CycleStatsFtpDTO> response = null;
        final ResponseStatsFtpByCycleResume responseStatsFtpByCycleResume = new ResponseStatsFtpByCycleResume();
        try {
            try {
                validateParam.validateGetStatsByCycleFtp(cycle);
            } catch (GenericException e) {
                responseStatsFtpByCycleResume.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatsFtpByCycleResume.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getStatsByCycleFtpResume " + e.getMessage());
                return Response.ok(responseStatsFtpByCycleResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getStatsByCycleFtpResume(cycle);
            if (response.isEmpty()) {
                responseStatsFtpByCycleResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsFtpByCycleResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsFtpByCycleResume.setResponseStatsFtp(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getStatsByCycleFtpResume " + cycle);
            } else {
                responseStatsFtpByCycleResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseStatsFtpByCycleResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseStatsFtpByCycleResume.setResponseStatsFtp(response);
            }
            return Response.ok(responseStatsFtpByCycleResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsFtpByCycleResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsFtpByCycleResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsFtpByCycleResume).build();
        } finally {
            NewRelicImpl.addNewRelicStatsByCycle("getStatsByCycleFtpResume", cycle, responseStatsFtpByCycleResume);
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
    @Path("/getAllStatsResume/")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getAllStatsResume/",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_STATS_200, response = ResponseStatsResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE, response = ResponseStatsResume.class)
    public Response getAllStatsResume() {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUME y LISTENER_DIST_FILE_RESUME
        */
        InvoiceManager manager = null;
        List<AllStatsDTO> response = null;
        final ResponseStatsResume responseStatsResume = new ResponseStatsResume();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAllStatsResume();
            if (response.isEmpty()) {
                responseStatsResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsResume.setResponseAllStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getAllStatsResume " + InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseStatsResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseStatsResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseStatsResume.setResponseAllStats(response);
            }
            return Response.ok(responseStatsResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsResume).build();
        } finally {
            NewRelicImpl.addNewRelicAllStatsResume("getAllStatsResume", responseStatsResume);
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
    @Path("/getStatsByCycleResume/{id}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getStatsByCycleResume/{id}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.STATS_BY_CYCLE_200, response = ResponseStatsByCycleResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.STATS_BY_CYCLE_VALUE, response = ResponseStatsByCycleResume.class)
    public Response getStatsByCycleResume(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "2530", value = InvoiceSwaggerConstant.FORMAT_ID) @PathParam(InvoiceSwaggerConstant.ID) String id) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUME
         *
         * @param cycle
         */
        InvoiceManager manager = null;
        List<InvoiceStats> response = null;
        final ResponseStatsByCycleResume responseStatsByCycleResume = new ResponseStatsByCycleResume();
        try {
            try {
                validateParam.validateGetStatsByCycle(id);
            } catch (GenericException e) {
                responseStatsByCycleResume.setCode(InvoiceConstantListener.CODE_ERROR);
                responseStatsByCycleResume.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getStatsByCycleResume " + e.getMessage());
                return Response.ok(responseStatsByCycleResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getStatsCycleResume(id);
            if (response.isEmpty()) {
                responseStatsByCycleResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsByCycleResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsByCycleResume.setResponseStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getStatsByCycleResume " +id);
            }else {
                responseStatsByCycleResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseStatsByCycleResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseStatsByCycleResume.setResponseStats(response);
            }
            return Response.ok(responseStatsByCycleResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsByCycleResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsByCycleResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsByCycleResume).build();
        } finally {
            NewRelicImpl.addNewRelicStatsByCycleResume("getStatsByCycleResume", id, responseStatsByCycleResume);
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
    @Path("/lastStatsResumeCycles/")
    @Log(value = Constants.DATASOURCE, valueMethod = "/lastStatsResumeCycles/",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_STATS_200, response = ResponseStatsResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE, response = ResponseStatsResume.class)
    public Response lastStatsResumeCycles() {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUME y LISTENER_DIST_FILE_RESUME
        */
        InvoiceManager manager = null;
        List<AllStatsDTO> response = null;
        final ResponseStatsResume responseStatsResume = new ResponseStatsResume();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.lastStatsResumeCycles();
            if (response.isEmpty()) {
                responseStatsResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseStatsResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseStatsResume.setResponseAllStats(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/lastStatsResumeCycles " +InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseStatsResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseStatsResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseStatsResume.setResponseAllStats(response);
            }
            return Response.ok(responseStatsResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseStatsResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseStatsResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseStatsResume).build();
        } finally {
            if (manager != null) {
                NewRelicImpl.addNewRelicStatsResumeCycles("lastStatsResumeCycles", responseStatsResume);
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
    @Path("/cuentasProforma")
    @Log(value = Constants.DATASOURCE, valueMethod = "/cuentasProforma/",project="InvoiceResumeApis")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ADD_NEW_CYCLE_200, response = GeneralResponseProforma.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.CUENTAS_PROFORMA_VALUE, response = GeneralResponseProforma.class)
    public Response cuentasProforma(final RequestProforma request) {
        /**
         * INSERT en tabla LOG_INVOICE_PROCESS
         *
         * @param path
         * @param cycle
         * @param company
         * @param processDate
         */
        InvoiceManager manager = null;
        final GeneralResponseProforma generalResponse = new GeneralResponseProforma();
        try {
            try {
                validateParam.validateCuentasProforma(request.getDocumentNumber(), request.getBillCycleInvoice());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/cuentasProforma " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            
           List<InvoiceListResumeAccountsDTO> dto=manager.getCuentasProforma(request.getDocumentNumber(), request.getBillCycleInvoice());
            
            
            if (dto.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/cuentasProforma " +request.getDocumentNumber()+InvoiceConstantListener.PLECA+request.getBillCycleInvoice());
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setCustomerName(dto.get(0).getCustomerName());
                generalResponse.setTotalAmount(dto.get(0).getTotalAmount());
                generalResponse.setIssueDate(dto.get(0).getIssueDate());
                String[] accounts = dto.get(0).getAccounts().split(",");
                generalResponse.setAccounts(accounts);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicCuentasProforma("cuentasProforma", request, generalResponse);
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
    @Path("/getGruoupsByCycle/{id}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getGruoupsByCycle/{id}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_STATS_200, response = ResponseGruposResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE, response = ResponseGruposResume.class)
    public Response getGruoupsByCycle(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_ID) @PathParam(InvoiceSwaggerConstant.ID) String id){
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUME y LISTENER_DIST_FILE_RESUME
        */
        InvoiceManager manager = null;
        List<GruposResumeDTO> response = null;
        final ResponseGruposResume responseGruposResume = new ResponseGruposResume();
        try {
            try {
                validateParam.validateGetGruoupsByCycle(id);
            } catch (GenericException e) {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_ERROR);
                responseGruposResume.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getGruoupsByCycle " + e.getMessage());
                return Response.ok(responseGruposResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getGruoupsByCycle(id,new String());
            if (response.isEmpty()) {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseGruposResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseGruposResume.setGrupos(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getGruoupsByCycle " +id);
            } else {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseGruposResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseGruposResume.setGrupos(response);
            }
            return Response.ok(responseGruposResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseGruposResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseGruposResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseGruposResume).build();
        } finally {
            NewRelicImpl.addNewRelicGruoupsByCycle("getGruoupsByCycle", id, responseGruposResume);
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
    @Path("/getGruoupsByCycleAndCLient/{id}/{acctCode}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getGruoupsByCycleAndCLient/{id}/{acctCode}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ALL_STATS_200, response = ResponseGruposResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_STATS_VALUE, response = ResponseGruposResume.class)
    public Response getGruoupsByCycleAndCLient(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_ID) @PathParam(InvoiceSwaggerConstant.ID) String id,@ApiParam(name = InvoiceSwaggerConstant.ACCT_CODE,example="9000245068", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ACCT_CODE) String acctCode){
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUME y LISTENER_DIST_FILE_RESUME
        */
        InvoiceManager manager = null;
        List<GruposResumeDTO> response = null;
        final ResponseGruposResume responseGruposResume = new ResponseGruposResume();
        try {
            try {
                validateParam.validateGetGruoupsByCycleAndCLient(id, acctCode);
            } catch (GenericException e) {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_ERROR);
                responseGruposResume.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getGruoupsByCycleAndCLient " + e.getMessage());
                return Response.ok(responseGruposResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getGruoupsByCycle(id,acctCode);
            if (response.isEmpty()) {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseGruposResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseGruposResume.setGrupos(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getGruoupsByCycleAndCLient " +id+InvoiceConstantListener.PLECA+acctCode);
            } else {
                responseGruposResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseGruposResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseGruposResume.setGrupos(response);
            }
            return Response.ok(responseGruposResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseGruposResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseGruposResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseGruposResume).build();
        } finally {
            NewRelicImpl.addNewRelicGruoupsByCycle("getGruoupsByCycleAndCLient", id, acctCode, responseGruposResume);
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
    @Path("/getListenerProcessResumePrint/")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getListenerProcessResumePrint/",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListenerProcessFileResume.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListenerProcessFileResume.class)
    public Response getListenerProcessResumePrint() {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
        InvoiceManager manager = null;
        List<ListenerProcessFileResumeDTO> response = null;
        final ResponseListenerProcessFileResume responseListenerProcessFileResume = new ResponseListenerProcessFileResume();
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.ListenerProcessFileResumePrint();
            if (response.isEmpty()) {
                responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseListenerProcessFileResume.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseListenerProcessFileResume.setListenerDistFileResum(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getListenerProcessResumePrint " +InvoiceConstantListener.MESSAGE_NO_DATA);
            } else {
                responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_EXITO);
                responseListenerProcessFileResume.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseListenerProcessFileResume.setListenerDistFileResum(response);
            }
            return Response.ok(responseListenerProcessFileResume).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseListenerProcessFileResume.setCode(InvoiceConstantListener.CODE_ERROR);
            responseListenerProcessFileResume.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseListenerProcessFileResume).build();
        } finally {
            NewRelicImpl.addNewRelicProcessResumePrint("getListenerProcessResumePrint", responseListenerProcessFileResume);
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
    @Path("/getFilesPrintByGroup/{id}/{group}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getFilesPrintByGroup/{id}/{group}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListGroupFilesPrint.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListGroupFilesPrint.class)
    public Response getFilesPrintByGroup(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_ID) @PathParam(InvoiceSwaggerConstant.ID) String id,@ApiParam(name = InvoiceSwaggerConstant.GROUP, required = true,example = "PLAN 46 GPRS", value = InvoiceSwaggerConstant.VALID_STRING_GROUP) @PathParam(InvoiceSwaggerConstant.GROUP) String group) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
        InvoiceManager manager = null;
        List<ListGroupFilesPrintDTO> response = null;
        final ResponseListGroupFilesPrint responseListGroupFilesPrint = new ResponseListGroupFilesPrint();
        try {
            try {
                validateParam.validateGetFilesPrintByGroup(id, group);
            } catch (GenericException e) {
                responseListGroupFilesPrint.setCode(InvoiceConstantListener.CODE_ERROR);
                responseListGroupFilesPrint.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getFilesPrintByGroup " + e.getMessage());
                return Response.ok(responseListGroupFilesPrint).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getFilesByGroupName(id,group);
            if (response.isEmpty()) {
                responseListGroupFilesPrint.setCode(InvoiceConstantListener.CODE_NO_DATA);
                responseListGroupFilesPrint.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                responseListGroupFilesPrint.setGroupsPrint(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getStatsByCycleFtpResume " + id+InvoiceConstantListener.PLECA+group);
            } else {
                responseListGroupFilesPrint.setCode(InvoiceConstantListener.CODE_EXITO);
                responseListGroupFilesPrint.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                responseListGroupFilesPrint.setGroupsPrint(response);
            }
            return Response.ok(responseListGroupFilesPrint).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            responseListGroupFilesPrint.setCode(InvoiceConstantListener.CODE_ERROR);
            responseListGroupFilesPrint.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(responseListGroupFilesPrint).build();
        } finally {
            NewRelicImpl.addNewRelicPrintByGroup("getFilesPrintByGroup", String.valueOf(id), group, responseListGroupFilesPrint);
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
    @Path("/getFilesPrintByAcctCodeGroup/{id}/{acctCode}/{group}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getFilesPrintByAcctCodeGroup/{id}/{acctCode}/{group}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListGroupFilesPrint.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListGroupFilesPrint.class)
    public Response getFilesPrintByAcctCodeGroup(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_IDENTIDAD) @PathParam(InvoiceSwaggerConstant.ID) String id,@ApiParam(name = InvoiceSwaggerConstant.ACCT_CODE,example="9000245068", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ACCT_CODE) String acctCode,@ApiParam(name = InvoiceSwaggerConstant.GROUP, required = true,example = "RESUMEN GLOBAL POR CUENTA DE SERVICIO", value = InvoiceSwaggerConstant.VALID_STRING_GROUP) @PathParam(InvoiceSwaggerConstant.GROUP) String group) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
       InvoiceManager manager = null;
        List<InvoiceListResume> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetFilesPrintByAcctCodeGroup(id,acctCode,group);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getFilesPrintByGroup " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getInvoiceResumeByAcctCode(id,acctCode,group);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/existClientInCycle " + id+InvoiceConstantListener.PLECA+acctCode+InvoiceConstantListener.PLECA+group);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponse(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (NumberFormatException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.INVALID_FORMAT_NUMBER);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicFilesPrintByAcctCodeGroup("getFilesPrintByGroup", String.valueOf(id), acctCode, group, generalResponse);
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
    @Path("/getLocalitiesByAcctCodeGroup/{id}/{acctCode}/{group}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/getLocalitiesByAcctCodeGroup/{id}/{acctCode}/{group}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListGroupFilesPrint.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListGroupFilesPrint.class)
    public Response getLocalitiesByAcctCodeGroup(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_IDENTIDAD) @PathParam(InvoiceSwaggerConstant.ID) String id,@ApiParam(name = InvoiceSwaggerConstant.ACCT_CODE,example="9000245068", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ACCT_CODE) String acctCode,@ApiParam(name = InvoiceSwaggerConstant.GROUP, required = true,example = "RESUMEN GLOBAL POR CUENTA DE SERVICIO", value = InvoiceSwaggerConstant.VALID_STRING_GROUP) @PathParam(InvoiceSwaggerConstant.GROUP) String group) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
       InvoiceManager manager = null;
        List<InvoiceListResume> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetFilesPrintByAcctCodeGroup(id,acctCode,group);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/getLocalitiesByAcctCodeGroup " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getLocalitiesResumeByAcctCode(id,acctCode,group);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/existClientInCycle " + id+InvoiceConstantListener.PLECA+acctCode+InvoiceConstantListener.PLECA+group);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponse(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (NumberFormatException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.INVALID_FORMAT_NUMBER);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicLocalitiesByAcct("getLocalitiesByAcctCodeGroup", String.valueOf(id), acctCode, group, generalResponse);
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
    @Path("/existClientInCycle/{id}/{acctCode}")
    @Log(value = Constants.DATASOURCE, valueMethod = "/existClientInCycle/{id}/{acctCode}",project="InvoiceResumeApis")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_200, response = ResponseListGroupFilesPrint.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LISTENER_PROCESS_FILE_VALUE, response = ResponseListGroupFilesPrint.class)
    public Response existClientInCycle(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true,example = "5053", value = InvoiceSwaggerConstant.FORMAT_IDENTIDAD) @PathParam(InvoiceSwaggerConstant.ID) String id,@ApiParam(name = InvoiceSwaggerConstant.ACCT_CODE,example="9000245068", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ACCT_CODE) String acctCode) {
        /**
         * SELECT en tabla LISTENER_PROCESS_FILE_RESUMEN
        */
       InvoiceManager manager = null;
        List<InvoiceListResume> response = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            try {
                validateParam.validateGetGruoupsByCycleAndCLient(id, acctCode);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/existClientInCycle " + e.getMessage());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            response = manager.getAcctCodeInCycle(id,acctCode);
            if (response.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                generalResponse.setResponse(response);
                NewRelicImpl.addNewRelicErrorMessage("InvoiceResumeApis/existClientInCycle " + id+InvoiceConstantListener.PLECA+acctCode);
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                generalResponse.setResponse(response);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (NumberFormatException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(InvoiceConstantListener.INVALID_FORMAT_NUMBER);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicClientInCycle("existClientInCycle", String.valueOf(id), acctCode, generalResponse);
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
