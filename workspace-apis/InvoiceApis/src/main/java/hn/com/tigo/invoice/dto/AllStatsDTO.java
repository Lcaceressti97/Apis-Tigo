package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class AllStatsDTO.
 * class that defines the AllStatsDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AllStatsDTO extends DTO {
    /** Attribute that determine cycle. */
    @ApiModelProperty(value = "Attribute that determine the cycle", dataType = "String", allowableValues = "String values available", example = "20211026", required = true)
    private String cycle; // Tipo DB: VARCHAR2 

    @ApiModelProperty(value = "Attribute that determine the idProcess", dataType = "Integer", allowableValues = "String values available", example = "1122", required = true)
    /** Attribute that determine idProcess. */
    private long idProcess; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the stats", dataType = "String", allowableValues = "String values available", example = "[1200,390,100]", required = true)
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
