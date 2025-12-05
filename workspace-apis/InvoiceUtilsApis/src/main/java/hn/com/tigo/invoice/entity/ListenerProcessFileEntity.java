package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE db INVOICE_CONFIG
 * Class ListenerProcessFileEntity.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerProcessFileEntity extends EntityBase<ListenerProcessFileDTO> {

    private final String _coreSelectListener;
    private final String _coreSelectListenerExo;
    private final String _coreSelectListenerRP;
    private final String _coreSelectID;
    private final String _coreInsertHistory;
    private final String _coreUpdateStatus;

    public ListenerProcessFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectListener = "SELECT LISTENER_PROCESS_FILE.ID, TO_CHAR(DATE_INIT,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE.STATUS,CYCLE,RECURRENT,NAME_COMPANY,AUTOMATIC_PROCESS,'' AS PROCESS_RESUME,CASE (SELECT STATUS FROM RE_PROCESS_HISTORY WHERE TYPE IN(1) AND CYCLE=LISTENER_PROCESS_FILE.ID AND STATUS=0 AND ROWNUM<2) WHEN 0 THEN 'Reprocesando Ciclo' ELSE NAME_STATUS END AS NAME_STATUS FROM LISTENER_PROCESS_FILE JOIN INVOICE_CONFIG_STATUS ON(LISTENER_PROCESS_FILE.STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE LISTENER_PROCESS_FILE.STATUS IN (0,1,2) AND CYCLE IS NOT NULL AND AUTOMATIC_PROCESS=0 AND ROWNUM<51 ORDER BY LISTENER_PROCESS_FILE.ID DESC";
        _coreSelectListenerRP = "SELECT LISTENER_PROCESS_FILE_RESUME.ID, TO_CHAR(PROCESS_DATE,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(CREATED_DATE,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE_RESUME.STATUS,CYCLE,RECURRENT,NAME_COMPANY,'' AS AUTOMATIC_PROCESS,PROCESS_RESUME,CASE (SELECT STATUS FROM RE_PROCESS_HISTORY WHERE TYPE IN(3,4) AND CYCLE=LISTENER_PROCESS_FILE_RESUME.ID AND STATUS=0 AND ROWNUM<2) WHEN 0 THEN 'Reprocesando Ciclo' ELSE NAME_STATUS END AS NAME_STATUS FROM LISTENER_PROCESS_FILE_RESUME JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE STATUS IN (0,1,2,4) AND CYCLE IS NOT NULL AND ROWNUM<51 ORDER BY LISTENER_PROCESS_FILE_RESUME.ID DESC";
        _coreSelectListenerExo = "SELECT LISTENER_PROCESS_FILE_EXO.ID, TO_CHAR(PROCESS_DATE,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(CREATED_DATE,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE_EXO.STATUS,CYCLE,RECURRENT,NAME_COMPANY,'' AS AUTOMATIC_PROCESS,'' AS PROCESS_RESUME,CASE (SELECT STATUS FROM RE_PROCESS_HISTORY WHERE TYPE=2 AND CYCLE=LISTENER_PROCESS_FILE_EXO.ID AND STATUS=0 AND ROWNUM<2) WHEN 0 THEN 'Reprocesando Ciclo' ELSE NAME_STATUS END AS NAME_STATUS FROM LISTENER_PROCESS_FILE_EXO JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE STATUS IN (0,1,2) AND CYCLE IS NOT NULL AND ROWNUM<51 ORDER BY LISTENER_PROCESS_FILE_EXO.ID DESC";
        _coreSelectID = "SELECT ID,CYCLE,'' AS DATE_INIT, '' AS DATE_END, STATUS, '' AS NAME_STATUS, RECURRENT,'' AS NAME_COMPANY, AUTOMATIC_PROCESS, '' AS PROCESS_RESUME.'' AS INFO_REPROCESS FROM LISTENER_PROCESS_FILE WHERE CYCLE=? AND AUTOMATIC_PROCESS=0 AND COUNT_FILES>0";
        _coreInsertHistory = "INSERT INTO RE_PROCESS_HISTORY(CYCLE,TYPE,USER_NAME,COMMENT_) VALUES(?,?,?,?)";
        _coreUpdateStatus = "UPDATE LISTENER_PROCESS_FILE SET STATUS = 7 WHERE STATUS = 8 AND ID = ?";
    }

    @Override
    protected List<ListenerProcessFileDTO> fillList(ResultSet rs) throws PersistenceException {
        ListenerProcessFileDTO dto;
        ArrayList<ListenerProcessFileDTO> lista = new ArrayList<ListenerProcessFileDTO>();
        dto = new ListenerProcessFileDTO();
        try {
            while (rs.next()) {
                dto = new ListenerProcessFileDTO();
                dto.setId(rs.getLong("ID"));
                dto.setDateInit(rs.getString("DATE_INIT"));
                dto.setDateEnd(rs.getString("DATE_END"));
                dto.setStatus(rs.getString("STATUS"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setRecurrent(rs.getLong("RECURRENT"));
                dto.setCompany(rs.getString("NAME_COMPANY"));
                dto.setAutomaticProcess(rs.getString("AUTOMATIC_PROCESS"));
                dto.setInfoResumenProforma(rs.getString("PROCESS_RESUME"));
                dto.setNameStatus(rs.getString("NAME_STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getAllListenerProcessFile method: Used to obtain all rows as LIST of ListenerProcessFileDTO from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getAllListenerProcessFile(final String type) throws PersistenceException {
        String sql = null;
        if ("normal".equalsIgnoreCase(type)) {
            sql = _coreSelectListener;
        }
        if ("resumenProforma".equalsIgnoreCase(type)) {
            sql = _coreSelectListenerRP;
        }
        if ("exo".equalsIgnoreCase(type)) {
            sql = _coreSelectListenerExo;
        }
        return executeSelectStatement(sql);
    }

    public final ListenerProcessFileDTO getCycleByIdProcess(String idProcess) throws PersistenceException {
        List<ListenerProcessFileDTO> tempDTO = executeSelectStatement(_coreSelectID, idProcess);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final void reProcessCycle(final long id, final int type, final String user, final String comment) throws PersistenceException {
        executeInsertStatement(_coreInsertHistory, id, type, user, comment);
    }

    public final void updateStatus(final UpdateProcessFileDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatus, dto.getId());
    }
}
