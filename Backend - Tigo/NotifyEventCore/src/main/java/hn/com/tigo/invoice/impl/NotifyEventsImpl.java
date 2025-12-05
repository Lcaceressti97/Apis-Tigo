/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.impl;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import hn.com.tigo.invoice.dto.ConfigurationEvents;
import hn.com.tigo.invoice.dto.DetailsEvents;
import hn.com.tigo.invoice.dto.ParameterType;
import hn.com.tigo.invoice.dto.TaskRequestType;
import hn.com.tigo.invoice.interfaces.INotifyEvents;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Leovijil
 */
public class NotifyEventsImpl implements INotifyEvents{
    
    private static final Logger LOGGER = LoggerFactory.getLogger(NotifyEventsImpl.class);

    @Override
    public HashMap<String, DetailsEvents> openFileConfigurationSocket(final String path) {
        try{
            final HashMap<String, DetailsEvents> map = new HashMap<>();
            ConfigurationEvents events = new Gson().fromJson(this.getFileFromSystem(path),ConfigurationEvents.class);
            events.getEvents().forEach((event) -> {
                map.put(event.getEventType(), event);
            });
            return map;
        }catch(JsonSyntaxException | IOException e){
            LOGGER.error(e.getMessage());
            return null;
        }
    }

    @Override
    public String getFileFromSystem(final String path) throws IOException{
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final byte[] buffer = new byte[1024];
            try (final FileInputStream stream = new FileInputStream(path)) {
                int index = 0;
                while ((index = stream.read(buffer)) != -1) {
                    out.write(buffer, 0, index);
                }
            } catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new IOException(e);
            }
            return new String(out.toByteArray());
    }

    @Override
    public String getParameterValue(String parameterName, TaskRequestType taskReq) {
        String ret = null;
        for (ParameterType param : taskReq.getParameters().getParameter()) {
                if (param.getName() != null && param.getValue() != null && param.getName().equals(parameterName)) {
                        ret = param.getValue();
                        break;
                }
        }
        return ret;
    }
    
}
