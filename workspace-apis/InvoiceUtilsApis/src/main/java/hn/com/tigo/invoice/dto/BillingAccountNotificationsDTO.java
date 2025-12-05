/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * class that defines the BillingAccountNotifications model to manipulate the
 * entity in the database
 *
 * @author Laurent G. Caceres
 * @since 14/07/2022
 */
public class BillingAccountNotificationsDTO extends DTO {

    /**
     * Attribute that determine id.
     */
    @ApiModelProperty(example = "1", value = "ID for table", dataType = "Integer", allowableValues = "Integer values available")
    private long id; // DB: NUMBER

    /**
     * Attribute that determine integrationId.
     */
    @ApiModelProperty(value = "INTEGRATIONID for table ACCOUNT_BILL", example = "6021811576", dataType = "String", allowableValues = "String values available")
    private String integrationId; // DB: VARCHAR2

    /**
     * Attribute that determine smsDDR.
     */
    @ApiModelProperty(value = "SMSADDR for table INVOICE_LIST", example = "95678432", dataType = "String", allowableValues = "String values available")
    private String smsDDR; // DB: VARCHAR2

    /**
     * Attribute that determine statusSMS.
     */
    @ApiModelProperty(value = "STATUS_SMS for table INVOICE_NOTIFY_STATUS", example = "0", dataType = "String", allowableValues = "String values available")
    private String statusSMS; // DB: VARCHAR2

    /**
     * Attribute that determine errorSMS.
     */
    @ApiModelProperty(value = "ERROR_SMS for table INVOICE_NOTIFY_STATUS", dataType = "String", allowableValues = "String values available")
    private String errorSMS; // DB: VARCHAR2

    /**
     * Attribute that determine responseSMS.
     */
    @ApiModelProperty(value = "RESPONSE_SMS for table INVOICE_NOTIFY_STATUS", dataType = "String", allowableValues = "String values available")
    private String responseSMS; // DB: VARCHAR2

    /**
     * Attribute that determine notifyJSON.
     */
    @ApiModelProperty(value = "NOTIFY_JSON for table LISTENER_DIST_FILE", dataType = "String", allowableValues = "String values available")
    private String notifyJSON; // DB: VARCHAR2

    /**
     * Attribute that determine errorPRINT.
     */
    @ApiModelProperty(value = "ERROR_PRINT for table LISTENER_DIST_FILE", dataType = "String", allowableValues = "String values available")
    private String errorPRINT; // DB: VARCHAR2

    /**
     * Attribute that determine fileNameDTA.
     */
    @ApiModelProperty(value = "FILE_NAME_DTA for table LISTENER_DIST_FILE", dataType = "String", allowableValues = "String values available")
    private String fileNameDTA; // DB: VARCHAR2

    /**
     * Attribute that determine emailADDR.
     */
    @ApiModelProperty(value = "EMAILADDR for table INVOICE_LIST", dataType = "String", allowableValues = "String values available")
    private String emailADDR; // DB: VARCHAR2

    /**
     * Attribute that determine statusEmail.
     */
    @ApiModelProperty(value = "STATUS_EMAIL for table INVOICE_NOTIFY_STATUS", dataType = "String", allowableValues = "String values available")
    private String statusEmail; // DB: VARCHAR2

    /**
     * Attribute that determine statusEmail.
     */
    @ApiModelProperty(value = "ERROR_EMAIL for table INVOICE_NOTIFY_STATUS", dataType = "String", allowableValues = "String values available")
    private String errorEmail; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIntegrationId() {
        return integrationId;
    }

    public void setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
    }

    public String getSmsDDR() {
        return smsDDR;
    }

    public void setSmsDDR(String smsDDR) {
        this.smsDDR = smsDDR;
    }

    public String getStatusSMS() {
        return statusSMS;
    }

    public void setStatusSMS(String statusSMS) {
        this.statusSMS = statusSMS;
    }

    public String getErrorSMS() {
        return errorSMS;
    }

    public void setErrorSMS(String errorSMS) {
        this.errorSMS = errorSMS;
    }

    public String getResponseSMS() {
        return responseSMS;
    }

    public void setResponseSMS(String responseSMS) {
        this.responseSMS = responseSMS;
    }

    public String getNotifyJSON() {
        return notifyJSON;
    }

    public void setNotifyJSON(String notifyJSON) {
        this.notifyJSON = notifyJSON;
    }

    public String getErrorPRINT() {
        return errorPRINT;
    }

    public void setErrorPRINT(String errorPRINT) {
        this.errorPRINT = errorPRINT;
    }

    public String getFileNameDTA() {
        return fileNameDTA;
    }

    public void setFileNameDTA(String fileNameDTA) {
        this.fileNameDTA = fileNameDTA;
    }

    public String getEmailADDR() {
        return emailADDR;
    }

    public void setEmailADDR(String emailADDR) {
        this.emailADDR = emailADDR;
    }

    public String getStatusEmail() {
        return statusEmail;
    }

    public void setStatusEmail(String statusEmail) {
        this.statusEmail = statusEmail;
    }

    public String getErrorEmail() {
        return errorEmail;
    }

    public void setErrorEmail(String errorEmail) {
        this.errorEmail = errorEmail;
    }

}
