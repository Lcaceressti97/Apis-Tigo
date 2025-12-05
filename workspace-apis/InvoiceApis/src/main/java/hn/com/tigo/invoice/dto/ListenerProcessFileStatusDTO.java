package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileDTO.
 * class that defines the parameters of the LIST_PROCESS_FILE table
 * @author Leonardo Vijil
 * @since 15/8/2023
 */
public class ListenerProcessFileStatusDTO extends DTO {

    // Atributes
    /**
     * Attribute that determine id.
     */
    private long id; // DB: NUMBER

    /**
     * Attribute that determine Status.
     */
    private long status; // DB: VARCHAR2

    /**
     * Attribute that determine Cycle.
     */
    private String cycle; // DB: VARCHAR2

    /**
     * Attribute that determine AUTOMATIC_PROCESS
     */
    private long automaticProcess;

    public long getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(long automaticProcess) {
        this.automaticProcess = automaticProcess;
    }
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }
    
    

}
