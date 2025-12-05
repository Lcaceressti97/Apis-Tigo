package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class InvoiceProcessPrintDTO: 
 * class that defines the parameters of the INVOICE_PROCESS_PRINT table.
 * @author Leonardo Vijil
 * @since 29/4/2021
 * 
 */
public class InvoiceProcessPrintDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine the id, format uuid", dataType = "String", allowableValues = "String values available", example = "7dbce55c-388b-436f-8144-f2285cddc411", required = true)
    /** Attribute that determine id. */
    private String id; // Tipo DB: NVARCHAR
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine the created", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine date. */
    private Date created; // Tipo DB: DATE
    
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine type. */
    private int typeProcess; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    /** Attribute that determine status. */
    private long status; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine the idProcess", dataType = "String", allowableValues = "String values available", example = "1240", required = true)
    /** Attribute that determine idProcess. */
    private long idProcess; // Tipo DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine the createdBy", dataType = "String", allowableValues = "String values available", example = "kfortin", required = true)
    /** Attribute that determine createdBy. */
    private String createdBy; // Tipo DB: NVARCHAR
    
    @ApiModelProperty(value = "Attribute that determine the processType", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine processType. */
    private long reprocess;// Tipo DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine the report", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine report. */
    private long report;// Tipo DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine the billType", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine billType. */
    private String billType;// Tipo DB: NUMBER 
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine the createdString", dataType = "String", allowableValues = "String values available", example = "1", required = true)
    private String createdString;
    
    private String groupName;
    
    private String client;
    
    private long oldProcess;
    
    private String routeId;
    
    private String companyCat;
    
    private long countDta;
    
    private String localidades;
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public int getTypeProcess() {
        return typeProcess;
    }

    public void setTypeProcess(int typeProcess) {
        this.typeProcess = typeProcess;
    }

    public long getReprocess() {
        return reprocess;
    }

    public void setReprocess(long reprocess) {
        this.reprocess = reprocess;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public long getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(long idProcess) {
        this.idProcess = idProcess;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getCreatedString() {
        return createdString;
    }

    public void setCreatedString(String createdString) {
        this.createdString = createdString;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public long getOldProcess() {
        return oldProcess;
    }

    public void setOldProcess(long oldProcess) {
        this.oldProcess = oldProcess;
    }

    public String getRouteId() {
        return routeId;
    }

    public void setRouteId(String routeId) {
        this.routeId = routeId;
    }

    public String getCompanyCat() {
        return companyCat;
    }

    public void setCompanyCat(String companyCat) {
        this.companyCat = companyCat;
    }

    public long getCountDta() {
        return countDta;
    }

    public void setCountDta(long countDta) {
        this.countDta = countDta;
    }

    public String getLocalidades() {
        return localidades;
    }

    public void setLocalidades(String localidades) {
        this.localidades = localidades;
    }

    public long getReport() {
        return report;
    }

    public void setReport(long report) {
        this.report = report;
    }
    
    
}
