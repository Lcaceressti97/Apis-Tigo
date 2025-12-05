package hn.com.tigo.invoice.swaggerResponses;

import io.swagger.annotations.ApiModelProperty;

public class StatusProcessFileResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Invoice generated.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the primaryIdentity", dataType = "String", allowableValues = "String values available", example = "94403718", required = true)
    private String primaryIdentity;
    @ApiModelProperty(value = "Attribute that determine the automaticProcess", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    private String automaticProcess;

    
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

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    public String getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(String automaticProcess) {
        this.automaticProcess = automaticProcess;
    }
}
