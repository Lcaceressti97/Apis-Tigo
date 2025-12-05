package hn.tigo.com.ecofactura.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *  Class NotifyEcoFacturaEmailModel
 * class that defines the parameters of the NOTIFY_SENDING_ECOFACTURA table.
 * @author htc
 */
public class NotifyEcoFacturaEmailModel {
    
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "correo@gmail.com")
    /** Attribute that determine the email. */
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
