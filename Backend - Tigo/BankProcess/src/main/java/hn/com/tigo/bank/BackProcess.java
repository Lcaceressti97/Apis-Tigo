
package hn.com.tigo.bank;

import com.google.gson.Gson;
import com.jcraft.jsch.SftpException;
import com.newrelic.api.agent.Trace;
import hn.com.tigo.bank.dto.BankExcluAutoPayDTO;
import hn.com.tigo.bank.dto.BankFileDetailDTO;
import hn.com.tigo.bank.dto.BankFileIncluExcluDTO;
import hn.com.tigo.bank.dto.BankFileWriteDTO;
import hn.com.tigo.bank.dto.BankFilesProcessDTO;
import hn.com.tigo.bank.dto.BankIncluAndExcluDTO;
import hn.com.tigo.bank.dto.BankPayTempDTO;
import hn.com.tigo.bank.dto.ConfigErrorDTO;
import hn.com.tigo.bank.dto.DeleteAccountDTO;
import hn.com.tigo.bank.dto.PendingFtpFileDTO;
import hn.com.tigo.bank.manager.BankManager;
import hn.com.tigo.bank.model.FilesResponse;
import hn.com.tigo.bank.dto.GeneralResponse;
import hn.com.tigo.bank.dto.LogIncluProcessDTO;
import hn.com.tigo.bank.dto.NotifyDADTO;
import hn.com.tigo.bank.model.BankDeleteModel;
import hn.com.tigo.bank.model.DeleteAllModel;
import hn.com.tigo.bank.model.DeleteListModel;
import hn.com.tigo.bank.model.QueryAutoPayRequest;
import hn.com.tigo.bank.model.QueryAutoPayResponse;
import hn.com.tigo.bank.model.QueryBankRequest;
import hn.com.tigo.bank.model.QueryBankResponse;
import hn.com.tigo.bank.model.SaveLogModel;
import hn.com.tigo.bank.model.SetNotifyAddressRequest;
import hn.com.tigo.bank.model.UpdateBankRequest;
import hn.com.tigo.bank.utils.BankConstantListener;
import hn.com.tigo.bank.utils.SFtpDriver;
import hn.com.tigo.bank.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Produces;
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
 * REST Web Service
 *
 * @author Leovijil
 */
@Path("backProcess")
@Api(value = "InvoiceApis", produces = MediaType.APPLICATION_JSON, description = "ApisDa configuration")
public class BackProcess {

    @Context
    private UriInfo context;
    
    private final ValidateParam validateParam;

    private static final Logger LOGGER = LoggerFactory.getLogger(BackProcess.class);

