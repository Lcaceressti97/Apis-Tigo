package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AcuseAllStatsDTO.
 * class that defines the AcuseAllStatsDTO model to manipulate the entity to the database.
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllStatsDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine count", dataType = "Integer", allowableValues = "Integer values available", example = "10")
    /** Attribute that determine id. */
    private long count; //DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine nombre_motivo", dataType = "String", allowableValues = "String values available", example = "Rechazada por vigilante")
    /** Attribute that determine nombre_motivo. */
    private String nombre_motivo; //DB: VARCHAR2

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public String getNombre_motivo() {
        return nombre_motivo;
    }

    public void setNombre_motivo(String nombre_motivo) {
        this.nombre_motivo = nombre_motivo;
    }
}
