package hn.com.tigo.invoice.dto;

/**
 * Class AcuseRowDTO.
 * class that defines the AcuseRowDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseRowDTO extends DTO {
    /** Attribute that determine id. */
    private long id; //  // Tipo DB: NUMBER 
    
    /** Attribute that determine id_periodo. */
    private String id_periodo; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine nombreCiclo. */
    private String nombreCiclo; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine fecha. */
    private String fecha; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine cliente. */
    private String cliente; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine nombreMensajero. */
    private String nombreMensajero; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine entregado. */
    private long entregado; // Tipo DB: NUMBER 
    
    /** Attribute that determine NombreMotivo. */
    private String NombreMotivo; // Tipo DB: VARCHAR2 
    
    /** Attribute that determine observacion. */
    private String observacion; // Tipo DB: VARCHAR2 
    
    private String localidad;
    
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

    public String getNombreMotivo() {
        return NombreMotivo;
    }

    public void setNombreMotivo(String NombreMotivo) {
        this.NombreMotivo = NombreMotivo;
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
}
