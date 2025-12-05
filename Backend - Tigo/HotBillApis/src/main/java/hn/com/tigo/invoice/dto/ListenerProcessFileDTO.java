
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileDTO.
 * class that defines the parameters of the LIST_PROCESS_FILE table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class ListenerProcessFileDTO extends DTO{
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    /** Attribute that determine dateInit. */
    private String dateInit; // DB: VARCHAR2
    
    /** Attribute that determine dateEnd. */
    private String dateEnd; // DB: VARCHAR2
    
    /** Attribute that determine path. */
    private String path; // DB: VARCHAR2
    
    /** Attribute that determine status. */
    private String status; // DB: VARCHAR2
    
    /** Attribute that determine nameStatus. */
    private String nameStatus; // DB: VARCHAR2
    
    /** Attribute that determine cycle. */
    private String cycle; // DB: VARCHAR2
    
    /** Attribute that determine recurrent. */
    private Long recurrent; // DB: VARCHAR2
    
    /** Attribute that determine company. */
    private String company; // DB: VARCHAR2
    
    private String processDate; // DB: VARCHAR2

    private String automaticProcess; // DB: VARCHAR2
    
    private boolean multiple;
    
    private boolean normal;

    private boolean proforma;

    private boolean resumen;

    private boolean exo;
    
    /** Attribute that determine server. */
    private String server; // DB: VARCHAR2
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDateInit() {
        return dateInit;
    }

    public void setDateInit(String dateInit) {
        this.dateInit = dateInit;
    }

    public String getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(String dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNameStatus() {
        return nameStatus;
    }

    public void setNameStatus(String nameStatus) {
        this.nameStatus = nameStatus;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public Long getRecurrent() {
        return recurrent;
    }

    public void setRecurrent(Long recurrent) {
        this.recurrent = recurrent;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getProcessDate() {
        return processDate;
    }

    public void setProcessDate(String processDate) {
        this.processDate = processDate;
    }

    public String getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(String automaticProcess) {
        this.automaticProcess = automaticProcess;
    }

    public boolean isMultiple() {
        return multiple;
    }

    public void setMultiple(boolean multiple) {
        this.multiple = multiple;
    }

    public boolean isNormal() {
        return normal;
    }

    public void setNormal(boolean normal) {
        this.normal = normal;
    }

    public boolean isProforma() {
        return proforma;
    }

    public void setProforma(boolean proforma) {
        this.proforma = proforma;
    }

    public boolean isResumen() {
        return resumen;
    }

    public void setResumen(boolean resumen) {
        this.resumen = resumen;
    }

    public boolean isExo() {
        return exo;
    }

    public void setExo(boolean exo) {
        this.exo = exo;
    }

    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }
    
    
}
