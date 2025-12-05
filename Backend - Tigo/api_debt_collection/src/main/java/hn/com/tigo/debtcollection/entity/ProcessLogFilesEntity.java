
package hn.com.tigo.debtcollection.entity;

import hn.com.tigo.debtcollection.dto.ProcessLogDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogFilesDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProcessLogFilesEntity extends EntityBase<ProcessLogFilesDTO> {
    private String _coreSelectFileName;
    
    public ProcessLogFilesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectFileName = "SELECT DISTINCT(filename),count(filename) AS conteo FROM PROCESS_LOG WHERE cycle=? GROUP BY filename";
    }
    
    @Override
    protected final ArrayList<ProcessLogFilesDTO> fillList(ResultSet result) throws PersistenceException {
        ProcessLogFilesDTO dto;
        ArrayList<ProcessLogFilesDTO> lista = new ArrayList<ProcessLogFilesDTO>();
        try {
            while (result.next()) {
                dto = new ProcessLogFilesDTO();
                dto.setFileName(result.getString("filename"));
                dto.setConteo(result.getLong("conteo"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    } 
    
    public final List<ProcessLogFilesDTO> getFileName(final long cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectFileName, cycle);
    }
}
