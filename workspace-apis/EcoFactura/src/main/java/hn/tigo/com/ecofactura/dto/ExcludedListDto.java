package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Edwin Zambrano
 */
public class ExcludedListDto implements Entity {
    @ApiModelProperty(value = "Attribute that determine the client", dataType = "String", allowableValues = "String values available", example = "08121998700009NIHN")
    /** Attribute that determine the cliente */
    private String client;
    
    @ApiModelProperty(value = "Attribute that determine selected", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine selected*/ 
    private Integer selected;

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public Integer getSelected() {
        return selected;
    }

    public void setSelected(Integer selected) {
        this.selected = selected;
    }

}
