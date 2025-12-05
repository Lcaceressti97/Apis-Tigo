package tigo.com.hn.gruopsinvoice.model;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class AssignAccountDetailModel
 * class that defines the AssignAccountDetail model.
 * @author Leovijil
 */
public class AssignAccountDetailModel {
    @ApiModelProperty(value = "Attribute that determine nombre", dataType = "String", allowableValues = "String values available", example = "CUENTA_FACTURACION")
    /** Attribute that determine nombre*/
    private String name;
    @ApiModelProperty(value = "Attribute that determine value", dataType = "String", allowableValues = "String values available", example = "1-F4000164161")
    /** Attribute that determine value*/
    private String value;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
    
}
