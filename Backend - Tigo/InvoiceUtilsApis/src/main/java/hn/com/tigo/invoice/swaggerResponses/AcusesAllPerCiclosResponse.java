package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.AcuseAllPerCiclosDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class AcusesAllPerCiclosResponse.
 * class used to define the response models to each Api with their data types and in Json format
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class AcusesAllPerCiclosResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<AcuseAllPerCiclosDTO> responseAll ;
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

    public List<AcuseAllPerCiclosDTO> getResponseAll() {
        return responseAll;
    }

    public void setResponseAll(List<AcuseAllPerCiclosDTO> responseAll) {
        this.responseAll = responseAll;
    }
}
