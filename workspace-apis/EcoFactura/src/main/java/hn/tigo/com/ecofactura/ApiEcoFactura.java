package hn.tigo.com.ecofactura;

import com.google.gson.Gson;
import com.newrelic.api.agent.Trace;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import hn.com.tigo.ecofactura.dta.CreateNormalSp;
import hn.com.tigo.ecofactura.service.EmailServiceProvider;
import hn.com.tigo.ecofactura.service.KannelAdapterServiceProvider;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.api.Log;
import hn.tigo.com.ecofactura.dto.AccountBillDTO;
import hn.tigo.com.ecofactura.dto.ExcludedListDto;
import hn.tigo.com.ecofactura.dto.GroupDto;
import hn.tigo.com.ecofactura.dto.InvoiceDto;
import hn.tigo.com.ecofactura.dto.InvoiceList;
import hn.tigo.com.ecofactura.dto.ListenerDistFileDTO;
import hn.tigo.com.ecofactura.dto.ListenerDistFilePrintDTO;
import hn.tigo.com.ecofactura.dto.LogEcofacturaDto;
import hn.tigo.com.ecofactura.dto.LogEcofacturaNewDTO;
import hn.tigo.com.ecofactura.dto.LogEcofacturaOldDTO;
import hn.tigo.com.ecofactura.dto.NotifyEcoFacturaModel;
import hn.tigo.com.ecofactura.dto.NotifySendingEcoFacturaDto;
import hn.tigo.com.ecofactura.dto.QueryConfigAccountDto;
import hn.tigo.com.ecofactura.dto.QueryGroupDto;
import hn.tigo.com.ecofactura.request.Account;
import hn.tigo.com.ecofactura.session.EcoFacturaManager;
import hn.tigo.com.ecofactura.request.Configuration;
import hn.tigo.com.ecofactura.request.ExcludedGrupList;
import hn.tigo.com.ecofactura.request.ExcludedList;
import hn.tigo.com.ecofactura.request.Group;
import hn.tigo.com.ecofactura.request.LogQuery;
import hn.tigo.com.ecofactura.request.Notify;
import hn.tigo.com.ecofactura.response.ExcludedListResponse;
import hn.tigo.com.ecofactura.response.GenericResponse;
import hn.tigo.com.ecofactura.response.GenericResponseList;
import hn.tigo.com.ecofactura.response.LogEcofacturaResponse;
import hn.tigo.com.ecofactura.response.QueryConfigAccountResponse;
import hn.tigo.com.ecofactura.response.QueryGroupResponse;
import hn.tigo.com.ecofactura.util.InvoiceSwaggerConstant;
import hn.tigo.com.ecofactura.util.InvoiceUtils;
import hn.tigo.com.ecofactura.util.SFtpDriverPrint;
import hn.tigo.com.ecofactura.util.SendSmsEmails;
import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.Constants;
import hn.tigo.com.ecofactura.util.Validate;
import hn.tigo.resources.emailservice.AttachmentDto;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.GeneralResponse;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Properties;
import java.util.UUID;
import javax.jms.JMSException;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import javax.jms.TopicConnection;
import javax.jms.TopicConnectionFactory;
import javax.jms.TopicPublisher;
import javax.jms.TopicSession;
import javax.jms.TopicSubscriber;
import javax.naming.InitialContext;
import javax.ws.rs.core.MediaType;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import tigo.com.invoice.utils.GenericException;

/**
 * REST Web Service
 *
 * @author Edwin Zambrano
 */
