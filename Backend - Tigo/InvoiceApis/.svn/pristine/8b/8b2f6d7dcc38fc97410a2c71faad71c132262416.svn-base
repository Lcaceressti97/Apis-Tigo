
package hn.com.tigo.invoice.responses;

import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.LogAnnotationDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;


public class ResponseLogAnnotation {
     @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<LogAnnotationDTO> responseAnnotationList;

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

    public List<LogAnnotationDTO> getResponseAnnotation() {
        return responseAnnotationList;
    }

    public void setResponseAnnotation(List<LogAnnotationDTO> responseAnnotationList) {
        this.responseAnnotationList = responseAnnotationList;
    }
}
