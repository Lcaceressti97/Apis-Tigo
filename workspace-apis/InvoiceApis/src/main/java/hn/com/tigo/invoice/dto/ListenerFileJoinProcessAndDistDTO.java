package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class ListenerFileJoinProcessAndDistDTO.
 * class that defines the parameters of the joint between LISTENER_PROCESS_FILE and LISTENER_DIST_FILE tables
 * @author Baas
 * @since 16/8/2023
 */
public class ListenerFileJoinProcessAndDistDTO extends DTO {
     /** Attribute that determine id. */
    @ApiModelProperty(value = "Attribute that determine the idProcessFile", dataType = "long", allowableValues = "Long values available", example = "1", required = true)
    private long idProcessFile; // DB: NUMBER 
    
    /** Attribute that determine PRIMARYIDENTITY. */
    @ApiModelProperty(value = "Attribute that determine the primaryIdentity", dataType = "String", allowableValues = "String values available", example = "11200098", required = true)
    private String primaryIdentity; // DB: VARCHAR2 
    
    /** Attribute that determine NOTIFY_STATUS. */
    @ApiModelProperty(value = "Attribute that determine the notifyStatus", dataType = "Long", allowableValues = "Long values available", example = "8")
    private long notifyStatus; // DB: NUMBER 
    
    /** Attribute that determine CYCLE. */
    @ApiModelProperty(value = "Attribute that determine the cycle", dataType = "String", allowableValues = "String values available", example = "20230816", required = true)
    private String cycle; // DB: VARCHAR2 

    public long getIdProcessFile() {
        return idProcessFile;
    }

    public void setIdProcessFile(long idProcessFile) {
        this.idProcessFile = idProcessFile;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    public long getNotifyStatus() {
        return notifyStatus;
    }

    public void setNotifyStatus(long notifyStatus) {
        this.notifyStatus = notifyStatus;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }
    
    
    
}
