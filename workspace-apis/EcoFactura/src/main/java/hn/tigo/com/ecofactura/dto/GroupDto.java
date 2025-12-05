package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class GroupDto: 
 * class that defines the parameters of the GroupDto table.
 * @author Edwin Zambrano
 * 
 */
public class GroupDto implements Entity {
    @ApiModelProperty(value = "Attribute that determine id asset", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine id asset */
    public String idasset;
    
    @ApiModelProperty(value = "Attribute that determine the id customer", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the id customer */    
    public String idcustomer;
    
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the status*/ 
    private String status;
   
    @ApiModelProperty(value = "Attribute that determine the billing acount", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the billing acount*/ 
    private String billingAccount;

    private String serviceAccount;
    
    public String getIdasset() {
        return idasset;
    }

    public void setIdasset(String idasset) {
        this.idasset = idasset;
    }

    public String getIdcustomer() {
        return idcustomer;
    }

    public void setIdcustomer(String idcustomer) {
        this.idcustomer = idcustomer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingaccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }
    
    public void setServiceAccount(String serviceAccount) {
        this.serviceAccount = serviceAccount;
    }
    
    public String getServiceAccount() {
        return serviceAccount;
    }
}
