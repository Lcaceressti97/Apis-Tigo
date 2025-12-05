/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class InvoiceListResponseModel.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class InvoiceListResponseModel {
    /** Attribute that determine nroFactura. */
    @ApiModelProperty(value = "nroFactura", dataType = "string", allowableValues = "any string")
    private String nroFactura; //DB:VARCHAR2
    
    /** Attribute that determine cai. */
    @ApiModelProperty(value = "cai", dataType = "string", allowableValues = "any string")
    private String cai; //DB:VARCHAR2
    
    /** Attribute that determine invoiceId. */
    @ApiModelProperty(value = "invoiceId", dataType = "string", allowableValues = "any string")
    private String invoiceId; //DB:VARCHAR2
    
    /** Attribute that determine invoiceNo. */
    @ApiModelProperty(value = "invoiceNo", dataType = "string", allowableValues = "any string")
    private String invoiceNo; //DB:VARCHAR2
    
    /** Attribute that determine invoiceDate. */
    @ApiModelProperty(value = "invoiceDate", dataType = "string", allowableValues = "any string")
    private String invoiceDate; //DB:VARCHAR2
    
    /** Attribute that determine invoicingCreate. */
    @ApiModelProperty(value = "invoicingCreate", dataType = "string", allowableValues = "format yyyyMMdd")
    private Date invoicingCreate; //DB:DATE
    
    /** Attribute that determine subTotal. */
    @ApiModelProperty(value = "subTotal", dataType = "string", allowableValues = "any string")
    private String subTotal; //DB:VARCHAR2
    
    /** Attribute that determine prevBalance. */
    @ApiModelProperty(value = "prevBalance", dataType = "string", allowableValues = "any string")
    private String prevBalance; //DB:VARCHAR2
    
    /** Attribute that determine impuesto. */
    @ApiModelProperty(value = "impuesto", dataType = "string", allowableValues = "any string")
    private String impuesto; //DB:VARCHAR2
    
    /** Attribute that determine tasaCambio. */
    @ApiModelProperty(value = "tasaCambio", dataType = "string", allowableValues = "any string")
    private String tasaCambio; //DB:VARCHAR2

    public String getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(String nroFactura) {
        this.nroFactura = nroFactura;
    }

    public String getCai() {
        return cai;
    }

    public void setCai(String cai) {
        this.cai = cai;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Date getInvoicingCreate() {
        return invoicingCreate;
    }

    public void setInvoicingCreate(Date invoicingCreate) {
        this.invoicingCreate = invoicingCreate;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getPrevBalance() {
        return prevBalance;
    }

    public void setPrevBalance(String prevBalance) {
        this.prevBalance = prevBalance;
    }

    public String getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(String impuesto) {
        this.impuesto = impuesto;
    }

    public String getTasaCambio() {
        return tasaCambio;
    }

    public void setTasaCambio(String tasaCambio) {
        this.tasaCambio = tasaCambio;
    }
    
    
}
