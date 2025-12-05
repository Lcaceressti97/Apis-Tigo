package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class AllstatsMensByPerCicloDTO.
 * class that defines the parameters of the view V_STATS_MENSAJEROS
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AllstatsMensByPerCicloDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine nombre_mensajero", dataType = "String", allowableValues = "String values available", example = "Cesar Omar Altamirano Matamoros")
    /** Attribute that determine nombre_mensajero. */
    private String nombre_mensajero; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine entregados", dataType = "Number", allowableValues = "Number values available", example = "10")
    /** Attribute that determine entregados. */
    private long entregados; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine no_entregados", dataType = "Number", allowableValues = "Number values available", example = "2")
    /** Attribute that determine no_entregados. */
    private long no_entregados; // Tipo DB: NUMBER

    public String getNombre_mensajero() {
        return nombre_mensajero;
    }

    public void setNombre_mensajero(String nombre_mensajero) {
        this.nombre_mensajero = nombre_mensajero;
    }

    public long getEntregados() {
        return entregados;
    }

    public void setEntregados(long entregado) {
        this.entregados = entregado;
    }

    public long getNo_entregados() {
        return no_entregados;
    }

    public void setNo_entregados(long no_entregados) {
        this.no_entregados = no_entregados;
    }
}
