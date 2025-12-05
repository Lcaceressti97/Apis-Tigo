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
 * @since 01/03/2023
 */
public class UpdateProcessFileExoDTO extends DTO {

    /**
     * Attribute that determine id.
     */
    @ApiModelProperty(example = "1", value = "ID for table LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "Integer values available")
    private long id; // DB: NUMBER

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

}
