package hn.com.tigo.invoice.swaggerResponses;


import io.swagger.annotations.ApiModelProperty;

public class EmailsNotifyResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "example@gmail.com", required = true)
    private String emailsNotify;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEmailsNotify() {
        return emailsNotify;
    }

    public void setEmailsNotify(String emailsNotify) {
        this.emailsNotify = emailsNotify;
    }
}
