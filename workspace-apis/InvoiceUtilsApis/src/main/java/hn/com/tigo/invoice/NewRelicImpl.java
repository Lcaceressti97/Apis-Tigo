
package hn.com.tigo.invoice;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.swaggerResponses.AcusesAllPerCiclosResponse;
import hn.com.tigo.invoice.swaggerResponses.CyclesCompaniesResponse;
import hn.com.tigo.invoice.swaggerResponses.EmailsNotifyResponse;
import hn.com.tigo.invoice.swaggerResponses.GrafStatsCycleResponse;
import hn.com.tigo.invoice.swaggerResponses.XMLResponse;
import hn.com.tigo.invoice.swaggerResponses.XmlByIdResponse;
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
    
    public static void addNewRelic(String appId, String ciclo, String subscriber, XMLResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (ciclo != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
                NewRelic.addCustomParameter("xml", response.getXml());
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("subscriber", subscriber);
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicXmlById(String appId, String id, XmlByIdResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("xml", response.getXml());
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicXmlFile(String appId, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("response" ,response);
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicCompanies(String appId, CyclesCompaniesResponse response) {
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
    
    public static void addNewRelicAllPerCiclos(String appId, AcusesAllPerCiclosResponse response) {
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
    
    public static void addNewRelicReProcessCycle(String appId, String typeProcess, String id, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("typeProcess", typeProcess);
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicGrafStats(String appId, GrafStatsCycleResponse response) {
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
    
    public static void addNewRelicEmailsNotify(String appId, EmailsNotifyResponse response) {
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
    
    public static void addNewRelicGetByUUID(String appId, String id, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("response", response);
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
