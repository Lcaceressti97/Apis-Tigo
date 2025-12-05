package hn.com.tigo.notes;

import com.google.gson.Gson;
import com.newrelic.api.agent.Trace;
import hn.com.tigo.core.notes.pdf.PdfNotes;
import hn.com.tigo.notes.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.notes.dto.AccountBillDTO;
import hn.com.tigo.notes.dto.GeneralResponseNotes;
import hn.com.tigo.notes.dto.InvoiceList;
import hn.com.tigo.notes.dto.NotasModel;
import hn.com.tigo.notes.manager.InvoiceManager;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.notes.dto.NotesByRanRequestDTO;
import hn.com.tigo.notes.service.DEIServiceProviderAddVoucher;
import hn.com.tigo.notes.service.DEIServiceProviderGetVoucher;
import hn.com.tigo.notes.swaggerResponses.ByIntegrationIdResponse;
import hn.com.tigo.notes.swaggerResponses.CreateNotesByRanResponses;
import hn.com.tigo.notes.swaggerResponses.NotesByRanResponses;
import hn.com.tigo.notes.utils.InvoiceSwaggerConstant;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import hn.com.tigo.notes.utils.ValidateParam;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.GenericException;
import javax.ejb.EJB;

/**
 * REST Web Service
 *
 * @author Leovijil
 */
@Path("notes")
@Api(value = "NotesApi", produces = MediaType.APPLICATION_JSON, description = "Notes api configuration")
public class NotesApis {

    @Context
    private UriInfo context;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(NotesApis.class);
    private final ValidateParam validateParam;

    @EJB
    SingletonInvoiceLocal sLInvoice;
    
