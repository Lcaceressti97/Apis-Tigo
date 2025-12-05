package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.LogIncluProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LogIncluProcessEntity extends EntityBase<LogIncluProcessDTO> {
    private final String _coreInsert;
    private final String _coreSelect;
    private final String _coreProcedure;
    
    public LogIncluProcessEntity(final SessionBase sessionBase)throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO LOG_INCLU_PROCESS(ID,PHONE,COMMEN,ACCOUNT,USER_) VALUES (?,?,?,?,?)";
        _coreSelect = "SELECT ID,CREATED,PHONE,COMMEN,ACCOUNT FROM LOG_INCLU_PROCESS WHERE CREATED BETWEEN TO_DATE(?, 'YYYY-MM-DD:hh24:mi:ss') AND TO_DATE(?, 'YYYY-MM-DD:hh24:mi:ss')";
        _coreProcedure="CALL correccion_mapeo_inclusion(?)";
    }
    
    @Override
    protected final ArrayList<LogIncluProcessDTO> fillList(ResultSet result) throws PersistenceException {
        LogIncluProcessDTO dto;
        ArrayList<LogIncluProcessDTO> lista = new ArrayList<LogIncluProcessDTO>();
        try {
            while(result.next()){
                dto = new LogIncluProcessDTO();
                dto.setId(result.getString("ID"));
                dto.setCreated(result.getDate("CREATED"));
                dto.setPhone(result.getString("PHONE"));
                dto.setCommen(result.getString("COMMEN"));
                dto.setAccount(result.getString("ACCOUNT"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
        throw new PersistenceException(PersistenceError.SQL,e);
        }
    }
        
    public final void saveLogIncluProcess(final String uuid,final String phone,final String comment, final String account,final String user) throws PersistenceException {
        executeInsertStatement(_coreInsert,uuid, phone, comment,account,user);
    }
    public final void processInclu(final String account) throws PersistenceException {
        executeUpdateStatement(_coreProcedure,account);
    }
    public final List<LogIncluProcessDTO> getLogIncluProcess(final String dateInt, final String dateEnd) throws PersistenceException {
		return executeSelectStatement(_coreSelect, dateInt,dateEnd);
	}
}
