
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class InvoiceStats.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class InvoiceStats extends DTO{
    @ApiModelProperty(value = "Attribute that determine the count", dataType = "String", allowableValues = "String values available", example = "10", required = true)
    /** Attribute that determine count. */
    private long count; // Tipo DB: NUMBER    
    
    @ApiModelProperty(value = "Attribute that determine the strerror", dataType = "String", allowableValues = "String values available", example = "Value amount 0.00", required = true)
    /** Attribute that determine strerror. */
    private String strerror; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available", example = "-1", required = true)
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
