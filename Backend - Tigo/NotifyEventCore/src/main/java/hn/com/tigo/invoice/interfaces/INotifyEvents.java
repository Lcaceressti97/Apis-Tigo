/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.interfaces;

import hn.com.tigo.invoice.dto.ConfigurationEvents;
import hn.com.tigo.invoice.dto.DetailsEvents;
import hn.com.tigo.invoice.dto.TaskRequestType;
import java.io.IOException;
import java.util.HashMap;

/**
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 */
public interface INotifyEvents {
    
    HashMap<String, DetailsEvents> openFileConfigurationSocket(final String path);
    
    String getFileFromSystem(final String path) throws IOException;
    
    String getParameterValue(final String parameterName, final TaskRequestType taskReq);
}
