package hn.com.tigo.invoice;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.invoice.dto.CiclosInvoiceLogsDTO;
import hn.com.tigo.invoice.dto.CreatedProcessFileDTO;
import hn.com.tigo.invoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.invoice.dto.NotifyModel;
import hn.com.tigo.invoice.dto.QueryGeneralInvoiceModel;
import hn.com.tigo.invoice.dto.RequestHistoryPrint;
import hn.com.tigo.invoice.dto.UpdatedProcessFileDTO;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyDetailResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyDetailValidateResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyResponse;
import hn.com.tigo.invoice.responses.ReProcessFileNotifySinInvoiceResponse;
import hn.com.tigo.invoice.responses.ResponseAllPerCycles;
import hn.com.tigo.invoice.responses.ResponseAllStats;
import hn.com.tigo.invoice.responses.ResponseConfigAccount;
import hn.com.tigo.invoice.responses.ResponseConfigStatus;
import hn.com.tigo.invoice.responses.ResponseCreateInvoiceProcessPrint;
import hn.com.tigo.invoice.responses.ResponseCyclesListenerProcess;
import hn.com.tigo.invoice.responses.ResponseExistCycle;
import hn.com.tigo.invoice.responses.ResponseHistoryPrint;
import hn.com.tigo.invoice.responses.ResponseInvoiceList;
import hn.com.tigo.invoice.responses.ResponseListenerDistFile;
import hn.com.tigo.invoice.responses.ResponseListenerDistFilePre;
import hn.com.tigo.invoice.responses.ResponseListenerDistFileUnified;
import hn.com.tigo.invoice.responses.ResponseListenerProcess;
import hn.com.tigo.invoice.responses.ResponseListenerProcessCycle;
import hn.com.tigo.invoice.responses.ResponseLogAnnotation;
import hn.com.tigo.invoice.responses.ResponseLogAnnotationData;
import hn.com.tigo.invoice.responses.ResponsePostMethod;
import hn.com.tigo.invoice.responses.ResponseQueryDetail;
import hn.com.tigo.invoice.responses.ResponseQueryGeneralInvoice;
import hn.com.tigo.invoice.responses.ResponseReenvio;
import hn.com.tigo.invoice.responses.ResponseStatsCycle;
import hn.com.tigo.invoice.responses.ResponseStatsFtp;
import hn.com.tigo.invoice.responses.ResponseStatsNotify;
import hn.com.tigo.invoice.responses.ResponseStatusModel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NewRelicImpl {

    private static final Logger LOGGER = LoggerFactory.getLogger(NewRelicImpl.class);

    /**
     * The method register errors in metric the new relic
     *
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
     *
     * @param message
     */
    public static void addNewRelicErrorMessage(String message) {
        try {
            NewRelic.noticeError(message);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void addNewRelicQueryGeneral(String appId, QueryGeneralInvoiceModel request, ResponseQueryGeneralInvoice response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("integrationId", request.getIntegrationId());
                NewRelic.addCustomParameter("documento", request.getDocumento());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicInsertLogInvoiceProcess(String appId, CiclosInvoiceLogsDTO request, ResponsePostMethod response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("id_invoice", request.getId_invoice());
                NewRelic.addCustomParameter("message", request.getMessage());

                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicAddNewCycle(String appId, CreatedProcessFileDTO request, ResponsePostMethod response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("path", request.getPath());
                NewRelic.addCustomParameter("cycle", request.getCycle());
                NewRelic.addCustomParameter("company", request.getCompany());

                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicUpdateListProcessFile(String appId, UpdatedProcessFileDTO request, ResponsePostMethod response) {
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

    public static void addNewRelicGetNotify(String appId, NotifyModel request, ResponseReenvio response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuids", request.getUuids().toString());

                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsNotifyStatusByCycle(String appId, String cycle, ResponseStatsNotify response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (cycle != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("cycle", cycle);

                NewRelic.addCustomParameter("responseStatsNotify", response.getResponseStatsNotify().toString());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsListenerDistFile(String appId, String id, ResponseAllPerCycles response) {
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

    public static void addNewRelicGetAllStatusInvoices(String appId, ResponseConfigStatus response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));

            NewRelic.addCustomParameter("status", response.getStatus().toString());
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetListenerDistFile(String appId, String query, String ciclo, String param, ResponseListenerDistFile response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("query", query);
            NewRelic.addCustomParameter("ciclo", ciclo);
            NewRelic.addCustomParameter("param", param);

            NewRelic.addCustomParameter("ListenerDistFile", response.getListenerDistFile().toString());
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetListenerDistFileUnified(String appId, String query, String ciclo, String param, ResponseListenerDistFileUnified response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("query", query);
            NewRelic.addCustomParameter("ciclo", ciclo);
            NewRelic.addCustomParameter("param", param);

            NewRelic.addCustomParameter("ListenerDistFile", response.getListenerDistFile().toString());
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetListenerDistFilePreFactura(String appId, String query, String param, ResponseListenerDistFilePre response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("query", query);
            NewRelic.addCustomParameter("param", param);

            NewRelic.addCustomParameter("ListenerDistFilePreFactura", response.getListenerDistFilePreFactura().toString());
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicExistListenerDistFile(String appId, String subscriber, hn.com.tigo.invoice.dto.GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("subscriber", subscriber);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetListenerProcessFile(String appId, ResponseListenerProcess response) {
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

    public static void addNewRelicGetCycleListenerProcessFile(String appId, ResponseCyclesListenerProcess response) {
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

    public static void addNewRelicGetListenerProcessFileByCycle(String appId, String cycle, ResponseListenerProcess response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("cycle", cycle);

            NewRelic.addCustomParameter("ListenerProcessFile", response.getListenerProcessFile().toString());
            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetBySubsCycle(String appId, String subscriber, String cycle, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("cycle", cycle);
            NewRelic.addCustomParameter("subscriber", subscriber);

            NewRelic.addCustomParameter("response", response);
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetpdfByUUID(String appId, String uuid, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("uuid", uuid);

            NewRelic.addCustomParameter("response", response);
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsByCycleFtp(String appId, String id, ResponseStatsFtp response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsByCycle(String appId, String id, ResponseStatsCycle response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetAllStats(String appId, ResponseAllStats response) {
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

    public static void addNewRelicLastStatsCycles(String appId, ResponseAllStats response) {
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

    public static void addNewRelicGetCustCode(String appId, String custCode, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("custCode", custCode);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetCustId(String appId, String custId, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("custId", custId);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetCustCodeAndBillCycle(String appId, String custCode, String billCycle, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("custCode", custCode);
            NewRelic.addCustomParameter("billCycle", billCycle);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetCustIdAndBillCycle(String appId, String custId, String billCycle, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("custId", custId);
            NewRelic.addCustomParameter("billCycle", billCycle);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetBySubscriber(String appId, String subscriber, String current, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("subscriber", subscriber);
            NewRelic.addCustomParameter("current", current);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetInvoiceStatus(String appId, String subscriber, String current, ResponseStatusModel response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("subscriber", subscriber);
            NewRelic.addCustomParameter("current", current);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetacctCode(String appId, String acctCode, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("acctCode", acctCode);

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

    public static void addNewRelicGetUpdateInvoicePDF(String appId, String idProcess, String processUpdate, String response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("idProcess", idProcess);
            NewRelic.addCustomParameter("processUpdate", processUpdate);
            NewRelic.addCustomParameter("response", response);
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicConfigAccount(String appId, String msisdn, ResponseConfigAccount response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("msisdn", msisdn);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetByNoInvoice(String appId, String id, ResponseQueryDetail response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicQueryByNoAndVoucherInvoice(String appId, String id, String type, ResponseQueryDetail response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);
            NewRelic.addCustomParameter("type", type);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetByNoInvoicePDF(String appId, String id, String response) {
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

    public static void addNewRelicQueryByIntegrationId(String appId, String integrationId, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("integrationId", integrationId);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetByIntegrationId(String appId, String integrationId, String type, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("integrationId", integrationId);
            NewRelic.addCustomParameter("type", type);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicNotifyEcoFactura(String appId, ResponsePostMethod response) {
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

    public static void addNewRelicGetListenerProcessFileCycle(String appId, String cycle, ResponseListenerProcessCycle response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("cycle", cycle);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicExistCycles(String appId, String cycle, ResponseExistCycle response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("cycle", cycle);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicReProcessInvoice(String appId, String id, ResponsePostMethod response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsPrintListenerDistFile(String appId, String id, String type, String routeId, String company, ResponseAllPerCycles response) {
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

    public static void addNewRelicGetStatsPrintListenerDistFileResume(String appId, String id, String type, String routeId, ResponseAllPerCycles response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);
            NewRelic.addCustomParameter("type", type);
            NewRelic.addCustomParameter("routeId", routeId);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetStatsPrintClientGroups(String appId, String uuid, String type, ResponseAllPerCycles response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("uuid", uuid);
            NewRelic.addCustomParameter("type", type);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetAllStatsPrintByGroupClientResume(String appId, String id, String type, String client, String group, ResponseAllPerCycles response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);
            NewRelic.addCustomParameter("type", type);
            NewRelic.addCustomParameter("client", client);
            NewRelic.addCustomParameter("group", group);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicCreateInvoiceProcessPrint(String appId, InvoiceProcessPrintDTO request, ResponseCreateInvoiceProcessPrint response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("typeProcess", request.getTypeProcess());
                NewRelic.addCustomParameter("idProcess", request.getIdProcess());

                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetHistoryPrint(String appId, RequestHistoryPrint request, ResponseHistoryPrint response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("typeProcess", request.getTypeProcess());
                NewRelic.addCustomParameter("idProcess", request.getIdProcess());

                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicLogAnnotationData(String appId, String idApp, String type, ResponseLogAnnotationData response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("idApp", idApp);
            NewRelic.addCustomParameter("type", type);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicLogAnnotation(String appId, String dateInit, String dateEnd, String api, ResponseLogAnnotation response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("dateInit", dateInit);
            NewRelic.addCustomParameter("dateEnd", dateEnd);
            NewRelic.addCustomParameter("api", api);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetAcctCode(String appId, String acctCode, ResponseInvoiceList response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("acctCode", acctCode);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetNotifyDetail(String appId, String id, ReProcessFileNotifyDetailResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetReProcessFileNotify(String appId, String id, ReProcessFileNotifyResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetReProcessFileNotifySinInvoice(String appId, String id, ReProcessFileNotifySinInvoiceResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    public static void addNewRelicGetReProcessFileNotifyValidate(String appId, String id, ReProcessFileNotifyDetailValidateResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
            NewRelic.addCustomParameter("id", id);

            NewRelic.addCustomParameter("responseCode", response.getCode());
            NewRelic.addCustomParameter("responseMessage", response.getDescription());
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

}
