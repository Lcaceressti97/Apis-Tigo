package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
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
	private String _coreSelect;
        private String _coreSelect2;
	private String _coreSelectResume;
	private String _coreInsert;
	private String _coreUpdate;
        private String _coreUpdateStatus;
	private String _coreUpdateResume;
	private String _coreUpdateNotify;
        private String _coreSelectById;
        
	public ListenerProcessFileExoEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT LISTENER_PROCESS_FILE_EXO.ID,NAME_STATUS,NAME_COMPANY,DATE_INIT,DATE_END,PATH,LISTENER_PROCESS_FILE_EXO.STATUS,CREATED_DATE,PROCESS_DATE,CYCLE,COMPANY,RECURRENT,COUNT_FILES FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE LISTENER_PROCESS_FILE_EXO.STATUS = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) ORDER BY CREATED_DATE DESC";
		_coreSelectResume = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS_RESUME = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
                _coreSelect2 = "SELECT LISTENER_PROCESS_FILE_EXO.ID,NAME_STATUS,NAME_COMPANY,LISTENER_PROCESS_FILE_EXO.DATE_INIT,LISTENER_PROCESS_FILE_EXO.DATE_END,LISTENER_PROCESS_FILE_EXO.PATH,LISTENER_PROCESS_FILE_EXO.STATUS,LISTENER_PROCESS_FILE_EXO.CREATED_DATE,LISTENER_PROCESS_FILE_EXO.PROCESS_DATE,LISTENER_PROCESS_FILE_EXO.CYCLE,COMPANY,LISTENER_PROCESS_FILE_EXO.RECURRENT,LISTENER_PROCESS_FILE_EXO.COUNT_FILES FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE AUTOMATIC_PROCESS =0 AND CYCLE = ? AND ROWNUM = 1";
		_coreInsert = "INSERT INTO LISTENER_PROCESS_FILE_EXO (PATH, STATUS, PROCESS_DATE,CREATED_DATE,CYCLE, COMPANY, RECURRENT,AUTOMATIC_PROCESS,CREATED_BY) VALUES (?,?,sysdate,sysdate,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, COUNT_FILES = ? WHERE ID = ? ";
                _coreUpdateStatus = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = ? WHERE ID = ? ";
		_coreUpdateResume = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS_RESUME = ?, COUNT_FILES = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = 6 WHERE ID = ? ";
                _coreSelectById = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE id = ?";
        }       

	@Override
	protected final ArrayList<ListenerProcessFileExoDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileExoDTO dto;
		ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
		try {
			while(result.next()){
				dto = new ListenerProcessFileExoDTO();
				dto.setId(result.getLong("ID"));
				dto.setDateInit(result.getDate("DATE_INIT"));
				dto.setDateEnd(result.getDate("DATE_END"));
				dto.setPath(result.getString("PATH"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				dto.setProcessDate(result.getDate("PROCESS_DATE"));
				dto.setCycle(result.getString("CYCLE"));
                                if (hasColumn(result, "NAME_COMPANY"))
                                    dto.setCompany(result.getString("NAME_COMPANY"));
				dto.setRecurrent(result.getLong("RECURRENT"));
				dto.setCountFiles(result.getLong("COUNT_FILES"));
                                if (hasColumn(result, "NAME_STATUS"))
                                    dto.setNameStatus(result.getString("NAME_STATUS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	public static boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
            ResultSetMetaData rsmd = rs.getMetaData();
            int columns = rsmd.getColumnCount();
            for (int x = 1; x <= columns; x++) {
                if (columnName.equals(rsmd.getColumnName(x))) {
                    return true;
                }
            }
            return false;
        }
	/*getListProcessFileById method: Used to obtain a ListenerProcessFileExoDTO by id from LISTENER_PROCESS_FILE_EXO table */
	public final ListenerProcessFileExoDTO getListProcessFileById(final long id) throws PersistenceException {
		String sql = "SELECT * FROM LISTENER_PROCESS_FILE WHERE id = ?";
		List<ListenerProcessFileExoDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

        public final ListenerProcessFileExoDTO getListProcessFileExoById(final int id) throws PersistenceException {
		List<ListenerProcessFileExoDTO> tempDTO= executeSelectStatement(_coreSelectById, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}
	/*getListProcessFileExo method: Used to obtain a List of ListenerProcessFileExoDTO by status from LISTENER_PROCESS_FILE_EXO table */
	public final List<ListenerProcessFileExoDTO> getListProcessFileExo(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, status);
	}
	
	/*getListProcessFileResume method: Used to obtain a List of ListenerProcessFileExoDTO by status from LISTENER_PROCESS_FILE_EXO table */
	public final List<ListenerProcessFileExoDTO> getListProcessFileResume(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelectResume, status);
	}

	/*existExo method: Used to obtain a List of ListenerProcessFileExoDTO by cycle from LISTENER_PROCESS_FILE_EXO table */      
  public final List<ListenerProcessFileExoDTO> existExo(final String cycle) throws PersistenceException {
                String sql = "SELECT LISTENER_PROCESS_FILE_EXO.ID,NAME_STATUS,NAME_COMPANY,LISTENER_PROCESS_FILE_EXO.DATE_INIT,LISTENER_PROCESS_FILE_EXO.DATE_END,LISTENER_PROCESS_FILE_EXO.PATH,LISTENER_PROCESS_FILE_EXO.STATUS,LISTENER_PROCESS_FILE_EXO.CREATED_DATE,LISTENER_PROCESS_FILE_EXO.PROCESS_DATE,LISTENER_PROCESS_FILE_EXO.CYCLE,COMPANY,LISTENER_PROCESS_FILE_EXO.RECURRENT,LISTENER_PROCESS_FILE_EXO.COUNT_FILES FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE AUTOMATIC_PROCESS =0 AND CYCLE = '<cycle>' AND ROWNUM = 1";    
		return executeSelectStatement(sql.replace("<cycle>", cycle));
	}
	
	/*saveProcess method: Used to insert a ListenerProcessFileExoDTO on LISTENER_PROCESS_FILE_EXO table */
	public final void saveProcess(final ListenerProcessFileExoDTO dto) throws PersistenceException {
		Calendar processDate = Calendar.getInstance();
		//processDate.setTime(dto.getProcessDate());
		//processDate.add(Calendar.MONTH, 1);
		executeInsertStatement(_coreInsert, dto.getPath(), dto.getStatus(), dto.getCycle(), dto.getCompany(), dto.getRecurrent(),dto.getAutomaticProcess(),dto.getCreatedBy());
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