@Path("/factura")
@Api(value = "EcofacturaApis", produces = MediaType.APPLICATION_JSON, description = "EcofacturaApis api configuration")
public class ApiEcoFactura {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApiEcoFactura.class);

    private TopicConnectionFactory targetCF;

    private Topic targetTopic;

    @GET
    @Trace(dispatcher = true)
    @Log(value = Constants.DATASOURCE, valueMethod = "/excluded/{billaccount}",project="EcofacturaApis")
    @Path("/excluded/{billaccount}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_EXCLUDED_200, response = ExcludedListResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_EXCLUDED, response = ExcludedListResponse.class)
    //@Logged
    public Response QueryAccountExcluded(@ApiParam(name = InvoiceSwaggerConstant.BILLACCOUNT, example = "1-F4000164743", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.BILLACCOUNT) String billaccount) {
        EcoFacturaManager manager = null;
        ExcludedListResponse response = new ExcludedListResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            List<ExcludedListDto> data = manager.getByBillingAccount(billaccount);
            if (data != null) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                response.setData(data);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/excluded: not found with billacount: "+ billaccount);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicExcluded("excluded", billaccount, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/groups/{billaccount}",project="EcofacturaApis")
    @Path("/groups/{billaccount}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_GROUPS_BILLACCOUNT_200, response = QueryGroupResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_GROUPS_BILLACCOUNT, response = QueryGroupResponse.class)
    public Response queryGroup(@ApiParam(name = InvoiceSwaggerConstant.BILLACCOUNT, example = "1-F4000164743", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.BILLACCOUNT) String billaccount) {
        EcoFacturaManager manager = null;
        QueryGroupResponse response = new QueryGroupResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            List<QueryGroupDto> data = manager.getGroups(billaccount);
            if (data != null) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                response.setData(data);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/groups: not found with billacount: "+ billaccount);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicGroups("groups", billaccount, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/groups/acountBilling/{billaccount}/{type}",project="EcofacturaApis")
    @Path("/groups/acountBilling/{billaccount}/{type}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_GROUPS_BY_CIRCLE_AND_INTEGRATION_200, response = QueryGroupResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_GROUPS_BY_CIRCLE_AND_INTEGRATION_VALUE, response = QueryGroupResponse.class)
    public Response queryByAccountGroup(@ApiParam(name = InvoiceSwaggerConstant.BILLACCOUNT, example = "EHA", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.BILLACCOUNT) String billaccount, @ApiParam(name = InvoiceSwaggerConstant.TYPE, example = "7000014969", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE) String type) {
        EcoFacturaManager manager = null;
        QueryGroupResponse response = new QueryGroupResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            List<QueryGroupDto> data = manager.getGroups(billaccount, type);
            if (data != null) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                response.setData(data);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/groups: not found with billacount: "+ billaccount + " and type: "+ type);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicGroupsAcountBilling("groups/acountBilling", billaccount, type, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/groups/acountService/{service}/{type}",project="EcofacturaApis")
    @Path("/groups/acountService/{service}/{type}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_ACCOUNT_BY_SERVICE_TYPE_VALUE_200, response = QueryGroupResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ACCOUNT_BY_SERVICE_TYPE_VALUE, response = QueryGroupResponse.class)
    public Response queryByServiceGroup(@ApiParam(name = InvoiceSwaggerConstant.SERVICE, example = "2-C84384", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.SERVICE) String service, @ApiParam(name = InvoiceSwaggerConstant.TYPE, example = "EHA", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.TYPE) String type) {
        EcoFacturaManager manager = null;
        QueryGroupResponse response = new QueryGroupResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            GroupDto account = manager.getGroupsByService(service);

            if (account == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDSSERVICE);
                return Response.ok(response).cacheControl(new CacheControl()).build();
            }

            List<QueryGroupDto> data = manager.getGroups(account.getBillingAccount(), type);
            if (data != null) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                response.setData(data);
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
            NewRelicImpl.addNewRelicGroupsAcountService("groups/acountService", service, type, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/account/{billaccount}",project="EcofacturaApis")
    @Path("/account/{billaccount}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_GROUPS_BY_CIRCLE_AND_INTEGRATION_200, response = QueryConfigAccountResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ACCOUNT_BY_SERVICE_TYPE_VALUE, response = QueryConfigAccountResponse.class)
    public Response QueryConfigAccount(@ApiParam(name = InvoiceSwaggerConstant.BILLACCOUNT, example = "9000000899", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.BILLACCOUNT) String billaccount) {
        EcoFacturaManager manager = null;
        QueryConfigAccountResponse response = new QueryConfigAccountResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            List<QueryConfigAccountDto> data = manager.getConfigAccount(billaccount);
            if (data != null) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                response.setData(data);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/account: not found with billacount: "+ billaccount);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicAccount("account", billaccount, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/deleteAccount/{id}",project="EcofacturaApis")
    @Path("/deleteAccount/{id}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_GROUPS_BY_CIRCLE_AND_INTEGRATION_200, response = QueryConfigAccountResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_ACCOUNT_BY_SERVICE_TYPE_VALUE, response = QueryConfigAccountResponse.class)
    public Response DeleteConfigAccount(@ApiParam(name = InvoiceSwaggerConstant.ID, example = "9000000899", required = true, value = InvoiceSwaggerConstant.VALID_NUMERIC) @PathParam(InvoiceSwaggerConstant.ID) long id) {
        EcoFacturaManager manager = null;
        QueryConfigAccountResponse response = new QueryConfigAccountResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            if (manager.deleteAccount(id) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/deleteAccount: not found with id: "+ id);
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicAccount("deleteAccount", String.valueOf(id), response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/configuration/",project="EcofacturaApis")
    @Path("configuration/")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.GET_CONFIGURATION_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.GET_CONFIGURATION_VALUE, response = GenericResponse.class)
    public Response configuration(Configuration data) {
        EcoFacturaManager manager = null;
        LogEcofacturaDto dataLog = null;
        GenericResponse response = new GenericResponse();
        try {
            try {
                Validate.validateConfig(data);
            } catch (GenericException e) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicError(e);
                return Response.ok(response).build();
            }

            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            QueryConfigAccountDto account = manager.findAccount(data.getBillingAccount());
            if (account == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/configuration: not found with billacount: "+ data.getBillingAccount());
                return Response.ok(response).build();
            }
            if (manager.updateAccount(data) == 1) {
                response.setCode(Constants.CODESUCCESS);
                response.setDescription(Constants.SUCCESS);
                dataLog = new LogEcofacturaDto();
                dataLog.setAccount(data.getBillingAccount());
                dataLog.setNEW(new Gson().toJson(data));
                dataLog.setOld(new Gson().toJson(account));
                dataLog.setType(Constants.CONFIG);
                dataLog.setUser(data.getLoginName());
                manager.insertLog(dataLog);
            } else {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/configuration: data not updated: "+ data.getBillingAccount());
            }
            return Response.ok(response).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicConfiguration("configuration", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/excludedList/",project="EcofacturaApis")
    @Path("excludedList/")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.EXCLUDED_LIST_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.EXCLUDED_LIST_VALUE, response = GenericResponse.class)
    public Response excludedList(ExcludedList data
    ) {
        EcoFacturaManager manager = null;
        GenericResponseList response = new GenericResponseList();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            if (data.getAccounts().isEmpty()) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/excludedList:  data accounts in request is empty");
                return Response.ok(response).build();
            }
            List<Boolean> responseList = new ArrayList<Boolean>();
            for (Account b : data.getAccounts()) {
                responseList.add(manager.updateSelectedByIdgc(b.getSelected(), b.getClient()));
            }
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            response.setData(responseList);
            return Response.ok(response).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicExcludedList("excludedList", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/notifycp/",project="EcofacturaApis")
    @Path("notifycp/")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.NOTIFY_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.NOTIFY_VALUE, response = GenericResponse.class)
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response notifycp(Notify data) {
        EcoFacturaManager manager = null;
        LogEcofacturaDto dataLog = null;
        GenericResponse response = new GenericResponse();
        try {
            if (data.getBillingAccount() == null && data.getServiceAccount() == null) {
                response.setCode(Constants.CODEQUERYERROR);
                response.setDescription(Constants.NODATA);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notifycp:  data billAccount and sericeAccount in request is null");
                return Response.ok(response).build();
            }
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);

            dataLog = new LogEcofacturaDto();
            dataLog.setAccount(data.getBillingAccount());
            dataLog.setNEW(new Gson().toJson(data));
            dataLog.setOld(null);
            dataLog.setType(Constants.NOTIFY);
            dataLog.setUser(data.getLoginName());
            manager.insertLog(dataLog);

            return Response.ok(response).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicNotifycp("notifycpt", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/notify/",project="EcofacturaApis")
    @Path("notify/")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.NOTIFY_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.NOTIFY_VALUE, response = GenericResponse.class)
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response notify(final NotifyEcoFacturaModel request) throws  TransformerConfigurationException, TransformerConfigurationException, ParseException, Exception{
        EcoFacturaManager manager = null;
        GenericResponse genericResponse = new GenericResponse();
        List<InvoiceList> response;
        KannelAdapterServiceProvider service = null;
        EmailServiceProvider serviceEmail = null;
        SFtpDriverPrint ftpDriver = null;
        SimpleDateFormat df = new SimpleDateFormat(Constants.DATE_FORMAT);
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            HashMap<String, String> paramsDb = manager.listAllParam();
            ftpDriver = new SFtpDriverPrint();
            if (Constants.G.equals(request.getType()) || Constants.GRP.equals(request.getType())) {
                GroupDto groupDTO = manager.getGroupsByGrupoCug(request.getGroup());
                if (groupDTO == null) {
                    genericResponse.setCode(Constants.CODENORECORDS);
                    genericResponse.setDescription(Constants.NORECORDS_GROUPS);
                    NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notify:  groupDto is null with value: "+ request.getGroup());
                } else {
                    NotifySendingEcoFacturaDto notify = new NotifySendingEcoFacturaDto();
                    notify.setUuid(UUID.randomUUID().toString());
                    notify.setSendType(request.getType());
                    notify.setJson(new Gson().toJson(request));
                    manager.InsertSendingEcoFactura(notify);
                    genericResponse.setCode(Constants.CODESUCCESS);
                    genericResponse.setDescription(Constants.SUCCESS);
                }
            } else {
                if (request.getAllClient()) {
                	
                	 NotifySendingEcoFacturaDto notify = new NotifySendingEcoFacturaDto();
                     notify.setUuid(UUID.randomUUID().toString());
                     notify.setSendType(request.getType());
                     notify.setJson(new Gson().toJson(request));
                     manager.InsertSendingEcoFactura(notify);
                     genericResponse.setCode(Constants.CODESUCCESS);
                     genericResponse.setDescription(Constants.SUCCESS);
             
                } else {
                    response = manager.getInvoiceAcctCodeAndBillCycle(request.getBillingAccount(), request.getDate());
                    if (response.isEmpty()) {
                        genericResponse.setCode(Constants.CODENORECORDS);
                        genericResponse.setDescription(Constants.NORECORDS);
                        NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notify:  response is empty with value: "+ request.getBillingAccount());
                    } else {
                        AccountBillDTO responseAccountBill = manager.selectByIdIntegration(request.getBillingAccount());
                        if (responseAccountBill == null) {
                            genericResponse.setCode(Constants.CODENORECORDS);
                            genericResponse.setDescription(Constants.NORECORDS);
                            NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notify:  responseAccountBill is empty with value: "+ request.getBillingAccount());
                        } else {
                            service = new KannelAdapterServiceProvider(paramsDb.get("SMS_SERVICE_URL_NOTIFY_ECOFACTURA"));
                            SendSmsEmails sendSmsEmails = new SendSmsEmails();
                            LogEcofacturaDto dto2 = new LogEcofacturaDto();
                            GeneralResponse generalResponse;
                            for (InvoiceList dto : response) {
                            	
                            	  String email = "";
	                        		if(request.getEmail()!=null) {
	                              	  for(int a=0; a<request.getEmail().size(); a++) {
	                              		email = email+request.getEmail().get(a).getEmail();
	                              	  }
	                        		}
                            	
                            	LogEcofacturaNewDTO logEcofacturaNewDTO = new LogEcofacturaNewDTO();
                            	logEcofacturaNewDTO.setBillingAccount(responseAccountBill.getIntegrationid());
                            	logEcofacturaNewDTO.setTypeNotification("Individual");
                            	logEcofacturaNewDTO.setLoginName(request.getLoginName());
                            	logEcofacturaNewDTO.setName(responseAccountBill.getName());
                            	logEcofacturaNewDTO.setClientAccount(responseAccountBill.getClient());
                            	logEcofacturaNewDTO.setMediaTypeNew(responseAccountBill.getBillmedium());
                            	logEcofacturaNewDTO.setEmail(email);
                            	logEcofacturaNewDTO.setContact(responseAccountBill.getPhone());
                            	logEcofacturaNewDTO.setBillAcctFather(request.getBillingAccount());
                            	logEcofacturaNewDTO.setGroupType("Individual");
                            	
                            	LogEcofacturaOldDTO logOld= new LogEcofacturaOldDTO();
                            	logOld.setId(String.valueOf(responseAccountBill.getId()));
                            	logOld.setIdaccount(responseAccountBill.getIdaccount());
                            	logOld.setIntegrationid(request.getBillingAccount());
                            	logOld.setClient(responseAccountBill.getClient());
                            	logOld.setName(responseAccountBill.getName());
                            	logOld.setCycle(responseAccountBill.getCycle());
                            	logOld.setPhone(responseAccountBill.getPhone());
                            	logOld.setEmail(responseAccountBill.getEmail());
                            	logOld.setBillmedium(responseAccountBill.getBillmedium());
                            	logOld.setAddress(responseAccountBill.getAdress());
                            	logOld.setType(responseAccountBill.getType());
                            	logOld.setExonerated(responseAccountBill.getExonerated());
                            	logOld.setFacturadora(responseAccountBill.getFacturadora());
                            	logOld.setAgrupadora(responseAccountBill.getAgrupadora());
                            	logOld.setCreateDate(request.getDate());
                            	logOld.setSelected(responseAccountBill.getSelected());                            	
                            	
                                if ("S".equalsIgnoreCase(request.getNotifyType())) {
                                    service.excuteKannelAdapter(constructKannelRequest(Constants.COUNTRY_CODE_HN + dto.getSmsaddr(), dto.getBillCycleBegin(), dto.getBillCyleEnd(), dto.getBillCyleEnd(), dto.getCharge()));
                                    genericResponse.setCode(Constants.CODESUCCESS);
                                    genericResponse.setDescription(Constants.SUCCESS);
                                    
                                	dto2.setOld(new Gson().toJson(logOld));
                                	dto2.setNEW(new Gson().toJson(logEcofacturaNewDTO));
                                	dto2.setAccount(request.getBillingAccount());
                                	dto2.setIdNotifySendEcofct("");
                        			dto2.setMessage("OK");
                        			dto2.setType("NOTIFY");
                        			dto2.setUser(request.getLoginName());
                        			manager.insertLogEcofactura(dto2);
                        			
                                } else if ("E".equalsIgnoreCase(request.getNotifyType())) {
                                    InvoiceUtils utilsInvoice = new InvoiceUtils();
                                    ListenerDistFileDTO dtoDistFile = manager.selectDistFileByAcctcode(responseAccountBill.getIntegrationid());
                                    if (dtoDistFile != null) {
                                        switch (responseAccountBill.getBillmedium()) {
                                            case Constants.SOLO_ECOFACTURA:
                                                if ("1".equalsIgnoreCase(responseAccountBill.getSelected()) || "0".equalsIgnoreCase(responseAccountBill.getSelected())) {
                                                    // ENVIA LA FACTURA POR CORREO
                                                	generalResponse = sendSmsEmails.sendEmails(request.getEmail()!=null?request.getEmail():null, responseAccountBill, dto, manager.getInvoiceB64(dto.getUuid()).replace(Constants.BASE_64_DATA, ""),paramsDb);
                                                	 dto2.setOld(new Gson().toJson(logOld));
                                                     dto2.setNEW(new Gson().toJson(logEcofacturaNewDTO));
                                                     dto2.setAccount(request.getBillingAccount());
                                                     dto2.setIdNotifySendEcofct("");
                                                     dto2.setMessage("Respuesta de notificacion; Codigo: "+generalResponse.getCode() + " Descripcion: "+ generalResponse.getMessage());
                                                     dto2.setType("NOTIFY");
                                                     dto2.setUser(request.getLoginName());
                                     				manager.insertLogEcofactura(dto2);
                                                }
                                                break;
                                            case Constants.ECO_Y_FISICA:
                                            	generalResponse = sendSmsEmails.sendEmails(request.getEmail()!=null?request.getEmail():null, responseAccountBill, dto, manager.getInvoiceB64(dto.getUuid()).replace(Constants.BASE_64_DATA, ""),paramsDb);   
                                                dto2.setOld(new Gson().toJson(logOld));
                                                dto2.setNEW(new Gson().toJson(logEcofacturaNewDTO));
                                                dto2.setAccount(request.getBillingAccount());
                                                dto2.setIdNotifySendEcofct("");
                                                dto2.setMessage("Respuesta de notificacion; Codigo: "+generalResponse.getCode() + " Descripcion: "+ generalResponse.getMessage());
                                                dto2.setType("NOTIFY");
                                                dto2.setUser(request.getLoginName());
                                				manager.insertLogEcofactura(dto2);
                                                break;
                                            default:
                                        }
                                    }
                                    genericResponse.setCode(Constants.CODESUCCESS);
                                    genericResponse.setDescription(Constants.SUCCESS);
                                    
                                }else if ("P".equalsIgnoreCase(request.getNotifyType())) {
                                    ListenerDistFilePrintDTO dtoDist=null;
                                    boolean isExo=false;
                                    if(request.getDate().substring(6,8).contains("94")){
                                        dtoDist = manager.ListenerDistExoPrintByAcctCycle(request.getDate(), request.getBillingAccount());
                                        isExo=true;
                                    }else{
                                        dtoDist = manager.ListenerDistNormalPrintByAcctCycle(request.getDate(), request.getBillingAccount());
                                    }
                                    if (dtoDist != null) {
                                        InvoiceUtils utilsInvoice = new InvoiceUtils();
                                        try {
                                            switch (responseAccountBill.getBillmedium()) {
                                            case Constants.SOLO_FISICA:
                                                    if ("1".equalsIgnoreCase(responseAccountBill.getSelected())) {
                                                        // ENVIA LA FACTURA PARA IMPRESION
                                                        sendPrint(request, manager,utilsInvoice,ftpDriver,paramsDb,dtoDist,request.getBillingAccount(),isExo, dto);
                                                        dto2.setOld(new Gson().toJson(logOld));
                                                        dto2.setNEW(new Gson().toJson(logEcofacturaNewDTO));
                                                        dto2.setAccount(request.getBillingAccount());
                                                        dto2.setIdNotifySendEcofct("");
                                                        dto2.setMessage("OK");
                                                        dto2.setType("NOTIFY");
                                                        dto2.setUser(request.getLoginName());
                                        				manager.insertLogEcofactura(dto2);
                                                    }
                                                    break;
                                                case Constants.ECO_Y_FISICA:
                                                    if ("1".equalsIgnoreCase(responseAccountBill.getSelected())) {
                                                        // ENVIA LA FACTURA PARA IMPRESION
                                                        sendPrint(request, manager,utilsInvoice,ftpDriver,paramsDb,dtoDist,request.getBillingAccount(),isExo, dto);
                                                        dto2.setOld(new Gson().toJson(logOld));
                                                        dto2.setNEW(new Gson().toJson(logEcofacturaNewDTO));
                                                        dto2.setAccount(request.getBillingAccount());
                                                        dto2.setIdNotifySendEcofct("");
                                                        dto2.setMessage("OK");
                                                        dto2.setType("NOTIFY");
                                                        dto2.setUser(request.getLoginName());
                                        				manager.insertLogEcofactura(dto2);
                                                    }
                                                    break;
                                                default:
                                            }
                                            genericResponse.setCode(Constants.CODESUCCESS);
                                            genericResponse.setDescription(Constants.SUCCESS);
                                        }  catch (Exception e) {
                                                genericResponse.setCode(Constants.CODEERROR);
                                                genericResponse.setDescription(e.getMessage());
                                                LOGGER.error(e.getMessage()+", Cliente: "+dto.getAcctCode()+" Ciclo: "+request.getDate());
                                        }
                                    }
                                    
                                }
                            }
                        }
                    }
                }
            }
            return Response.ok(genericResponse).build();
        } catch (Exception e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            genericResponse.setCode(Constants.CODEERROR);
            genericResponse.setDescription(e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.ok(genericResponse).build();
        } finally {
            NewRelicImpl.addNewRelicNotify("notify", request, genericResponse);
            ftpDriver.disconet();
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/notifyByNoInvoice/{numberInvoice}",project="EcofacturaApis")
    @Path("notifyByNoInvoice/{numberInvoice}")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.NOTIFY_BY_NO_INVOICE_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.NOTIFY_BY_NO_INVOICE_VALUE, response = GenericResponse.class)
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response notifyByNoInvoice(@ApiParam(name = InvoiceSwaggerConstant.NUMBER_INVOICE, example = "000-999-01-02257135", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam(InvoiceSwaggerConstant.NUMBER_INVOICE) String numberInvoice
    ) {
        EcoFacturaManager manager = null;
        GenericResponse response = new GenericResponse();
        EmailServiceProvider serviceEmail = null;
        SimpleDateFormat df = new SimpleDateFormat(Constants.DATE_FORMAT);
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            HashMap<String, String> paramsDb = manager.listAllParam();
            InvoiceDto data = manager.findNoInvoice(numberInvoice);
            if (data == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.DONTEXIST);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notifyByNoInvoice:  data is null with value: "+ numberInvoice);
                return Response.ok(response).build();
            } else {
                AccountBillDTO accountBill = manager.selectByIdIntegration(data.getAcctCode());
                if (accountBill == null) {
                    response.setCode(Constants.CODENORECORDS);
                    response.setDescription(Constants.NORECORDS);
                    NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notifyByNoInvoice:  accountBill is null with value: "+ data.getAcctCode());
                } else {
                    boolean sendEmail = false;
                    serviceEmail = new EmailServiceProvider(paramsDb.get("EMAIL_SERVICE_PROVIDER_FACTURA_PROFORMA"));
                    String notify = manager.selectNotifyByIdProcess(data.getIdProcess());
                    if (Constants.SOLO_ECOFACTURA.equalsIgnoreCase(accountBill.getBillmedium())) {
                        sendEmail = true;
                    } else if (Constants.SOLO_FISICA.equalsIgnoreCase(accountBill.getBillmedium())) {
                        // AGREGAR A LA COLA
                        sendMessage(notify.replace(Constants.MOVIL_INVOICING, Constants.PRINT_INVOICING),paramsDb);
                    } else if (Constants.ECO_Y_FISICA.equalsIgnoreCase(accountBill.getBillmedium())) {
                        sendEmail = true;
                        // AGREGAR A LA COLA
                        sendMessage(notify.replace(Constants.MOVIL_INVOICING, Constants.PRINT_INVOICING),paramsDb);
                    }
                    if (sendEmail) {
                        SentDTO sendTo = new SentDTO();
                        String[] emails = accountBill.getEmail().split(";");
                        for (String ml : emails) {
                            ToDto email = new ToDto();
                            email.setTo(ml);
                            sendTo.getSend().add(email);
                        }
                        AttachmentsDTO attachments = new AttachmentsDTO();
                        AttachmentDto file = new AttachmentDto();
                        file.setAttachContent(manager.getInvoiceB64(data.getUuid()).replace(Constants.BASE_64_DATA, ""));
                        file.setAttachName(data.getBillingcycleid() + data.getPrimaryidentity() + Constants.PDF_EXTENSION);
                        file.setMimeType(Constants.BASE_64_MYME);
                        attachments.getAttachments().add(file);
                        serviceEmail.sendMessage(Constants.INVOICE_ECOFACTURA + df.format(Calendar.getInstance().getTime()), sendTo, "",
                                Constants.INVOICE_ECOFACTURA, Constants.INVOICE_ECOFACTURA_FILE + data.getBillingcycleid() + data.getPrimaryidentity() + Constants.PDF_EXTENSION, attachments);
                    }

                    response.setCode(Constants.CODESUCCESS);
                    response.setDescription(Constants.SUCCESS);
                }
            }
            return Response.ok(response).build();
        } catch (PersistenceException | MalformedURLException | JMSException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicNotifyByNoInvoice("notifyByNoInvoice", numberInvoice, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/excludedList/group/",project="EcofacturaApis")
    @Path("excludedList/group")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.EXCLUDED_LIST_BY_GROUP_200, response = GenericResponseList.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.EXCLUDED_LIST_BY_GROUP_VALUE, response = GenericResponseList.class)
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response excludedListGroup(ExcludedGrupList data
    ) {
        EcoFacturaManager manager = null;
        GenericResponseList response = new GenericResponseList();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            List<Boolean> responseList = new ArrayList<Boolean>();

            for (Group a : data.getGroups()) {
                responseList.add(manager.updateGroupSelected(a.getSelected(), a.getIdGroup()));
            }
            response.setData(responseList);
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            return Response.ok(response).build();
        } catch (PersistenceException e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicExcludedListGroup("excludedList/group", data, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/notify/{numberInvoice}",project="EcofacturaApis")
    @Path("notify/{numberInvoice}") // ELIMINAR
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.NOTIFY_BY_NO_INVOICE_200, response = GenericResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.NOTIFY_BY_NO_INVOICE_VALUE, response = GenericResponse.class)
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response notifyNoInvoice(@ApiParam(name = InvoiceSwaggerConstant.NUMBER_INVOICE, example = "000-999-01-02257135", required = true, value = InvoiceSwaggerConstant.VALID_STRING) @PathParam("numberInvoice") String numberInvoice
    ) {
        EcoFacturaManager manager = null;
        GenericResponse response = new GenericResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);
            InvoiceDto data = manager.findNoInvoice(numberInvoice);
            if (data == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.DONTEXIST);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/notify:  data is null with value: "+ numberInvoice);
                return Response.ok(response).build();
            }
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            return Response.ok(response).build();
        } catch (Exception e) {
            NewRelicImpl.addNewRelicError(e);
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicGetNotify("notify", numberInvoice, response);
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
    @Log(value = Constants.DATASOURCE, valueMethod = "/logEcofactura/",project="EcofacturaApis")
    @Path("logEcofactura")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = InvoiceSwaggerConstant.LOG_ECOFACTURA_200,response = LogEcofacturaResponse.class)
        ,
    @ApiResponse(code = 400, message = InvoiceSwaggerConstant.ERROR_400_MESSAGE)
        ,
    @ApiResponse(code = 401, message = InvoiceSwaggerConstant.ERROR_401_MESSAGE)
        ,
    @ApiResponse(code = 404, message = InvoiceSwaggerConstant.ERROR_404_MESSAGE)
        ,
    @ApiResponse(code = 500, message = InvoiceSwaggerConstant.ERROR_500_MESSAGE)})
    @ApiOperation(value = InvoiceSwaggerConstant.LOG_ECOFACTURA_VALUE,response = LogEcofacturaResponse.class)
    public Response LogEcofacturaQuery(LogQuery data) {
        EcoFacturaManager manager = null;
        LogEcofacturaResponse response = new LogEcofacturaResponse();
        try {
            ServiceSessionEJBLocal<EcoFacturaManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (EcoFacturaManager) serviceSession.getSessionDataSource(EcoFacturaManager.class, Constants.DATASOURCE);

            try {
                Validate.validateLog(data);
            } catch (GenericException e) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(e.getMessage());
                NewRelicImpl.addNewRelicError(e);
                return Response.ok(response).build();
            }

            List<LogEcofacturaDto> account = null;

            if (data.getUser() != null) {
                account = manager.GetLogByDate(data, true);
            } else {
                account = manager.GetLogByDate(data, false);
            }

            if (account == null) {
                response.setCode(Constants.CODENORECORDS);
                response.setDescription(Constants.NORECORDS);
                NewRelicImpl.addNewRelicErrorMessage("ApiEcoFactura/logEcofactura:  account is null");
                return Response.ok(response).build();
            }
            response.setCode(Constants.CODESUCCESS);
            response.setDescription(Constants.SUCCESS);
            response.setData(account);
            return Response.ok(response).build();
        } catch (PersistenceException e) {
            LOGGER.error(Constants.QUERYERROR + e.getMessage());
            NewRelicImpl.addNewRelicError(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(Constants.QUERYERROR).build();
        } finally {
            NewRelicImpl.addNewRelicLogEcofactura("logEcofactura", data, response);
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(Constants.QUERYERROR + e.getMessage());
                }
            }
        }
    }

    private TaskRequestType constructKannelRequest(final String msisdn, final String beginInit, final String beginEnd, final String dueDate, final String amount) {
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
        param.setValue("Tu factura postpago del " + beginInit + " al " + beginEnd + " se emitio por $. " + amount + ", vence el " + dueDate + ". Haz tu pago en b.tigo.com/py70biqybg o en puntos Tigo Money");
        params.getParameter().add(param);
        request.setParameters(params);
        return request;
    }

    public void sendMessage(final String msg,HashMap<String, String> params) throws JMSException {
        TopicConnection topicConnection = null;
        TopicSession session = null;
        try {
            Properties properties = new Properties();
            InitialContext ctx = null;
            properties.put(javax.naming.Context.INITIAL_CONTEXT_FACTORY, params.get("INITIAL_CONTEXT_FACTORY"));
            properties.put(javax.naming.Context.PROVIDER_URL, params.get("PROVIDER_URL"));
            ctx = new InitialContext(properties);
            if (targetCF == null) {
                targetCF = (TopicConnectionFactory) ctx.lookup(params.get("INVOICE_CF_MODULE"));
            }

            if (targetTopic == null) {
                targetTopic = (Topic) ctx.lookup(params.get("INVOICE_PRINT_MODULE"));
            }
            topicConnection = targetCF.createTopicConnection();
            topicConnection.setClientID("ClientService");
            session = topicConnection.createTopicSession(false, Session.AUTO_ACKNOWLEDGE);
            TopicSubscriber subscriber;

            subscriber = session.createDurableSubscriber(targetTopic, "SubsClient", "", false);
            TopicPublisher topicPublisher = session.createPublisher(targetTopic);
            TextMessage message = session.createTextMessage();
            message.setText(msg);
            topicPublisher.publish(message);
            topicPublisher.close();

            ////////////////////////////////////////
        } catch (NullPointerException ex) {
            LOGGER.error("No se encontro evento o configuracion para enviar el mensaje.");
            NewRelicImpl.addNewRelicError(ex);
            throw new NullPointerException("No se encontro evento o configuracion para enviar el mensaje.");
        } catch (Exception ex) {
            NewRelicImpl.addNewRelicError(ex);
            LOGGER.error(ex.getMessage());
        } finally {
            try {
                if (topicConnection != null) {
                    topicConnection.close();
                }
                if (session != null) {
                    session.close();
                }
            } catch (JMSException ignored) {

            }
            if (session != null) {
                session.close();
            }
        }
    }

    private boolean callToService(final String json, final HashMap<String, String> params) {
        try {

            URL url = new URL(params.get("NOTIFY_URL"));
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();
            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Failed : HTTP Error code : "
                        + conn.getResponseCode());
            }
            InputStreamReader in = new InputStreamReader(conn.getInputStream());
            BufferedReader br = new BufferedReader(in);
            String output;
            while ((output = br.readLine()) != null) {
                System.out.println(output);
            }
            conn.disconnect();
            return true;
        } catch (Exception e) {
            NewRelicImpl.addNewRelicError(e);
            System.out.println("Exception in NetClientGet:- " + e);
            return false;
        }

    }
    
	private void sendPrint(NotifyEcoFacturaModel request, EcoFacturaManager manager, InvoiceUtils utilsInvoice,
			SFtpDriverPrint ftpDriver, HashMap<String, String> params, ListenerDistFilePrintDTO dtoDist,
			final String account, final Boolean isExo, InvoiceList invoiceList)
			throws IOException, PersistenceException, ParseException, TransformerConfigurationException, JAXBException,
			Exception, TransformerConfigurationException, TransformerConfigurationException {
		
		ftpDriver.conection(params.get("FTP_IP_PRINT"), Integer.valueOf(params.get("FTP_PORT_PRINT")),
				params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
		CreateNormalSp createSP = new CreateNormalSp();
		String fileName = "";
		String typeFac = (isExo) ? "BillrunExonerados" : "BillrunNormal";
		
		int flag = 0;
		if (invoiceList.getAccountInfo5() != null) {
			if (invoiceList.getAccountInfo5().contains("Unificada")) {
				flag =1;
				
				try (FileInputStream template = new FileInputStream(params.get("DIR_TEMPLATE_UNIFIED"))) {
					String[] responseDta = createSP.createSpUnified(utilsInvoice.returnText(template, true),
							utilsInvoice.getResultNormal(dtoDist.getXml()), dtoDist, params, isExo);
					
					fileName = params.get("PREFIX_FILENAME_PRINT") + dtoDist.getId() + params.get("FILENAME_NORMAL");
					String routeId = dtoDist.getRouteId();
					if (!"".equalsIgnoreCase(request.getLocation()) && ("01".equalsIgnoreCase(request.getLocation())
							|| "02".equalsIgnoreCase(request.getLocation()) || "03".equalsIgnoreCase(request.getLocation()))) {
						routeId = request.getLocation();
					}
					ftpDriver.saveFileEcoFactura(responseDta[0].getBytes(), fileName, true, request.getDate(), routeId, 1);
					manager.insertLogPrintEco(utilsInvoice.contructPrintInvoice("1", null, account, typeFac,
							Integer.valueOf(responseDta[1]), request.getLoginName(), request.getDate(), dtoDist.getId()));
				  } catch (Exception e) {
					manager.insertLogPrintEco(utilsInvoice.contructPrintInvoice("-1", e.getMessage(), account, typeFac, 0,
							request.getLoginName(), request.getDate(), dtoDist.getId()));
					NewRelicImpl.addNewRelicError(e);
			      }
			} 
		} 
		
		if(flag==0) {
		  try (FileInputStream template = new FileInputStream(params.get("DIR_TEMPLATE_NORMAL"))) {
			String[] responseDta = createSP.createSp(utilsInvoice.returnText(template, true),
					utilsInvoice.getResultNormal(dtoDist.getXml()), dtoDist, params, isExo);
			fileName = params.get("PREFIX_FILENAME_PRINT") + dtoDist.getId() + params.get("FILENAME_NORMAL");
			String routeId = dtoDist.getRouteId();
			if (!"".equalsIgnoreCase(request.getLocation()) && ("01".equalsIgnoreCase(request.getLocation())
					|| "02".equalsIgnoreCase(request.getLocation()) || "03".equalsIgnoreCase(request.getLocation()))) {
				routeId = request.getLocation();
			}
			ftpDriver.saveFileEcoFactura(responseDta[0].getBytes(), fileName, true, request.getDate(), routeId, 1);
			manager.insertLogPrintEco(utilsInvoice.contructPrintInvoice("1", null, account, typeFac,
					Integer.valueOf(responseDta[1]), request.getLoginName(), request.getDate(), dtoDist.getId()));
		  } catch (Exception e) {
			manager.insertLogPrintEco(utilsInvoice.contructPrintInvoice("-1", e.getMessage(), account, typeFac, 0,
					request.getLoginName(), request.getDate(), dtoDist.getId()));
			NewRelicImpl.addNewRelicError(e);
	      }
		}
    }

}
