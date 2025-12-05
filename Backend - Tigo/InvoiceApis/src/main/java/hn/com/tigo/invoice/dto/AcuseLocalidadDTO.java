package hn.com.tigo.invoice.dto;

/**
 * Class AcuseAllMensajerosDTO.
 * class that defines the parameters of the LOCALIDAD_ACUSES table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseLocalidadDTO extends DTO {
    
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    /** Attribute that determine localidad. */
    private String localidad; //DB: VARCHAR2
    
    /** Attribute that determine status. */
    private String status; //DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
