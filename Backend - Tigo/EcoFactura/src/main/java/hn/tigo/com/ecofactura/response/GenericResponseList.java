/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.response;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class GenericResponseList {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "Integer", allowableValues = "Integer values available", example = "0", required = true)
    private int code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<Boolean> data;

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

    public List<Boolean> getData() {
        return data;
    }

    public void setData(List<Boolean> data) {
        this.data = data;
    }
}
