
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE_RESUME db INVOICE_CONFIG
 * Class ListenerProcessFileResumeEntity.
 * 
 * @author Kerim Fortin
 * @since 25/11/2020
 */

public class ListenerProcessFileResumeEntity extends EntityBase<ListenerProcessFileResumeDTO>{
    private final String _coreSelectResumeListener;   
    private final String _coreSelectResumeListenerExist;
    private final String _coreSelectResumeListener2;    
    private final String _coreUpdateResumeListener;
    private final String _coreUpdateCountResumeListener;
    private final String _coreInsertResume;

    public ListenerProcessFileResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectResumeListener= "SELECT * FROM LISTENER_PROCESS_FILE_RESUME WHERE STATUS = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
        _coreSelectResumeListenerExist= "SELECT LISTENER_PROCESS_FILE_RESUME.ID,LISTENER_PROCESS_FILE_RESUME.PATH,LISTENER_PROCESS_FILE_RESUME.STATUS,NAME_STATUS,LISTENER_PROCESS_FILE_RESUME.CYCLE,LISTENER_PROCESS_FILE_RESUME.RECURRENT,LISTENER_PROCESS_FILE_RESUME.COUNT_FILES,NAME_COMPANY,COMPANY,LISTENER_PROCESS_FILE_RESUME.CREATED_DATE,LISTENER_PROCESS_FILE_RESUME.PROCESS_DATE,LISTENER_PROCESS_FILE_RESUME.PROCESS_RESUME FROM LISTENER_PROCESS_FILE_RESUME JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE CYCLE=? AND PROCESS_RESUME = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
        _coreSelectResumeListener2= "SELECT LISTENER_PROCESS_FILE_RESUME.ID,PATH,LISTENER_PROCESS_FILE_RESUME.STATUS,NAME_STATUS,CYCLE,RECURRENT,COUNT_FILES,NAME_COMPANY,COMPANY,CREATED_DATE,PROCESS_DATE,PROCESS_RESUME FROM LISTENER_PROCESS_FILE_RESUME JOIN INVOICE_CONFIG_STATUS ON(LISTENER_PROCESS_FILE_RESUME.STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE TRUNC(TO_DATE(LISTENER_PROCESS_FILE_RESUME.PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) ORDER BY LISTENER_PROCESS_FILE_RESUME.CREATED_DATE DESC";
        _coreUpdateResumeListener = "UPDATE LISTENER_PROCESS_FILE_RESUME SET STATUS=? WHERE ID=?";
        _coreUpdateCountResumeListener = "UPDATE LISTENER_PROCESS_FILE_RESUME SET STATUS=?,COUNT_FILES=? WHERE ID=?";
        _coreInsertResume= "INSERT INTO LISTENER_PROCESS_FILE_RESUME(CYCLE,COMPANY,CREATED_DATE,PROCESS_RESUME,CREATED_BY) VALUES(?,?,(TO_DATE(?, 'dd/mm/yyyy hh24:mi:ss')),?,?)";
    }
    
    @Override
    protected List<ListenerProcessFileResumeDTO> fillList(ResultSet rs) throws PersistenceException {
        ListenerProcessFileResumeDTO dto;
        ArrayList<ListenerProcessFileResumeDTO> lista = new ArrayList<ListenerProcessFileResumeDTO>();
        dto = new ListenerProcessFileResumeDTO();
        try {
            while (rs.next()) {
                dto = new ListenerProcessFileResumeDTO();
                dto.setId(rs.getLong("ID"));
                dto.setPath(rs.getString("PATH"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setNameStatus(rs.getString("NAME_STATUS"));
                dto.setCreateDate(rs.getString("CREATED_DATE"));
                dto.setProcessDate(rs.getString("PROCESS_DATE"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setCompany(rs.getString("NAME_COMPANY"));
                dto.setRecurrent(rs.getInt("RECURRENT"));
                dto.setCountFiles(rs.getLong("COUNT_FILES"));
                dto.setType(rs.getLong("PROCESS_RESUME"));
                dto.setIdCompany(rs.getString("COMPANY"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    /*getAllListenerProcessFileResume method: Used to obtain a List of ListenerProcessFileResumeDTO by status from LISTENER_PROCESS_FILE_RESUME table */
    public final List<ListenerProcessFileResumeDTO> getAllListenerProcessFileResume(final long status) throws PersistenceException {
        return executeSelectStatement(_coreSelectResumeListener,status);
    }
    
    /*getAllListenerProcessFileResum method: Used to obtain all rows as List of ListenerProcessFileResumeDTO from LISTENER_PROCESS_FILE_RESUME table */
    public final List<ListenerProcessFileResumeDTO> getAllListenerProcessFileResum(final long status) throws PersistenceException {
        return executeSelectStatement(_coreSelectResumeListener2);
    }
    
    /*getListenerProcessFileResumeResume method: Used to obtain one ListenerProcessFileResumeDTO by status from LISTENER_PROCESS_FILE_RESUME table */
    public final ListenerProcessFileResumeDTO getListenerProcessFileResumeResume(final long status) throws PersistenceException {
        String sql = _coreSelectResumeListener;
        List<ListenerProcessFileResumeDTO> tempDTO= executeSelectStatement(sql, status);
        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
    
    /*existResume method: Used to obtain a List of ListenerProcessFileResumeDTO by cycle and type from LISTENER_PROCESS_FILE_RESUME table */
    public final List<ListenerProcessFileResumeDTO> existResume(final String cycle,final long type) throws PersistenceException {
        return executeSelectStatement(_coreSelectResumeListenerExist,cycle,type);
    }
    
    /*updateListenerProcessFileResume method: Used to update a ListenerProcessFileResumeDTO status by id on LISTENER_PROCESS_FILE_RESUME table */
    public final void updateListenerProcessFileResume(final long status, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateResumeListener, status, id);
    }
    
    /*updateStatusListenerProcessFileResumeCount method: Used to update a ListenerProcessFileResumeDTO status and count by id on LISTENER_PROCESS_FILE_RESUME table */
    public final void updateStatusListenerProcessFileResumeCount(final long status,final long count, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateCountResumeListener, status,count, id);
    }
    
    /*insertNewCicloResume method: Used to insert an ListenerProcessFileResumeDTO on LISTENER_PROCESS_FILE_RESUME table */
    public final void insertNewCicloResume(ListenerProcessFileResumeDTO dto)throws PersistenceException {
        executeInsertStatement(_coreInsertResume,dto.getCycle(),dto.getCompany(),dto.getProcessDate(),dto.getProcessResume(),dto.getCreatedBy());
    }
}

