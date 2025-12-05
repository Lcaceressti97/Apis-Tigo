
package hn.com.tigo.bank.model;

import io.swagger.annotations.ApiModelProperty;

public class SaveLogModel {
    @ApiModelProperty(value = "phone", dataType = "String", allowableValues = "string formar phone",example="99999999")
	private String phone;
    @ApiModelProperty(value = "commen", dataType = "String", allowableValues = "string formar commen",example="comment in log")
	private String commen;
    @ApiModelProperty(value = "account", dataType = "String", allowableValues = "string formar account",example="99999999")
	private String account;
    @ApiModelProperty(value = "user", dataType = "String", allowableValues = "string formar user",example="kfortin")
	private String user;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCommen() {
        return commen;
    }

    public void setCommen(String commen) {
        this.commen = commen;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
}
