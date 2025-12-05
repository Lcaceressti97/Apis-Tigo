package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
/**
 * Class InvoiceListResume.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class InvoiceListResume extends DTO {
    @ApiModelProperty(value = "totalAmount", dataType = "String", allowableValues = "string formar uuid",example="$ 130.7")
    /** Attribute that determine totalAmount. */
    private String totalAmount; 
    @ApiModelProperty(value = "billingGroup", dataType = "String", allowableValues = "string format",example="Resumen_Administracion Tiendas")
    /** Attribute that determine billingGroup. */
    private String billingGroup;
    @ApiModelProperty(value = "uuid", dataType = "String", allowableValues = "string format uuid",example="1de77506-bd22-4609-b45f-c579e90e71d6")
    /** Attribute that determine uuid. */
    private String uuid;
    @ApiModelProperty(value = "billingcycleid", dataType = "String", allowableValues = "string format Date YYYYMMDD",example="20210316")
    /** Attribute that determine billingcycleid. */
    private String billingcycleid;
    @ApiModelProperty(value = "billingtype", dataType = "String", allowableValues = "string format",example="G")
    /** Attribute that determine billingtype. */
    private String billingtype;
    @ApiModelProperty(value = "company", dataType = "String", allowableValues = "string format",example="Tigo Movil")
    /** Attribute that determine company. */
    private String company;
    @ApiModelProperty(value = "custcode", dataType = "String", allowableValues = "string format custcode",example="05019995108892NIHN")
    /** Attribute that determine custcode. */
    private String custcode; // Tipo DB: NVARCHAR2
    @ApiModelProperty(value = "emailaddr", dataType = "String", allowableValues = "string format xxxxxxxx",example="99999999")
    /** Attribute that determine emailaddr. */
    private String emailaddr;
    @ApiModelProperty(value = "exchangerate", dataType = "String", allowableValues = "string",example="24.1212")
    /** Attribute that determine exchangerate. */
    private String exchangerate;
    @ApiModelProperty(value = "idprocess", dataType = "Integer", allowableValues = "Integer",example="193")
    /** Attribute that determine idprocess. */
    private long idprocess;
    @ApiModelProperty(value = "smsaddr", dataType = "String", allowableValues = "string format xxxxxxxx",example="99999999")
    /** Attribute that determine smsaddr. */
    private String smsaddr;
    @ApiModelProperty(value = "createdString", dataType = "String", allowableValues = "string format Date",example="21/04/2021 5:55:58 PM")
    /** Attribute that determine createdString. */
    private String createdString; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "primaryidentity", dataType = "String", allowableValues = "string",example="6018914206")
    /** Attribute that determine primaryidentity. */
    private String primaryidentity; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "billCycleBegin", dataType = "Date", allowableValues = "Date value",example="2021-03-16 00:00:00")
    /** Attribute that determine billCycleBegin. */
    private String billCycleBegin;
    @ApiModelProperty(value = "billCyleEnd", dataType = "Date", allowableValues = "Date value",example="2021-04-16 00:00:00")
    /** Attribute that determine billCyleEnd. */
    private String billCyleEnd;
    @ApiModelProperty(value = "name", dataType = "String", allowableValues = "string format",example="ACCESORIOS PARA COMPUTADORAS Y OFICINA.")
    /** Attribute that determine name. */
    private String name;
    @ApiModelProperty(value = "address", dataType = "String", allowableValues = "string format",example="CO,PEDREGAL,BLQ.28,CASA 45,1CLL.7AVE.SPS")
    /** Attribute that determine address. */
    private String address; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "acctCode", dataType = "String", allowableValues = "string",example="6018914206")
    /** Attribute that determine acctCode. */
    private String acctCode;
    @ApiModelProperty(value = "invoiceDate", dataType = "String", allowableValues = "string format Date",example="2021-04-16 00:00:00")
    /** Attribute that determine invoiceDate. */
    private String invoiceDate;
    @ApiModelProperty(value = "processResume", dataType = "String", allowableValues = "integer only",example="1")
    /** Attribute that determine processResume. */
    private int processResume;
    @ApiModelProperty(value = "periodoFacturado", dataType = "String", allowableValues = "string only",example="del_16-03-2021_al_16-04-2021")
    /** Attribute that determine periodoFacturado. */
    private String periodoFacturado;
    
    private String localidades;

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBillingGroup() {
        return billingGroup;
    }

    public void setBillingGroup(String billingGroup) {
        this.billingGroup = billingGroup;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getBillingcycleid() {
        return billingcycleid;
    }

    public void setBillingcycleid(String billingcycleid) {
        this.billingcycleid = billingcycleid;
    }

    public String getBillingtype() {
        return billingtype;
    }

    public void setBillingtype(String billingtype) {
        this.billingtype = billingtype;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCustcode() {
        return custcode;
    }

    public void setCustcode(String custcode) {
        this.custcode = custcode;
    }

    public String getEmailaddr() {
        return emailaddr;
    }

    public void setEmailaddr(String emailaddr) {
        this.emailaddr = emailaddr;
    }

    public String getExchangerate() {
        return exchangerate;
    }

    public void setExchangerate(String exchangerate) {
        this.exchangerate = exchangerate;
    }

    public long getIdprocess() {
        return idprocess;
    }

    public void setIdprocess(long idprocess) {
        this.idprocess = idprocess;
    }

    public String getSmsaddr() {
        return smsaddr;
    }

    public void setSmsaddr(String smsaddr) {
        this.smsaddr = smsaddr;
    }

    public String getCreatedString() {
        return createdString;
    }

    public void setCreatedString(String createdString) {
        this.createdString = createdString;
    }

    public String getPrimaryidentity() {
        return primaryidentity;
    }

    public void setPrimaryidentity(String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public String getBillCycleBegin() {
        return billCycleBegin;
    }

    public void setBillCycleBegin(String billCycleBegin) {
        this.billCycleBegin = billCycleBegin;
    }

    public String getBillCyleEnd() {
        return billCyleEnd;
    }

    public void setBillCyleEnd(String billCyleEnd) {
        this.billCyleEnd = billCyleEnd;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public int getProcessResume() {
        return processResume;
    }

    public void setProcessResume(int processResume) {
        this.processResume = processResume;
    }

    public String getPeriodoFacturado() {
        return periodoFacturado;
    }

    public void setPeriodoFacturado(String periodoFacturado) {
        this.periodoFacturado = periodoFacturado;
    }

    public String getLocalidades() {
        return localidades;
    }

    public void setLocalidades(String localidades) {
        this.localidades = localidades;
    }
}
