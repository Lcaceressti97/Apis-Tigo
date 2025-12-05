package hn.com.tigo.notes.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;
import java.util.List;

/**
 * Class NotifyModel.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class NotasModel extends hn.com.tigo.notes.dto.DTO{
    /** Attribute that determine uuid. */
    @ApiModelProperty(hidden=true, value = "uuid", dataType = "String", allowableValues = "string formar uuid",example="6f013d7c-169b-4993-a8f4-caa0fb7c42db")
    private String uuid; //DB: VARCHAR2
    
    /** Attribute that determine nombreCliente. */
    @ApiModelProperty(value = "name", dataType = "String", allowableValues = "string values available",example="HOSPITAL MILITAR")
    private String name; //DB: VARCHAR2
    
    /** Attribute that determine businessName. */
    @ApiModelProperty(value = "businessName", dataType = "String", allowableValues = "string values available",example="HOSPITAL MILITAR")
    private String businessName; //DB: VARCHAR2
    
    /** Attribute that determine tipoCliente. */
    @ApiModelProperty( value = "tipoCliente", dataType = "String", allowableValues = "string values available",example="ORGANIZACION")
    private String typeClient; //DB: VARCHAR2
    
    /** Attribute that determine custcode. */
    @ApiModelProperty(value = "custcode", dataType = "String", allowableValues = "string values available",example="08010015722224")
    private String custcode; //DB: VARCHAR2
    
    /** Attribute that determine address. */
    @ApiModelProperty( value = "address", dataType = "String", allowableValues = "string values available",example="Col. Honduras")
    private String address; //DB: VARCHAR2
    
    /** Attribute that determine email. */
    @ApiModelProperty( value = "email", dataType = "String", allowableValues = "string values available",example="123@yahoo.es")
    private String email; //DB: VARCHAR2
    
    /** Attribute that determine idFactura. */
    @ApiModelProperty(value = "idInvoice", dataType = "String", allowableValues = "string values available",example="000-250-01-22702158")
    private String idInvoice; //DB: VARCHAR2
    
    /** Attribute that determine cai. */
    @ApiModelProperty(hidden=true, value = "cai", dataType = "String", allowableValues = "string values available",example="A601AC-7B117-214F8C-EE9F11-97F919-7C")
    private String cai; //DB: VARCHAR2
    
    /** Attribute that determine caiClient. */
    @ApiModelProperty( value = "caiClient", dataType = "String", allowableValues = "string values available",example="A601AC-7B117-214F8C-EE9F11-97F919-7C")
    private String caiClient; //DB: VARCHAR2
    
    /** Attribute that determine created. */
    @ApiModelProperty(hidden=true, value = "created", dataType = "String", allowableValues = "string values available",example="20190115")
    private Date created; //DB: VARCHAR2
    
    /** Attribute that determine datetime. */
    @ApiModelProperty(value = "dateTime", dataType = "String", allowableValues = "string values available",example="20190115")
    private String dateTime; //DB: VARCHAR2
    
    /** Attribute that determine type. */
    @ApiModelProperty(value = "typeDocument", dataType = "String", allowableValues = "string values available",example="ND")
    private String typeDocument; //DB: VARCHAR2
    
    /** Attribute that determine reason. */
    @ApiModelProperty( value = "reason", dataType = "String", allowableValues = "string values available",example="MALA VENTA")
    private String reason; //DB: VARCHAR2
    
    /** Attribute that determine items. */    
    private List<NotasItemsModel> items;
    
    /** Attribute that determine totalNota. */
    @ApiModelProperty(value = "charge", dataType = "String", allowableValues = "string values available",example="4.50")
    private String charge; //DB: VARCHAR2
    
    /** Attribute that determine totalNoteLPS. */
    @ApiModelProperty(value = "totalNoteLPS", dataType = "String", allowableValues = "string values available",example="115.92")
    private String totalNoteLPS; //DB: VARCHAR2
    @ApiModelProperty(value = "totalIvaLPS", dataType = "String", allowableValues = "string values available",example="0.00")
    private String totalIvaLPS;
    
    /** Attribute that determine totalLetters. */
    @ApiModelProperty(value = "totalLetters", dataType = "String", allowableValues = "string values available",example="CIENTO QUINCE LEMPIRAS CON 92/100")
    private String totalLetters; //DB: VARCHAR2
    
    /** Attribute that determine BranchOffice. */
    @ApiModelProperty(value = "BranchOffice", dataType = "String", allowableValues = "string values available",example="TRAPICHE")
    private String branchOffice; //DB: VARCHAR2
    
    /** Attribute that determine direccionSucursal. */
    @ApiModelProperty(value = "addressOffice", dataType = "String", allowableValues = "string values available",example="COLONIA EL TRAPICHE")
    private String addressOffice; //DB: VARCHAR2
    
    /** Attribute that determine notaB64. */
    @ApiModelProperty(hidden=true, value = "notaB64", dataType = "String", allowableValues = "string base64 pdf")
    private String noteB64; //DB: CLOB

    /** Attribute that determine notaB64. */
    @ApiModelProperty(value = "integrationId", dataType = "Integer", allowableValues = "Integer values available", example="4000000141")
    private String integrationId; //DB: Number

    /** Attribute that determine notaB64. */
    @ApiModelProperty(hidden=true, value = "idAccount", dataType = "Integer", allowableValues = "Integer values available")
    private String idAccount; //DB: Number
    
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty(hidden=true, value = "correlativeNote", dataType = "String", allowableValues = "string values available")
    private String correlativeNote; //DB: Number
    
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty(hidden=true, value = "tax", dataType = "String", allowableValues = "string values available")
    private String tax; //DB: Number
    
    @ApiModelProperty(hidden=true, value = "tax", dataType = "String", allowableValues = "string values available")
    private String json;
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty (value = "fechaInt", dataType = "String", allowableValues = "string values available", example = "20200911")
    private String fechaInt;
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty (value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "20201211")
    private String fechaEnd;
    
    @ApiModelProperty (hidden=true,value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "")
    private String smsaddr;
    @ApiModelProperty (hidden=true,value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "")
    private String primaryidentity;
    @ApiModelProperty (hidden=true,value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "")
    private String idPoint;
    @ApiModelProperty (hidden=true,value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "")
    private String idType;
    @ApiModelProperty (hidden=true,value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "")
    private String percentage;
    @ApiModelProperty (value = "company", dataType = "String", allowableValues = "string values available", example = "Telefonica celular s.a. de c.v./tigo")
    private String company;
    
    private String gTotal;
    
    private String isv;
    
    private String rangeInit;
    
    private String rangeEnd;
    
    private String deadLine;
    
    private String adjustmentId;
    
    private String exchangeRate;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getTypeClient() {
        return typeClient;
    }

    public void setTypeClient(String typeClient) {
        this.typeClient = typeClient;
    }

    public String getCustcode() {
        return custcode;
    }

    public void setCustcode(String custcode) {
        this.custcode = custcode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdInvoice() {
        return idInvoice;
    }

    public void setIdInvoice(String idInvoice) {
        this.idInvoice = idInvoice;
    }

    public String getCai() {
        return cai;
    }

    public void setCai(String cai) {
        this.cai = cai;
    }

    public String getCaiClient() {
        return caiClient;
    }

    public void setCaiClient(String caiClient) {
        this.caiClient = caiClient;
    }
    
    public Date getCreated() {
        return created;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    
    
    public void setCreated(Date created) {
        this.created = created;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public List<NotasItemsModel> getItems() {
        return items;
    }

    public void setItems(List<NotasItemsModel> items) {
        this.items = items;
    }

    public String getCharge() {
        return charge;
    }

    public void setCharge(String charge) {
        this.charge = charge;
    }

    public String getTotalNoteLPS() {
        return totalNoteLPS;
    }

    public void setTotalNoteLPS(String totalNoteLPS) {
        this.totalNoteLPS = totalNoteLPS;
    }

    public String getTotalLetters() {
        return totalLetters;
    }

    public void setTotalLetters(String totalLetters) {
        this.totalLetters = totalLetters;
    }

    public String getBranchOffice() {
        return branchOffice;
    }

    public void setBranchOffice(String branchOffice) {
        this.branchOffice = branchOffice;
    }

    public String getAddressOffice() {
        return addressOffice;
    }

    public void setAddressOffice(String addressOffice) {
        this.addressOffice = addressOffice;
    }

    public String getNoteB64() {
        return noteB64;
    }

    public void setNoteB64(String noteB64) {
        this.noteB64 = noteB64;
    }

    public String getIntegrationId() {
        return integrationId;
    }

    public void setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
    }

    public String getIdAccount() {
        return idAccount;
    }

    public void setIdAccount(String idAccount) {
        this.idAccount = idAccount;
    }

    public String getCorrelativeNote() {
        return correlativeNote;
    }

    public void setCorrelativeNote(String correlativeNote) {
        this.correlativeNote = correlativeNote;
    }

    public String getTax() {
        return tax;
    }

    public void setTax(String tax) {
        this.tax = tax;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public String getFechaInt() {
        return fechaInt;
    }

    public void setFechaInt(String fechaInt) {
        this.fechaInt = fechaInt;
    }

    public String getFechaEnd() {
        return fechaEnd;
    }

    public void setFechaEnd(String fechaEnd) {
        this.fechaEnd = fechaEnd;
    }

    public String getSmsaddr() {
        return smsaddr;
    }

    public void setSmsaddr(String smsaddr) {
        this.smsaddr = smsaddr;
    }

    public String getPrimaryidentity() {
        return primaryidentity;
    }

    public void setPrimaryidentity(String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public String getTotalIvaLPS() {
        return totalIvaLPS;
    }

    public void setTotalIvaLPS(String totalIvaLPS) {
        this.totalIvaLPS = totalIvaLPS;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String Company) {
        this.company = Company;
    }

    public String getIdPoint() {
        return idPoint;
    }

    public void setIdPoint(String idPoint) {
        this.idPoint = idPoint;
    }

    public String getIdType() {
        return idType;
    }

    public void setIdType(String idType) {
        this.idType = idType;
    }

    public String getPercentage() {
        return percentage;
    }

    public void setPercentage(String percentage) {
        this.percentage = percentage;
    }

    public String getgTotal() {
        return gTotal;
    }

    public void setgTotal(String gTotal) {
        this.gTotal = gTotal;
    }

    public String getRangeInit() {
        return rangeInit;
    }

    public void setRangeInit(String rangeInit) {
        this.rangeInit = rangeInit;
    }

    public String getRangeEnd() {
        return rangeEnd;
    }

    public void setRangeEnd(String rangeEnd) {
        this.rangeEnd = rangeEnd;
    }

    public String getDeadLine() {
        return deadLine;
    }

    public void setDeadLine(String deadLine) {
        this.deadLine = deadLine;
    }

    public String getAdjustmentId() {
        return adjustmentId;
    }

    public void setAdjustmentId(String adjustmentId) {
        this.adjustmentId = adjustmentId;
    }

    public String getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(String exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
    
    
}
