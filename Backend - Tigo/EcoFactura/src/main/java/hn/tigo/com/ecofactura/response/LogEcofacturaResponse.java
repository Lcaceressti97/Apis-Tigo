/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.response;

import hn.tigo.com.ecofactura.dto.LogEcofacturaDto;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class LogEcofacturaResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "Integer", allowableValues = "Integer values available", example = "0", required = true)
    private int code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<LogEcofacturaDto> data ;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<LogEcofacturaDto> getData() {
        return data;
    }

    public void setData(List<LogEcofacturaDto> data) {
        this.data = data;
    }

  
}
