package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class AllStatsDTO.
 * class that defines the AllStatsDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AllStatsDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "cycle1")
    /** Attribute that determine cycle. */
    private String cycle; // Tipo DB: VARCHAR2 

    @ApiModelProperty(value = "Attribute that determine idProcess", dataType = "Number", allowableValues = "Number values available", example = "1")
    /** Attribute that determine idProcess. */
    private long idProcess; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine stats", dataType = "String", allowableValues = "String values available", example = "11")
    /** Attribute that determine stats. */
    private String stats; // Tipo DB: VARCHAR2

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public long getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(long idProcess) {
        this.idProcess = idProcess;
    }

    public String getStats() {
        return stats;
    }

    public void setStats(String stats) {
        this.stats = stats;
    }
    
    
}
