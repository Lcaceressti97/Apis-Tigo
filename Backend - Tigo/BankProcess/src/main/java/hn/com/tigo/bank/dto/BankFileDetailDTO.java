/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 *
 * @author Leovijil
 */
public class BankFileDetailDTO extends DTO{
    @ApiModelProperty(value = "id", dataType = "String", allowableValues = "string formar id",example="991b14b7-5921-4571-b223-4fb54a21ab4d")
    private String id;
    @ApiModelProperty(value = "bankFileId", dataType = "String", allowableValues = "string formar numpla",example="3f2ff6a4-5980-4b2e-8833-4d52f09776c6")
    private String bankFileId;
    @ApiModelProperty(value = "created", dataType = "String", allowableValues = "string formar numpla",example="17-SEP-20")
    private Date created;
    @ApiModelProperty(value = "trama", dataType = "String", allowableValues = "string formar numpla",example="ELbMcIE+w7zlAbe+tSrIOwlIhjpm03....")
    private String trama;
    @ApiModelProperty(value = "type", dataType = "Integer", allowableValues = "Integer value" ,example="2")
    private long type;
    @ApiModelProperty(value = "statusBank", dataType = "String", allowableValues = "string value",example="")
    private String statusBank;
    @ApiModelProperty(value = "descriptionBank", dataType = "String", allowableValues = "string value",example="")
    private String descriptionBank;
    @ApiModelProperty(value = "idReturnBank", dataType = "String", allowableValues = "string value",example="")
    private String idReturnBank;
    @ApiModelProperty(value = "payId", dataType = "String", allowableValues = "string value",example="")
    private String payId;
    @ApiModelProperty(value = "amount", dataType = "String", allowableValues = "string value",example="")
    private String amount;
    @ApiModelProperty(value = "tax", dataType = "String", allowableValues = "string formar decimal",example="12.12")
    private String tax;
    @ApiModelProperty(value = "creditCard", dataType = "String", allowableValues = "string value",example="1234567890987")
    private String creditCard;
    @ApiModelProperty(value = "cvv", dataType = "String", allowableValues = "string value",example="1223123123")
    private String cvv;
    @ApiModelProperty(value = "tramaBank", dataType = "String", allowableValues = "string value",example="ELbMcIE+w7zlAbe+tSrIOwlIhjpm03....")
    private String tramaBank;
    @ApiModelProperty(value = "msisdn", dataType = "String", allowableValues = "string value",example="")
    private String msisdn;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBankFileId() {
        return bankFileId;
    }

    public void setBankFileId(String bankFileId) {
        this.bankFileId = bankFileId;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getTrama() {
        return trama;
    }

    public void setTrama(String trama) {
        this.trama = trama;
    }

    public long getType() {
        return type;
    }

    public void setType(long type) {
        this.type = type;
    }

    public String getStatusBank() {
        return statusBank;
    }

    public void setStatusBank(String statusBank) {
        this.statusBank = statusBank;
    }

    public String getPayId() {
        return payId;
    }

    public void setPayId(String payId) {
        this.payId = payId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTax() {
        return tax;
    }

    public void setTax(String tax) {
        this.tax = tax;
    }

    public String getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(String creditCard) {
        this.creditCard = creditCard;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getTramaBank() {
        return tramaBank;
    }

    public void setTramaBank(String tramaBank) {
        this.tramaBank = tramaBank;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getIdReturnBank() {
        return idReturnBank;
    }

    public void setIdReturnBank(String idReturnBank) {
        this.idReturnBank = idReturnBank;
    }

    public String getDescriptionBank() {
        return descriptionBank;
    }

    public void setDescriptionBank(String descriptionBank) {
        this.descriptionBank = descriptionBank;
    }
    
    
}
