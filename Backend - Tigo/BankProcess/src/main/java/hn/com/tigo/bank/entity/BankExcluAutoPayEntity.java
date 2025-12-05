
package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.BankExcluAutoPayDTO;
import hn.com.tigo.bank.dto.BankPayTempDTO;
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
 * @author Maria Fernanda
 */
public class BankExcluAutoPayEntity extends EntityBase<BankExcluAutoPayDTO> {
    
    private final String _coreSelect;
    
    public BankExcluAutoPayEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM BANK_EXCLU_AUTOPAY WHERE ID_BANK_PROCESS = ?";
	}

    @Override
    protected List<BankExcluAutoPayDTO> fillList(ResultSet result) throws PersistenceException {
        BankExcluAutoPayDTO dto;
		ArrayList<BankExcluAutoPayDTO> lista = new ArrayList<BankExcluAutoPayDTO>();
		try {
			while(result.next()){
				dto = new BankExcluAutoPayDTO();
				dto.setUuid(result.getString("UUID"));
                                dto.setIdBankProcess(result.getString("ID_BANK_PROCESS"));
                                dto.setCreatedDate(result.getDate("CREATED_DATE"));
                                dto.setTrama(result.getString("TRAMA"));
                                dto.setType(result.getInt("TYPE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
    }
    
    public final List<BankExcluAutoPayDTO> getByIdBankProcess(String idBankProcess) throws PersistenceException {
		return executeSelectStatement(_coreSelect,idBankProcess);
	}

}
