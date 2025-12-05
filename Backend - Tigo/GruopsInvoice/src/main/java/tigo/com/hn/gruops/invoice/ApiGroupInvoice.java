package tigo.com.hn.gruops.invoice;

import com.newrelic.api.agent.Trace;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import hn.tigo.com.group.dto.AccountDto;
import hn.tigo.com.group.dto.ClientByGroupDTO;
import hn.tigo.com.group.dto.GroupAccountDTO;
import hn.tigo.com.group.dto.GroupDto;
import hn.tigo.com.group.dto.QueryGroupDto;
import hn.tigo.com.group.session.GroupInvoiceManager;
import hn.tigo.com.group.util.InvoiceSwaggerConstant;
import hn.tigo.com.group.util.ValidateParam;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.hn.gruopsinvoice.model.AssignAccountDetailModel;
import tigo.com.hn.gruopsinvoice.model.AssignAccountModel;
import tigo.com.hn.gruopsinvoice.model.CreateResponse;
import tigo.com.hn.gruopsinvoice.model.ExcludeClientModel;
import tigo.com.hn.gruopsinvoice.model.RequestCreateAccount;
import tigo.com.hn.gruopsinvoice.model.RequestCreateGroup;
import tigo.com.hn.gruopsinvoice.model.ResponseExcludedClient;
import tigo.com.hn.gruopsinvoice.model.ResponseGroups;
import tigo.com.hn.gruopsinvoice.model.ResponsePostMethod;
import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;

/**
 * REST Web Service
 *
 * @author Edwin Zambrano
 */
