/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.newrelic.api.agent.NewRelic;
import hn.tigo.com.ecofactura.request.Configuration;

/**
 *
 * @author edwin.zambrano
 */
public class NewRelicUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(NewRelicUtils.class);

    public static void addNewRelic(String ID, Configuration con) {
        try {
            NewRelic.addCustomParameter("bilingAccount", con.getBillingAccount());

        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

}
