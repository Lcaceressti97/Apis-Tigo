package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.BankFileDetailDTO;
import hn.com.tigo.bank.utils.EncryptDecrypt;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BankFilesDetailEntity extends EntityBase<BankFileDetailDTO> {
        private final EncryptDecrypt encryptDecrypt;
	private final String _coreSelect;
        
	public BankFilesDetailEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
                encryptDecrypt = new EncryptDecrypt();
		_coreSelect = "SELECT * FROM BANK_FILE_DETAIL WHERE BANK_FILE_ID = ? ORDER BY CREATED ASC";
	}

	@Override
	protected final ArrayList<BankFileDetailDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileDetailDTO dto;
		ArrayList<BankFileDetailDTO> lista = new ArrayList<BankFileDetailDTO>();
		try {
			while(result.next()){
				dto = new BankFileDetailDTO();
				dto.setId(result.getString("ID"));
				dto.setBankFileId(result.getString("BANK_FILE_ID"));
                                dto.setCreated(result.getDate("CREATED"));
                                try {
                                    dto.setTrama( encryptDecrypt.getDecrypt("DA",result.getString("TRAMA")) );
                                } catch (Exception ex) {
                                    dto.setTrama(ex.getMessage());
                                }
                                dto.setType(result.getLong("TYPE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final List<BankFileDetailDTO> getDetailFile(final String bankFileId) throws PersistenceException {
		return executeSelectStatement(_coreSelect, bankFileId);
	}
}