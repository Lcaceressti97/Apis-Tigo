package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class AcuseAllMensajerosDTO.
 * class that defines the parameters of the LOCALIDAD_ACUSES table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseLocalidadDTO extends DTO {
    
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine localidad", dataType = "String", allowableValues = "String values available", example = "T1")
    /** Attribute that determine localidad. */
    private String localidad; //DB: VARCHAR2
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }
}
