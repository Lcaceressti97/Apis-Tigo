package hn.com.tigo.invoice.dto;

/**
 * Class AcuseAllMensajerosDTO.
 * Class that defines the parameters of the MESSENGERS_ACUSES table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllMotivosDTO extends DTO {
    
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    /** Attribute that determine nombre_motivo. */
    private String nombre_motivo; //DB: VARCHAR2

    /** Attribute that determine tipo_motivo. */
    private String tipo_motivo; //DB: VARCHAR2
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre_motivo() {
        return nombre_motivo;
    }

    public void setNombre_motivo(String nombre_motivo) {
        this.nombre_motivo = nombre_motivo;
    }

    public String getTipo_motivo() {
        return tipo_motivo;
    }

    public void setTipo_motivo(String tipo_motivo) {
        this.tipo_motivo = tipo_motivo;
    }
}
