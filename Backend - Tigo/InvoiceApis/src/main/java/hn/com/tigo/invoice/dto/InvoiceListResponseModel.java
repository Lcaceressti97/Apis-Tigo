package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class InvoiceListResponseModel.
 * class that defines the parameters of the INVOICE_LIST table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class InvoiceListResponseModel {
    /** Attribute that determine nroFactura. */
    @ApiModelProperty(value = "nroFactura", dataType = "string", allowableValues = "any string", example="000-999-01-04793810")
    private String nroFactura; //DB:VARCHAR2
    
    /** Attribute that determine cai. */
    @ApiModelProperty(value = "cai", dataType = "string", allowableValues = "any string", example="ANDASAS-ASAKDAS-SAVBDS-KFDUIE")
    private String cai; //DB:VARCHAR2
    
    /** Attribute that determine invoiceId. */
    @ApiModelProperty(value = "invoiceId", dataType = "string", allowableValues = "any string", example="751000000009881745")
    private String invoiceId; //DB:VARCHAR2
    
    /** Attribute that determine invoiceNo. */
    @ApiModelProperty(value = "invoiceNo", dataType = "string", allowableValues = "any string", example="19881745")
    private String invoiceNo; //DB:VARCHAR2
    
    /** Attribute that determine invoiceDate. */
    @ApiModelProperty(value = "invoiceDate", dataType = "string", allowableValues = "any string", example="20210425")
    private String invoiceDate; //DB:VARCHAR2
    
    /** Attribute that determine invoicingCreate. */
    @ApiModelProperty(value = "invoicingCreate", dataType = "string", allowableValues = "format yyyyMMdd", example="20210426")
    private Date invoicingCreate; //DB:DATE
    
    /** Attribute that determine subTotal. */
    @ApiModelProperty(value = "subTotal", dataType = "string", allowableValues = "any string", example="60.85")
    private String subTotal; //DB:VARCHAR2
    
    /** Attribute that determine prevBalance. */
    @ApiModelProperty(value = "prevBalance", dataType = "string", allowableValues = "any string", example="668.98")
    private String prevBalance; //DB:VARCHAR2
    
    /** Attribute that determine impuesto. */
    @ApiModelProperty(value = "impuesto", dataType = "string", allowableValues = "any string", example="3.15")
    private String impuesto; //DB:VARCHAR2
    
    /** Attribute that determine tasaCambio. */
    @ApiModelProperty(value = "tasaCambio", dataType = "string", allowableValues = "any string", example="24.2303")
    private String tasaCambio; //DB:VARCHAR2
    
    private Date dateCbs;
    
    public Date getDateCbs() {
        return dateCbs;
    }

    public void setDateCbs(Date dateCbs) {
        this.dateCbs = dateCbs;
    }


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
