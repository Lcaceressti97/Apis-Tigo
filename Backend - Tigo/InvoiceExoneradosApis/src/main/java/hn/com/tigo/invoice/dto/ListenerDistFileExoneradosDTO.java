package hn.com.tigo.invoice.dto;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
/**
 * ListenerDistFileExoneradosDTO.
 * class that defines the parameters of the LISTENER_DIST_FILE_EXONERADO table
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 02-23-2021 10:16:06 AM 2021
 */
public class ListenerDistFileExoneradosDTO extends DTO{

	@ApiModelProperty(value = "Attribute that determine id", dataType = "Integer", allowableValues = "Integer values available", example = "5")
	/** Attribute that determine id. */
	private long id; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine idProcessFile", dataType = "Integer", allowableValues = "Integer values available", example = "1211")
	/** Attribute that determine idProcessFile. */
	private long idProcessFile; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine status", dataType = "Integer", allowableValues = "Integer values available", example = "1")
	/** Attribute that determine status. */
	private long status;

	@ApiModelProperty(value = "Attribute that determine subTotal", dataType = "String", allowableValues = "String values available", example = "40.00")
    /** Attribute that determine subTotal. */
	private String subTotal; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine total", dataType = "String", allowableValues = "String values available", example = "41.00")
    /** Attribute that determine total. */
	private String total; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine custCode", dataType = "String", allowableValues = "String values available", example = "08019000789012NIHN")
	private String custCode;
	
	@ApiModelProperty(value = "Attribute that determine invoiceId", dataType = "String", allowableValues = "String values available", example = "751000000009371809")
	private String invoiceId;
	
	@ApiModelProperty(value = "Attribute that determine primaryIdentity", dataType = "String", allowableValues = "String values available", example = "94500550")
	private String primaryIdentity;
        
        @ApiModelProperty(hidden=true,value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "")
	private String xml;
        
        @ApiModelProperty(hidden=true,value = "Attribute that determine ciclo", dataType = "String", allowableValues = "String values available", example = "20210494")
	private String ciclo;
        
        @ApiModelProperty(hidden=true,value = "Attribute that determine ciclo", dataType = "String", allowableValues = "String values available", example = "28/02/2021 5:8:19 PM")
	private String createdString;
        
         @ApiModelProperty(hidden=true,value = "Attribute that determine company", dataType = "String", allowableValues = "String values available", example = "Tigo Movil")
	private String company;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdProcessFile() {
        return idProcessFile;
    }

    public void setIdProcessFile(long idProcessFile) {
        this.idProcessFile = idProcessFile;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getCustCode() {
        return custCode;
    }

    public void setCustCode(String custCode) {
        this.custCode = custCode;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getCreatedString() {
        return createdString;
    }

    public void setCreatedString(String createdString) {
        this.createdString = createdString;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}
