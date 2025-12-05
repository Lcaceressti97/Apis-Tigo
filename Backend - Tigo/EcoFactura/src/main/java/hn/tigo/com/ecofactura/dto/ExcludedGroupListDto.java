package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Edwin Zambrano
 */
public class ExcludedGroupListDto implements Entity {
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine the id*/ 
    private Integer id;
    
    @ApiModelProperty(value = "Attribute that determine the indentify", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the indentify */
    private String indentify;
    
    @ApiModelProperty(value = "Attribute that determine the name", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine the name */
    private String name;
    
    @ApiModelProperty(value = "Attribute that determine selected", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine selected*/ 
    private Integer selected;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

  

    public String getIndentify() {
        return indentify;
    }

    public void setIndentify(String indentify) {
        this.indentify = indentify;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSelected() {
        return selected;
    }

    public void setSelected(Integer selected) {
        this.selected = selected;
    }

  
    
}
