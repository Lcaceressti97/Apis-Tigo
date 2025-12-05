package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AccountBillDTO: 
 * class that defines the parameters of the INVOICE_LIST table
 * @author Edwin Zambrano
 */
public class InvoiceDto implements Entity {
    
    @ApiModelProperty(value = "Attribute that determine the email addr", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine emailaddr */
    private String EMAILADDR; 
    
    @ApiModelProperty(value = "Attribute that determine SMSADDR", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine SMSADDR */
    private String SMSADDR; 
    
    @ApiModelProperty(value = "Attribute that determine billmedium", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine billmedium. */
    private String BILLMEDIUM; 
    
    @ApiModelProperty(value = "Attribute that determine the account code", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the accoun code */
    private String acctCode;
    
    @ApiModelProperty(value = "Attribute that determine uuid", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine uuid*/
    private String uuid;
    
    @ApiModelProperty(value = "Attribute that determine the primary identity", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the primary identity*/
    private String primaryidentity;
    
    @ApiModelProperty(value = "Attribute that determine the billing cycle id", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the billing cycle id*/
    private String billingcycleid;
    
    @ApiModelProperty(value = "Attribute that determine the id Process", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the id Process*/
    private int idProcess;

    public String getEMAILADDR() {
        return EMAILADDR;
    }

    public void setEMAILADDR(String EMAILADDR) {
        this.EMAILADDR = EMAILADDR;
    }

    public String getSMSADDR() {
        return SMSADDR;
    }

    public void setSMSADDR(String SMSADDR) {
        this.SMSADDR = SMSADDR;
    }

    public String getBILLMEDIUM() {
        return BILLMEDIUM;
    }

    public void setBILLMEDIUM(String BILLMEDIUM) {
        this.BILLMEDIUM = BILLMEDIUM;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getPrimaryidentity() {
        return primaryidentity;
    }

    public void setPrimaryidentity(String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public String getBillingcycleid() {
        return billingcycleid;
    }

    public void setBillingcycleid(String billingcycleid) {
        this.billingcycleid = billingcycleid;
    }

    public int getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(int idProcess) {
        this.idProcess = idProcess;
    }
}
