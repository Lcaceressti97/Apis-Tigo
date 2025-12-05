
package hn.com.tigo.invoice;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.GeneralResponseProforma;
import hn.com.tigo.invoice.dto.NotifyEmailResumeModel;
import hn.com.tigo.invoice.dto.RequestProforma;
import hn.com.tigo.invoice.dto.UpdateProcessFileResumeDTO;
import hn.com.tigo.invoice.swaggerResponses.ResponseEmailsResumeProf;
import hn.com.tigo.invoice.swaggerResponses.ResponseGruposResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseListGroupFilesPrint;
import hn.com.tigo.invoice.swaggerResponses.ResponseListenerProcessFileResume;
import hn.com.tigo.invoice.swaggerResponses.ResponsePost;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsByCycleResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsFtpByCycleResume;
import hn.com.tigo.invoice.swaggerResponses.ResponseStatsResume;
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
    
    public static void addNewRelic(String appId, String type, String subscriber, String current, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (type != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("type", type);
                NewRelic.addCustomParameter("subscriber", subscriber);
                NewRelic.addCustomParameter("current", current);
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicByCustCodeResume(String appId, String type, String custCode, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (type != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("type", type);
                NewRelic.addCustomParameter("custCode", custCode);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicB64PDFResume(String appId, String uuid, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (uuid != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuid", uuid);
                NewRelic.addCustomParameter("response", response);
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicNotifyResume(String appId, NotifyEmailResumeModel request, ResponsePost response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuidResume", request.getUuidResume());
                NewRelic.addCustomParameter("periodoFacturado", request.getPeriodoFacturado());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicUpdateFileResume(String appId, UpdateProcessFileResumeDTO request, ResponsePost response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("status", request.getStatus());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicEmailsResumeProf(String appId, String id, ResponseEmailsResumeProf response) {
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
    
    public static void addNewRelicListenerProcessFileResume(String appId, ResponseListenerProcessFileResume response) {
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
    
    public static void addNewRelicStatsByCycle(String appId, String cycle, ResponseStatsFtpByCycleResume response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (cycle != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("cycle", cycle);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllStatsResume(String appId, ResponseStatsResume response) {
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
    
    public static void addNewRelicStatsByCycleResume(String appId, String id, ResponseStatsByCycleResume response) {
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
    
    public static void addNewRelicStatsResumeCycles(String appId, ResponseStatsResume response) {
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
    
    public static void addNewRelicCuentasProforma(String appId, RequestProforma request, GeneralResponseProforma response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("customerName", response.getCustomerName());
                NewRelic.addCustomParameter("issueDate", response.getIssueDate());
                NewRelic.addCustomParameter("documentNumber", request.getDocumentNumber());
                NewRelic.addCustomParameter("billCycleInvoice", request.getBillCycleInvoice());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicGruoupsByCycle(String appId, String id, ResponseGruposResume response) {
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
    
    public static void addNewRelicGruoupsByCycle(String appId, String id, String acctCode, ResponseGruposResume response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("acctCode", acctCode);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicProcessResumePrint(String appId, ResponseListenerProcessFileResume response) {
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
    
    public static void addNewRelicPrintByGroup(String appId, String id, String group, ResponseListGroupFilesPrint response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("group", group);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicFilesPrintByAcctCodeGroup(String appId, String id, String acctCode, String group, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("acctCode", acctCode);
                NewRelic.addCustomParameter("group", group);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicLocalitiesByAcct(String appId, String id, String acctCode, String group, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("acctCode", acctCode);
                NewRelic.addCustomParameter("group", group);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicClientInCycle(String appId, String id, String acctCode, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("acctCode", acctCode);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
}
