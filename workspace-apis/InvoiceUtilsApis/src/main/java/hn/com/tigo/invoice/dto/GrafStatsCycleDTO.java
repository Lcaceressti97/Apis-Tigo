/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author htc
 */
public class GrafStatsCycleDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine response", dataType = "String", allowableValues = "String values available", example = "[100,100,20,30,40,[12,30,30],[32,60,40]]")
    private String response;

    public String getRespuesta() {
        return response;
    }

    public void setRespuesta(String respuesta) {
        this.response = respuesta.replace("\u0000", "").replace("\u0001", "").replace("\u0002", "").replace("\u0003", "");
    }
}
