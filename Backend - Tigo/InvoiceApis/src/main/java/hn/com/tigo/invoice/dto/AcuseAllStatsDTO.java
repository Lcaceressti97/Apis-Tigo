package hn.com.tigo.invoice.dto;

/**
 * Class AcuseAllStatsDTO.
 * class that defines the AcuseAllStatsDTO model to manipulate the entity to the database.
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class AcuseAllStatsDTO extends DTO {
    /** Attribute that determine id. */
    private long count; //DB: NUMBER
    
    /** Attribute that determine nombre_motivo. */
    private String nombre_motivo; //DB: VARCHAR2
    
    /** Attribute that determine entregado. */
    private String entregado; //DB: VARCHAR2

    public String getEntregado() {
        return entregado;
    }

    public void setEntregado(String entregado) {
        this.entregado = entregado;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public String getNombre_motivo() {
        return nombre_motivo;
    }

    public void setNombre_motivo(String nombre_motivo) {
        this.nombre_motivo = nombre_motivo;
    }
}
