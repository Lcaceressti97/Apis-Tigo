
package hn.com.tigo.ocep.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.LogProcessErrorDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LogProcessErrorEntity extends EntityBase<LogProcessErrorDTO> {
	private String _coreInsert;

	public LogProcessErrorEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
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

	public void insertLogProcessError(final LogProcessErrorDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert, dto.getIdTransaction(), dto.getError());
	}
}
