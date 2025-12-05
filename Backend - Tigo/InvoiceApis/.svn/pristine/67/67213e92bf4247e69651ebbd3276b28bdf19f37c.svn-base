
package hn.com.tigo.invoice.dto;

import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class DetailInvoiceResponseModel.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class DetailInvoiceResponseModelApi {
    @ApiModelProperty(value = "Attribute that determine the idCuentaFacturacion",dataType = "String", allowableValues = "String values available", example = "", required = true)
    private String idCuentaFacturacion;
    
    @ApiModelProperty(value = "Attribute that determine the cuenta",dataType = "String", allowableValues = "String values available", example = "", required = true)
    /** Attribute that determine cuenta. */
    private String cuenta;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the nroFactura",dataType = "String", allowableValues = "String values available", example = "000-999-01-04842389", required = true)
    /** Attribute that determine nroFactura. */
    private String nroFactura;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the cai",dataType = "String", allowableValues = "String values available", example = "SDFC-DFDE-GTHT-GRFV", required = true)
    /** Attribute that determine cai. */
    private String cai;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the invoiceId",dataType = "String", allowableValues = "String values available", example = "751000000010025018", required = true)
    /** Attribute that determine invoiceId. */
    private String invoiceId;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the invoiceNo",dataType = "String", allowableValues = "String values available", example = "10025018", required = true)
    /** Attribute that determine invoiceNo. */
    private String invoiceNo;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the invoiceDate",dataType = "String", allowableValues = "String values available", example = "1", required = true)
    /** Attribute that determine invoiceDate. */
    private String invoiceDate;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the invoicingCreate",dataType = "String", allowableValues = "String values available", example = "27/04/2021 11:30:15 AM", required = true)
    /** Attribute that determine invoicingCreate. */
    private Date invoicingCreate;  //DB:DATE
    
    @ApiModelProperty(value = "Attribute that determine the subTotal",dataType = "String", allowableValues = "String values available", example = "3.18", required = true)
    /** Attribute that determine montoTotal. */
    private String subTotal;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the email",dataType = "String", allowableValues = "String values available", example = "53.51", required = true)
    /** Attribute that determine prevBalance. */
    private String prevBalance;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the impuesto",dataType = "String", allowableValues = "String values available", example = "0.0", required = true)
    /** Attribute that determine impuesto. */
    private String impuesto;  //DB:VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine the tasaCambio",dataType = "String", allowableValues = "String values available", example = "24.2303", required = true)
    /** Attribute that determine tasaCambio. */
    private String tasaCambio;  //DB:VARCHAR2
    
    /** Attribute that determine items. */
    private List<DetailInvoiceItemsResponseModel> items;

    private Date dateCbs;
    
    private String company;
    
    private String invoiceType;
    
    private List<DetailSubsInfoUnifiedModel> itemsUnified;
    
    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(String nroFactura) {
        this.nroFactura = nroFactura;
    }

    public String getCai() {
        return cai;
    }

    public void setCai(String cai) {
        this.cai = cai;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Date getInvoicingCreate() {
        return invoicingCreate;
    }

    public void setInvoicingCreate(Date invoicingCreate) {
        this.invoicingCreate = invoicingCreate;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getPrevBalance() {
        return prevBalance;
    }

    public void setPrevBalance(String prevBalance) {
        this.prevBalance = prevBalance;
    }

    public String getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(String impuesto) {
        this.impuesto = impuesto;
    }

    public String getTasaCambio() {
        return tasaCambio;
    }

    public void setTasaCambio(String tasaCambio) {
        this.tasaCambio = tasaCambio;
    }

    public List<DetailInvoiceItemsResponseModel> getItems() {
        return items;
    }

    public void setItems(List<DetailInvoiceItemsResponseModel> items) {
        this.items = items;
    }

    public String getIdCuentaFacturacion() {
        return idCuentaFacturacion;
    }

    public void setIdCuentaFacturacion(String idCuentaFacturacion) {
        this.idCuentaFacturacion = idCuentaFacturacion;
    }

	public Date getDateCbs() {
		return dateCbs;
	}

	public void setDateCbs(Date dateCbs) {
		this.dateCbs = dateCbs;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getInvoiceType() {
		return invoiceType;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public List<DetailSubsInfoUnifiedModel> getItemsUnified() {
		return itemsUnified;
	}

	public void setItemsUnified(List<DetailSubsInfoUnifiedModel> itemsUnified) {
		this.itemsUnified = itemsUnified;
	}
    
    
}
