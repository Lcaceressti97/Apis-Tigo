/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author htc
 */
public class RequestProforma {
    @ApiModelProperty(value = "documentNumber", dataType = "String", allowableValues = "string only",example="751000000000005710")
    private String documentNumber;
    
    @ApiModelProperty(value = "billCycleInvoice", dataType = "String", allowableValues = "string only",example="20210194")
    private String billCycleInvoice;

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public String getBillCycleInvoice() {
        return billCycleInvoice;
    }

    public void setBillCycleInvoice(String billCycleInvoice) {
        this.billCycleInvoice = billCycleInvoice;
    }
}
