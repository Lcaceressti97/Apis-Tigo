/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tigo.com.hn.gruopsinvoice.model;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Leovijil
 */
public class ExcludeClientModel {
    @ApiModelProperty(value = "Attribute that determine the selected", dataType = "String", allowableValues = "String values available", example = "9000245058", required = true)
    private long selected;
    @ApiModelProperty(value = "Attribute that determine the client", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    private String client;

    public long getSelected() {
        return selected;
    }

    public void setSelected(long selected) {
        this.selected = selected;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }
}
