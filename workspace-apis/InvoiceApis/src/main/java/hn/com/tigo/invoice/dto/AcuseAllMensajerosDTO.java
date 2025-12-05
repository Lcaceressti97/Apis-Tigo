package hn.com.tigo.invoice.dto;

/**
 * Class AcuseAllMensajerosDTO.
 * Class that defines the AcuseAllMensajerosDTO model to manipulate the entity to the database.
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllMensajerosDTO extends DTO {
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    /** Attribute that determine nombre_mensajero. */
    private String nombre_mensajero; // DB: VARCHAR2
    
    /** Attribute that determine localidad. */
    private String localidad; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre_mensajero() {
        return nombre_mensajero;
    }

    public void setNombre_mensajero(String nombre_mensajero) {
        this.nombre_mensajero = nombre_mensajero;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }
}
