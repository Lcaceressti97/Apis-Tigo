
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class CycleStatsFtpDTO.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CycleStatsFtpDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine the countSuccess", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine countSuccess. */
    private long countSuccess; // Tipo DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine the countTotalFiles", dataType = "String", allowableValues = "String values available", example = "9", required = true)
    private long countTotalFiles; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "3", required = true)
    /** Attribute that determine countErrores. */    
    private String countErrores; // Tipo DB: NUMBER
    
    public long getCountSuccess() {
        return countSuccess;
    }

    public void setCountSuccess(long countSuccess) {
        this.countSuccess = countSuccess;
    }

    public String getCountErrores() {
        return countErrores;
    }

    public void setCountErrores(String countErrores) {
        this.countErrores = countErrores;
    }

    public long getCountTotalFiles() {
        return countTotalFiles;
    }

    public void setCountTotalFiles(long countTotalFiles) {
        this.countTotalFiles = countTotalFiles;
    }
    
}
