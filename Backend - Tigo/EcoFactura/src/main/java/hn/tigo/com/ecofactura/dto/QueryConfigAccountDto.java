package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class QueryConfigAccountDto: 
 * class that defines the parameters of the Account table.
 * @author Edwin Zambrano
 */
public class QueryConfigAccountDto implements Entity {

    @ApiModelProperty(value = "Attribute that determine id", dataType = "String", allowableValues = "String values available", example = "196")
    /** Attribute that determine id. */
    public String id;
    
    @ApiModelProperty(value = "Attribute that determine id account", dataType = "String", allowableValues = "String values available", example = "0103198600301CCHN")
    /** Attribute that determine id. */
    public String idaccount;
    
    @ApiModelProperty(value = "Attribute that determine integrationid", dataType = "String", allowableValues = "String values available", example = "9000000899")
    /** Attribute that determine integrationid. */
    public String integrationid;
    
    @ApiModelProperty(value = "Attribute that determine client", dataType = "String", allowableValues = "String values available", example = "0103198600301CCHN")
    /** Attribute that determine client. */
    public String client;
    
    @ApiModelProperty(value = "Attribute that determine name", dataType = "String", allowableValues = "String values available", example = "WILLIAM  RAMIREZ AREVALO")
    /** Attribute that determine name. */
    public String name;
    
    @ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "F")
    /** Attribute that determine cycle. */
    public String cycle;
    
    @ApiModelProperty(value = "Attribute that determine the phone", dataType = "String", allowableValues = "String values available", example = "88888888")
    /** Attribute that determine the phone. */
    public String phone;
    
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "pruebapa@yahoo.ess")
    /** Attribute that determine the email. */
    public String email;
    
    @ApiModelProperty(value = "Attribute that determine the bill medium", dataType = "String", allowableValues = "String values available", example = "Solo Ecofactur")
    /** Attribute that determine the bill medium*/
    public String billmedium;
    
    @ApiModelProperty(value = "Attribute that determine the address", dataType = "String", allowableValues = "String values available", example = "CALLE PRINCIPAL")
    /** Attribute that determine the address*/
    public String address;
    
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "String", allowableValues = "String values available", example = "Hibrido")
    /** Attribute that determine the type*/
    public String type;
    
    @ApiModelProperty(value = "Attribute that determine the exonerated", dataType = "String", allowableValues = "String values available", example = "N")
    /** Attribute that determine the exonerated*/
    public String exonerated;
    
    @ApiModelProperty(value = "Attribute that determine the facturadora", dataType = "String", allowableValues = "String values available", example = "Y")
    /** Attribute that determine the facturadora*/
    public String facturadora;
    
    @ApiModelProperty(value = "Attribute that determine the agrupadora", dataType = "String", allowableValues = "String values available", example = "N")
    /** Attribute that determine the agrupadora*/
    public String agrupadora;
    
    @ApiModelProperty(value = "Attribute that determine the unificada", dataType = "String", allowableValues = "String values available", example = "N")
    /** Attribute that determine the unificada*/
    public String unificada;
    
    @ApiModelProperty(value = "Attribute that determine the createDate", dataType = "String", allowableValues = "String values available", example = "23-JUN-20")
    /** Attribute that determine the createDate*/
    public String createDate;
    
    @ApiModelProperty(value = "Attribute that determine selected", dataType = "Number", allowableValues = "Number values available", example = "0")
    /** Attribute that determine selected*/ 
    public String selected;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdaccount() {
        return idaccount;
    }

    public void setIdaccount(String idaccount) {
        this.idaccount = idaccount;
    }

    public String getIntegrationid() {
        return integrationid;
    }

    public void setIntegrationid(String integrationid) {
        this.integrationid = integrationid;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBillmedium() {
        return billmedium;
    }

    public void setBillmedium(String billmedium) {
        this.billmedium = billmedium;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getExonerated() {
        return exonerated;
    }

    public void setExonerated(String exonerated) {
        this.exonerated = exonerated;
    }

    public String getFacturadora() {
        return facturadora;
    }

    public void setFacturadora(String facturadora) {
        this.facturadora = facturadora;
    }

    public String getAgrupadora() {
        return agrupadora;
    }

    public void setAgrupadora(String agrupadora) {
        this.agrupadora = agrupadora;
    }

    public String getUnificada() {
        return unificada;
    }

    public void setUnificada(String unificada) {
        this.unificada = unificada;
    }
    
    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }
}
