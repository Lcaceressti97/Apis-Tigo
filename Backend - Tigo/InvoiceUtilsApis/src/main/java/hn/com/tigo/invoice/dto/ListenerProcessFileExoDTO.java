/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileExoDTO. class that defines the parameters of the
 * LIST_PROCESS_FILE_EXO table
 *
 * @author Laurent G. Caceres <mailto:laurent.caceres@baas.hn />
 * @since 01/03/2023
 */
public class ListenerProcessFileExoDTO extends DTO {

    /**
     * Attribute that determine id.
     */
    @ApiModelProperty(example = "1", value = "ID for table LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "Integer values available")
    private long id; // DB: NUMBER

    /**
     * Attribute that determine dateInit.
     */
    @ApiModelProperty(value = "DATE_INIT for table LIST_PROCESS_FILE_EXO", example = "20210203", dataType = "String", allowableValues = "String values available")
    private String dateInit; // DB: VARCHAR2

    /**
     * Attribute that determine dateEnd.
     */
    @ApiModelProperty(value = "DATE_END for table LIST_PROCESS_FILE_EXO", example = "20210203", dataType = "String", allowableValues = "String values available")
    private String dateEnd; // DB: VARCHAR2

    /**
     * Attribute that determine path.
     */
    @ApiModelProperty(value = "PATH for table LIST_PROCESS_FILE_EXO", dataType = "String", allowableValues = "string values available", example = "/onip/bmbill_mount/bill_nfs/billgen/out/101/3/XML/1/")
    private String path; // DB: VARCHAR2

    /**
     * Attribute that determine status.
     */
    @ApiModelProperty(value = "STATUS for table LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "Integer values available")
    private String status; // DB: VARCHAR2

    /**
     * Attribute that determine nameStatus.
     */
    @ApiModelProperty(value = "NAME STATUS by STATUS for table LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "Integer values available")
    private String nameStatus; // DB: VARCHAR2

    /**
     * Attribute that determine cycle.
     */
    @ApiModelProperty(value = "CYCLE for LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "integer values available", example = "20200425")
    private String cycle; // DB: VARCHAR2

    /**
     * Attribute that determine recurrent.
     */
    @ApiModelProperty(value = "RECURRENT for LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "integer values available", example = "1")
    private Long recurrent; // DB: VARCHAR2

    /**
     * Attribute that determine company.
     */
    @ApiModelProperty(value = "COMPANY for table LIST_PROCESS_FILE_EXO", dataType = "Integer", allowableValues = "integer values available", example = "1")
    private String company; // DB: VARCHAR2

    @ApiModelProperty(value = "PROCESS_DATE for table LIST_PROCESS_FILE_EXO", dataType = "Date", allowableValues = "Date values available", example = "1990/02/04 21:02:44")
    private String processDate; // DB: VARCHAR2

    @ApiModelProperty(value = "AUTOMATIC_PROCESS for table LIST_PROCESS_FILE_EXO", dataType = "int", allowableValues = "number values available", example = "0")
    private String automaticProcess; // DB: VARCHAR2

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

}
