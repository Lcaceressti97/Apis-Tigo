package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class NotifyEcoFacturaModel
 * class that defines the NotifyEcoFacturaModel model to manipulate the entity to the database
 * @author Leovijil
 */
public class NotifyEcoFacturaModel {
    @ApiModelProperty(value = "Attribute that determine the billingAccount", dataType = "String", allowableValues = "String values available", example = "6017691010", required = true)
    private String billingAccount;
    
    @ApiModelProperty(value = "Attribute that determine the loginName", dataType = "String", allowableValues = "String values available", example = "ezambrano", required = true)
    private String loginName;
    
    @ApiModelProperty(value = "Attribute that determine the date", dataType = "String", allowableValues = "String values available", example = "20200904", required = true)
    private String date;
    
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "String", allowableValues = "String values available", example = "G", required = true)
    private String type;
    
    @ApiModelProperty(value = "Attribute that determine the notifyType", dataType = "String", allowableValues = "String values available", example = "E", required = true)
    private String notifyType;
    
    @ApiModelProperty(value = "Attribute that determine the allClient", dataType = "Boolean", allowableValues = "Boolean values available", example = "true", required = true)
    private boolean allClient;
    
    private String group;
    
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

    public List<NotifyEcoFacturaEmailModel> getEmail() {
        return email;
    }

    public void setEmail(List<NotifyEcoFacturaEmailModel> email) {
        this.email = email;
    }

    public boolean isAllClient() {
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
}
