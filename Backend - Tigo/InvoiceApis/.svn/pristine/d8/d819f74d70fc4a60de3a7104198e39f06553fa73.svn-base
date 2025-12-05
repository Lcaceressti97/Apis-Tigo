
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class CycleStatsFtpDTO.
 * class that defines the CycleStatsFtpDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CycleStatsFtpDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine the countSuccess", dataType = "Integer", allowableValues = "String values available", example = "1100", required = true)
    /** Attribute that determine countTotal. */
    private long countSuccess; // Tipo DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine the countTotalFiles", dataType = "Integer", allowableValues = "String values available", example = "1200", required = true)
    private long countTotalFiles; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the countErrores", dataType = "Integer", allowableValues = "String values available", example = "100", required = true)
    /** Attribute that determine countErrores. */    
    private String countErrores; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the mesagge", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine mesagge. */
    private String mesagge; // Tipo DB: CLOB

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

    public String getMesagge() {
        return mesagge;
    }

    public void setMesagge(String mesagge) {
        this.mesagge = mesagge;
    }

    public long getCountTotalFiles() {
        return countTotalFiles;
    }

    public void setCountTotalFiles(long countTotalFiles) {
        this.countTotalFiles = countTotalFiles;
    }
    
}