    /**
     * Creates a new instance of GenericResource
     */
    public NotesApis() {
        validateParam = new ValidateParam();
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getNoteBase64/{uuid}")
    @Path("/getNoteBase64/{uuid}")
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
        @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_BASE64_NOTES_200, response = String.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    
    @ApiOperation(value = InvoiceSwaggerConstant.GET_BASE64_NOTES, response = String.class)
    
    public Response getNoteBase64(@ApiParam(name = InvoiceSwaggerConstant.UUID, required = true, value = "6f013d7c-169b-4993-a8f4-caa0fb7c42db") @PathParam(InvoiceSwaggerConstant.UUID) String uuid) {
        InvoiceManager manager = null;
        String base64Note = null;
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            NotasModel dto = manager.selectByNoteId(uuid);
            if (dto == null) {
                base64Note = InvoiceConstantListener.INVOICE_NOT_FOUND;
                NewRelicImpl.addNewRelicErrorMessage("NotesApis/getNoteBase64:  dto is null with value "+uuid);
            } else {
                base64Note = dto.getNoteB64();
            }
            return Response.ok(base64Note).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            base64Note = e.getMessage();
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(base64Note).build();
        } catch (Exception e) {
            base64Note = e.getMessage();
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(base64Note).build();
        } finally {
            NewRelicImpl.addNewRelic("getNoteBase64", uuid, base64Note);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getNotesByRan")
    @Path("/getNotesByRan")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LIST_NOTES_INTEGRATION_200, response = NotesByRanResponses.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LIST_NOTES_INTEGRATION, response = NotesByRanResponses.class)
    public Response getNotesByRan(final NotesByRanRequestDTO request) {
        InvoiceManager manager = null;
        List<NotasModel> responseNote = new ArrayList<NotasModel>();
        final NotesByRanResponses generalResponse = new NotesByRanResponses();
        final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DARE_FORMAT);
        try {
            try {
                validateParam.validateGetNotesByRan(request.getIntegrationId(), request.getTypeDocument(), request.getFechaInt(), request.getFechaEnd());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("NotesApi/getNotesByRan: " + e.getMessage() + " Values:" + request.getIntegrationId()+","+ request.getTypeDocument()+","+ request.getFechaInt()+","+ request.getFechaEnd());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).build();
            }
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            responseNote = manager.getNotesByRan(request.getIntegrationId(), request.getTypeDocument(), df.parse(request.getFechaInt() + InvoiceConstantListener.ZERO_HOUR), df.parse(request.getFechaEnd() + InvoiceConstantListener.HOUR_2359));
            if (responseNote.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("NotesApis/getNotesByRan:  responseNote is empty");
            } else {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                for (NotasModel notasModel : responseNote) {
                    generalResponse.setCuenta(notasModel.getIdAccount());
                    notasModel.setIdAccount(null);
                    notasModel.setNoteB64(null);
                    notasModel.setJson(null);
                }

                generalResponse.setResponseNotes(responseNote);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (ParseException ex) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(ex.getMessage());
            LOGGER.error(InvoiceConstantListener.FORMAT_DATE_INVALID);
            NewRelicImpl.addNewRelicError(ex);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicNotesByRan("getNotesByRan", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/createNotes")
    @Path("/createNotes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_LIST_NOTES_200, response = CreateNotesByRanResponses.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    
    @ApiOperation(value = InvoiceSwaggerConstant.CREATE_LIST_NOTES, response = CreateNotesByRanResponses.class)
    
    public Response createNotes(final NotasModel request) {
        InvoiceManager manager = null;
        final CreateNotesByRanResponses generalResponse = new CreateNotesByRanResponses();
        try {
            try {
                validateParam.validateCreateNotes(request.getName(), request.getBusinessName(), request.getTypeClient(), request.getCustcode(), request.getAddress(), request.getEmail(), request.getIdInvoice(), request.getDateTime(), request.getTypeDocument(), request.getReason(), request.getIntegrationId(), request.getCharge(), request.getTotalNoteLPS(), request.getTotalLetters(), request.getBranchOffice(), request.getAddressOffice());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("NotesApi/createNotes: " + e.getMessage() + " Values:" + request.getName()+","+ request.getBusinessName()+","+ request.getTypeClient()+","+ request.getCustcode()+","+ request.getAddress()+","+ request.getEmail()+","+ request.getIdInvoice()+","+ request.getDateTime()+","+ request.getTypeDocument()+","+ request.getReason()+","+ request.getIntegrationId()+","+ request.getCharge()+","+ request.getTotalNoteLPS()+","+ request.getTotalLetters()+","+ request.getBranchOffice()+","+ request.getAddressOffice());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).build();
            }
            final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_YYYMMDD);
            request.setCreated(df.parse(request.getDateTime()));
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            DEIServiceProviderAddVoucher service = new DEIServiceProviderAddVoucher(sLInvoice.getParams().get("ADD_VOUCHER"), sLInvoice.getParams());
            DEIServiceProviderGetVoucher serviceGet = new DEIServiceProviderGetVoucher(sLInvoice.getParams().get("GET_VOUCHER"), sLInvoice.getParams());
            InvoiceUtils utils = new InvoiceUtils();
            final PdfNotes pdf = new PdfNotes(utils,sLInvoice.getParams());

            request.setUuid(UUID.randomUUID().toString());
            AccountBillDTO accountBill = manager.selectByIdIntegration(request.getIntegrationId());
            if (accountBill != null) {
                request.setIdAccount(accountBill.getIdaccount());
            }
            if("1".equalsIgnoreCase(sLInvoice.getParams().get("SAVE_REQUEST_NOTES"))){
                request.setJson(new Gson().toJson(request));
            }else{
                request.setJson(null);
            }
            int typeDocument=Integer.parseInt(request.getIdType());

            SimpleDateFormat dfVoucher = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_YYYMMDD);
            Calendar voucherDate = Calendar.getInstance();
            voucherDate.setTime(dfVoucher.parse(request.getDateTime()));
            long responseService = service.addVoucher(request, typeDocument, request.getIntegrationId(), utils, request.getCaiClient(), request.getIdInvoice(), voucherDate);
            if (responseService > 0) {
                request.setgTotal(service.getgTotal());
                String responseGet = serviceGet.getVoucher(responseService, utils, request);
                final JSONObject responseGetObj = utils.getJsonResponse(responseGet);
                final JSONObject envResponse = responseGetObj.getJSONObject(InvoiceConstantListener.LABEL_ENVELOPE);
                final JSONObject soapResponse = envResponse.getJSONObject(InvoiceConstantListener.LABEL_BODY);
                final JSONObject vResponse = soapResponse.getJSONObject(InvoiceConstantListener.LABEL_VOUCHER_RESPONSE);
                final JSONObject internalResponse = vResponse.getJSONObject(InvoiceConstantListener.LABEL_INTERNAL);
                final JSONObject rangeResponse = internalResponse.getJSONObject(InvoiceConstantListener.LABEL_RANGE);
                
                request.setCorrelativeNote(internalResponse.get(InvoiceConstantListener.LABEL_NUMBER_DEI).toString());
                request.setCai(internalResponse.get(InvoiceConstantListener.LABEL_CAI).toString());
                request.setRangeInit(rangeResponse.get(InvoiceConstantListener.LABEL_RANGE_INIT).toString());
                request.setRangeEnd(rangeResponse.get(InvoiceConstantListener.LABEL_RANGE_END).toString());
                SimpleDateFormat dfDeadLine = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat dfnew = new SimpleDateFormat("dd/MM/yyyy");
                request.setDeadLine(dfnew.format(dfDeadLine.parse(internalResponse.get(InvoiceConstantListener.LABEL_DEADLINE).toString().replace("-06:00", ""))));
                request.setNoteB64(pdf.pdf(request));
                manager.insertNotes(request);
            }
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            generalResponse.setResponseNote(request.getUuid());
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (ParseException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.FORMAT_DATE_INVALID);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (JAXBException | TransformerConfigurationException | TransformerFactoryConfigurationError e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (Exception e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicCreateNotes("createNotes", request, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getByIntegrationId/{type}/{integrationId}/{dateInit}/{dateEnd}")
    @Path("/getByIntegrationId/{type}/{integrationId}/{dateInit}/{dateEnd}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_LIST_NOTES_200, response = ByIntegrationIdResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    
    @ApiOperation(value = InvoiceSwaggerConstant.GET_LIST_NOTES, response = ByIntegrationIdResponse.class)
    
    public Response getByIntegrationId(
        @ApiParam(name = InvoiceSwaggerConstant.TYPE, required = true,allowableValues = "billing, Debit Note,Credit Note,all", value ="Debit Note" ) 
        @PathParam(InvoiceSwaggerConstant.TYPE) String type, 
        @ApiParam(name = InvoiceSwaggerConstant.INTEGRATION_ID, required = true, value ="60106101882" ) 
        @PathParam(InvoiceSwaggerConstant.INTEGRATION_ID) String integrationId, 
        @ApiParam(name = InvoiceSwaggerConstant.DATE_INIT, required = true, value = "0200801") 
        @PathParam(InvoiceSwaggerConstant.DATE_INIT) String dateInit, 
        @ApiParam(name = InvoiceSwaggerConstant.DATE_END, required = true, value = "20200807") 
        @PathParam(InvoiceSwaggerConstant.DATE_END) String dateEnd) {
        /**
         * SELECT en tabla INVOICE_LIST
         *
         * @param type
         * @param acctCode
         * @param dateInit
         * @param dateEnd
         */
        InvoiceManager manager = null;
        List<InvoiceList> response = new ArrayList<InvoiceList>();
        List<NotasModel> responseNote = new ArrayList<NotasModel>();
        final ByIntegrationIdResponse generalResponse = new ByIntegrationIdResponse();
        final GeneralResponseNotes generalResponseNotes = new GeneralResponseNotes();
        final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DARE_FORMAT);
        try {
            try {
                validateParam.validateGetIntegrationId(type, integrationId, dateInit, dateEnd);
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("NotesApi/getByIntegrationId: " + e.getMessage() + " Values:" + type+","+ integrationId+","+ dateInit+","+ dateEnd);
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            if (df.parse(dateInit + InvoiceConstantListener.ZERO_HOUR).after(df.parse(dateEnd + InvoiceConstantListener.HOUR_2359))) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(InvoiceConstantListener.MAJOR_START_DATE);
            } else {
                int dias = (int) ((df.parse(dateEnd + InvoiceConstantListener.HOUR_2359).getTime() - df.parse(dateInit + InvoiceConstantListener.ZERO_HOUR).getTime()) / 86400000);
                if (dias > 180) {
                    generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                    generalResponse.setDescription(InvoiceConstantListener.LIMIT_DAYS);
                } else {
                    ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);

                    AccountBillDTO dtoAccount = manager.selectByIdIntegration(integrationId);
                    if (dtoAccount == null) {
                        generalResponseNotes.setCode(InvoiceConstantListener.CODE_ERROR);
                        generalResponseNotes.setDescription(InvoiceConstantListener.INVOICE_NOT_ACCOUNT_BILL);
                        NewRelicImpl.addNewRelicErrorMessage("NotesApi/getByIntegrationId: " + integrationId);
                        return Response.ok(generalResponseNotes).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
                    }
                    if (InvoiceSwaggerConstant.BILLING.equalsIgnoreCase(type)) {
                        response = manager.getInvoiceAcctCodeDate(type, dtoAccount.getIntegrationid(), df.parse(dateInit + InvoiceConstantListener.ZERO_HOUR), df.parse(dateEnd + InvoiceConstantListener.HOUR_2359));
                        if (response.isEmpty()) {
                            generalResponseNotes.setCode(InvoiceConstantListener.CODE_NO_DATA);
                            generalResponseNotes.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                            NewRelicImpl.addNewRelicErrorMessage("NotesApis/getByIntegrationId:  response is empty");
                        } else {
                            generalResponseNotes.setCode(InvoiceConstantListener.CODE_EXITO);
                            generalResponseNotes.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                            generalResponseNotes.setInvoiceList(response);
                        }
                    } else if(InvoiceSwaggerConstant.NC_LABEL.equalsIgnoreCase(type) || InvoiceSwaggerConstant.ND_LABEL.equalsIgnoreCase(type) || InvoiceSwaggerConstant.ALL_LABEL.equalsIgnoreCase(type)) {
                        responseNote = manager.getInvoiceCustCodeDateNote(type, integrationId, df.parse(dateInit + InvoiceConstantListener.ZERO_HOUR), df.parse(dateEnd + InvoiceConstantListener.HOUR_2359));
                        if (responseNote.isEmpty()) {
                            generalResponseNotes.setCode(InvoiceConstantListener.CODE_NO_DATA);
                            generalResponseNotes.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                            NewRelicImpl.addNewRelicErrorMessage("NotesApis/getByIntegrationId:  responseNote is empty");
                            generalResponseNotes.setResponse(responseNote);
                        } else {
                            for (NotasModel notasModel : responseNote) {
                                notasModel.setNoteB64(null);
                                notasModel.setJson(null);
                                notasModel.setPrimaryidentity(dtoAccount.getPhone());
                            }
                            generalResponseNotes.setCode(InvoiceConstantListener.CODE_EXITO);
                            generalResponseNotes.setDescription(InvoiceConstantListener.MESSAGE_SUCESS);
                            generalResponseNotes.setResponse(responseNote);
                        }
                    }else{
                        generalResponseNotes.setCode(InvoiceConstantListener.CODE_NO_DATA);
                        generalResponseNotes.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                    }
                }
            }
            return Response.ok(generalResponseNotes).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.MESSAGE_ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (ParseException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            LOGGER.error(InvoiceConstantListener.FORMAT_DATE_INVALID);
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (Exception ex) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(ex.getMessage());
            LOGGER.error(InvoiceConstantListener.PARAM_INVALID + ex.getMessage());
            NewRelicImpl.addNewRelicError(ex);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicByIntegrationId("getByIntegrationId", integrationId, type, generalResponse);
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
