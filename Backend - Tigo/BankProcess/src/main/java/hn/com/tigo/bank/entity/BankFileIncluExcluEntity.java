package hn.com.tigo.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.bank.dto.BankFileIncluExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


public class BankFileIncluExcluEntity extends EntityBase<BankFileIncluExcluDTO> {

    private String _coreSelect;
    
	public BankFileIncluExcluEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,created,filename,filebase64 FROM Bank_file_inclu_exclu ";
	}

	@Override
	protected final ArrayList<BankFileIncluExcluDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileIncluExcluDTO dto;
		ArrayList<BankFileIncluExcluDTO> lista = new ArrayList<BankFileIncluExcluDTO>();
		try {
			while(result.next()){
				dto = new BankFileIncluExcluDTO();
				dto.setId(result.getString("id"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setFilename(result.getString("filename"));
				dto.setFilebase64(result.getString("filebase64"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final BankFileIncluExcluDTO selectByCreated(final String uuid) throws PersistenceException {
            SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
		String sql = _coreSelect + " where id = ?";
		List<BankFileIncluExcluDTO> tempDTO= executeSelectStatement(sql, uuid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

}
