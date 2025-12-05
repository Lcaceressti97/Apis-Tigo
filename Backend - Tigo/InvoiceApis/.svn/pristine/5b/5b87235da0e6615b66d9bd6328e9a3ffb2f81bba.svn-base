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
public class ResponseInfoNotifyStatus {
     @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private String data;
    
    private ResponseNotifyPrint responseNotifyPrint;
    private ResponseNotifySmsEmail responseNotifySmsEmail;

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

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public ResponseNotifyPrint getResponseNotifyPrint() {
        return responseNotifyPrint;
    }

    public void setResponseNotifyPrint(ResponseNotifyPrint responseNotifyPrint) {
        this.responseNotifyPrint = responseNotifyPrint;
    }

    public ResponseNotifySmsEmail getResponseNotifySmsEmail() {
        return responseNotifySmsEmail;
    }

    public void setResponseNotifySmsEmail(ResponseNotifySmsEmail responseNotifySmsEmail) {
        this.responseNotifySmsEmail = responseNotifySmsEmail;
    }
}
