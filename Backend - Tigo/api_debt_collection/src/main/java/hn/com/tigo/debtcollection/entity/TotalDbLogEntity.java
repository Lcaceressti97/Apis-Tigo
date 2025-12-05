
package hn.com.tigo.debtcollection.entity;

import hn.com.tigo.debtcollection.dto.TotalDbLogDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TotalDbLogEntity extends EntityBase<TotalDbLogDTO> {
    private String _coreSelectTotalDb;

    public TotalDbLogEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectTotalDb="SELECT COUNT(*) AS count FROM PROCESS_LOG WHERE CREATE_DATE BETWEEN TO_DATE(?, 'DD-MM-YYYY:hh24:mi:ss') AND TO_DATE(?, 'DD-MM-YYYY:hh24:mi:ss')";
    }
    
    @Override
    protected final ArrayList<TotalDbLogDTO> fillList(ResultSet result) throws PersistenceException {
        TotalDbLogDTO dto;
        ArrayList<TotalDbLogDTO> lista = new ArrayList<TotalDbLogDTO>();
        try {
            while (result.next()) {
                dto = new TotalDbLogDTO();
                dto.settDb(result.getLong("count"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    } 
    
    
    public final List<TotalDbLogDTO> getTDb(final String f1,final String f2) throws PersistenceException {
        return executeSelectStatement(_coreSelectTotalDb, f1+":00:00:00",f2+":23:59:59");
    }
}
