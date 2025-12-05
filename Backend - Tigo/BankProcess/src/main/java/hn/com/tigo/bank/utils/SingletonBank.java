/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.utils;

import hn.com.tigo.bank.manager.BankManager;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.Calendar;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SingletonBank {

    private static final Logger LOGGER = LoggerFactory.getLogger(SingletonBank.class);
    public static HashMap<String, String> param;
    private static int day;

    public SingletonBank() {

    }

    public static void establecerParams() {
        // ESTABLECER PARAMETROS EN LA CACHE
        if (param == null) {
            day = Calendar.getInstance().getTime().getDay() -1;
            callParam();
        } else {
            int dayNow = Calendar.getInstance().getTime().getDay() -1;
            if (day != dayNow) {
                callParam();
            }
        }
    }

    private static void callParam() {
        BankManager manager = null;
        try {
            ServiceSessionEJBLocal<BankManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (BankManager) serviceSession.getSessionDataSource(BankManager.class, "Bank");
            SingletonBank.param = manager.listAllParam();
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
}
