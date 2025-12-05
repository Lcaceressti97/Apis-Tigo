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
public class Configuration {
    @ApiModelProperty(value = "Attribute that determine the billin billingAccount", dataType = "String", allowableValues = "String values available", example = "9000000899")
    private String billingAccount;
    @ApiModelProperty(value = "Attribute that determine the loginName",hidden=true, dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    private String loginName;
    @ApiModelProperty(value = "Attribute that determine the name",hidden=true, dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    private String name;
    @ApiModelProperty(value = "Attribute that determine the clientAccount",hidden=true, dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    private String clientAccount;
    @ApiModelProperty(value = "Attribute that determine the mediaTypeOld",hidden=true, dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    private String mediaTypeOld;
    @ApiModelProperty(value = "Attribute that determine the mediaTypeNew", dataType = "String", allowableValues = "String values available", example = "Solo Ecofactura")
    private String mediaTypeNew;
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "pruebapa@yahoo.es")
    private String email;
    @ApiModelProperty(value = "Attribute that determine the contact",hidden=true, dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    private String contact;

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClientAccount() {
        return clientAccount;
    }

    public void setClientAccount(String clientAccount) {
        this.clientAccount = clientAccount;
    }

    public String getMediaTypeOld() {
        return mediaTypeOld;
    }

    public void setMediaTypeOld(String mediaTypeOld) {
        this.mediaTypeOld = mediaTypeOld;
    }

    public String getMediaTypeNew() {
        return mediaTypeNew;
    }

    public void setMediaTypeNew(String mediaTypeNew) {
        this.mediaTypeNew = mediaTypeNew;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

}
