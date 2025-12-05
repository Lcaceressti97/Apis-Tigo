package tigo.com.hn.gruopsinvoice.model;

/**
 * Class RequestCreateAccount
 * class that defines the RequestCreateAccount model.
 * @author Leovijil
 */
import io.swagger.annotations.ApiModelProperty;

public class RequestCreateAccount {
    @ApiModelProperty(value = "Attribute that determine billing idCuentaFacturacion", example="1-F4000164161", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine billing account*/
    private String idCuentaFacturacion;
    
    @ApiModelProperty(example="4000164161",value = "Attribute that determine the idIntegration", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the integration*/
    private String idIntegration;
    
    @ApiModelProperty(value = "Attribute that determine billing billMedium", example="Solo Ecofactura", dataType = "String", allowableValues = "String values available")
    private String billMedium;
    @ApiModelProperty(value = "Attribute that determine billing idCuentaCliente", example="0801199406195CCHN", dataType = "String", allowableValues = "String values available")
    private String idCuentaCliente;
    
    @ApiModelProperty(value = "Attribute that determine billing nombreComercial", example="PAULA LOPEZ", dataType = "String", allowableValues = "String values available")
    private String nombreComercial;
    
    @ApiModelProperty(value = "Attribute that determine billing identificacion", example="0801199406195", dataType = "String", allowableValues = "String values available")
    private String identificacion;
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine billing rtn", example="08011980001901NIHN", dataType = "String", allowableValues = "String values available")
    private String rtn;
    
    @ApiModelProperty(value = "Attribute that determine billing direccion", example="AGUA CALIENTE, CARRETERA PRINCIPAL FRENTE A LA GASOLINERA", dataType = "String", allowableValues = "String values available")
    private String direccion;
    
    @ApiModelProperty(value = "Attribute that determine billing ciclo", example="F", dataType = "String", allowableValues = "String values available")
    private String ciclo;
    
    @ApiModelProperty(value = "Attribute that determine billing email", example="edwin.zambrano@tigo.com.hn , leovijil@gmail.com", dataType = "String", allowableValues = "String values available")
    private String email = null;
    
    @ApiModelProperty(value = "Attribute that determine billing telefono", example="96344096", dataType = "String", allowableValues = "String values available")
    private String telefono;
    
    @ApiModelProperty(value = "Attribute that determine billing tipoCuenta", example="Móvil", dataType = "String", allowableValues = "String values available")
    private String tipoCuenta;
    
    @ApiModelProperty(value = "Attribute that determine billing tipoPago", example="Hibrido", dataType = "String", allowableValues = "String values available")
    private String tipoPago;
    
    @ApiModelProperty(value = "Attribute that determine billing exonerado", example="N", dataType = "String", allowableValues = "String values available")
    private String exonerado;
    
    @ApiModelProperty(value = "Attribute that determine billing diplomatico", example="N", dataType = "String", allowableValues = "String values available")
    private String diplomatico;
    
    @ApiModelProperty(hidden=true,value = "Attribute that determine billing carnet", example="4521236", dataType = "String", allowableValues = "String values available")
    private String carnet;
    
    @ApiModelProperty(value = "Attribute that determine billing cuentaFacturadora", example="Y", dataType = "String", allowableValues = "String values available")
    private String cuentaFacturadora;
    
    @ApiModelProperty(value = "Attribute that determine billing cuentaAgrupadora", example="N", dataType = "String", allowableValues = "String values available")
    private String cuentaAgrupadora;
    
    @ApiModelProperty(value = "Attribute that determine billing cuentaUnificada", example="N", dataType = "String", allowableValues = "String values available")
    private String cuentaUnificada;

    public String getIdCuentaFacturacion() {
        return idCuentaFacturacion;
    }

    public void setIdCuentaFacturacion(String idCuentaFacturacion) {
        this.idCuentaFacturacion = idCuentaFacturacion;
    }

    public String getIdIntegration() {
        return idIntegration;
    }

    public void setIdIntegration(String idIntegration) {
        this.idIntegration = idIntegration;
    }

    public String getBillMedium() {
        return billMedium;
    }

    public void setBillMedium(String billMedium) {
        this.billMedium = billMedium;
    }

    public String getIdCuentaCliente() {
        return idCuentaCliente;
    }

    public void setIdCuentaCliente(String idCuentaCliente) {
        this.idCuentaCliente = idCuentaCliente;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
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

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public String getExonerado() {
        return exonerado;
    }

    public void setExonerado(String exonerado) {
        this.exonerado = exonerado;
    }

    public String getDiplomatico() {
        return diplomatico;
    }

    public void setDiplomatico(String diplomatico) {
        this.diplomatico = diplomatico;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getCuentaFacturadora() {
        return cuentaFacturadora;
    }

    public void setCuentaFacturadora(String cuentaFacturadora) {
        this.cuentaFacturadora = cuentaFacturadora;
    }

    public String getCuentaAgrupadora() {
        return cuentaAgrupadora;
    }

    public void setCuentaAgrupadora(String cuentaAgrupadora) {
        this.cuentaAgrupadora = cuentaAgrupadora;
    }

    public String getCuentaUnificada() {
        return cuentaUnificada;
    }

    public void setCuentaUnificada(String cuentaUnificada) {
        this.cuentaUnificada = cuentaUnificada;
    }

}
