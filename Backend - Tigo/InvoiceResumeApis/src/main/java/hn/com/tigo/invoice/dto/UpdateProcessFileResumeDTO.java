
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileResume.
 * 
 * @author Kerim Fortin
 * @since 01/3/2021
 */
public class UpdateProcessFileResumeDTO extends DTO{
    /** Attribute that determine id. */
    @ApiModelProperty(value = "ID for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "200")
    private long id; // DB: NUMBER
    
    /** Attribute that determine status. */
    @ApiModelProperty(value="STATUS for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "1")
    private Long status; // DB: NUMBER

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }
}
