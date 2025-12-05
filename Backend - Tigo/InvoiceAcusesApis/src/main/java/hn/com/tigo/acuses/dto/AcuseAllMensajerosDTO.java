package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class AcuseAllMensajerosDTO.
 * Class that defines the AcuseAllMensajerosDTO model to manipulate the entity to the database.
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllMensajerosDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine nombre_mensajero", dataType = "String", allowableValues = "String values available", example = "Geovanny Raudales")
    /** Attribute that determine nombre_mensajero. */
    private String nombre_mensajero; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine localidad", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine localidad. */
    private String localidad; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre_mensajero() {
        return nombre_mensajero;
    }

    public void setNombre_mensajero(String nombre_mensajero) {
        this.nombre_mensajero = nombre_mensajero;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }
}
