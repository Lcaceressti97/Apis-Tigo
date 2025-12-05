package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class NotifySendingEcoFacturaDto
 * class that defines the parameters of the NOTIFY_SENDING_ECOFACTURA table.
 * @author htc
 */
public class NotifySendingEcoFacturaDto implements Entity{
    @ApiModelProperty(value = "Attribute that determine the uuid", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine the uuid*/ 
    private String uuid;
    
    @ApiModelProperty(value = "Attribute that determine created", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine created*/ 
    private Date created;
    
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine the status*/ 
    private String status;
    
    @ApiModelProperty(value = "Attribute that determine send type", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine send type*/ 
    private String sendType;
    
    @ApiModelProperty(value = "Attribute that determine json", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine json*/ 
    private String json;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSendType() {
        return sendType;
    }

    public void setSendType(String sendType) {
        this.sendType = sendType;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }
}
