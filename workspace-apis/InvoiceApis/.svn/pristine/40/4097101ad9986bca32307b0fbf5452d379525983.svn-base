/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.responses;

import hn.com.tigo.invoice.dto.QueryGeneralInvoiceResponseModel;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Kerim Fortin
 */
public class ResponseQueryGeneralInvoice {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private QueryGeneralInvoiceResponseModel responseQueryGeneralInvoice;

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

    public QueryGeneralInvoiceResponseModel getResponseQueryGeneralInvoice() {
        return responseQueryGeneralInvoice;
    }

    public void setResponseQueryGeneralInvoice(QueryGeneralInvoiceResponseModel responseQueryGeneralInvoice) {
        this.responseQueryGeneralInvoice = responseQueryGeneralInvoice;
    }
}
