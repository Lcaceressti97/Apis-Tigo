package hn.com.tigo.notes.swaggerResponses;

import hn.com.tigo.notes.dto.NotasModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

public class NotesByRanResponses {

    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the cuenta", dataType = "String", allowableValues = "String values available", example = "1-F9000172637", required = true)
    private String cuenta;
    private List<NotasModel> responseNotes;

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
    
    public List<NotasModel> getResponseNotes() {
        return responseNotes;
    }

    public void setResponseNotes(List<NotasModel> responseNotes) {
        this.responseNotes = responseNotes;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    
}
