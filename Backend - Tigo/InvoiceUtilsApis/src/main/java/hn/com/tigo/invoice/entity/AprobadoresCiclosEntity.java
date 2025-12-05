package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AprobadoresCiclosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table APROBADORES_CICLOS db INVOICE_CONFIG
 * Class AprobadoresCiclosEntity.
 * @author Kerim Fortin
 * @since 09/2/2022
 */
public class AprobadoresCiclosEntity extends EntityBase<AprobadoresCiclosDTO> {
    private final String _coreSelect; 
    
    public AprobadoresCiclosEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM APROBADORES_CICLOS WHERE USUARIO=? AND STATUS=1";
    }
    
    @Override
    protected List<AprobadoresCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AprobadoresCiclosDTO dto;
        ArrayList<AprobadoresCiclosDTO> lista = new ArrayList<AprobadoresCiclosDTO>();
        dto = new AprobadoresCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AprobadoresCiclosDTO();
                dto.setId(rs.getLong("ID"));                
                dto.setUsuario(rs.getString("USUARIO"));
                dto.setEmail(rs.getString("EMAIL"));
                dto.setStatus(rs.getInt("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final AprobadoresCiclosDTO getAprobador(final String user) throws PersistenceException {
        List<AprobadoresCiclosDTO> aprobadores = executeSelectStatement(_coreSelect, user);
        return !aprobadores.isEmpty() ? aprobadores.get(0) : null;
    }
    
}
