package hn.com.tigo.acuses.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class AcuseBycicloPerClienteDTO.
 * Class that defines the AcuseBycicloPerClienteDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseBycicloPerClienteDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "10")
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine id_periodo", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine id_periodo. */
    private long id_periodo; // DB: NUMBER

    public long getExiste() {
        return id_periodo;
    }

    public void setExiste(long id_periodo) {
        this.id_periodo = id_periodo;
    }

    public long getID() {
        return id;
    }

    public void setID(long id) {
        this.id = id;
    }
}
