package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class ReExclusionMassiveFileDTO.
 * class that defines the parameters of the RE_EXCLUSION_MASS_FILE table
 * @author Baas
 * @since 1/9/2023
 */
public class ReExclusionMassiveFileDTO extends DTO {
    
        /** Attribute that determine id. */
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "long", allowableValues = "String values available", example = "1", required = true)
    private long id; // DB: NUMBER 
    
    /** Attribute that determine PROCESS_DATE. */
    @ApiModelProperty(value = "Attribute that determine the processDate", dataType = "Date", allowableValues = "String values available", example = "16/08/2023")
    private Date processDate; // DB: DATE 
    
    /** Attribute that determine PROCESS_USER. */
    @ApiModelProperty(value = "Attribute that determine the processUser", dataType = "String", allowableValues = "String values available", example = "KFORTIN", required = true)
    private String processUser; // DB: VARCHAR2 
    
    
    @ApiModelProperty(value = "Attribute that determine the fileName", dataType = "String", allowableValues = "String values available", example = "RQ20230805", required = true)
    /**
     * Attribute that determine FILE_NAME.
     */
    private String fileName; // DB: VARCHAR2

    @ApiModelProperty(value = "Attribute that determine the invoiceBase64", dataType = "String", allowableValues = "String values available")
    /**
     * Attribute that determine INVOICEBASE64.
     */
    private String invoiceBase64; // DB: CLOB

    @ApiModelProperty(value = "Attribute that determine the status", dataType = "int", allowableValues = "Int values available")
    /**
     * Attribute that determine STATUS.
     */
    private int status; // DB: NUMBER

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
    
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getProcessDate() {
        return processDate;
    }

    public void setProcessDate(Date processDate) {
        this.processDate = processDate;
    }

    public String getProcessUser() {
        return processUser;
    }

    public void setProcessUser(String processUser) {
        this.processUser = processUser;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getInvoiceBase64() {
        return invoiceBase64;
    }

    public void setInvoiceBase64(String invoiceBase64) {
        this.invoiceBase64 = invoiceBase64;
    }
}
