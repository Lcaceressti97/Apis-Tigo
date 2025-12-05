package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.ParametersDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParametersEntity extends EntityBase<ParametersDTO> {
	private String _coreSelect;
        private String _coreUpdate;

	public ParametersEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CONFIG_PARAMETERS";
                _coreUpdate = "UPDATE CONFIG_PARAMETERS SET VALUE = ? WHERE NAME = 'EMAIL_DA'";
	}

	@Override
	protected final ArrayList<ParametersDTO> fillList(ResultSet result) throws PersistenceException {
		ParametersDTO dto;
		ArrayList<ParametersDTO> lista = new ArrayList<ParametersDTO>();
		try {
			while(result.next()){
				dto = new ParametersDTO();
				dto.setIdApplication(result.getLong("ID_APPLICATION"));
				dto.setName(result.getString("NAME"));
				dto.setValue(result.getString("VALUE"));
				dto.setDescription(result.getString("DESCRIPTION"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final HashMap<String,String> listAllParam() throws PersistenceException {
		final HashMap<String,String> param = new HashMap<>();
		final List<ParametersDTO> list = executeSelectStatement(_coreSelect);
		for (ParametersDTO parametersModel : list) {
			param.put(parametersModel.getName(), parametersModel.getValue());
		}
		return param;
	}
        
    public final void updateEmailsDA(final String emails) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, emails);
    }

}