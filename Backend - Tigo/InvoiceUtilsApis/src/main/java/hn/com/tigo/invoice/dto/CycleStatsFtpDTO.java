
package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class CycleStatsFtpDTO.
 * class that defines the CycleStatsFtpDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CycleStatsFtpDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine countSuccess", dataType = "Number", allowableValues = "Number values available", example = "4")
    /** Attribute that determine countTotal. */
    private long countSuccess; // Tipo DB: NUMBER

    @ApiModelProperty(value = "Attribute that determine countTotalFiles", dataType = "Number", allowableValues = "Number values available", example = "4")
    private long countTotalFiles; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine countErrores", dataType = "String", allowableValues = "String values available", example = "6")
    /** Attribute that determine countErrores. */    
    private String countErrores; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine mesagge", dataType = "String", allowableValues = "String values available", example = "message")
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
