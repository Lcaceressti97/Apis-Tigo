package hn.com.tigo.invoice;

import com.jcraft.jsch.SftpException;
import com.newrelic.api.agent.Trace;
import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.utils.SFtpDriver;
import hn.com.tigo.invoice.dto.CreateAutomaticProcessModel;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.swaggerResponses.AllProcessFileResponse;
import hn.com.tigo.invoice.swaggerResponses.StatusProcessFileResponse;
import hn.com.tigo.invoice.swaggerResponses.createAutomaticProcessResponse;
import hn.com.tigo.invoice.utils.InvoiceSwaggerConstant;
import hn.com.tigo.invoice.utils.SingletonInvoiceLocal;
import hn.com.tigo.invoice.utils.ValidateParam;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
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
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.GenericException;

/**
 *
 * @author Maria Fernanda
 */
@Path("invoice")
@Api(value = "HotBillApis", produces = MediaType.APPLICATION_JSON, description = "HotBillApis api configuration")
public class HotBillApis {

    @Context
    private UriInfo context;
    private static final Logger LOGGER = LoggerFactory.getLogger(HotBillApis.class);
    private final ValidateParam validateParam;

    @EJB
    SingletonInvoiceLocal sLInvoice;
    
    
    public HotBillApis() {
        validateParam = new ValidateParam();
    }

