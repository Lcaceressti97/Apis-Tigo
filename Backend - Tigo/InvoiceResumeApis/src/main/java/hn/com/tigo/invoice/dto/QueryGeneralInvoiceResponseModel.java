package hn.com.tigo.invoice.dto;

import java.util.List;

/**
 * Class QueryGeneralInvoiceResponseModel.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class QueryGeneralInvoiceResponseModel {
    /** Attribute that determine cuenta. */
    //@ApiModelProperty(value = "cuenta", dataType = "string", allowableValues = "any string")
    private String cuenta;
    
    private String idCuentaFacturacion;
    
    /** Attribute that determine facturas. */
    //@ApiModelProperty(value = "facturas", dataType = "string", allowableValues = "any number")
    private List<InvoiceListResponseModel> facturas;

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public List<InvoiceListResponseModel> getFacturas() {
        return facturas;
    }

    public void setFacturas(List<InvoiceListResponseModel> facturas) {
        this.facturas = facturas;
    }

    public String getIdCuentaFacturacion() {
        return idCuentaFacturacion;
    }

    public void setIdCuentaFacturacion(String idCuentaFacturacion) {
        this.idCuentaFacturacion = idCuentaFacturacion;
    }
    
}
