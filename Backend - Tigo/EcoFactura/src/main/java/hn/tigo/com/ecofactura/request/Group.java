/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.request;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author edwin.zambrano
 */
public class Group {
    @ApiModelProperty(value = "Attribute that determine the idGroup", dataType = "Integer", allowableValues = "Integer values available", example = "321", required = true)
    private int idGroup;
    @ApiModelProperty(value = "Attribute that determine the selected", dataType = "Integer", allowableValues = "Integer values available", example = "1", required = true)
    private int selected;

    public int getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(int idGroup) {
        this.idGroup = idGroup;
    }

   

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }

}
