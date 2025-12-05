package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class AllPerCiclosDTO.
 * class that defines the AllPerCiclosDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AllPerCiclosDTO extends DTO {
    /** Attribute that determine resPeriodos. */
    @ApiModelProperty(hidden=true,value = "Attribute that determine the resPeriodos", dataType = "String", allowableValues = "String values available", example = "[3,5,6]", required = true)
    private String resPeriodos; //DB: VARCHAR2
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine the resCiclos", dataType = "String", allowableValues = "String values available", example = "[3,2,1]", required = true)
    /** Attribute that determine resCiclos. */
    private String resCiclos; //DB: VARCHAR2
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine the statsCiclos", dataType = "String", allowableValues = "String values available", example = "[2,4,5]", required = true)
    /** Attribute that determine statsCiclos. */
    private String statsCiclos; //DB: VARCHAR2
    
    private String count;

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

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }
}
