
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class InvoiceStats.
 * class that defines the InvoiceStats model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class InvoiceStats extends DTO{
    /** Attribute that determine count. */
    @ApiModelProperty(value = "Attribute that determine the mesagge", dataType = "Integer", allowableValues = "String values available", example = "1000", required = true)
    private long count; // Tipo DB: NUMBER    
    
    @ApiModelProperty(value = "Attribute that determine the mesagge", dataType = "String", allowableValues = "String values available", example = "[12,39]", required = true)
    /** Attribute that determine strerror. */
    private String strerror; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the mesagge", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine status. */
    private String status; // Tipo DB: VARCHAR2

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public String getStrerror() {
        return strerror;
    }

    public void setStrerror(String strerror) {
        this.strerror = strerror;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    } 
}
