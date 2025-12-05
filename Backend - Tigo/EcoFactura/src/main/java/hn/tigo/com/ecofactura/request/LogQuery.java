/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.request;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author edwin.zambrano
 */
public class LogQuery {
    @ApiModelProperty(value = "Attribute that determine the account", dataType = "String", allowableValues = "String values available", example = "6015848368", required = true)
    private String account;
    @ApiModelProperty(value = "Attribute that determine the idIntegration", dataType = "String", allowableValues = "String values available", example = "9000000899", required = true)
    private String idIntegration;
    @ApiModelProperty(value = "Attribute that determine the init", dataType = "String", allowableValues = "String values available", example = "20211103", required = true)
    private String init;
    @ApiModelProperty(value = "Attribute that determine the end", dataType = "String", allowableValues = "String values available", example = "20211103", required = true)
    private String end;
    @ApiModelProperty(value = "Attribute that determine the user", dataType = "String", allowableValues = "String values available", example = "LEO.VIJIL", required = true)
    private String user;  
    @ApiModelProperty(value = "Attribute that determine the event", dataType = "String", allowableValues = "String values available", example = "CONFIG", required = true)
    private String event;

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }
    
    

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }
    
    

    public String getIdIntegration() {
        return idIntegration;
    }

    public void setIdIntegration(String idIntegration) {
        this.idIntegration = idIntegration;
    }

    public String getInit() {
        return init;
    }

    public void setInit(String init) {
        this.init = init;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
    
    
    
}
