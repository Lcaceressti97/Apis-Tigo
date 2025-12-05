package hn.com.tigo.notes.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class NotasItemsModel.
 * class that defines the model of NotesItemsModel to manipulate the entity to the database
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class NotasItemsModel {
    /** Attribute that determine servicio. */
    @ApiModelProperty(value = "servicio", dataType = "String", allowableValues = "string formar uuid", example="Sin Limite USD39.99 Especial")
    private String servicio; //DB: VARCHAR2
    
    /** Attribute that determine precio. */
    @ApiModelProperty(value = "precio", dataType = "String", allowableValues = "string formar uuid",example="9.3")
    private String precio; //DB: VARCHAR2
    
    /** Attribute that determine exento. */
    @ApiModelProperty(value = "exento", dataType = "String", allowableValues = "0.00")
    private String exento; //DB: VARCHAR2
    
    /** Attribute that determine isv. */
    @ApiModelProperty(value = "isv", dataType = "String", allowableValues = "string formar uuid",example="1.40")
    private String isv; //DB: VARCHAR2
    
    /** Attribute that determine descuento. */
    @ApiModelProperty(value = "descuento", dataType = "String", allowableValues = "string formar uuid",example="0.0")
    private String descuento; //DB: VARCHAR2
    
    /** Attribute that determine subTotal. */
    @ApiModelProperty(value = "subTotal", dataType = "String", allowableValues = "string formar uuid",example="9.33")
    private String subTotal; //DB: VARCHAR2
    
    /** Attribute that determine total. */
    @ApiModelProperty(value = "total", dataType = "String", allowableValues = "string formar uuid",example="10.73")
    private String total; //DB: VARCHAR2
    
    @ApiModelProperty(value = "total", dataType = "String", allowableValues = "string formar uuid",example="10.73")
    private String percentage;

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getExento() {
        return exento;
    }

    public void setExento(String exento) {
        this.exento = exento;
    }

    public String getIsv() {
        return isv;
    }

    public void setIsv(String isv) {
        this.isv = isv;
    }

    public String getDescuento() {
        return descuento;
    }

    public void setDescuento(String descuento) {
        this.descuento = descuento;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getPercentage() {
        return percentage;
    }

    public void setPercentage(String percentage) {
        this.percentage = percentage;
    }
    
    
}
