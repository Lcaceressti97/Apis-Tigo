
package hn.tigo.com.ecofactura;

import com.newrelic.api.agent.NewRelic;
import hn.tigo.com.ecofactura.dto.NotifyEcoFacturaModel;
import hn.tigo.com.ecofactura.request.Configuration;
import hn.tigo.com.ecofactura.request.ExcludedGrupList;
import hn.tigo.com.ecofactura.request.ExcludedList;
import hn.tigo.com.ecofactura.request.LogQuery;
import hn.tigo.com.ecofactura.request.Notify;
import hn.tigo.com.ecofactura.response.ExcludedListResponse;
import hn.tigo.com.ecofactura.response.GenericResponse;
import hn.tigo.com.ecofactura.response.GenericResponseList;
import hn.tigo.com.ecofactura.response.LogEcofacturaResponse;
import hn.tigo.com.ecofactura.response.QueryConfigAccountResponse;
import hn.tigo.com.ecofactura.response.QueryGroupResponse;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Leovijil
 */
public class NewRelicImpl {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(NewRelicImpl.class);
    
    public static void addNewRelicExcluded(String appId, String billaccount, ExcludedListResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", billaccount);
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGroups(String appId, String billaccount, QueryGroupResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", billaccount);
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGroupsAcountBilling(String appId, String billaccount, String type, QueryGroupResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", billaccount);
            NewRelic.addCustomParameter("type", type);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGroupsAcountService(String appId, String service, String type, QueryGroupResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("service", service);
            NewRelic.addCustomParameter("type", type);
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicAccount(String appId, String billaccount, QueryConfigAccountResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", billaccount);
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicConfiguration(String appId, Configuration data, GenericResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", data.getBillingAccount());
            NewRelic.addCustomParameter("email", data.getEmail());
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicExcludedList(String appId, ExcludedList data, GenericResponseList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", data.getBillingAccount());
            NewRelic.addCustomParameter("idGroup", String.valueOf(data.getIdGroup()));
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicNotifycp(String appId, Notify data, GenericResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", data.getBillingAccount());
            NewRelic.addCustomParameter("type", String.valueOf(data.getType()));
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicNotify(String appId, NotifyEcoFacturaModel data, GenericResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("billaccount", data.getBillingAccount());
            NewRelic.addCustomParameter("type", String.valueOf(data.getType()));
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicNotifyByNoInvoice(String appId, String numberInvoice, GenericResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("numberInvoice", numberInvoice);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicExcludedListGroup(String appId, ExcludedGrupList request, GenericResponseList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("integrationId", request.getIntegrationId());
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetNotify(String appId, String numberInvoice, GenericResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("numberInvoice", numberInvoice);
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicLogEcofactura(String appId, LogQuery request, LogEcofacturaResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("account", request.getAccount());
            NewRelic.addCustomParameter("idIntegration", request.getIdIntegration());
            
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    /**
     * The method register errors in metric the new relic
     * @param message
     */
    public static void addNewRelicError(Throwable message) {
        try {
            NewRelic.noticeError(message);
        } catch (Exception ex) {
        	ex.printStackTrace();
        }
    }
    
    /**
     * The method register errors in metric the new relic
     * @param message
     */
    public static void addNewRelicErrorMessage(String message) {
        try {
            NewRelic.noticeError(message);
        } catch (Exception ex) {
        	ex.printStackTrace();
        }
    }
}
