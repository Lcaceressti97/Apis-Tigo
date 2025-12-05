package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG
 * Class ListenerProcessFileExoEntity.
 * 
 * 
 */

public class ListenerProcessFileExoHostEntity extends EntityBase<ListenerProcessFileExoDTO> {
	private String _coreSelect;
        
	public ListenerProcessFileExoHostEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT HOST FROM LISTENER_PROCESS_FILE_EXO WHERE ID=?";
	}

	@Override
	protected final ArrayList<ListenerProcessFileExoDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileExoDTO dto;
		ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
		try {
			while(result.next()){
				dto = new ListenerProcessFileExoDTO();
                                //dto.setHost(result.getString("HOST")); 
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
        }

	/*getListProcessFileExo method: Used to obtain a List of ListenerProcessFileExoDTO by status from LISTENER_PROCESS_FILE_EXO table */
	public final List<ListenerProcessFileExoDTO> getListProcessFileExo(final long id) throws PersistenceException {
		return executeSelectStatement(_coreSelect,id);
	}
}