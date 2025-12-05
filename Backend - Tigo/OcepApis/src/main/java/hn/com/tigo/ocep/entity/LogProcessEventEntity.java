
package hn.com.tigo.ocep.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LogProcessEventEntity extends EntityBase<LogProcessEventDTO> {
	private String _coreSelect;

	public LogProcessEventEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,ID_TRANSACTION,REQUEST,RESPONSE,STATUS,MESSAGE,NODE,EVENT,TO_CHAR(DATE_INIT, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_END,MESSAGE_GATEWAY FROM LOGS_PROCESS_EVENT WHERE ID_TRANSACTION=?";
	}

	@Override
	protected List<LogProcessEventDTO> fillList(ResultSet rs) throws PersistenceException {
		LogProcessEventDTO dto;
		ArrayList<LogProcessEventDTO> lista = new ArrayList<LogProcessEventDTO>();
		dto = new LogProcessEventDTO();
		try {
			while (rs.next()) {
				dto = new LogProcessEventDTO();
				dto.setId(rs.getLong("ID"));
				dto.setIdTransaction(rs.getString("ID_TRANSACTION"));
                                dto.setCreated(rs.getString("CREATED"));
				dto.setRequest(rs.getString("REQUEST"));
				dto.setResponse(rs.getString("RESPONSE"));
				dto.setStatus(rs.getString("STATUS"));
				dto.setMessage(rs.getString("MESSAGE"));
				dto.setNode(rs.getString("NODE"));
				dto.setEvent(rs.getString("EVENT"));
                                dto.setDateInit(rs.getString("DATE_INIT"));
                                dto.setDateEnd(rs.getString("DATE_END"));
                                dto.setMessageGategay(rs.getString("MESSAGE_GATEWAY"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

	}

	public List<LogProcessEventDTO> selectLogProcessEvent(final String idT) throws PersistenceException {
            return executeSelectStatement(_coreSelect, idT);
	}
}
