
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.LogProcessErrorDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * this class is linked to the table LOG_PROCESS_ERROR db INVOICE_CONFIG
 * Class LogAutoconsumoEntity.
 * 
 */
public class LogProcessErrorEntity extends EntityBase<LogProcessErrorDTO> {
	private String _coreSelect;
        private String _coreInsert;

	public LogProcessErrorEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ID,CREATED,ID_TRANSACTION,ERROR FROM LOG_PROCESS_ERROR WHERE ID=?";
                _coreInsert = "INSERT INTO LOG_PROCESS_ERROR(ID_TRANSACTION,ERROR) VALUES(?,?)";
	}
        
    @Override
    protected List<LogProcessErrorDTO> fillList(ResultSet rs) throws PersistenceException {
        LogProcessErrorDTO dto;
        ArrayList<LogProcessErrorDTO> lista = new ArrayList<LogProcessErrorDTO>();
        dto = new LogProcessErrorDTO();
        try {
            while (rs.next()) {
                dto = new LogProcessErrorDTO();
                dto.setId(rs.getLong("ID"));
                dto.setCreated(rs.getDate("CREATED"));
                dto.setIdTransaction(rs.getString("ID_TRANSACTION"));
                dto.setError(rs.getString("ERROR"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*insertLogProcessError method: Used to insert a LogProcessErrorDTO on LOG_PROCESS_ERROR table */
    public void insertLogProcessError(final LogProcessErrorDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert,dto.getIdTransaction(),dto.getError());
    }
}
