
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class InvoiceConfigStatusDTO.
 * class that defines the parameters of the INVOICE_CONFIG_STATUS_FILE table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class InvoiceConfigStatusDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine id. */
    private long id; // TIPO DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the id_status", dataType = "String", allowableValues = "String values available", example = "2", required = true)
    /** Attribute that determine id_status. */
    private String id_status; // TIPO DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "Proceso de facturación", required = true)
    /** Attribute that determine name_status. */
    private String name_status; // TIPO DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getId_status() {
        return id_status;
    }

    public void setId_status(String id_status) {
        this.id_status = id_status;
    }

    public String getName_status() {
        return name_status;
    }

    public void setName_status(String name_status) {
        this.name_status = name_status;
    }
}
