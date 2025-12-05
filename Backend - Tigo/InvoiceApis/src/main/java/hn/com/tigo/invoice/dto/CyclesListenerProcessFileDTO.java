/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author laure
 */
public class CyclesListenerProcessFileDTO extends DTO {

    /**
     * Attribute that determine id.
     */
    @ApiModelProperty(example = "1", value = "ID for table LISTENER_PROCESS_FILE", dataType = "Integer", allowableValues = "Integer values available")
    private long id; // DB: NUMBER

    /**
     * Attribute that determine cycle.
     */
    @ApiModelProperty(value = "CYCLE for LISTENER_PROCESS_FILE", dataType = "Integer", allowableValues = "integer values available", example = "20200425")
    private String cycle; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

}
