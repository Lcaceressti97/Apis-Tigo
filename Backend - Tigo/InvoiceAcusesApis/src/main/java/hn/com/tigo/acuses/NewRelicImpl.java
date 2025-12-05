
package hn.com.tigo.acuses;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.acuses.dto.AcuseListDTO;
import hn.com.tigo.acuses.dto.DeleteAcuseDTO;
import hn.com.tigo.acuses.dto.GeneralResponse;
import hn.com.tigo.acuses.swaggerResponses.ResponseFullRowAcuses;
import hn.com.tigo.acuses.swaggerResponses.ResponseRowAcuses;
import hn.com.tigo.acuses.swaggerResponses.ResponseStatsAcuses;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Fernanda Reyes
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
    
    
    public static void addNewRelic(String appId, AcuseListDTO request, GeneralResponse response) {
        try {
            if (request != null) {
            NewRelic.addCustomParameter("appId", appId);
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("idPeriodo", request.getIdPeriodo());
                NewRelic.addCustomParameter("idCiclo", request.getIdCiclo());
                NewRelic.addCustomParameter("idMensajero", request.getIdMensajero());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }    
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicUpdateAcuse(String appId, AcuseListDTO request, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("idPeriodo", request.getIdPeriodo());
                NewRelic.addCustomParameter("idCiclo", request.getIdCiclo());
                NewRelic.addCustomParameter("idMensajero", request.getIdMensajero());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicDeleteAcuse(String appId, DeleteAcuseDTO request, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("id", request.getId());
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicFindMensajero(String appId, String nombreMen, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (nombreMen != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("nombreMen", nombreMen);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicExisteCliente(String appId, String periodo, String ciclo, String cliente,String id,GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (id != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("periodo", periodo);
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("cliente", cliente);
                NewRelic.addCustomParameter("id", id);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllAcusesFull(String appId, String periodo, String ciclo, String tipo, ResponseFullRowAcuses response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (periodo != null){
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("periodo", periodo);
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("tipo", tipo);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllAcuses(String appId, String periodo, String ciclo, String tipo, ResponseRowAcuses response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (periodo != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("periodo", periodo);
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("tipo", tipo);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicStatsMensajerosByPerCycle(String appId, String periodo, String ciclo, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (periodo != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("periodo", periodo);
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicStatsAcusesByPerCycle(String appId, String periodo, String ciclo, ResponseStatsAcuses response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (periodo != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("periodo", periodo);
                NewRelic.addCustomParameter("ciclo", ciclo);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllMensajeros(String appId, GeneralResponse response) {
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
    
    public static void addNewRelicLocalidadesAcuses(String appId, String status, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (status != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("status", status);
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
    
    public static void addNewRelicAllMotivos(String appId, GeneralResponse response) {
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
}
