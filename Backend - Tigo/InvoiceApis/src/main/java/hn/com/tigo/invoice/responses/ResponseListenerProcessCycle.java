/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.responses;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author htc
 */
public class ResponseListenerProcessCycle {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the automaticProcess", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    private String automaticProcess;
    
    @ApiModelProperty(value = "Attribute that determine the primaryIdentity", dataType = "String", allowableValues = "String values available", example = "95580528", required = true)
    private String primaryIdentity;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(String automaticProcess) {
        this.automaticProcess = automaticProcess;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }
}
