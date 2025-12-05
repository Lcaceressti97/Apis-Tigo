package hn.com.tigo.security.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.securitycpe.dto.SecurityAdaptersDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SecurityAdaptersEntity extends EntityBase<SecurityAdaptersDTO> {

    
    private String _coreSelect;

    public SecurityAdaptersEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT key FROM SECURITY_ADAPTERS WHERE adapter=?";
	}

	@Override
	protected final ArrayList<SecurityAdaptersDTO> fillList(ResultSet result) throws PersistenceException {
		SecurityAdaptersDTO dto;
		ArrayList<SecurityAdaptersDTO> lista = new ArrayList<SecurityAdaptersDTO>();
		try {
			while(result.next()){
				dto = new SecurityAdaptersDTO();
				dto.setKey(result.getString("key"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final SecurityAdaptersDTO getKeyDecrypt(final String adapter) throws PersistenceException {
            List<SecurityAdaptersDTO> tempDTO = executeSelectStatement(_coreSelect,adapter);
            return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}
}
