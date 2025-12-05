
package hn.com.tigo.invoice;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.invoice.dto.AddProcessFileExoDTO;
import hn.com.tigo.invoice.dto.UpdateListenerProcessFileExoDTO;
import hn.com.tigo.invoice.swaggerResponses.AddListenerProcessFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ListenerDistFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ListenerProcessFileExoResponse;
import hn.com.tigo.invoice.swaggerResponses.ResponseAllPerCycles;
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
    
    public static void addNewRelic(String appId, ListenerProcessFileExoResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicListenerDistFileExo(String appId, String ciclo, String param, ListenerDistFileExoResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (ciclo != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("param", param);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicUpdateListProcessFileExo(String appId, UpdateListenerProcessFileExoDTO request, ListenerProcessFileExoResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("status", request.getStatus());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicNewCycleExo(String appId, AddProcessFileExoDTO request, AddListenerProcessFileExoResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("cycle", request.getCycle());
                NewRelic.addCustomParameter("path", request.getPath());
                NewRelic.addCustomParameter("company", request.getCompany());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicPreInvoicePDFExo(String appId, String id, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("response" ,response);
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicGetStatsListenerDistFileExo(String appId, String id, ResponseAllPerCycles response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);

                NewRelic.addCustomParameter("responseAll", response.getResponseAll().toString());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicGetStatsPrintListenerDistFileExo(String appId, String id, String type, String routeId, String company, ResponseAllPerCycles response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);
            NewRelic.addCustomParameter("type", type);
            NewRelic.addCustomParameter("routeId", routeId);
            NewRelic.addCustomParameter("company", company);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
}
