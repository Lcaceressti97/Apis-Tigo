package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class ReProcessNotifyDetail.
 * class that defines the parameters of the RE_PROCESS_NOTIFY_DETAIL table
 * @author Baas
 * @since 16/8/2023
 */
public class ReProcessNotifyDetailDTO extends DTO {
    
    /** Attribute that determine ID. */
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "Long", allowableValues = "Long values available", example = "1", required = true)
    private long id; // DB: NUMBER 
    
    /** Attribute that determine ID_RE_PROCESS_FILE_NOTIFY. */
    @ApiModelProperty(value = "Attribute that determine the idReProcessFileNotify", dataType = "Long", allowableValues = "Long values available", example = "1")
    private long idReProcessFileNotify; // DB: NUMBER 
    
    /** Attribute that determine CYCLE. */
    @ApiModelProperty(value = "Attribute that determine the cyle", dataType = "String", allowableValues = "String values available", example = "20230805", required = true)
    private String cycle; // DB: VARCHAR2 
    
    
    @ApiModelProperty(value = "Attribute that determine the fileName", dataType = "String", allowableValues = "String values available", example = "RQ20230805", required = true)
    /**
     * Attribute that determine SUBSCRIBER.
     */
    private String subscriber; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine the subscriber", dataType = "String", allowableValues = "String values available")
    /**
     * Attribute that determine DESCRIPTION_VALIDATION.
     */
    private String descriptionValidation; // DB: CLOB

    @ApiModelProperty(value = "Attribute that determine the notifyStatus", dataType = "long", allowableValues = "long values available")
    /**
     * Attribute that determine NOTIFY_STATUS.
     */
    private Long notifyStatus; // DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine the notifyStatus", dataType = "long", allowableValues = "long values available")
    /**
     * Attribute that determine BILLMEDIUM.
     */
    private String billmedium; // DB: NUMBER

    public String getBillmedium() {
        return billmedium;
    }

    public void setBillmedium(String billmedium) {
        this.billmedium = billmedium;
    }

    
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdReProcessFileNotify() {
        return idReProcessFileNotify;
    }

    public void setIdReProcessFileNotify(long idReProcessFileNotify) {
        this.idReProcessFileNotify = idReProcessFileNotify;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getDescriptionValidation() {
        return descriptionValidation;
    }

    public void setDescriptionValidation(String descriptionValidation) {
        this.descriptionValidation = descriptionValidation;
    }

    public Long getNotifyStatus() {
        return notifyStatus;
    }

    public void setNotifyStatus(Long notifyStatus) {
        this.notifyStatus = notifyStatus;
    }
   
}
