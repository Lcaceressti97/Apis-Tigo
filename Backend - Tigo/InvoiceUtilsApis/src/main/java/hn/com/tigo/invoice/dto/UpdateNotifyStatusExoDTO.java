/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileExoDTO. class that defines the parameters of the
 * LIST_PROCESS_FILE_EXO table
 *
 * @author Laurent G. Caceres <mailto:laurent.caceres@baas.hn />
 * @since 03/03/2023
 */
public class UpdateNotifyStatusExoDTO extends DTO {

    /**
     * Attribute that determine cycle.
     */
    @ApiModelProperty(value = "CYCLE for LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "integer values available", example = "20200425")
    private String cycle; // DB: VARCHAR2

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

}
