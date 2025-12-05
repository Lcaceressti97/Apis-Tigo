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

public class ListenerProcessFileExoEntity extends EntityBase<ListenerProcessFileExoDTO> {
	private String _coreS;
        private String _coreSelect2;
	private String _coreSelectResume;
	private String _coreInsert;
	private String _coreUpdate;
        private String _coreUpdateStatus;
	private String _coreUpdateResume;
	private String _coreUpdateNotify;
	public ListenerProcessFileExoEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreS = "SELECT CREATED_BY,COMPANY,LISTENER_PROCESS_FILE_EXO.ID,NAME_STATUS,NAME_COMPANY,TO_CHAR(LISTENER_PROCESS_FILE_EXO.DATE_INIT,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(LISTENER_PROCESS_FILE_EXO.DATE_END,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE_EXO.PATH,LISTENER_PROCESS_FILE_EXO.STATUS,LISTENER_PROCESS_FILE_EXO.CREATED_DATE,LISTENER_PROCESS_FILE_EXO.PROCESS_DATE,LISTENER_PROCESS_FILE_EXO.CYCLE,COMPANY,LISTENER_PROCESS_FILE_EXO.RECURRENT,LISTENER_PROCESS_FILE_EXO.COUNT_FILES,LISTENER_PROCESS_FILE_EXO.AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE LISTENER_PROCESS_FILE_EXO.STATUS>=?";
		_coreSelectResume = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS_RESUME = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
                _coreSelect2 = "SELECT CREATED_BY,COMPANY,LISTENER_PROCESS_FILE_EXO.ID,NAME_STATUS,NAME_COMPANY,TO_CHAR(LISTENER_PROCESS_FILE_EXO.DATE_INIT,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(LISTENER_PROCESS_FILE_EXO.DATE_END,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE_EXO.PATH,LISTENER_PROCESS_FILE_EXO.STATUS,LISTENER_PROCESS_FILE_EXO.CREATED_DATE,LISTENER_PROCESS_FILE_EXO.PROCESS_DATE,LISTENER_PROCESS_FILE_EXO.CYCLE,COMPANY,LISTENER_PROCESS_FILE_EXO.RECURRENT,LISTENER_PROCESS_FILE_EXO.COUNT_FILES,LISTENER_PROCESS_FILE_EXO.AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE AUTOMATIC_PROCESS =0 AND CYCLE = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
		_coreInsert = "INSERT INTO LISTENER_PROCESS_FILE_EXO (PATH, STATUS, PROCESS_DATE,CREATED_DATE,CYCLE, COMPANY, RECURRENT,AUTOMATIC_PROCESS,CREATED_BY) VALUES (?,?,sysdate,sysdate,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, COUNT_FILES = ? WHERE ID = ? ";
                _coreUpdateStatus = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = ? WHERE ID = ? ";
		_coreUpdateResume = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS_RESUME = ?, COUNT_FILES = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = 6 WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<ListenerProcessFileExoDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileExoDTO dto;
		ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
		try {
			while(result.next()){
				dto = new ListenerProcessFileExoDTO();
				dto.setId(result.getLong("ID"));
				dto.setDateInit(result.getString("DATE_INIT"));
				dto.setDateEnd(result.getString("DATE_END"));
				dto.setPath(result.getString("PATH"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				dto.setProcessDate(result.getDate("PROCESS_DATE"));
				dto.setCycle(result.getString("CYCLE"));
				dto.setCompany(result.getString("NAME_COMPANY"));
				dto.setRecurrent(result.getLong("RECURRENT"));
				dto.setCountFiles(result.getLong("COUNT_FILES"));
                                dto.setNameStatus(result.getString("NAME_STATUS"));
                                dto.setIdCompany(result.getLong("COMPANY"));
                                dto.setAutomaticProcess(result.getLong("AUTOMATIC_PROCESS"));
                                dto.setCreatedBy(result.getString("CREATED_BY"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	/*getListProcessFileById method: Used to obtain a ListenerProcessFileExoDTO by id from LISTENER_PROCESS_FILE_EXO table */
	public final ListenerProcessFileExoDTO getListProcessFileExoById(final long id) throws PersistenceException {
		String sql = "SELECT CREATED_BY,LISTENER_PROCESS_FILE_EXO.ID,'' AS NAME_STATUS,NAME_COMPANY,TO_CHAR(DATE_INIT,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,PATH,LISTENER_PROCESS_FILE_EXO.STATUS,CREATED_DATE,PROCESS_DATE,CYCLE,COMPANY,RECURRENT,COUNT_FILES,AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE LISTENER_PROCESS_FILE_EXO.ID = ?";
		List<ListenerProcessFileExoDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	/*getListProcessFileExo method: Used to obtain a List of ListenerProcessFileExoDTO by status from LISTENER_PROCESS_FILE_EXO table */
	public final List<ListenerProcessFileExoDTO> getListProcessFileExo() throws PersistenceException {
		return executeSelectStatement(_coreS,"2");
	}
	
	/*getListProcessFileResume method: Used to obtain a List of ListenerProcessFileExoDTO by status from LISTENER_PROCESS_FILE_EXO table */
	public final List<ListenerProcessFileExoDTO> getListProcessFileResume(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelectResume, status);
	}

	/*existExo method: Used to obtain a List of ListenerProcessFileExoDTO by cycle from LISTENER_PROCESS_FILE_EXO table */      
        public final List<ListenerProcessFileExoDTO> existExo(final String cycle) throws PersistenceException {
		return executeSelectStatement(_coreSelect2, cycle);
	}
	
	/*saveProcess method: Used to insert a ListenerProcessFileExoDTO on LISTENER_PROCESS_FILE_EXO table */
	public final void saveProcess(final ListenerProcessFileExoDTO dto) throws PersistenceException {
		Calendar processDate = Calendar.getInstance();
		//processDate.setTime(dto.getProcessDate());
		//processDate.add(Calendar.MONTH, 1);
		executeInsertStatement(_coreInsert, dto.getPath(), dto.getStatus(), dto.getCycle(), dto.getIdCompany(), dto.getRecurrent(),dto.getAutomaticProcess(),dto.getCreatedBy());
	}

	/*updateProcess method: Used to update a ListenerProcessFileExoDTO by id on LISTENER_PROCESS_FILE_EXO table */
	public final void updateProcess(final ListenerProcessFileExoDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getCountFiles(), dto.getId());
	}
        
  /*updateProcessExoStatus method: Used to update a ListenerProcessFileExoDTO status by id on LISTENER_PROCESS_FILE_EXO table */
	public final int updateProcessExoStatus(final ListenerProcessFileExoDTO dto) throws PersistenceException{
		return executeUpdateStatement(_coreUpdateStatus, dto.getStatus(),dto.getId());
	}
	
	/*updateProcessResume method: Used to update List of ListenerProcessFileExoDTO by status, dates and id on LISTENER_PROCESS_FILE_EXO table */
	public final void updateProcessResume(final ListenerProcessFileExoDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdateResume, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getCountFiles(), dto.getId());
	}
	
	/*updateProcessNotify method: Used to update a ListenerProcessFileExoDTO notify by id on LISTENER_PROCESS_FILE_EXO table */
	public final void updateProcessNotify(final long id) throws PersistenceException{
		executeUpdateStatement(_coreUpdateNotify, id);
	}
	

}