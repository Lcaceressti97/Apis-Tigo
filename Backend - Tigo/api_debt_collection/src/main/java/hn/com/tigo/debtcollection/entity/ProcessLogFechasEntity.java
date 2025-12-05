
package hn.com.tigo.debtcollection.entity;

import hn.com.tigo.debtcollection.dto.ProcessLogsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HIGHTECH
 */
public class ProcessLogFechasEntity extends EntityBase<ProcessLogsDTO> {
     private String _coreSelectFileName;
     private String _coreSelectCycleSubs;
     private String _coreSelectByRan2;
     private String _coreSelectTotalDb;
     
     public ProcessLogFechasEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectTotalDb="SELECT COUNT(*) AS count FROM PROCESS_LOG";
        _coreSelectByRan2="SELECT * FROM (SELECT PROCESS_LOG.*, row_number() OVER (ORDER BY CREATE_DATE ASC) line_number FROM PROCESS_LOG WHERE CREATE_DATE BETWEEN TO_DATE(?, 'DD-MM-YYYY:hh24:mi:ss') AND TO_DATE(?, 'DD-MM-YYYY:hh24:mi:ss')) WHERE line_number BETWEEN ? AND ?";
        _coreSelectFileName="SELECT * FROM (SELECT PROCESS_LOG.*, row_number() OVER (ORDER BY CREATE_DATE ASC) line_number FROM PROCESS_LOG WHERE FILENAME=?) ";
        _coreSelectCycleSubs="SELECT '' AS line_number,id,client,filename,data,TO_CHAR(create_date,'DD-MM-YYYY hh24:mi:ss') AS create_date,responsecode,estatus,cpe_response FROM PROCESS_LOG WHERE CYCLE=? AND CLIENT=?";
    }
     
    @Override
    protected final ArrayList<ProcessLogsDTO> fillList(ResultSet result) throws PersistenceException {
        ProcessLogsDTO dto;
        ArrayList<ProcessLogsDTO> lista = new ArrayList<ProcessLogsDTO>();
        try {
            while (result.next()) {
                dto = new ProcessLogsDTO();
                dto.setIndex(result.getLong("line_number"));
                dto.setId(result.getLong("id"));
                dto.setClient(result.getLong("client"));
                dto.setCreateDate(result.getString("create_date"));
                dto.setResponseCode(result.getString("responsecode"));
                dto.setStatus(result.getString("estatus"));
                dto.setFileName(result.getString("filename"));
                dto.setCpeResponse(result.getString("cpe_response"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    } 
    
    
    public final List<ProcessLogsDTO> getByfileName(final String fileName) throws PersistenceException {
        return executeSelectStatement(_coreSelectFileName, fileName);
    }
    
    public final List<ProcessLogsDTO> getRangos(final String f1,final String f2,final long limit1, final long limit2) throws PersistenceException {
        return executeSelectStatement(_coreSelectByRan2, f1+":00:00:00",f2+":23:59:59",limit1,limit2);
    }

    public final List<ProcessLogsDTO> getCycleSubs(final long cycle,final String subs) throws PersistenceException {
        return executeSelectStatement(_coreSelectCycleSubs, cycle,subs);
    }
}
