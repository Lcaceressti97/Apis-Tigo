package hn.com.tigo.acuses.swaggerResponses;

import hn.com.tigo.acuses.dto.AcuseAllMotivosDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class ResponseAllMotivos {
@ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<AcuseAllMotivosDTO> responseMotivos;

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

    public List<AcuseAllMotivosDTO> getResponseMotivos() {
        return responseMotivos;
    }

    public void setResponseMotivos(List<AcuseAllMotivosDTO> responseMotivos) {
        this.responseMotivos = responseMotivos;
    }

    
}
