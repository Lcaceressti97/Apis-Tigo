package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class LogEcofacturaDto
 * class that defines the parameters of the LOGS_ECOFACTURA table.
 * @author Edwin Zambrano
 */
public class LogEcofacturaDto implements Entity {
    
    @ApiModelProperty(value = "Attribute that determine the account", dataType = "String", allowableValues = "String values available", example = "6017690998", required = true)
    /** Attribute that determine the account */
    private String account;
    
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "String", allowableValues = "String values available", example = "NOTIFY", required = true)
    /** Attribute that determine the type */
    private String type;
    
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "{\"billingAccount\":\"6017690998\",\"loginName\":\"rmalvarez\",\"date\":\"20200125\",\"type\":\"I\",\"notifyType\":\"E\",\"allClient\":\"true\",\"email\":[{\"email\":\"ritaarez@gmail.com\"}]}", required = true)
    /** Attribute that determine the new */
    private String NEW;
    
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "{\"id\":\"1618\",\"idaccount\":\"1-F4000164292\",\"integrationid\":\"4000164292\",\"client\":\"1201194500145CCHN\",\"name\":\"GRAHAM COXON\",\"cycle\":\"C\",\"phone\":\"99293594\",\"billmedium\":\"Solo Física\"}", required = true)
    /** Attribute that determine the old */
    private String old;
    
   @ApiModelProperty(hidden=true,value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine the date */
    private String date;
    
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "rmalvarez", required = true)
    /** Attribute that determine the user */
    private String user;
    
    @ApiModelProperty(value = "Attribute that determine the id notify sending ecofactura", dataType = "String", allowableValues = "String values available", example = "4ac9a980-90e0-4f94-84f8-1527bfce0531z", required = true)
    /** Attribute that determine the user */
    private String idNotifySendEcofct;
    
    @ApiModelProperty(value = "Attribute that determine the message sending ecofactura", dataType = "String", allowableValues = "String values available", example = "OK", required = true)
    /** Attribute that determine the user */
    private String message;

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNEW() {
        return NEW;
    }

    public void setNEW(String NEW) {
        this.NEW = NEW;
    }

    public String getOld() {
        return old;
    }

    public void setOld(String old) {
        this.old = old;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

	public String getIdNotifySendEcofct() {
		return idNotifySendEcofct;
	}

	public void setIdNotifySendEcofct(String idNotifySendEcofct) {
		this.idNotifySendEcofct = idNotifySendEcofct;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
    
    
}
