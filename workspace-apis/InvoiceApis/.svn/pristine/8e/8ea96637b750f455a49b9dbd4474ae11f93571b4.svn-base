
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileDTO.
 * class that defines the parameters of the LIST_PROCESS_FILE table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class UpdatedProcessFileDTO extends DTO{
    /** Attribute that determine id. */
    @ApiModelProperty(example="202", value = "ID for table LISTENER_PROCESS_FILE", dataType = "Integer", allowableValues = "Integer values available")
    private long id; // DB: NUMBER
    
    /** Attribute that determine status. */
    @ApiModelProperty(example="3", value="STATUS for table LISTENER_PROCESS_FILE", dataType = "String", allowableValues = "String values available")
    private String status; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
