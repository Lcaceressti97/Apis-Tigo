package hn.com.tigo.invoice.swaggerResponses;


import hn.com.tigo.invoice.dto.ProcessEmailNotifyCycleDTO;
import io.swagger.annotations.ApiModelProperty;

public class ReportNotifyResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "example@gmail.com", required = true)
    private ProcessEmailNotifyCycleDTO configNotify;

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

    public ProcessEmailNotifyCycleDTO getConfigNotify() {
        return configNotify;
    }

    public void setConfigNotify(ProcessEmailNotifyCycleDTO configNotify) {
        this.configNotify = configNotify;
    }
}
