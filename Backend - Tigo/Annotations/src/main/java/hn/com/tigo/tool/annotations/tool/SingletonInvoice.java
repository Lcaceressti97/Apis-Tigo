/*
 * SingletonInvoice class that configure the cache
 */
package hn.com.tigo.tool.annotations.tool;

import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.module.LogManager;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import org.slf4j.LoggerFactory;


public final class SingletonInvoice {
    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SingletonInvoice.class);
    HashMap<String, String> params = new HashMap<>();
    LogManager manager = null;
    String lastUpdate;
    
    public SingletonInvoice() {
        setParamsDb();
    }

    public void setParamsDb(){
        try {
            ServiceSessionEJBLocal<LogManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (LogManager) serviceSession.getSessionDataSource(LogManager.class, "Invoice");
            params = manager.listAllParam();
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            lastUpdate = df.format(Calendar.getInstance().getTime());
        } catch (PersistenceException ex) {
                LOGGER.error(ex.getMessage());
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error("Could not close the database");
                }
            }
        }
    }

    public HashMap<String, String> getParams() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        if(params.isEmpty() || !lastUpdate.equals(df.format(Calendar.getInstance().getTime()))){
          setParamsDb();
        }
        return params;
    }
}