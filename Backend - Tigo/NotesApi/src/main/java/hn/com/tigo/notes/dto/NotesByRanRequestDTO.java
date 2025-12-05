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
public class NotesByRanRequestDTO extends hn.com.tigo.notes.dto.DTO{
    /** Attribute that determine uuid. */
    @ApiModelProperty(hidden=true, value = "uuid", dataType = "String", allowableValues = "string formar uuid",example="uuid")
    private String uuid; //DB: VARCHAR2
    
    /** Attribute that determine nombreCliente. */
    @ApiModelProperty(hidden=true, value = "name", dataType = "String", allowableValues = "string values available",example="FERNANDEZ BULNES ANA GABRIELA")
    private String name; //DB: VARCHAR2
    
    /** Attribute that determine businessName. */
    @ApiModelProperty(hidden=true, value = "businessName", dataType = "String", allowableValues = "string values available",example="FERNANDEZ BULNES ANA GABRIELA")
    private String businessName; //DB: VARCHAR2
    
    /** Attribute that determine tipoCliente. */
    @ApiModelProperty(hidden=true, value = "tipoCliente", dataType = "String", allowableValues = "string values available",example="B2B")
    private String typeClient; //DB: VARCHAR2
    
    /** Attribute that determine custcode. */
    @ApiModelProperty(hidden=true, value = "custcode", dataType = "String", allowableValues = "string values available",example="08011996003881")
    private String custcode; //DB: VARCHAR2
    
    /** Attribute that determine address. */
    @ApiModelProperty(hidden=true, value = "address", dataType = "String", allowableValues = "string values available",example="FINAL BLVD MORAZAN PLAZA TIGO")
    private String address; //DB: VARCHAR2
    
    /** Attribute that determine email. */
    @ApiModelProperty(hidden=true, value = "email", dataType = "String", allowableValues = "string values available",example="123@yahoo.es")
    private String email; //DB: VARCHAR2
    
    /** Attribute that determine idFactura. */
    @ApiModelProperty(hidden=true, value = "idInvoice", dataType = "String", allowableValues = "string values available",example="000-999-01-03034834")
    private String idInvoice; //DB: VARCHAR2
    
    /** Attribute that determine cai. */
    @ApiModelProperty(hidden=true, value = "cai", dataType = "String", allowableValues = "string values available",example="A601AC-7B117-214F8C-EE9F11-97F919-7C")
    private String cai; //DB: VARCHAR2
    
    /** Attribute that determine caiClient. */
    @ApiModelProperty(hidden=true, value = "caiClient", dataType = "String", allowableValues = "string values available",example="TESTING-CAI-CBS-INVOICES")
    private String caiClient; //DB: VARCHAR2
    
    /** Attribute that determine created. */
    @ApiModelProperty(hidden=true, value = "created", dataType = "String", allowableValues = "string values available",example="20190115")
    private Date created; //DB: VARCHAR2
    
    /** Attribute that determine datetime. */
    @ApiModelProperty(hidden=true, value = "dateTime", dataType = "String", allowableValues = "string values available",example="20210118")
    private String dateTime; //DB: VARCHAR2
    
    /** Attribute that determine type. */
    @ApiModelProperty(value = "type", dataType = "String", allowableValues = "string values available",example="ND or NC")
    private String typeDocument; //DB: VARCHAR2
    
    /** Attribute that determine reason. */
    @ApiModelProperty(hidden=true, value = "reason", dataType = "String", allowableValues = "string values available",example="Anulación de factura")
    private String reason; //DB: VARCHAR2
    
    /** Attribute that determine items. */
    @ApiModelProperty(hidden=true, value = "Determine the Object List<NotasItemsModel>List<NotasItemsModel>", dataType = "Object", allowableValues = "The Json Format Values", example = "servicio: Sin Limite USD39.99 Especial, precio: 9.33, exento: 0.00, isv: 1.40, descuento: 0.00, subTotal: 9.33, total: 10.73 ", required = false, reference = "The Object is Valid in: NotasItemsModel")
    private List<NotasItemsModel> items;
    
    /** Attribute that determine totalNota. */
    @ApiModelProperty(hidden=true, value = "charge", dataType = "String", allowableValues = "string values available",example="4.50")
    private String charge; //DB: VARCHAR2
    
    /** Attribute that determine totalNoteLPS. */
    @ApiModelProperty(hidden=true, value = "totalNoteLPS", dataType = "String", allowableValues = "string values available",example="115.92")
    private String totalNoteLPS; //DB: VARCHAR24
    
    @ApiModelProperty(hidden=true, value = "totalIvaLPS", dataType = "String", allowableValues = "string values available",example="115.92")
    private String totalIvaLPS;
    
    /** Attribute that determine totalLetters. */
    @ApiModelProperty(hidden=true, value = "totalLetters", dataType = "String", allowableValues = "string values available",example="CIENTO QUINCE LEMPIRAS CON 92/100")
    private String totalLetters; //DB: VARCHAR2
    
    /** Attribute that determine BranchOffice. */
    @ApiModelProperty(hidden=true, value = "BranchOffice", dataType = "String", allowableValues = "string values available",example="TRAPICHE")
    private String branchOffice; //DB: VARCHAR2
    
    /** Attribute that determine direccionSucursal. */
    @ApiModelProperty(hidden=true, value = "addressOffice", dataType = "String", allowableValues = "string values available",example="COLONIA EL TRAPICHE")
    private String addressOffice; //DB: VARCHAR2
    
    /** Attribute that determine notaB64. */
    @ApiModelProperty(hidden=true, value = "notaB64", dataType = "String", allowableValues = "string base64 pdf")
    private String noteB64; //DB: CLOB

    /** Attribute that determine notaB64. */
    @ApiModelProperty(value = "integrationId", dataType = "Integer", allowableValues = "Integer values available", example="6017661727")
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
    
    @ApiModelProperty(hidden=true, value = "json", dataType = "String", allowableValues = "string values available")
    private String json;
    
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty (value = "fechaInt", dataType = "String", allowableValues = "string values available", example = "20200911")
    private String fechaInt;
    /** Attribute that determine correlativeNote. */
    @ApiModelProperty (value = "fechaEnd", dataType = "String", allowableValues = "string values available", example = "20201211")
    private String fechaEnd;
    
    @ApiModelProperty (hidden=true,value = "smsaddr", dataType = "String", allowableValues = "string values available")
    private String smsaddr;
    
    @ApiModelProperty (hidden=true, value = "primaryidentity", dataType = "String", allowableValues = "string values available")
    private String primaryidentity;
        
    @ApiModelProperty (hidden=true, value = "idPoint", dataType = "String", allowableValues = "string values available")
    private String idPoint;
            
    @ApiModelProperty (hidden=true, value = "idType", dataType = "String", allowableValues = "string values available")
    private String idType;
                
    @ApiModelProperty (hidden=true, value = "percentage", dataType = "String", allowableValues = "string values available")
    private String percentage;
    
    @ApiModelProperty (hidden=true, value = "Company", dataType = "String", allowableValues = "string values available")
    private String company;
    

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

}
