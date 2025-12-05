/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.responses;

import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.InvoiceStatusModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author htc
 */
public class ResponseStatusModel {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<InvoiceStatusModel> responseStatus;
    private List<InvoiceList> response;
    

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

    public List<InvoiceStatusModel> getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(List<InvoiceStatusModel> responseStatus) {
        this.responseStatus = responseStatus;
    }

    public List<InvoiceList> getResponse() {
        return response;
    }

    public void setResponse(List<InvoiceList> response) {
        this.response = response;
    }
}
