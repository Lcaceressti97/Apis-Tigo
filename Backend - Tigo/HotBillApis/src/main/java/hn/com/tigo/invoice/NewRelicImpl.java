
package hn.com.tigo.invoice;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.invoice.dto.CreateAutomaticProcessModel;
import hn.com.tigo.invoice.swaggerResponses.AllProcessFileResponse;
import hn.com.tigo.invoice.swaggerResponses.StatusProcessFileResponse;
import hn.com.tigo.invoice.swaggerResponses.createAutomaticProcessResponse;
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
    
    public static void addNewRelicStatusProcessFile(String appId, String id, StatusProcessFileResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllProcessFile(String appId, AllProcessFileResponse response) {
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
    
    public static void addNewRelicCreateAutomaticProcess(String appId, CreateAutomaticProcessModel request, createAutomaticProcessResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("path", request.getPath());
                NewRelic.addCustomParameter("cycle", request.getCycle());
                NewRelic.addCustomParameter("nameFile", request.getNameFile());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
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
