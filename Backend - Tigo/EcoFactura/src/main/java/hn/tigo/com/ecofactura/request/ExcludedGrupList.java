/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.request;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class ExcludedGrupList {
    @ApiModelProperty(hidden=true,value = "Attribute that determine the integrationId", dataType = "String", allowableValues = "String values available", example = "9000000899", required = true)
    private String integrationId;
    private List<Group> groups;

    public List<Group> getGroups() {
        return groups;
    }

    public void setGroups(List<Group> groups) {
        this.groups = groups;
    }

    public String getIntegrationId() {
        return integrationId;
    }

    public void setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
    }
    
    

}
