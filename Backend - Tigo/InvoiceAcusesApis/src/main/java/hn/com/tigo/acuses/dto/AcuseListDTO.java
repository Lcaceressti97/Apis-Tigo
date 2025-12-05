package hn.com.tigo.acuses.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 * Class AcuseListDTO.
 * Class that defines the AcuseListDTO model to manipulate the entity to the database
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseListDTO extends DTO {
    /** Attribute that determine id. */
    @ApiModelProperty(value = "idPeriodo for table REGISTRO_ACUSE", dataType = "Integer", allowableValues = "Integer values available", example = "1000")
    private long id; // DB: NUMBER
    
    /** Attribute that determine idPeriodo. */
    @ApiModelProperty(value = "idPeriodo for table REGISTRO_ACUSE", dataType = "String", allowableValues = "String values available", example = "201901")
    private long idPeriodo; // DB: NUMBER
    
    /** Attribute that determine idCiclo. */
    @ApiModelProperty(value = "idCiclo for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "16")
    private long idCiclo; // DB: NUMBER
    
    /** Attribute that determine fecha. */
    @ApiModelProperty(value = "fecha string", dataType = "String", allowableValues = "String values available", example = "2020-04-14")
    private String fecha; // DB: VARCHAR2
    
    /** Attribute that determine cliente. */
    @ApiModelProperty(value = "cliente for table REGISTRO_ACUSES", dataType = "String", allowableValues = "string values available", example = "Pedro Perez")
    private String cliente; // DB: VARCHAR2
    
    /** Attribute that determine idMensajero. */
    @ApiModelProperty(value = "idMensajero for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "10")
    private long idMensajero; // DB: NUMBER
    
    /** Attribute that determine entregado. */
    @ApiModelProperty(value = "entregado for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "1")
    private long entregado; // DB: NUMBER
    
    /** Attribute that determine idMotivo. */
    @ApiModelProperty(value = "idMotivoFinal for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "10")
    private long idMotivoFinal; // DB: NUMBER
    
    /** Attribute that determine observacion. */
    @ApiModelProperty(value = "observacion for table REGISTRO_ACUSES", dataType = "String", allowableValues = "string values available", example = "NO ESTABA EN CASA")
    private String observacion; // DB: VARCHAR2
    
    /** Attribute that determine msgEntregado. */
    @ApiModelProperty(required = false,hidden=true, value = "msgEntregado for table REGISTRO_ACUSES", dataType = "String", allowableValues = "string values available", example = "SI - NO")
    private String msgEntregado; // DB: VARCHAR2
    
    @ApiModelProperty(required = false, hidden=true, value = "fecha for table REGISTRO_ACUSES", dataType = "Date", allowableValues = "Date values available", example = "")
    private Date fechaParse;
    
    @ApiModelProperty(required = false, value = "localidad_fk for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "2")
    private long localidad;
    @ApiModelProperty(required = false, hidden=true, value = "fecha for table REGISTRO_ACUSES", dataType = "Date", allowableValues = "Date values available", example = "")
    private long facturas;
    @ApiModelProperty(required = false, value = "id_mensajero for table REGISTRO_ACUSES", dataType = "Integer", allowableValues = "Integer values available", example = "10")
    private String mensajeroFinal;
    @ApiModelProperty(required = false, value = "otro_mensajero for table REGISTRO_ACUSES", dataType = "Date", allowableValues = "Date values available", example = "JUAN FRANCISCO")
    private String otroMensajero;
    
    public String getMsgEntregado() {
        return msgEntregado;
    }

    public void setMsgEntregado(String msgEntregado) {
        this.msgEntregado = msgEntregado;
    }

    public long getIdPeriodo() {
        return idPeriodo;
    }

    public void setIdPeriodo(long idPeriodo) {
        this.idPeriodo = idPeriodo;
    }

    public long getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(long idCiclo) {
        this.idCiclo = idCiclo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public long getIdMensajero() {
        return idMensajero;
    }

    public void setIdMensajero(long idMensajero) {
        this.idMensajero = idMensajero;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public long getEntregado() {
        return entregado;
    }

    public void setEntregado(long entregado) {
        this.entregado = entregado;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getFechaParse() {
        return fechaParse;
    }

    public void setFechaParse(Date fechaParse) {
        this.fechaParse = fechaParse;
    }

    public long getLocalidad() {
        return localidad;
    }

    public void setLocalidad(long localidad) {
        this.localidad = localidad;
    }

    public long getFacturas() {
        return facturas;
    }

    public void setFacturas(long facturas) {
        this.facturas = facturas;
    }

    public String getMensajeroFinal() {
        return mensajeroFinal;
    }

    public void setMensajeroFinal(String mensajeroFinal) {
        this.mensajeroFinal = mensajeroFinal;
    }

    public String getOtroMensajero() {
        return otroMensajero;
    }

    public void setOtroMensajero(String otroMensajero) {
        this.otroMensajero = otroMensajero;
    }

    public long getIdMotivoFinal() {
        return idMotivoFinal;
    }

    public void setIdMotivoFinal(long idMotivoFinal) {
        this.idMotivoFinal = idMotivoFinal;
    }
}
