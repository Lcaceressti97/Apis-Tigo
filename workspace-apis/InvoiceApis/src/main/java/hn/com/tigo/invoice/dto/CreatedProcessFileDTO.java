
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileDTO.
 * class that defines the parameters of the LIST_PROCESS_FILE table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class CreatedProcessFileDTO extends DTO{
    /** Attribute that determine path. */
    @ApiModelProperty(value = "PATH for table LISTENER_PROCESS_FILE", dataType = "String", allowableValues = "string values available", example = "/onip/bmbill_mount/bill_nfs/billgen/out/101/3/XML/1/")
    private String path; // DB: VARCHAR2
   
    /** Attribute that determine cycle. */
    @ApiModelProperty(value = "CYCLE for LISTENER_PROCESS_FILE", dataType = "String", allowableValues = "String values available", example = "20200425")
    private String cycle; // DB: VARCHAR2
    
    /** Attribute that determine company. */
    @ApiModelProperty(value = "COMPANY for table LISTENER_PROCESS_FILE", dataType = "String", allowableValues = "String values available", example = "1")
    private String company; // DB: VARCHAR2
    
    @ApiModelProperty(value = "PROCESS_DATE for table LISTENER_PROCESS_FILE", dataType = "String", allowableValues = "String values available", example = "1990/02/04 21:02:44")
    private String processDate; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine the multiple", dataType = "Boolean", allowableValues = "Boolean values available", example = "true")
    private boolean multiple;
  
    @ApiModelProperty(value = "Attribute that determine the createdBy", dataType = "String", allowableValues = "String values available", example = "User01")
    private String createdBy;
    
    @ApiModelProperty(value = "Attribute that determine the normal", dataType = "Boolean", allowableValues = "Boolean values available", example = "true")
    private boolean normal;
    
    @ApiModelProperty(example="false",value = "Attribute that determine the proforma", dataType = "Boolean", allowableValues = "Boolean values available")
    private boolean proforma;
    
    @ApiModelProperty(value = "Attribute that determine the resumen", dataType = "Boolean", allowableValues = "Boolean values available", example = "true")
    private boolean resumen;
    
    @ApiModelProperty(value = "Attribute that determine the exo", dataType = "Boolean", allowableValues = "Boolean values available", example = "false")
    private boolean exo;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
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

    public boolean isMultiple() {
        return multiple;
    }

    public void setMultiple(boolean multiple) {
        this.multiple = multiple;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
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
    
    
}
