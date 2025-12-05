package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class QueryGeneralInvoiceResponseModel
 * class that defines the QueryGeneralInvoiceResponseModel model to manipulate the entity to the database
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class QueryGeneralInvoiceResponseModel {
    /** Attribute that determine cuenta. */
    @ApiModelProperty(value = "Attribute that determine the cuenta", dataType = "String", allowableValues = "String values available", example = "0801199807452CCHN", required = true)
    private String cuenta;
    @ApiModelProperty(value = "Attribute that determine the idCuentaFacturacion", dataType = "String", allowableValues = "String values available", example = "0801199807452CCHN", required = true)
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
