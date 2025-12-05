
package hn.com.tigo.ocep.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;
import hn.com.tigo.ocep.dto.Parameter;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ParameterEntity extends EntityBase<Parameter> {
	private String _coreSelect;
        private String _coreUpdate;

	public ParameterEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreUpdate = "UPDATE CONFIG_PARAMETERS SET VALUE=? WHERE NAME IN('PROCESS_HPD_MESSAGES','PROCESS_CUENTA_SERVICIO','PROCESS_CUENTA_FACTURACION','PROCESS_CUENTA_ACTIVOS','PROCESS_ACCOUNT_CBS','PROCESS_CUENTA_CLIENTE')";
	}

	@Override
	protected List<Parameter> fillList(ResultSet rs) throws PersistenceException {
		Parameter dto;
		ArrayList<Parameter> lista = new ArrayList<Parameter>();
		dto = new Parameter();
		try {
			while (rs.next()) {
				dto = new Parameter();
				dto.setKey(rs.getString("KEY"));
				dto.setValue(rs.getString("VALUE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

	}

	public int updateAllAgentesState(final int state) throws PersistenceException {
		return executeUpdateStatement(_coreUpdate,state);
	}
}
