package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.ListenerDistFileExoneradosDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class ListenerDistFileExoResponse {

    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Determine the Object List<ListenerDistFileExoneradosDTO>", dataType = "Object", allowableValues = "The Json Format Values", example = "json", required = false, reference = "The Object is Valid in: ListenerDistFileExoneradosDTO")
    private List<ListenerDistFileExoneradosDTO> ListenerDistFileExo;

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

    public List<ListenerDistFileExoneradosDTO> getListenerDistFileExo() {
        return ListenerDistFileExo;
    }

    public void setListenerDistFileExo(List<ListenerDistFileExoneradosDTO> ListenerDistFileExo) {
        this.ListenerDistFileExo = ListenerDistFileExo;
    }
}
