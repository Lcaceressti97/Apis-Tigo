package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class QueryGroupDto:
 * class that defines the parameters of the Group table.
 * @author Edwin Zambrano
 */
public class QueryGroupDto implements Entity {

    @ApiModelProperty(value = "Attribute that determine the id group", dataType = "String", allowableValues = "String values available", example = "321")
    /** Attribute that determine the id group*/
    private String idGroup;
    
    @ApiModelProperty(value = "Attribute that determine the id entifier", dataType = "String", allowableValues = "String values available", example = "CUG_AS_700002058")
    /** Attribute that determine the id entifier*/
    private String identifier;
    
    @ApiModelProperty(value = "Attribute that determine the name", dataType = "String", allowableValues = "String values available", example = "Pruebas CUG")
    /** Attribute that determine the name*/
    private String name;
    
    @ApiModelProperty(value = "Attribute that determine the selected", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the id selected*/
    private int selected;

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

   

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }
    
}
