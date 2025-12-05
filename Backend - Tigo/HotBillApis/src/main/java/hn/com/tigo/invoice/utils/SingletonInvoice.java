/*
 * SingletonInvoice class that configure the cache
 */
package hn.com.tigo.invoice.utils;

import hn.com.tigo.invoice.manager.InvoiceManager;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.HashMap;
import javax.ejb.Singleton;
import java.util.Timer;
import java.util.TimerTask;
import org.slf4j.LoggerFactory;


@Singleton
public class SingletonInvoice implements SingletonInvoiceLocal {
private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SingletonInvoice.class);
HashMap<String, String> params = new HashMap<>();
InvoiceManager manager = null;

public SingletonInvoice() {
   
    Timer timer;
    timer = new Timer();

    TimerTask task = new TimerTask() {
        @Override
        public void run(){
           setParamsDb();
        }
    };
    timer.schedule(task, 10, (86400*1000));
}

@Override
public void setParamsDb(){
    try {
        ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
        manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
        params = manager.listAllParam();
        LOGGER.info("PARAMETROS ESTABLECIDOS");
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

@Override
public HashMap<String, String> getParams() {
    if(params.isEmpty()){
      setParamsDb();
    }
    return params;
}
}