    @GET
    @Trace(dispatcher = true)
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getStatusProcessFile/{id}",project="HotBillApis")
    @Path("/getStatusProcessFile/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_STATUS_PROCESS_200, response = StatusProcessFileResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_STATUS_PROCESS_FILE, response = StatusProcessFileResponse.class)
    public Response getStatusProcessFile(@ApiParam(name = InvoiceSwaggerConstant.ID, required = true, value = "2295") @PathParam(InvoiceSwaggerConstant.ID) String id) throws IOException {
        final StatusProcessFileResponse generalResponse = new StatusProcessFileResponse();
        InvoiceManager manager = null;
        String msg = "";
        ListenerDistFileParamDTO distFileParamDto = null;

        try {
            validateParam.validateIdProcessFile(id);
        } catch (GenericException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicErrorMessage("HotBillApis/getStatusProcessFile: " + e.getMessage() + " Values:" + id);
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        }
        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);

            List<ListenerProcessFileDTO> processDto = manager.getListenerProcessFile(id);
            if (processDto.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("HotBillApis/getStatusProcessFile: processDto empty with id " +id);
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }

            String status = processDto.get(0).getStatus();
            if (status.equals(InvoiceConstantListener.STATUS_PENDING_GENERATE_INVOICE)) {
                msg = InvoiceConstantListener.MSG_PENDING_GENERATE_INVOICE;
            } else if (status.equals(InvoiceConstantListener.STATUS_INVOICE_GENERATED) || status.equals(InvoiceConstantListener.STATUS_INVOICE_GENERATED_4)) {

                distFileParamDto = manager.getListenerDistFileByIdProcessFile(processDto.get(0).getId());
                msg = InvoiceConstantListener.MSG_INVOICE_GENERATED;
                if (InvoiceConstantListener.NEGATIVO_UNO.equalsIgnoreCase(distFileParamDto.getStatus())) {
                    msg = InvoiceConstantListener.INVOICE_NOT_FOUND + ": " + distFileParamDto.getError();
                }
                generalResponse.setAutomaticProcess(processDto.get(0).getAutomaticProcess());
            }

            if (distFileParamDto != null) {
                generalResponse.setPrimaryIdentity(distFileParamDto.getSuscriptor());
            }

            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(msg);

            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }
        finally {
            NewRelicImpl.addNewRelicStatusProcessFile("getStatusProcessFile", id, generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/getAllProcessFile/",project="HotBillApis")
    @Path("/getAllProcessFile")
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_STATUS_PROCESS_200, response = AllProcessFileResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ALL_PROCESS_FILE, response = AllProcessFileResponse.class)
    public Response getAllProcessFile() throws IOException {
        final AllProcessFileResponse generalResponse = new AllProcessFileResponse();
        InvoiceManager manager = null;

        try {
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);

            List<ListenerProcessFileDTO> processDto = manager.getAllListenerProcessFile();
            if (processDto.isEmpty()) {
                generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
                generalResponse.setDescription(InvoiceConstantListener.MESSAGE_NO_DATA);
                NewRelicImpl.addNewRelicErrorMessage("HotBillApis/getAllProcessFile: processDto empty ");
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            String emails = manager.listAllParam().get("EMAILS_GENERACION_EXCEL_ADDONS");
            generalResponse.setListenerProcessFileList(processDto);
            generalResponse.setEmails(emails);
            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);

            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();

        } catch (PersistenceException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }
        finally {
            NewRelicImpl.addNewRelicAllProcessFile("getAllProcessFile", generalResponse);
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
    @Log(value = InvoiceConstantListener.DATASOURCE_CPE, valueMethod = "/createAutomaticProcess/",project="HotBillApis")
    @Path("/createAutomaticProcess")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
    @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_AUTOMATIC_PROCESS_200, response = createAutomaticProcessResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.CREATE_AUTOMATIC_PROCESS, response = createAutomaticProcessResponse.class)
    public Response createAutomaticProcess(final CreateAutomaticProcessModel request) {
        final createAutomaticProcessResponse generalResponse = new createAutomaticProcessResponse();
        ListenerProcessFileDTO dtoProcessFile = new ListenerProcessFileDTO();
        InvoiceManager manager = null;
        InputStream inputStream;
        String requestPath;
        String path;
        String finalPath;
        Long idTrx = 0L;
        boolean xmlFound = false;

        try {
            SFtpDriver ftpDriver = new SFtpDriver();
            InvoiceUtils utils = new InvoiceUtils();
            ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
            HashMap<String, String> params = manager.listAllParam();
            final String XML_HOME = sLInvoice.getParams().get("XML_HOME");

            try {
                validateParam.validateListProcessFileAutomatic(request.getPath(), request.getCycle(), request.getNameFile());
            } catch (GenericException e) {
                generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("HotBillApis/createAutomaticProcess: " + e.getMessage() + " Values:" + request.getPath()+","+ request.getCycle()+","+ request.getNameFile());
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }

            requestPath = request.getPath().endsWith(InvoiceConstantListener.DELIMITER_SLASH) ? request.getPath() : request.getPath() + "/";
            requestPath = requestPath.startsWith(InvoiceConstantListener.DELIMITER_SLASH) ? requestPath : InvoiceConstantListener.DELIMITER_SLASH + requestPath;
            path = XML_HOME + requestPath;

            try {
                finalPath = path.concat(request.getNameFile());
                String server = params.get("HOTBILL_NODEID_" + request.getNodeId())==null?null:params.get("HOTBILL_NODEID_" + request.getNodeId());
                 if(server !=null){
                    dtoProcessFile.setServer(server);
                }else{
                    generalResponse.setCode(InvoiceConstantListener.ERROR_CODE);
                    generalResponse.setDescription(InvoiceConstantListener.GENERAL_RESPONSE);
                    NewRelicImpl.addNewRelicErrorMessage("HotBillApis/createAutomaticProcess: server is null");
                    return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
                }
                ftpDriver.conection(dtoProcessFile.getServer(), Integer.valueOf(sLInvoice.getParams().get("PORT_FTP")), sLInvoice.getParams().get("USER_FTP"), sLInvoice.getParams().get("PASS_FTP"));

                String[] filesSTR = ftpDriver.fileName(path);

                if (filesSTR != null) {
                    if (filesSTR.length > 0) {
                        for (String fl : filesSTR) {
                            if (request.getNameFile().equalsIgnoreCase(fl)) {
                                xmlFound = true;

                                dtoProcessFile.setPath(path);
                                dtoProcessFile.setCycle(request.getCycle());
                               
                                idTrx = manager.insertListProcessFile(dtoProcessFile);

                                inputStream = ftpDriver.readFile(path + request.getNameFile());
                                final String xmlString = utils.readerXml(inputStream, true);
                                BILLINFO response = utils.getResult(xmlString);

                                Calendar startProcess = Calendar.getInstance();

                                try {
                                    if (!response.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
                                        String custCode;
                                        if (InvoiceConstantListener.CLIENTE_INDIVIDUAL.equalsIgnoreCase(response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
                                            custCode = response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
                                        } else {
                                            custCode = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
                                        }
                                        String primaryIdentityOrAccInfo3 =response.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER();
                                        if("B2B Corp SMS".equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
                                            primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
                                        }
                                        manager.saveDist(contructDistDTO(idTrx, startProcess.getTime(), startProcess.getTime(), finalPath, 1, xmlString, custCode, response.getBILLRUN().get(0).getBILLPROP().getINVOICEID(),primaryIdentityOrAccInfo3,response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY()));
                                    } else if (!response.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
                                        String custCode;
                                        if (InvoiceConstantListener.CLIENTE_INDIVIDUAL.equalsIgnoreCase(response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
                                            custCode = response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
                                        } else {
                                            custCode = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
                                        }
                                        String primaryIdentityOrAccInfo3 =response.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER();
                                        if("B2B Corp SMS".equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
                                            primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
                                        }
                                        manager.saveDist(contructDistDTO(idTrx, startProcess.getTime(), startProcess.getTime(), finalPath, 1, xmlString, custCode, response.getBILLRUN().get(0).getBILLPROP().getINVOICEID(),primaryIdentityOrAccInfo3,response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY()));
                                    } else if (!"".equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())) {
                                        String custCode;
                                        if (InvoiceConstantListener.CLIENTE_INDIVIDUAL.equalsIgnoreCase(response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
                                            custCode = response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
                                        } else {
                                            custCode = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
                                        }
                                        manager.saveDist(contructDistDTO(idTrx, startProcess.getTime(), startProcess.getTime(), finalPath, 1, xmlString, custCode, response.getBILLRUN().get(0).getBILLPROP().getINVOICEID(), response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(),response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY()));
                                    } else {
                                        if (!response.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY().isEmpty()) {
                                            String custCode;
                                            if (InvoiceConstantListener.CLIENTE_INDIVIDUAL.equalsIgnoreCase(response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
                                                custCode = response.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
                                            } else {
                                                custCode = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
                                            }
                                            manager.saveDist(contructDistDTO(idTrx, startProcess.getTime(), startProcess.getTime(), finalPath, 1, xmlString, custCode, response.getBILLRUN().get(0).getBILLPROP().getINVOICEID(), response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(),response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY()));
                                        }
                                    }
                                } catch (IndexOutOfBoundsException e) {
                                    LOGGER.error("FTP XMl no contiene SUBS_INFO o CROSS_PAY_SUBS: " + request.getNameFile());
                                    manager.saveLog(utils.constructLog(path, InvoiceConstantListener.CERO_1, InvoiceConstantListener.FTP_XML, request.getNameFile()));
                                }
                                dtoProcessFile.setStatus("12");
                                dtoProcessFile.setId(idTrx);
                                manager.updateListenerProcessFile(dtoProcessFile);
                            }
                        }
                        if (!xmlFound) {
                            generalResponse.setCode(InvoiceConstantListener.ERROR_CODE);
                            generalResponse.setDescription(String.format(InvoiceConstantListener.FILE_NOT_EXIST, request.getNameFile()));
                            NewRelicImpl.addNewRelicErrorMessage("HotBillApis/createAutomaticProcess: xml not found");
                            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
                        }
                    }
                } else {
                    generalResponse.setCode(InvoiceConstantListener.ERROR_CODE);
                    generalResponse.setDescription(String.format(InvoiceConstantListener.PATH_NOT_EXIST, request.getPath()));
                    NewRelicImpl.addNewRelicErrorMessage("HotBillApis/createAutomaticProcess: "+ String.format(InvoiceConstantListener.PATH_NOT_EXIST, request.getPath()));
                    return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
                }
            } catch (IOException e) {
                LOGGER.error("InvoiceApis " + e.getMessage(), e);
                NewRelicImpl.addNewRelicError(e);
                throw new CoreException(CoreErrors.IO, e);
            } catch (SftpException e) {
                LOGGER.error("InvoiceApis " + e.getMessage(), (Throwable) e);
                NewRelicImpl.addNewRelicError(e);
                throw new CoreException(CoreErrors.IO, e);
            } catch (Exception e) {
                LOGGER.error("InvoiceApis " + e.getMessage(), e);
                NewRelicImpl.addNewRelicError(e);
                throw new CoreException(CoreErrors.CONTROL, e);
            } finally {
                ftpDriver.disconet();
            }

            generalResponse.setCode(InvoiceConstantListener.CODE_EXITO);
            generalResponse.setDescription(InvoiceConstantListener.TRANSACTION_COMPLETE);
            generalResponse.setIdTrx(String.valueOf(idTrx));

            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException | IOException | JAXBException | TransformerConfigurationException | CoreException e) {
            generalResponse.setCode(InvoiceConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            NewRelicImpl.addNewRelicCreateAutomaticProcess("createAutomaticProcess", request, generalResponse);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(InvoiceConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }

    private hn.com.tigo.core.invoice.dto.ListenerDistFileDTO contructDistDTO(Long id, Date createdDate, Date processDate, String fileName, int idDist, String xml, String custCode, String invoiceId, String primaryIdentity, String accoutCategory) {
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
        dto.setAccountCategory(accoutCategory);
        return dto;
    }
}
