/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.group.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class QueryGroupDto: 
 * class that defines the parameters of the QueryGroupDto table.
 * @author Edwin Zambrano
 * 
 */
public class QueryGroupDto implements Entity {
    @ApiModelProperty(value = "Attribute that determine the idGroup", dataType = "String", allowableValues = "String values available", example = "321", required = true)    
    private String idGroup;
    
    @ApiModelProperty(value = "Attribute that determine the identifier", dataType = "String", allowableValues = "String values available", example = "Empleados de Harneses", required = true)
    private String identifier;
    
    @ApiModelProperty(value = "Attribute that determine the name", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String name;
    
    @ApiModelProperty(value = "Attribute that determine the true", dataType = "String", allowableValues = "String values available", example = "Resumen Global Por Cuenta Servicio", required = true)
    private String circleCategory;
    
    @ApiModelProperty(value = "Attribute that determine the billingAccount", dataType = "String", allowableValues = "String values available", example = "7000014969", required = true)
    private String billingAccount;
    
    @ApiModelProperty(value = "1-M123456 that determine the serviceAccount", dataType = "String", allowableValues = "String values available", example = "1-M123456", required = true)
    private String serviceAccount;
    
    @ApiModelProperty(value = "Attribute that determine the idCustomer", dataType = "String", allowableValues = "String values available", example = "0801198716839CCHN", required = true)
    private String idCustomer;
    
        @ApiModelProperty(value = "Attribute that determine the selected", dataType = "Integer", allowableValues = "Integer values available", example = "1", required = true)
    private int selected;


    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

   

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }

    public String getCircleCategory() {
        return circleCategory;
    }

    public void setCircleCategory(String circleCategory) {
        this.circleCategory = circleCategory;
    }

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }

    public String getServiceAccount() {
        return serviceAccount;
    }

    public void setServiceAccount(String serviceAccount) {
        this.serviceAccount = serviceAccount;
    }

    public String getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(String idCustomer) {
        this.idCustomer = idCustomer;
    }
    
}