    /**
     * Creates a new instance of BackProcess
     */
    public BackProcess() {
        validateParam = new ValidateParam();
    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryByCycle/{cycle}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_QUERY_BY_CYCLE_VALUE, response = BackProcess.class)
    public Response getByUUID(@PathParam(BankConstantListener.CYCLE) String cycle) {
        BankManager manager = null;
        List<BankFileWriteDTO> dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            validateParam.validateGetByUUID(cycle);
        } catch (GenericException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryByCycle: " + e.getMessage() + "Values:" + cycle);
            return Response.status(Response.Status.BAD_REQUEST).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(response).build();
        }

        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            final HashMap<String, String> params = manager.listAllParam();
            dto = manager.selectById(cycle);
            if (dto == null) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_FILE_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryByCycle:  dto is null with value "+cycle);
            } else {
                List<BankFileWriteDTO> mapGeneral = new ArrayList<>();
                for (BankFileWriteDTO obj : dto) {
                    List<BankPayTempDTO> bankPayTempList = manager.selectByIdBakWrite(obj.getId());
                    HashMap<String, BankFileDetailDTO> mapDetail = new HashMap<>();
                    int count = 1;
                    long idBank = 0;
                    if (obj.getFileNamePay().contains(params.get("APIBANK_LABEL_CMT"))) idBank = 1000;
                    if (obj.getFileNamePay().contains(params.get("APIBANK_LABEL_FIC"))) idBank = 1001;
                    if(idBank != 0){
                        for(BankPayTempDTO bankPayTempObj : bankPayTempList){
                            String tramasConso = bankPayTempObj.getTramaConso();
                            String[] pay = tramasConso.split(params.get("APIBANK_TWO_POINTS"));
                            if(pay.length > 5){
                              BankFileDetailDTO detail = new BankFileDetailDTO();
                                detail.setId(obj.getId());
                                detail.setBankFileId(obj.getBankFileId());
                                detail.setCreated(obj.getCreated());
                                detail.setType(2);
                                detail.setCreditCard(bankPayTempObj.getDocumentNumber()); // ENCRIPTAR ENCRIPT(PAY[1])
                                detail.setCvv(pay[1]);
                                detail.setAmount(pay[3]);
                                detail.setTax(pay[4]);
                                detail.setTramaBank(bankPayTempObj.getTrama());
                                detail.setMsisdn(bankPayTempObj.getSuscriberid());
                                detail.setTrama(bankPayTempObj.getPaymentId()+"|"+tramasConso.replace(params.get("APIBANK_TWO_POINTS"), BankConstantListener.PLECA)+"|"+bankPayTempObj.getErrorBank());
                                detail.setPayId(bankPayTempObj.getPaymentId());
                                if (params.get("APIBANK_LABEL_OK").equalsIgnoreCase(bankPayTempObj.getErrorBank())) {
                                    detail.setStatusBank(params.get("APIBANK_LABEL_OK"));
                                } else if (params.get("APIBANK_NUMBER_10").equalsIgnoreCase(bankPayTempObj.getErrorBank())) {
                                    detail.setStatusBank(bankPayTempObj.getErrorBank());
                                    detail.setDescriptionBank(bankPayTempObj.getErrorBank());
                                } else {

                                    ConfigErrorDTO error = manager.getConfigError(idBank, bankPayTempObj.getErrorBank());
                                    if (error != null) {
                                        detail.setDescriptionBank(error.getDescription());
                                        detail.setStatusBank(bankPayTempObj.getErrorBank());
                                    }
                                }
                                mapDetail.put(pay[0] + pay[1] + bankPayTempObj.getSuscriberid() + count, detail);
                                count++;  
                            }
                        }
                        obj.setDetail(mapDetail);
                    }
                    
                    if (obj.getFileNamePay().contains(params.get("APIBANK_LABEL_CMT"))) {
                        if(obj.getUuidIncluExclu()!=null){
                            BankFileIncluExcluDTO fileIncluExclu = manager.selectByCreated(obj.getUuidIncluExclu());
                            if (fileIncluExclu != null) {
                                obj.setBase64IncluExclu(fileIncluExclu.getFilebase64());
                                obj.setFileNameIncluExclu(fileIncluExclu.getFilename());
                            }
                        }else{
                            obj.setBase64IncluExclu(null);
                            obj.setFileNameIncluExclu(null);
                        }
                    }
                    mapGeneral.add(obj);                
                }
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponse(mapGeneral);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } catch (Exception e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryByCycle("queryByCycle", response, cycle);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        Gson json = new Gson();
        return Response
                .status(200)
                .header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Headers", "origin, content-type, accept, authorization")
                .header("Access-Control-Allow-Credentials", "true")
                .header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD")
                .header("Access-Control-Max-Age", "1209600")
                .entity(json.toJson(response))
                .build();
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/queryAutoPay")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public QueryAutoPayResponse postQueryAutoPay(final QueryAutoPayRequest request) {
        BankManager manager = null;
        QueryAutoPayResponse response = new QueryAutoPayResponse();
        SFtpDriver ftpDriver = null;
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            final HashMap<String, String> params = manager.listAllParam();
            ftpDriver = new SFtpDriver();
            ftpDriver.conection(params.get("APIBANK_URL_FTP"), 22, params.get("APIBANK_USER_FTP"), params.get("APIBANK_PASS_FTP"));
            request.setPath(params.get("APIBANK_PATH_FTP"));
            String[] files = ftpDriver.fileName(request.getPath());
            List<FilesResponse> autoPayFiles = new ArrayList<>();
            for (String file : files) {
                String[] fl = file.split(params.get("APIBANK_UNDERSCORE_FILE"));
                if (fl.length > 1) {
                    if (fl[1].equals(request.getIdCycle())) {
                        FilesResponse fileResponse = new FilesResponse();
                        fileResponse.setFileName(file);
                        fileResponse.setPath(request.getPath());
                        autoPayFiles.add(fileResponse);
                    }
                }
            }
            response.setAutoPayFiles(autoPayFiles);
        } catch (IOException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } catch (SftpException ex) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
            NewRelicImpl.addNewRelicError(ex);
        } catch (PersistenceException ex) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
            NewRelicImpl.addNewRelicError(ex);
        } finally {
            NewRelicImpl.addNewRelicQueryAutoPay("queryAutoPay", response, request);
            if (ftpDriver != null) {
                try {
                    ftpDriver.disconet();
                } catch (IOException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/queryBank") 
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public QueryBankResponse postPendindTask(final QueryBankRequest request) {
        BankManager manager = null;
        QueryBankResponse response = new QueryBankResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            List<BankFilesProcessDTO> filesProcess = manager.getProcessFile(request);
            if (request.getDetailFiles() == 1) {
                int count = 0;
                for (BankFilesProcessDTO filesProces : filesProcess) {
                    List<BankFileDetailDTO> detailFiles = manager.getDetailFile(filesProces.getId()); 
                    response.setBankFiles(filesProcess);
                    response.getBankFiles().get(count).setBankFileDetail(detailFiles);
                    count++;
                }
            } else {
                response.setBankFiles(filesProcess);
            }
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryBank("queryBank", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/updateBank")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse postProcessTask(final UpdateBankRequest request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        String bacMovil = "";
        String ficohsaMovil = "";
        String bacPathMovil = "";
        String ficohsaPathMovil = "";
        boolean bacMov = false;
        boolean FicohsaMov = false;
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            final HashMap<String, String> params = manager.listAllParam();
            for (FilesResponse file : request.getAutoPayFiles()) {
                if (bacMov && file.getFileName().startsWith(params.get("APIBANK_LABEL_BAC"))) {
                    bacMovil = bacMovil + params.get("APIBANK_SEMICOLON");
                }
                if (FicohsaMov && file.getFileName().startsWith(params.get("APIBANK_LABEL_FICOHSA"))) {
                    ficohsaMovil = ficohsaMovil + params.get("APIBANK_SEMICOLON");
                }
                if (file.getFileName().startsWith(params.get("APIBANK_LABEL_BAC"))) {
                    bacMovil = bacMovil + file.getFileName();
                    bacPathMovil = file.getPath() + params.get("APIBANK_BACKSLASH");
                    bacMov = true;
                }
                if (file.getFileName().startsWith(params.get("APIBANK_LABEL_FICOHSA"))) {
                    ficohsaMovil = ficohsaMovil + file.getFileName();
                    ficohsaPathMovil = file.getPath() + params.get("APIBANK_BACKSLASH");
                    FicohsaMov = true;
                }
                NotifyDADTO notifyDADTO = new NotifyDADTO();
                notifyDADTO.setPath(file.getFileName());
                notifyDADTO.setId(UUID.randomUUID().toString());
                notifyDADTO.setStatus(0);
                notifyDADTO.setTypeNotify(BankConstantListener.NOTIFY_DA_1);
                manager.insertNotifyDA(notifyDADTO);
            }
            if (bacMov) {
                PendingFtpFileDTO dto = new PendingFtpFileDTO();
                dto.setUuid(UUID.randomUUID().toString());
                dto.setFileName(bacMovil);
                dto.setPath(bacPathMovil);
                manager.savePendingFilesProcess(dto);
            }
            if (FicohsaMov) {
                PendingFtpFileDTO dto = new PendingFtpFileDTO();
                dto.setUuid(UUID.randomUUID().toString());
                dto.setFileName(ficohsaMovil);
                dto.setPath(ficohsaPathMovil);
                manager.savePendingFilesProcess(dto);
            }
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicUpdateBank("updateBank", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }

    @POST
    @Trace(dispatcher = true)
    @Path("/updateBankFile")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse updateBanFile(final BankFileWriteDTO request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            manager.updateBankFileWrite(request.getBase64Bank(), request.getFileNameBank(), request.getId());
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicUpdateBankFile("updateBankFile", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }

    @POST
    @Trace(dispatcher = true)
    @Path("/createIncluExclu")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse createIncluExclu(final BankIncluAndExcluDTO request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            request.setId(UUID.randomUUID().toString());
            manager.insertBankIncluAndExclu(request);
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicCreateIncluExclu("createIncluExclu", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }

    @GET
    @Trace(dispatcher = true)
    @Path("/queryIncluAndExcluByID/{uuid}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse getByUUIDIncluAndExclu(@PathParam(BankConstantListener.UUID) String uuid) {
        BankManager manager = null;
        List<BankIncluAndExcluDTO> dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            dto = manager.selectBankIncluAndExclu(uuid);
            if (dto.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_INCLU_EXCLU_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryIncluAndExcluByID:  dto is empty with value "+uuid);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponseInclu(dto);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryIncluAndExcluByID("queryIncluAndExcluByID", response, uuid);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/queryExcluAutoPay/{idBankProcess}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = GeneralResponse.class)
    public GeneralResponse queryExcluAutoPay(@PathParam(BankConstantListener.ID_BANK_PROCESS) String idBankProcess) {
        BankManager manager = null;
        List<BankExcluAutoPayDTO> dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            dto = manager.selectByIdBakProcess(idBankProcess);
            if (dto.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_EXCLU_AUTOPAY_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryExcluAutoPay:  dto is empty with value "+idBankProcess);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponseExcluAutoPay(dto);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryIncluAndExcluByID("queryExcluAutoPay", response, idBankProcess);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/queryPayTempByNumber/{number}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = GeneralResponse.class)
    public GeneralResponse queryPayTempByNumber(@PathParam(BankConstantListener.NUMBER) String number) {
        BankManager manager = null;
        List<BankPayTempDTO> dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            dto = manager.selectBynumber(number);
            if (dto.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_FILE_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryPayTempByNumber:  dto is empty with value "+number);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponsePay(dto);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryIncluAndExcluByID("queryPayTempByNumber", response, number);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/processIncluByAccount/{number}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = GeneralResponse.class)
    public GeneralResponse processIncluByAccount(@PathParam(BankConstantListener.NUMBER) String number) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            manager.processInclu(number);
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.OPERATION_SUCCESS);
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryIncluAndExcluByID("processIncluByAccount", response, number);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/queryLogIncluProcess/{dateInit}/{dateEnd}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = GeneralResponse.class)
    public GeneralResponse queryPayTempByNumber(@PathParam(BankConstantListener.DATE_INIT) String dateInit,@PathParam(BankConstantListener.DATE_END) String dateEnd) {
        BankManager manager = null;
        List<LogIncluProcessDTO> dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            dto = manager.getLogIncluProcess(dateInit, dateEnd);
            if (dto.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_FILE_NOT_FOUND);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/queryLogIncluProcess:  dto is empty with value "+dateInit + "-" + dateEnd);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponseLogInclu(dto);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicQueryIncluAndExcluByID("queryLogIncluProcess", response, dateInit + "-" + dateEnd);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/updateFileStatus")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse updateFileReProcess(final FilesResponse request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            manager.updateBankFileWriteStatus(request.getStatus(), request.getUuid());
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicUpdateFileStatus("updateFileStatus", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }

    @GET
    @Trace(dispatcher = true)
    @Path("/getDeleteAccount/{uuid}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse getDeleteAccount(@PathParam(BankConstantListener.UUID) String uuid) {
        BankManager manager = null;
        DeleteAccountDTO dto = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            dto = manager.selectByUUID(uuid);
            if (dto == null) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_DELETE_ACCOUNT_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/getDeleteAccount:  dto is null with value "+uuid);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponseDelete(dto);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicGetDeleteAccount("getDeleteAccount", response, uuid);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }

    @POST
    @Trace(dispatcher = true)
    @Path("/createProcessDelete")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse createProcessDelete(final DeleteListModel request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            String uuid = UUID.randomUUID().toString();
            final Gson json = new Gson();
            manager.insertBankDeleteStatus(uuid, json.toJson(request));
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.OPERATION_SUCCESS);
            response.setUuid(uuid);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicCreateProcessDelete("createProcessDelete", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }

    @POST
    @Trace(dispatcher = true)
    @Path("/getDeleteAll")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse getDeleteAll(final DeleteAllModel request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        DeleteListModel model = new DeleteListModel();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            final HashMap<String, String> params = manager.listAllParam();
            SimpleDateFormat df = new SimpleDateFormat(params.get("APIBANK_SIMPLE_DATE_FORMAT"));
            List<BankFileWriteDTO> dtos = manager.selectByCycleBank(request.getCycle(), request.getBankCode(), request.getQuantity()); // DATA
            if (dtos.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.NO_DATA_FOR_CYCLE + request.getCycle());
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/getDeleteAll:  dtos is empty with value "+request.getCycle()+", "+ request.getBankCode()+", "+ request.getQuantity());
                return response;
            } else {
                if (dtos.size() >= request.getQuantity()) {
                    List<BankDeleteModel> deleteList = new ArrayList<>();
                    HashMap<String, BankDeleteModel> mapDelete = new HashMap<>();
                    HashMap<String, Integer> mapDeleteCounter = new HashMap<>();

                    for (BankFileWriteDTO dto : dtos) {
                        List<BankPayTempDTO> bankPayTempList = manager.getAllDeleteSubscriber(dto.getId(),request.getError());
                        for(BankPayTempDTO bankPayTempDTO : bankPayTempList){
                            if(!mapDelete.containsKey(bankPayTempDTO.getSuscriberid())){
                                long idBank = 0;
                                if (dto.getFileNamePay().contains(params.get("APIBANK_LABEL_CMT"))) idBank = 1000;
                                if (dto.getFileNamePay().contains(params.get("APIBANK_LABEL_FIC"))) idBank = 1001;
                                if (idBank != 0) {                                    
                                    ConfigErrorDTO bankError = manager.getConfigError(idBank, request.getError());
                                    BankDeleteModel md = new BankDeleteModel();
                                    final String[] tramaConso = bankPayTempDTO.getTramaConso().split(params.get("APIBANK_TWO_POINTS"));
                                    md.setAccount(tramaConso[5]);
                                    md.setAmount(tramaConso[3]);
                                    md.setBank(request.getBankCode());
                                    md.setBindNumber(tramaConso[0]);
                                    md.setCycle(dto.getCycleId());
                                    md.setError(request.getError());
                                    md.setExpirationDate(tramaConso[8]);
                                    md.setMessage(bankError.getDescription());
                                    md.setSubscriber(tramaConso[2]);
                                    md.setTransactionDate(df.format(dto.getCreated()));
                                    mapDelete.put(bankPayTempDTO.getSuscriberid(),md);
                                }
                                
                            }
                            if(!mapDeleteCounter.containsKey(bankPayTempDTO.getSuscriberid())){
                                mapDeleteCounter.put(bankPayTempDTO.getSuscriberid(),1);
                            }else{
                                mapDeleteCounter.replace(bankPayTempDTO.getSuscriberid(), mapDeleteCounter.get(bankPayTempDTO.getSuscriberid()) + 1);
                            }
                            
                            
                        }
                        
                    }
                    for (HashMap.Entry<String, Integer> counterItem : mapDeleteCounter.entrySet()) {
                        if(counterItem.getValue()> 1){
                            deleteList.add(mapDelete.get(counterItem.getKey()));
                        }  
                    }
                    model.setDeleteList(deleteList);
                    
                }
            }
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.OPERATION_SUCCESS);
            response.setResponseDeleteAll(model);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicGetDeleteAll("getDeleteAll", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }
    
    @POST
    @Trace(dispatcher = true)
    @Path("/setNotifyAddress")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.SET_NOTIFY_ADDRESS_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.SET_NOTIFY_ADDRESS, response = BackProcess.class)
    public GeneralResponse setNotifyAddress(final SetNotifyAddressRequest emails) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            manager.updateEmailsDA(String.join(";", emails.getEmails()));
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.toString());
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicSetNotifyAddress("setNotifyAddress", response, emails);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;

    }
    
    @GET
    @Trace(dispatcher = true)
    @Path("/getStatusBankFile/{file}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse getStatusBankFile(@PathParam(BankConstantListener.FILE) String file) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            List<PendingFtpFileDTO> files = manager.selectFileStatus(file);
            if (files.isEmpty()) {
                response.setCode(BankConstantListener.CODE_ERROR);
                response.setDescription(BankConstantListener.BANK_DELETE_ACCOUNT_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("BankProcess/getStatusBankFile:  file is null with value "+file);
            } else {
                response.setCode(BankConstantListener.CODE_SUCCESS);
                response.setDescription(BankConstantListener.OPERATION_SUCCESS);
                response.setResponseStatusFile(files);
            }
        } catch (PersistenceException e) {
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.getMessage());
            LOGGER.error(BankConstantListener.ERROR_DB);
            NewRelicImpl.addNewRelicError(e);
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(BankConstantListener.NO_CLOSE_DB);
                }
            }
        }
        return response;
    }
    
    @POST
    @Trace(dispatcher = true)
    @Path("/setLogInclusionProcess")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = BankConstantListener.GET_QUERY_BY_CYCLE_200),
    @ApiResponse(code = 302, message = BankConstantListener.ERROR_302_MESSAGE),
    @ApiResponse(code = 400, message = BankConstantListener.ERROR_400_MESSAGE),
    @ApiResponse(code = 401, message = BankConstantListener.ERROR_401_MESSAGE),
    @ApiResponse(code = 403, message = BankConstantListener.ERROR_403_MESSAGE),
    @ApiResponse(code = 404, message = BankConstantListener.ERROR_404_MESSAGE),
    @ApiResponse(code = 500, message = BankConstantListener.ERROR_500_MESSAGE)})
    @ApiOperation(value = BankConstantListener.GET_INVOICE_PDF_UUID_VALUE, response = BackProcess.class)
    public GeneralResponse setLogInclusionProcess(final SaveLogModel request) {
        BankManager manager = null;
        GeneralResponse response = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            manager.saveLogProcessInclu(UUID.randomUUID().toString(), request.getPhone(), request.getCommen(), request.getAccount(), request.getUser());
            response.setCode(BankConstantListener.CODE_SUCCESS);
            response.setDescription(BankConstantListener.TRANSACTION_COMPLETE);
        } catch (PersistenceException e) {
            java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, e);
            response.setCode(BankConstantListener.CODE_ERROR);
            response.setDescription(e.toString());
            NewRelicImpl.addNewRelicError(e);
        } finally {
            NewRelicImpl.addNewRelicSaveLog("setLogInclusionProcess", response, request);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException ex) {
                    java.util.logging.Logger.getLogger(BackProcess.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return response;
    }
}
