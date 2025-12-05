package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class AllStatsDTO.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AllStatsDTO extends DTO {
    @ApiModelProperty(value = "cycle for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "20210216")
    /** Attribute that determine cycle. */
    private String cycle; // Tipo DB: VARCHAR2 

    @ApiModelProperty(value = "idProcess for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "100")
    /** Attribute that determine idProcess. */
    private long idProcess; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "idProcess for table LISTENER_PROCESS_FILE_RESUME",hidden=true,dataType = "Integer", allowableValues = "Integer values available", example = "100")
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
