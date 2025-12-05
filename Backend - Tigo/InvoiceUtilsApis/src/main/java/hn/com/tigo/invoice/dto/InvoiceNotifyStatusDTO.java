/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * InvoiceNotifyStatusModel. class that defines the parameters of the
 * INVOICE_NOTIFY_STATUS table
 *
 * @author Laurent G. Caceres <mailto:laurent.caceres@baas.hn />
 * @version 1.0.0
 * @see
 * @since 01/03/2023
 */
public class InvoiceNotifyStatusDTO extends DTO {

    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "26")
    /**
     * Attribute that determine id.
     */
    private long id; // DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine created", dataType = "Date", allowableValues = "Date values available", example = "5-10-10")
    /**
     * Attribute that determine created.
     */
    private String created; // DB: DATE

    @ApiModelProperty(value = "Attribute that determine status email", dataType = "Number", allowableValues = "Number values available", example = "5")
    /**
     * Attribute that determine status email.
     */
    private long statusEmail; // DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine status sms", dataType = "Number", allowableValues = "Number values available", example = "6")
    /**
     * Attribute that determine status sms.
     */
    private long statusSms; // DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine status print", dataType = "Number", allowableValues = "Number values available", example = "4")
    /**
     * Attribute that determine status print.
     */
    private long statusPrint; // DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "2017854")
    /**
     * Attribute that determine cycle.
     */
    private String cycle; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine error email", dataType = "String", allowableValues = "String values available", example = "email error")
    /**
     * Attribute that determine error email.
     */
    private String errorEmail; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine error sms", dataType = "String", allowableValues = "String values available", example = "sms error")
    /**
     * Attribute that determine error sms.
     */
    private String errorSms; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine error print", dataType = "String", allowableValues = "String values available", example = "sms print")
    /**
     * Attribute that determine error print.
     */
    private String errorPrint; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine response email", dataType = "String", allowableValues = "String values available", example = "response email")
    /**
     * Attribute that determine response email.
     */
    private String responseEmail; // Tipo DB: CLOB

    @ApiModelProperty(value = "Attribute that determine response sms", dataType = "String", allowableValues = "String values available", example = "response sms")
    /**
     * Attribute that determine response sms.
     */
    private String responseSms; // Tipo DB: CLOB

    @ApiModelProperty(value = "Attribute that determine type notification", dataType = "String", allowableValues = "String values available", example = "type notification")
    /**
     * Attribute that determine type notification.
     */
    private String typeNotification; // DB: VARCHAR2

    public InvoiceNotifyStatusDTO() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public long getStatusEmail() {
        return statusEmail;
    }

    public void setStatusEmail(long statusEmail) {
        this.statusEmail = statusEmail;
    }

    public long getStatusSms() {
        return statusSms;
    }

    public void setStatusSms(long statusSms) {
        this.statusSms = statusSms;
    }

    public long getStatusPrint() {
        return statusPrint;
    }

    public void setStatusPrint(long statusPrint) {
        this.statusPrint = statusPrint;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getErrorEmail() {
        return errorEmail;
    }

    public void setErrorEmail(String errorEmail) {
        this.errorEmail = errorEmail;
    }

    public String getErrorSms() {
        return errorSms;
    }

    public void setErrorSms(String errorSms) {
        this.errorSms = errorSms;
    }

    public String getErrorPrint() {
        return errorPrint;
    }

    public void setErrorPrint(String errorPrint) {
        this.errorPrint = errorPrint;
    }

    public String getResponseEmail() {
        return responseEmail;
    }

    public void setResponseEmail(String responseEmail) {
        this.responseEmail = responseEmail;
    }

    public String getResponseSms() {
        return responseSms;
    }

    public void setResponseSms(String responseSms) {
        this.responseSms = responseSms;
    }

    public String getTypeNotification() {
        return typeNotification;
    }

    public void setTypeNotification(String typeNotification) {
        this.typeNotification = typeNotification;
    }

}
