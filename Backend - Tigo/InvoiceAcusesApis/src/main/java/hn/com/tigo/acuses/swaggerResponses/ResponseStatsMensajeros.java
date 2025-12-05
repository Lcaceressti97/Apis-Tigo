/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.acuses.swaggerResponses;

import hn.com.tigo.acuses.dto.AllstatsMensByPerCicloDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author htc
 */
public class ResponseStatsMensajeros {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<AllstatsMensByPerCicloDTO> responseStatsMensajeros;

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

    public List<AllstatsMensByPerCicloDTO> getResponseStatsMensajeros() {
        return responseStatsMensajeros;
    }

    public void setResponseStatsMensajeros(List<AllstatsMensByPerCicloDTO> responseStatsMensajeros) {
        this.responseStatsMensajeros = responseStatsMensajeros;
    }
}
