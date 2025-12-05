package hn.tigo.com.ecofactura.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class NotifySendingEcoFacturaDto
 * class that defines the parameters of the NOTIFY_SENDING_ECOFACTURA table.
 * @author htc
 */

public class NotifyEcoFacturaModel {
    @ApiModelProperty(value = "Attribute that determine billing Account", dataType = "String", allowableValues = "String values available", example = "6017691010")
    /** Attribute that determine billing Account*/
    private String billingAccount;
    
    @ApiModelProperty(value = "Attribute that determine billing the login name", dataType = "String", allowableValues = "String values available", example = "ezambrano")
    /** Attribute that determine the login name*/
    private String loginName;
    
    @ApiModelProperty(value = "Attribute that determine the date", dataType = "String", allowableValues = "String values available", example = "20200904")
    /** Attribute that determine the date*/
    private String date;
    
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "String", allowableValues = "String values available", example = "G")
    /** Attribute that determine the type*/
    private String type;
    
    @ApiModelProperty(value = "Attribute that determine the notify type", dataType = "String", allowableValues = "String values available", example = "E")
    /** Attribute that determine the notify type*/
    private String notifyType;
    
    @ApiModelProperty(value = "Attribute that determine all client", dataType = "boolean", allowableValues = "boolean values available", example = "true")
    /** Attribute that determine all client*/
    private boolean allClient;
    
    @ApiModelProperty(value = "Attribute that determine the group", dataType = "String", allowableValues = "String values available", example = "CUG_AS_4000172289")
    /** Attribute that determine the group*/
    private String group;
    
    @ApiModelProperty(value = "Attribute that determine the location", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the location*/
    private String location;
    
    @ApiModelProperty(value = "Attribute that determine the subLocation", dataType = "String", allowableValues = "String values available", example = "3")
    /** Attribute that determine the subLocation*/
    private String subLocation;
    
    private List<NotifyEcoFacturaEmailModel> email;

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNotifyType() {
        return notifyType;
    }

    public void setNotifyType(String notifyType) {
        this.notifyType = notifyType;
    }

    public boolean getAllClient() {
        return allClient;
    }

    public void setAllClient(boolean allClient) {
        this.allClient = allClient;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSubLocation() {
        return subLocation;
    }

    public void setSubLocation(String subLocation) {
        this.subLocation = subLocation;
    }

    public List<NotifyEcoFacturaEmailModel> getEmail() {
        return email;
    }

    public void setEmail(List<NotifyEcoFacturaEmailModel> email) {
        this.email = email;
    }
}
