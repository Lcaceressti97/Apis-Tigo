/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.tool.annotations.module;

import hn.com.tigo.tool.annotations.api.Log;
import javax.annotation.Priority;
import javax.ws.rs.container.DynamicFeature;
import javax.ws.rs.container.ResourceInfo;
import javax.ws.rs.core.FeatureContext;
import javax.ws.rs.ext.Provider;

/**
 *
 * @author HIGHTECH
 */

@Provider
@Priority(value = 1)
public class ResourceFilterLog implements DynamicFeature {
        
    @Override
    public void configure(ResourceInfo resourceInfo, FeatureContext context) {
                        
        if (resourceInfo.getResourceMethod().isAnnotationPresent(Log.class)) {
            context.register(ContainerFilter.class);
        }
    }  
}
