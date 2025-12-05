package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AcuseAllPerCiclosDTO.
 * class that defines the AcuseAllPerCiclosDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllPerCiclosDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine resPeriodos", dataType = "String", allowableValues = "String values available", example = "10")
    /** Attribute that determine resPeriodos. */
    private String resPeriodos; //DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine resCiclos", dataType = "String", allowableValues = "String values available", example = "ciclos")
    /** Attribute that determine resCiclos. */
    private String resCiclos; //DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine statsCiclos", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine statsCiclos. */
    private String statsCiclos; //DB: VARCHAR2

    public String getResCiclos() {
        return resCiclos;
    }

    public void setResCiclos(String resCiclos) {
        this.resCiclos = resCiclos;
    }

    public String getResPeriodo() {
        return resPeriodos;
    }

    public void setResPeriodo(String resPeriodo) {
        this.resPeriodos = resPeriodo;
    }

    public String getStatsCiclos() {
        return statsCiclos;
    }

    public void setStatsCiclos(String statsCiclos) {
        this.statsCiclos = statsCiclos;
    }
}
