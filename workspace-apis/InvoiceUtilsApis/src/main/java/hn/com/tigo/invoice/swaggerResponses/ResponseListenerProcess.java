/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileErrorDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author htc
 */
public class ResponseListenerProcess {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required 
            = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<ListenerProcessFileDTO> ListenerProcessFile;
    private List<ListenerProcessFileErrorDTO> listenerProcessFileError;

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

    public List<ListenerProcessFileDTO> getListenerProcessFile() {
        return ListenerProcessFile;
    }

    public void setListenerProcessFile(List<ListenerProcessFileDTO> ListenerProcessFile) {
        this.ListenerProcessFile = ListenerProcessFile;
    }

    public List<ListenerProcessFileErrorDTO> getListenerProcessFileError() {
        return listenerProcessFileError;
    }

    public void setListenerProcessFileError(List<ListenerProcessFileErrorDTO> listenerProcessFileError) {
        this.listenerProcessFileError = listenerProcessFileError;
    }
}