@Path("/group")
@Api(value = "GroupsInvoice Apis", produces = MediaType.APPLICATION_JSON, description = "GroupsInvoice api configuration")
public class ApiGroupInvoice {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApiGroupInvoice.class);
    private final ValidateParam validateParam;
    
    public ApiGroupInvoice() {
        validateParam = new ValidateParam();
    }
    
    @GET
    @Trace(dispatcher = true)
    @Log(value = Constants.DATASOURCE, valueMethod = "/excludedClient/{client}")
    @Path("/excludedClient/{client}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)@ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_EXCLUDED_CLIENT_200, response = ResponseExcludedClient.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_EXCLUDED_CLIENT_VALUE, response = ResponseExcludedClient.class)
    public Response QueryAccountExcluded(@ApiParam(name = InvoiceSwaggerConstant.CLIENTE,example = "08019000567877NIHN", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.CLIENTE) String client) {
        GroupInvoiceManager manager = null;
        ResponseExcludedClient response = new ResponseExcludedClient();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);

            List<AccountDto> account = manager.getAccountByClient(client);
            if (account== null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/excludedClient:  account is null with value: "+ client);
                return Response.ok(response).build();
            }
            List<ExcludeClientModel> clients = new ArrayList<>();
            for (AccountDto accountDto : account) {
                ExcludeClientModel model = new ExcludeClientModel();
                model.setClient(accountDto.getIntegrationid()); 
                model.setSelected(accountDto.getSelected());
                clients.add(model);
            }
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            response.setData(clients);
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicExcludedClient("excludedClient", client, response);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.QUERYERROR + e.getMessage());
                }
            }
        }
    }
    
    @GET
    @Trace(dispatcher = true)
    @Log(value = Constants.DATASOURCE, valueMethod = "/getGroup/{type}/{value}")
    @Path("/getGroup/{type}/{value}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_GROUP_200, response = ResponseGroups.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_GROUP_VALUE, response = ResponseGroups.class)
    public Response queryGroups(@ApiParam(name = InvoiceSwaggerConstant.TYPE,example = "08019000567877NIHN", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE) String type,@ApiParam(name = InvoiceSwaggerConstant.VALUE,example = "billingAccount",allowableValues = "billingAccount, clientAccount,serviceAccount", required = true, value = InvoiceSwaggerConstant.VALID_STRING)  @PathParam(InvoiceSwaggerConstant.VALUE) String value) {
        GroupInvoiceManager manager = null;
        ResponseGroups response = new ResponseGroups();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);
            List<QueryGroupDto> dto;
            if(Constants.BILLING_ACCOUNT.equalsIgnoreCase(type)){
                dto = manager.getGroupByBillingAccount(value);
            }else if(Constants.CLIENT_ACCOUNT.equalsIgnoreCase(type)){
                dto = manager.getGroupByClientAccount(value);
            }else if(Constants.SERVICE_ACCOUNT.equalsIgnoreCase(type)){
                dto = manager.getGroupByServiceAccount(value);
            }else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NO_VALID_TYPE);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/getGroup:  invalid type "+ type);
                return Response.ok(response).build();
            }
            if (dto == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NOT_EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/getGroup:  dto is null with value: "+ value);
                return Response.ok(response).build();
            }
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            response.setGroups(dto);
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRecGroup("getGroup", type, value, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/create")
    @Path("/create")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_GROUP_200, response = ResponsePostMethod.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.CREATE_GROUP_VALUE, response = ResponsePostMethod.class)
    public Response createAccount(RequestCreateAccount data) {
        GroupInvoiceManager manager = null;
        ResponsePostMethod response = new ResponsePostMethod();
        try {
            try {
                validateParam.validateCreateAccount(data.getIdCuentaFacturacion(),data.getIdIntegration(),data.getIdentificacion(),data.getTelefono());
            } catch (GenericException e) {
                response.setCode(InvoiceConstantListener.CODE_ERROR);
                response.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicErrorMessage("GroupsInvoice/create: " + e.getMessage() + " Values:" + data.getIdCuentaFacturacion()+","+data.getIdIntegration()+","+data.getIdentificacion()+","+data.getTelefono());
                return Response.ok(response).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);

            AccountDto account = manager.findAccount(data.getIdIntegration());
            if (account != null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/create:  account is null with type "+ data.getIdIntegration());
                return Response.ok(response).build();
            }

            if (manager.InsertAccount(data) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicCreate("create", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/create/group")
    @Path("/create/group")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.CREATE_GROUP_200, response = ResponsePostMethod.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.CREATE_GROUP_VALUE, response = ResponsePostMethod.class)
    public Response createGroup(RequestCreateGroup data) {
        GroupInvoiceManager manager = null;
        ResponsePostMethod response = new ResponsePostMethod();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);
            List<GroupDto> account = manager.getGroup(data.getGrupoCug());
            if (account != null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/create/group  account is null with type "+ data.getGrupoCug());
                return Response.ok(response).build();
            }
            if (manager.InsertGroup(data) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/create/group:  not inserts ");
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicCreateGroup("create/group", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/disabled/group")
    @Path("/disabled/group")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.DISABLED_GROUP_200, response = ResponsePostMethod.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.DISABLED_GROUP_VALUE, response = ResponsePostMethod.class)
    public Response disabledGroup(RequestCreateGroup data) {
        GroupInvoiceManager manager = null;
        ResponsePostMethod response = new ResponsePostMethod();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);
            List<GroupDto> account = manager.getGroup(data.getGrupoCug());
            if (account != null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/disabled/group:  account is null with value "+data.getGrupoCug());
                return Response.ok(response).build();
            }
            if (manager.disabledGroup(data) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/disabled/group:  not disabled ");
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicDisabledGroup("disabled/group", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/update/group")
    @Path("/update/group")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.UPDATED_GROUP_VALUE, response = ResponsePostMethod.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.UPDATED_GROUP_VALUE, response = ResponsePostMethod.class)
    public Response updateGroup(RequestCreateGroup data) {
        GroupInvoiceManager manager = null;
        ResponsePostMethod response = new ResponsePostMethod();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);
            List<GroupDto> account = manager.getGroup(data.getGrupoCug());
            if (account != null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.EXISTRECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/update/group:  account is null with value "+data.getGrupoCug());
                return Response.ok(response).build();
            }
            if (manager.updateGroup(data) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/update/group:  not disabled");
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicUpdateGroup("update/group", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/assign/account")
    @Path("/assign/account")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.ASING_ACCOUNT_200, response = ResponsePostMethod.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.ASING_ACCOUNT_VALUE, response = ResponsePostMethod.class)
    public Response assignAccount(AssignAccountModel data) throws PersistenceException {
        GroupInvoiceManager manager = null;
        CreateResponse response = new CreateResponse();
        try {
            ServiceSessionEJBLocal<GroupInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (GroupInvoiceManager) serviceSession.getSessionDataSource(GroupInvoiceManager.class, Constants.DATASOURCE);
            String grupoCug = "";
            String integrationId = "";
            String status = "";
            String msisdn = "";
            for (AssignAccountDetailModel detail : data.getInput()) {
                if (Constants.LABEL_GRUPO_CUG.equalsIgnoreCase(detail.getName())) {
                    grupoCug = detail.getValue();
                }
                if (Constants.LABEL_ID_INTEGRATION.equalsIgnoreCase(detail.getName())) {
                    integrationId = detail.getValue();
                }
                if (Constants.LABEL_SUBSCRIBER.equalsIgnoreCase(detail.getName())) {
                    msisdn = detail.getValue();
                }
                if (Constants.LABEL_OPERACION.equalsIgnoreCase(detail.getName())) {
                    if (Constants.LABEL_ALTA.equals(detail.getValue())) {
                        status = Constants.STATUS_1;
                    } else {
                        status = Constants.STATUS_0;
                    }
                }
            }
            List<GroupDto> group = manager.getGroup(grupoCug);
            if (group == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS_GROUPS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/assign/account:  group is null with value "+grupoCug);
                return Response.ok(response).build();
            }
            if ("0".equalsIgnoreCase(group.get(0).getStatus())) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.STATUS_GROUPS);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/assign/account:  group status 0");
                return Response.ok(response).build();
            }
            AccountDto account = manager.findAccount(integrationId);
            if (account == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS_ACCOUNT);
                NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/assign/account:  account is null with value "+integrationId);
                return Response.ok(response).build();
            }
            List<GroupAccountDTO> validateGroupAccount = manager.getGroupAccountandAcct(Long.valueOf(account.getId()), Long.valueOf(group.get(0).getIdasset()));
            if (validateGroupAccount.isEmpty()) {
                if (manager.InsertGroupAccount(Long.valueOf(account.getId()), Long.valueOf(group.get(0).getIdasset())) == 1) {
                    validateGroupAccount = manager.getGroupAccountandAcct(Long.valueOf(account.getId()), Long.valueOf(group.get(0).getIdasset()));
                    if (!validateGroupAccount.isEmpty()) {
                        manager.InsertClientByGroupAccount(validateGroupAccount.get(0).getIdgc(), integrationId, msisdn);
                        manager.UpdateAccount(Long.valueOf(status), account.getId());
                        if("0".equalsIgnoreCase(status)){
                            manager.DeleteGroupAccount(validateGroupAccount.get(0).getIdgc());
                            manager.DeleteClientByGroupAccount(validateGroupAccount.get(0).getIdgc());
                        }
                    }
                    response.setCode(Constants.CODESUCCESS);
                    response.setDescription(Constants.SUCCESS);
                } else {
                    response.setCode(Constants.CODENORECORDS);
                    response.setDescription(Constants.NORECORDS);
                    NewRelicImpl.addNewRelicErrorMessage("ApiGroupInvoice/assign/account:  not inserts ");
                }
            } else {
                manager.UpdateAccount(Long.valueOf(status), account.getId());
                validateGroupAccount = manager.getGroupAccountandAcct(Long.valueOf(account.getId()), Long.valueOf(group.get(0).getIdasset()));
                if (validateGroupAccount.isEmpty()) {
                    manager.InsertClientByGroupAccount(validateGroupAccount.get(0).getIdgc(), integrationId, msisdn);
                }
                validateGroupAccount = manager.getGroupAccountandAcct(Long.valueOf(account.getId()), Long.valueOf(group.get(0).getIdasset()));
                ClientByGroupDTO clientAndGroup = manager.getClientAndIdgc(validateGroupAccount.get(0).getIdgc(), integrationId);
                if (clientAndGroup == null) {
                    
                    manager.InsertClientByGroupAccount(validateGroupAccount.get(0).getIdgc(), integrationId, msisdn);
                }
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicAssignAccount("assign/account", data, response);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.QUERYERROR + e.getMessage());
                }
            }
        }
    }
}
