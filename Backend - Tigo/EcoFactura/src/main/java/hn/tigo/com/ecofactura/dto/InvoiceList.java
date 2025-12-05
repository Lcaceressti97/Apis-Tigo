package hn.tigo.com.ecofactura.dto;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class InvoiceList.
 * class that defines the parameters of the INVOICE_LIST table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class InvoiceList extends DTO {
    @ApiModelProperty(value = "Attribute that determine uuid", dataType = "String", allowableValues = "String values available", example = "uvhjn-dfqe-fdf")
    /** Attribute that determine uuid. */
    private String uuid; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine xmlname", dataType = "String", allowableValues = "String values available", example = "xmlname")
    /** Attribute that determine xmlname. */
    private String xmlname; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine billingcycleid", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine billingcycleid. */
    private String billingcycleid; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine billingtype", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine billingtype. */
    private String billingtype; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine company", dataType = "String", allowableValues = "String values available", example = "company")
    /** Attribute that determine company. */
    private String company; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine custcode", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine custcode. */
    private String custcode; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine custid", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine custid. */
    private String custid; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine custtype", dataType = "String", allowableValues = "String values available", example = "1")
    /** Attribute that determine custtype. */
    private String custtype; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine datetime", dataType = "String", allowableValues = "String values available", example = "10/10/10 10:10")
    /** Attribute that determine datetime. */
    private Date datetime; // Tipo DB: DATE
    
    @ApiModelProperty(value = "Attribute that determine emailaddr", dataType = "String", allowableValues = "String values available", example = "email@email.com")
    /** Attribute that determine emailaddr. */
    private String emailaddr; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine exchangerate", dataType = "String", allowableValues = "String values available", example = "24")
    /** Attribute that determine exchangerate. */
    private String exchangerate; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine idprocess", dataType = "String", allowableValues = "String values available", example = "10")
    /** Attribute that determine idprocess. */
    private long idprocess; // Tipo DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine invoicebase64", dataType = "String", allowableValues = "String values available", example = "invoicebase64")
    /** Attribute that determine invoicebase64. */
    private String invoicebase64; // Tipo DB: CLOB
    
    @ApiModelProperty(value = "Attribute that determine jsonstr", dataType = "String", allowableValues = "String values available", example = "{a:1}")
    /** Attribute that determine jsonstr. */
    private String jsonstr; // Tipo DB: CLOB
    
    @ApiModelProperty(value = "Attribute that determine smsaddr", dataType = "String", allowableValues = "String values available", example = "87878787")
    /** Attribute that determine smsaddr. */
    private String smsaddr; // Tipo DB: NVARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "xml")
    /** Attribute that determine xml. */
    private String xml; // Tipo DB: CLOB
    
    @ApiModelProperty(value = "Attribute that determine invoiceid", dataType = "String", allowableValues = "String values available", example = "10")
    /** Attribute that determine invoiceid. */
    private String invoiceid; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine billmedium", dataType = "String", allowableValues = "String values available", example = "billmedium")
    /** Attribute that determine billmedium. */
    private String billmedium; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine charge", dataType = "String", allowableValues = "String values available", example = "charge")
    /** Attribute that determine charge. */
    private String charge; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine responsevoucher", dataType = "String", allowableValues = "String values available", example = "responsevoucher")
    /** Attribute that determine responsevoucher. */
    private String responsevoucher; // Tipo DB: CLOB
    
    @ApiModelProperty(value = "Attribute that determine created", dataType = "String", allowableValues = "String values available", example = "10/10/10")
    /** Attribute that determine created. */
    private Date created; // Tipo DB: DATE
    
    @ApiModelProperty(value = "Attribute that determine createdString", dataType = "String", allowableValues = "String values available", example = "10/10/10")
    /** Attribute that determine createdString. */
    private String createdString; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine primaryidentity", dataType = "String", allowableValues = "String values available", example = "primaryidentity")
    /** Attribute that determine primaryidentity. */
    private String primaryidentity; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine prevbalance", dataType = "String", allowableValues = "String values available", example = "prevbalance")
    /** Attribute that determine prevbalance. */
    private String prevbalance; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine billCycleBegin", dataType = "String", allowableValues = "String values available", example = "billCycleBegin")
    /** Attribute that determine billCycleBegin. */
    private String billCycleBegin; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine billCyleEnd", dataType = "String", allowableValues = "String values available", example = "billCyleEnd")
    /** Attribute that determine billCyleEnd. */
    private String billCyleEnd; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine name", dataType = "String", allowableValues = "String values available", example = "name")
    /** Attribute that determine name. */
    private String name; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine address", dataType = "String", allowableValues = "String values available", example = "ahi")
    /** Attribute that determine address. */
    private String address; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine subTotal", dataType = "String", allowableValues = "String values available", example = "100")
    /** Attribute that determine subTotal. */
    private String subTotal; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine acctCode", dataType = "String", allowableValues = "String values available", example = "code1")
    /** Attribute that determine acctCode. */
    private String acctCode; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine invoiceDate", dataType = "String", allowableValues = "String values available", example = "10/10/10")
    /** Attribute that determine invoiceDate. */
    private String invoiceDate; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine invoiceNo", dataType = "String", allowableValues = "String values available", example = "1052")
    /** Attribute that determine invoiceNo. */
    private String invoiceNo; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine idVoucherService", dataType = "String", allowableValues = "String values available", example = "10")
    /** Attribute that determine idVoucherService. */
    private String idVoucherService; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine cai", dataType = "String", allowableValues = "String values available", example = "asddasd-gfertgt-ggertert-gerttg-htht")
    /** Attribute that determine cai. */
    private String cai; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine items", dataType = "String", allowableValues = "String values available", example = "20")
    /** Attribute that determine items. */
    private String items; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine tax", dataType = "String", allowableValues = "String values available", example = "15")
    /** Attribute that determine tax. */
    private String tax; // Tipo DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine type", dataType = "String", allowableValues = "String values available", example = "1")
    private String type;

    @ApiModelProperty(value = "Attribute that determine correlativoNota", dataType = "String", allowableValues = "String values available", example = "10")
    private String correlativoNota;

    @ApiModelProperty(value = "Attribute that determine status", dataType = "String", allowableValues = "String values available", example = "1")
    private String status;

    @ApiModelProperty(value = "Attribute that determine rtn", dataType = "String", allowableValues = "String values available", example = "1515174512132")
    private String rtn;

    @ApiModelProperty(value = "Attribute that determine direccion", dataType = "String", allowableValues = "String values available", example = "a la par del lado")
    private String direccion;

    @ApiModelProperty(value = "Attribute that determine nombreCliente", dataType = "String", allowableValues = "String values available", example = "Jhon")
    private String nombreCliente;

    @ApiModelProperty(value = "Attribute that determine totalNota", dataType = "String", allowableValues = "String values available", example = "100")
    private String totalNota;

    @ApiModelProperty(value = "Attribute that determine typeDocument", dataType = "String", allowableValues = "String values available", example = "1")
    private String typeDocument;
    
    @ApiModelProperty(value = "Attribute that determine processResume", dataType = "Number", allowableValues = "Number values available", example = "1")
    private int processResume;
    
    @ApiModelProperty(value = "Attribute that determine periodoFacturado", dataType = "String", allowableValues = "String values available", example = "periodoFacturado")
    private String periodoFacturado;
    
    @ApiModelProperty(value = "Attribute that determine totalAmount", dataType = "String", allowableValues = "String values available", example = "100")
    private String totalAmount;    
    
    @ApiModelProperty(value = "Attribute that determine issueDate", dataType = "String", allowableValues = "String values available", example = "10/10/10")
    private String issueDate; 
    
    @ApiModelProperty(value = "Attribute that determine accounts", dataType = "String", allowableValues = "String values available", example = "10")
    private String accounts; 
    
    @ApiModelProperty(value = "Attribute that determine customerName", dataType = "String", allowableValues = "String values available", example = "Jhon")
    private String customerName;
    
    @ApiModelProperty(value = "Attribute that determine billingGroup", dataType = "String", allowableValues = "String values available", example = "bgrop")
    private String billingGroup;

    private String accountInfo5;
    
    public InvoiceList() {
    }

    public final String getUuid() {
        return uuid;
    }

    public final void setUuid(final String uuid) {
        this.uuid = uuid;
    }

    public final String getXmlname() {
        return xmlname;
    }

    public final void setXmlname(final String xmlname) {
        this.xmlname = xmlname;
    }

    public final String getBillingcycleid() {
        return billingcycleid;
    }

    public final void setBillingcycleid(final String billingcycleid) {
        this.billingcycleid = billingcycleid;
    }

    public final String getBillingtype() {
        return billingtype;
    }

    public final void setBillingtype(final String billingtype) {
        this.billingtype = billingtype;
    }

    public final String getCompany() {
        return company;
    }

    public final void setCompany(final String company) {
        this.company = company;
    }

    public final String getCustcode() {
        return custcode;
    }

    public final void setCustcode(final String custcode) {
        this.custcode = custcode;
    }

    public final String getCustid() {
        return custid;
    }

    public final void setCustid(final String custid) {
        this.custid = custid;
    }

    public final String getCusttype() {
        return custtype;
    }

    public final void setCusttype(final String custtype) {
        this.custtype = custtype;
    }

    public final Date getDatetime() {
        return datetime;
    }

    public final void setDatetime(final Date datetime) {
        this.datetime = datetime;
    }

    public final String getEmailaddr() {
        return emailaddr;
    }

    public final void setEmailaddr(final String emailaddr) {
        this.emailaddr = emailaddr;
    }

    public final String getExchangerate() {
        return exchangerate;
    }

    public final void setExchangerate(final String exchangerate) {
        this.exchangerate = exchangerate;
    }

    public final long getIdprocess() {
        return idprocess;
    }

    public final void setIdprocess(final long idprocess) {
        this.idprocess = idprocess;
    }

    public final String getInvoicebase64() {
        return invoicebase64;
    }

    public final void setInvoicebase64(final String invoicebase64) {
        this.invoicebase64 = invoicebase64;
    }

    public final String getJsonstr() {
        return jsonstr;
    }

    public final void setJsonstr(final String jsonstr) {
        this.jsonstr = jsonstr;
    }

    public final String getSmsaddr() {
        return smsaddr;
    }

    public final void setSmsaddr(final String smsaddr) {
        this.smsaddr = smsaddr;
    }

    public final String getXml() {
        return xml;
    }

    public final void setXml(final String xml) {
        this.xml = xml;
    }

    public final String getInvoiceid() {
        return invoiceid;
    }

    public final void setInvoiceid(final String invoiceid) {
        this.invoiceid = invoiceid;
    }

    public final String getBillmedium() {
        return billmedium;
    }

    public final void setBillmedium(final String billmedium) {
        this.billmedium = billmedium;
    }

    public final String getCharge() {
        return charge;
    }

    public final void setCharge(final String charge) {
        this.charge = charge;
    }

    public final String getResponsevoucher() {
        return responsevoucher;
    }

    public final void setResponsevoucher(final String responsevoucher) {
        this.responsevoucher = responsevoucher;
    }

    public final Date getCreated() {
        return created;
    }

    public final void setCreated(final Date created) {
        this.created = created;
    }

    public final String getPrimaryidentity() {
        return primaryidentity;
    }

    public final void setPrimaryidentity(final String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public final String getPrevbalance() {
        return prevbalance;
    }

    public final void setPrevbalance(final String prevbalance) {
        this.prevbalance = prevbalance;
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

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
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

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getIdVoucherService() {
        return idVoucherService;
    }

    public void setIdVoucherService(String idVoucherService) {
        this.idVoucherService = idVoucherService;
    }

    public String getCai() {
        return cai;
    }

    public void setCai(String cai) {
        this.cai = cai;
    }

    public String getItems() {
        return items;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public String getTax() {
        return tax;
    }

    public void setTax(String tax) {
        this.tax = tax;
    }

    public String getCorrelativoNota() {
        return correlativoNota;
    }

    public void setCorrelativoNota(String correlativoNota) {
        this.correlativoNota = correlativoNota;
    }

    public String getRtn() {
        return rtn;
    }

    public void setRtn(String rtn) {
        this.rtn = rtn;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTotalNota() {
        return totalNota;
    }

    public void setTotalNota(String totalNota) {
        this.totalNota = totalNota;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCreatedString() {
        return createdString;
    }

    public void setCreatedString(String createdString) {
        this.createdString = createdString;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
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

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getAccounts() {
        return accounts;
    }

    public void setAccounts(String accounts) {
        this.accounts = accounts;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBillingGroup() {
        return billingGroup;
    }

    public void setBillingGroup(String billingGroup) {
        this.billingGroup = billingGroup;
    }

    public String getAccountInfo5() {
		return accountInfo5;
	}

	public void setAccountInfo5(String accountInfo5) {
		this.accountInfo5 = accountInfo5;
	}
}
