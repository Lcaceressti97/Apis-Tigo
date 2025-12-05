package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AcuseAllPerCiclosDTO.
 * class that defines the AcuseAllPerCiclosDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllPerCiclosDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine resPeriodos", dataType = "String", allowableValues = "String values available", example = "[[1,2019],[2,2020],[3,2021]]")
    /** Attribute that determine resPeriodos. */
    private String resPeriodo; //DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine resCiclos", dataType = "String", allowableValues = "String values available", example = "[[1,1],[2,4],[3,5],[5,16],[7,25],[8,26],[9,94]]")
    /** Attribute that determine resCiclos. */
    private String resCiclos; //DB: VARCHAR2
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine statsCiclos", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine statsCiclos. */
    private String statsCiclos; //DB: VARCHAR2

    public String getResCiclos() {
        return resCiclos;
    }

    public void setResCiclos(String resCiclos) {
        this.resCiclos = resCiclos;
    }

    public String getResPeriodo() {
        return resPeriodo;
    }

    public void setResPeriodo(String resPeriodo) {
        this.resPeriodo = resPeriodo;
    }

    public String getStatsCiclos() {
        return statsCiclos;
    }

    public void setStatsCiclos(String statsCiclos) {
        this.statsCiclos = statsCiclos;
    }
}
