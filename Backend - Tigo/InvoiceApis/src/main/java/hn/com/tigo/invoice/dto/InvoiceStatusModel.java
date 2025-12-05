package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerDistFileParamDTO.
 * class that defines the ListenerDistFileParamDTO model to manipulate the entity to the database
 * @author Leonardo vijil
 * @since 26/6/2020
 */
public class InvoiceStatusModel {
    @ApiModelProperty(value = "Attribute that determine the id",dataType = "String", allowableValues = "String values available", example = "1111", required = true)
    /** Attribute that determine id. */
    private String id; //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the printedInvoiceStatus",dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine printedInvoiceStatus. */
    private String printedInvoiceStatus; //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the printedInvoiceDetails",dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine printedInvoiceDetails. */
    private String printedInvoiceDetails; //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the electronicInvoiceStatus",dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine electronicInvoiceStatus. */
    private String electronicInvoiceStatus; //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the electronicInvoiceDetails",dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine electronicInvoiceDetails. */
    private String electronicInvoiceDetails; //DB:VARCHAR2

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPrintedInvoiceStatus() {
        return printedInvoiceStatus;
    }

    public void setPrintedInvoiceStatus(String printedInvoiceStatus) {
        this.printedInvoiceStatus = printedInvoiceStatus;
    }

    public String getPrintedInvoiceDetails() {
        return printedInvoiceDetails;
    }

    public void setPrintedInvoiceDetails(String printedInvoiceDetails) {
        this.printedInvoiceDetails = printedInvoiceDetails;
    }

    public String getElectronicInvoiceStatus() {
        return electronicInvoiceStatus;
    }

    public void setElectronicInvoiceStatus(String electronicInvoiceStatus) {
        this.electronicInvoiceStatus = electronicInvoiceStatus;
    }

    public String getElectronicInvoiceDetails() {
        return electronicInvoiceDetails;
    }

    public void setElectronicInvoiceDetails(String electronicInvoiceDetails) {
        this.electronicInvoiceDetails = electronicInvoiceDetails;
    }

}
