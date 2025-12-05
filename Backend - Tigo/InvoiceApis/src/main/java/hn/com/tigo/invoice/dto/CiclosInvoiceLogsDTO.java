
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;


/**
 * Class CiclosInvoiceLogsDTO.
 * class that defines the parameters of the LOG_INVOICE_PROCESS table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CiclosInvoiceLogsDTO extends DTO{
    /** Attribute that determine id. */
    @ApiModelProperty(value = "id for table LOG_INVOICE_PROCESS",hidden=true, dataType = "Integer", allowableValues = "Integer values available", example = "3")
    private long id; // Tipo DB: NUMBER
    
    /** Attribute that determine id_invoice. */
    @ApiModelProperty(value = "id_invoice for table LOG_INVOICE_PROCESS", dataType = "String", allowableValues = "string values available", example = "242")
    private String id_invoice;  // Tipo DB: VARCHAR2 
    
    /** Attribute that determine created. */
    @ApiModelProperty(value = "created for table LOG_INVOICE_PROCESS",hidden=true, dataType = "String", allowableValues = "string values available", example = "")
    private Date created; // Tipo DB: DATE
    
    /** Attribute that determine status. */
    @ApiModelProperty(value = "status for table LOG_INVOICE_PROCESS,  Maxlength=1", dataType = "String", allowableValues = "string values available", example = "1")
    private String status;  // Tipo DB: VARCHAR2 
    
    /** Attribute that determine message. */
    @ApiModelProperty(value = "message for table LOG_INVOICE_PROCESS", dataType = "String", allowableValues = "string values available", example = "Se cambio el estado id=242")
    private String message; // Tipo DB: VARCHAR2 

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getId_invoice() {
        return id_invoice;
    }

    public void setId_invoice(String id_invoice) {
        this.id_invoice = id_invoice;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
