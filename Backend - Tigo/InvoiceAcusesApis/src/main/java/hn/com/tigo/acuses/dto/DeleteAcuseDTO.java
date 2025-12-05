package hn.com.tigo.acuses.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class DeleteAcuseDTO.
 * Class that defines the AcuseListDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class DeleteAcuseDTO extends DTO {
    /** Attribute that determine id. */
    @ApiModelProperty(value = "idPeriodo for table REGISTRO_ACUSE", dataType = "Integer", allowableValues = "Integer values available", example = "1000")
    private long id; // DB: NUMBER

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
