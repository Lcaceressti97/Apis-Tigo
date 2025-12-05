package hn.com.tigo.acuses.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class AcuseRowFullDTO.
 * class that defines the AcuseRowDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseRowFullDTO extends DTO {
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "552")
    /** Attribute that determine id. */
    private long id; //  // Tipo DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine id_periodo", dataType = "String", allowableValues = "String values available", example = "201901")
    /** Attribute that determine id_periodo. */
    private String id_periodo; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine nombreCiclo", dataType = "String", allowableValues = "String values available", example = "16")
    /** Attribute that determine nombreCiclo. */
    private String nombreCiclo; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine fecha", dataType = "String", allowableValues = "String values available", example = "2021-04-22")
    /** Attribute that determine fecha. */
    private String fecha; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine cliente", dataType = "String", allowableValues = "String values available", example = "cliente1")
    /** Attribute that determine cliente. */
    private String cliente; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine nombreMensajero", dataType = "String", allowableValues = "String values available", example = "Heriberto Fortin")
    /** Attribute that determine nombreMensajero. */
    private String nombreMensajero; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine entregado", dataType = "Integer", allowableValues = "Integer values available", example = "0")
    /** Attribute that determine entregado. */
    private long entregado; // Tipo DB: NUMBER 
    
    private String NombreMotivo2;
    
    @ApiModelProperty(value = "Attribute that determine observacion", dataType = "String", allowableValues = "String values available", example = "No estaba disponible.")
    /** Attribute that determine observacion. */
    private String observacion; // Tipo DB: VARCHAR2 
    
    @ApiModelProperty(value = "Attribute that determine localidad", dataType = "String", allowableValues = "String values available", example = "T1")
    private String localidad;
    
    @ApiModelProperty(value = "Attribute that determine facturas", dataType = "Integer", allowableValues = "Integer values available", example = "10")
    private int facturas;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getId_periodo() {
        return id_periodo;
    }

    public void setId_periodo(String id_periodo) {
        this.id_periodo = id_periodo;
    }

    public String getNombreCiclo() {
        return nombreCiclo;
    }

    public void setNombreCiclo(String nombreCiclo) {
        this.nombreCiclo = nombreCiclo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getNombreMensajero() {
        return nombreMensajero;
    }

    public void setNombreMensajero(String nombreMensajero) {
        this.nombreMensajero = nombreMensajero;
    }

    public long getEntregado() {
        return entregado;
    }

    public void setEntregado(long entregado) {
        this.entregado = entregado;
    }
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public int getFacturas() {
        return facturas;
    }

    public void setFacturas(int facturas) {
        this.facturas = facturas;
    }

    public String getNombreMotivo2() {
        return NombreMotivo2;
    }

    public void setNombreMotivo2(String NombreMotivo2) {
        this.NombreMotivo2 = NombreMotivo2;
    }
}
