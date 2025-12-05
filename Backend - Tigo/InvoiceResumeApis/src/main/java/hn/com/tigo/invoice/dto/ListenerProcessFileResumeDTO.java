
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileResume.
 * 
 * @author Kerim Fortin
 * @since 01/3/2021
 */
public class ListenerProcessFileResumeDTO extends DTO{
    /** Attribute that determine id. */
    @ApiModelProperty(value = "ID for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "2030")
    private long id; // DB: NUMBER
    
    /** Attribute that determine dateInit. */
    @ApiModelProperty(value = "DATE_INIT for table LISTENER_PROCESS_FILE_RESUME", dataType = "String", allowableValues = "String values available", example = "1921/02/04 21:02:44")
    private String dateInit; // DB: VARCHAR2
    
    /** Attribute that determine dateEnd. */
    @ApiModelProperty(value = "DATE_END for table LISTENER_PROCESS_FILE_RESUME", dataType = "String", allowableValues = "String values available", example = "2021/02/03 21:10:44")
    private String dateEnd; // DB: VARCHAR2
    
    /** Attribute that determine path. */
    @ApiModelProperty(value = "PATH for table LISTENER_PROCESS_FILE_RESUME, Maxlength=100", dataType = "String", allowableValues = "string values available", example = "/onip/bmbill_mount/bill_nfs/billgen/101/BS1/packout/")
    private String path; // DB: VARCHAR2
    
    /** Attribute that determine status. */
    @ApiModelProperty(value="STATUS for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available",example = "4")
    private Long status; // DB: NUMBER
    
    /** Attribute that determine nameStatus. */
    @ApiModelProperty(value = "NAME STATUS by STATUS for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "Finalización de generación de factura")
    private String nameStatus; // DB: VARCHAR2
    
    /** Attribute that determine cycle. */
    @ApiModelProperty(value = "CYCLE for LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "integer values available", example = "20210316")
    private String cycle; // DB: VARCHAR2
    
    /** Attribute that determine recurrent. */
    @ApiModelProperty(value = "RECURRENT for LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "integer values available", example = "1")
    private int recurrent; // DB: VARCHAR2
    
    /** Attribute that determine company. */
    @ApiModelProperty(value = "COMPANY for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "integer values available", example = "Tigo Movil")
    private String company; // DB: VARCHAR2
    
    @ApiModelProperty(value = "PROCESS_DATE for table LISTENER_PROCESS_FILE_RESUME", dataType = "Date", allowableValues = "Date values available", example = "1990/02/04 21:02:44")
    private String processDate; // DB: VARCHAR2
    @ApiModelProperty(value = "CREATE_DATE for table LISTENER_PROCESS_FILE_RESUME", dataType = "Date", allowableValues = "Date values available", example = "2021/02/04 21:02:44")
    private String createDate; // DB: VARCHAR2
    private Long type; // DB: NUMBER
    @ApiModelProperty(value = "COUNT_FILES for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "Integer values available", example = "1990")
    private Long countFiles; // DB: NUMBER
    @ApiModelProperty(value = "PROCESS_RESUME for table LISTENER_PROCESS_FILE_RESUME", dataType = "Integer", allowableValues = "integer values available", example = "1")
    private int processResume;
    @ApiModelProperty(value = "PRINT_INVOICE for table INVOICE_PROCESS_PRINT", dataType = "Integer", allowableValues = "integer values available", example = "1")
    private long printInvoice; 
    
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

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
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

    public int getRecurrent() {
        return recurrent;
    }

    public void setRecurrent(int recurrent) {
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

    public Long getType() {
        return type;
    }

    public void setType(Long type) {
        this.type = type;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public Long getCountFiles() {
        return countFiles;
    }

    public void setCountFiles(Long countFiles) {
        this.countFiles = countFiles;
    }

    public int getProcessResume() {
        return processResume;
    }

    public void setProcessResume(int processResume) {
        this.processResume = processResume;
    }

    public long getPrintInvoice() {
        return printInvoice;
    }

    public void setPrintInvoice(long printInvoice) {
        this.printInvoice = printInvoice;
    }
}
