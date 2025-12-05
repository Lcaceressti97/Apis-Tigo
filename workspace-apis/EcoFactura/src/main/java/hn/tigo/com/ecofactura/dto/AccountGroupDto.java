package hn.tigo.com.ecofactura.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AccountBillDTO: 
 * class that defines the parameters of the AccountBillDTO table.
 * @author Edwin Zambrano
 */
public class AccountGroupDto implements Entity {
    
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine id. */
    private int idgc;
    
    @ApiModelProperty(value = "Attribute that determine the acct client", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine the acct client.*/
    private String acctclient;
    
    @ApiModelProperty(value = "Attribute that determine the group cliente", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine the group client*/
    private String groupclient;
    
    @ApiModelProperty(value = "Attribute that determine selected", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine selected*/   
    private int selected;

    public int getIdgc() {
        return idgc;
    }

    public void setIdgc(int idgc) {
        this.idgc = idgc;
    }

    public String getAcctclient() {
        return acctclient;
    }

    public void setAcctclient(String acctclient) {
        this.acctclient = acctclient;
    }

    public String getGroupclient() {
        return groupclient;
    }

    public void setGroupclient(String groupclient) {
        this.groupclient = groupclient;
    }

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }
    
    
   
}
