
package hn.com.tigo.bank;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.bank.dto.BankFileWriteDTO;
import hn.com.tigo.bank.dto.BankIncluAndExcluDTO;
import hn.com.tigo.bank.dto.GeneralResponse;
import hn.com.tigo.bank.model.DeleteAllModel;
import hn.com.tigo.bank.model.DeleteListModel;
import hn.com.tigo.bank.model.FilesResponse;
import hn.com.tigo.bank.model.QueryAutoPayRequest;
import hn.com.tigo.bank.model.QueryAutoPayResponse;
import hn.com.tigo.bank.model.QueryBankRequest;
import hn.com.tigo.bank.model.QueryBankResponse;
import hn.com.tigo.bank.model.SaveLogModel;
import hn.com.tigo.bank.model.SetNotifyAddressRequest;
import hn.com.tigo.bank.model.UpdateBankRequest;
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
    
    public static void addNewRelicQueryByCycle(String appId, GeneralResponse response, String cycle) {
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
    public static void addNewRelicQueryAutoPay(String appId, QueryAutoPayResponse response, QueryAutoPayRequest request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));                
                NewRelic.addCustomParameter("isCycle", request.getIdCycle());   
                NewRelic.addCustomParameter("path", request.getPath());                   
                NewRelic.addCustomParameter("autoPayFiles", response.getAutoPayFiles().size());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicQueryBank(String appId, QueryBankResponse response, QueryBankRequest request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("idBank", request.getIdBank()); 
                NewRelic.addCustomParameter("uuid", request.getUuid()); 
                NewRelic.addCustomParameter("status", request.getStatus()); 
                NewRelic.addCustomParameter("bankFiles", response.getBankFiles().size()); 
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicUpdateBank(String appId, GeneralResponse response, UpdateBankRequest request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("autoPayFiles", request.getAutoPayFiles().size()); 
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicUpdateBankFile(String appId, GeneralResponse response, BankFileWriteDTO request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId()); 
                NewRelic.addCustomParameter("status", request.getStatus()); 
                NewRelic.addCustomParameter("cycleId", request.getCycleId()); 
                NewRelic.addCustomParameter("fileNamePay", request.getFileNamePay());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicSetNotifyAddress(String appId, GeneralResponse response, SetNotifyAddressRequest emails) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (emails != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("emails", String.join(";", emails.getEmails())); 
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicCreateIncluExclu(String appId, GeneralResponse response, BankIncluAndExcluDTO request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("numpla", request.getNumpla());
                NewRelic.addCustomParameter("numtar", request.getNumtar());
                NewRelic.addCustomParameter("status", request.getStatus());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicQueryIncluAndExcluByID(String appId, GeneralResponse response, String uuid) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (uuid != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuid", uuid);
                
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicUpdateFileStatus(String appId, GeneralResponse response, FilesResponse request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuid", request.getUuid());
                NewRelic.addCustomParameter("filename", request.getFileName());
                NewRelic.addCustomParameter("path", request.getPath());
                NewRelic.addCustomParameter("status", request.getStatus());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicGetDeleteAccount(String appId, GeneralResponse response, String uuid) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (uuid != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("uuid", uuid);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicCreateProcessDelete(String appId, GeneralResponse response, DeleteListModel request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("deleteList", request.getDeleteList().size());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    public static void addNewRelicGetDeleteAll(String appId, GeneralResponse response, DeleteAllModel request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("bankCode", request.getBankCode());
                NewRelic.addCustomParameter("cycle", request.getCycle());
                NewRelic.addCustomParameter("error", request.getError());
                NewRelic.addCustomParameter("quantity", request.getQuantity());                
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicGetFiles(String appId, GeneralResponse response, DeleteAllModel request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("bankCode", request.getBankCode());
                NewRelic.addCustomParameter("cycle", request.getCycle());
                NewRelic.addCustomParameter("error", request.getError());
                NewRelic.addCustomParameter("quantity", request.getQuantity());                
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());   
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicSaveLog(String appId, GeneralResponse response, SaveLogModel request) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("user", request.getUser());
                NewRelic.addCustomParameter("comment", request.getCommen());
                NewRelic.addCustomParameter("account", request.getAccount());
                NewRelic.addCustomParameter("phone", request.getPhone());                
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
