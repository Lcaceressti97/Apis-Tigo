/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.acuses.swaggerResponses;

import hn.com.tigo.acuses.dto.AcuseAllMensajerosDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author htc
 */
public class ResponseMensajeros {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<AcuseAllMensajerosDTO> responseMensajeros;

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

    public List<AcuseAllMensajerosDTO> getResponseMensajeros() {
        return responseMensajeros;
    }

    public void setResponseMensajeros(List<AcuseAllMensajerosDTO> responseMensajeros) {
        this.responseMensajeros = responseMensajeros;
    }
}
