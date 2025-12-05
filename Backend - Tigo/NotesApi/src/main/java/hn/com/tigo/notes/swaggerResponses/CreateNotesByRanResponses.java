package hn.com.tigo.notes.swaggerResponses;

import hn.com.tigo.notes.dto.NotasModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

public class CreateNotesByRanResponses {

    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the responseNote", dataType = "String", allowableValues = "String values available", example = "responseNote", required = true)
    private String responseNote;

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

    public String getResponseNote() {
        return responseNote;
    }

    public void setResponseNote(String responseNote) {
        this.responseNote = responseNote;
    }
    
}
