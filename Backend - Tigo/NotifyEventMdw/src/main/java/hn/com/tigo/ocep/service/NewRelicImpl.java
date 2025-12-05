/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep.service;

import com.newrelic.api.agent.NewRelic;
import hn.com.tigo.ocep.dto.GeneralResponse;
import hn.com.tigo.ocep.dto.NotifyMessageDTO;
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
    
    public static void addNewRelic(String appId, NotifyMessageDTO request, GeneralResponse response) {
        try {
            NewRelic.addCustomParameter("appId", appId);
            if (request != null) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                NewRelic.addCustomParameter("channelId", request.getChannelId());
                NewRelic.addCustomParameter("dateTime", df.format(Calendar.getInstance().getTime()));
                NewRelic.addCustomParameter("transactionId", request.getTransactionId());
                NewRelic.addCustomParameter("eventType", request.getEventType());
                
                NewRelic.addCustomParameter("responseCode", response.getCode());
                NewRelic.addCustomParameter("responseMessage", response.getDescription());
                NewRelic.addCustomParameter("queue", response.getQueueDQ());
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }
}
