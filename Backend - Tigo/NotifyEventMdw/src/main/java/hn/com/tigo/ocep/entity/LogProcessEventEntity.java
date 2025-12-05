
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
	private String _coreInsert;

	public LogProcessEventEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreInsert = "INSERT INTO LOGS_PROCESS_EVENT(ID_TRANSACTION,REQUEST,RESPONSE,STATUS,MESSAGE_GATEWAY,NODE,EVENT) VALUES(?,?,?,?,?,?,?)";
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
				dto.setCreated(rs.getDate("CREATED"));
				dto.setIdTransaction(rs.getString("ID_TRANSACTION"));
				dto.setRequest(rs.getString("REQUEST"));
				dto.setResponse(rs.getString("RESPONSE"));
				dto.setStatus(rs.getString("STATUS"));
				dto.setMessage(rs.getString("MESSAGE"));
				dto.setNode(rs.getString("NODE"));
				dto.setEvent(rs.getString("EVENT"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

	}

	public void insertLogProcessEvent(final LogProcessEventDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert, dto.getIdTransaction(), dto.getRequest(), dto.getResponse(),
				dto.getStatus(), dto.getMessage(), dto.getNode(), dto.getEvent());
	}
}
