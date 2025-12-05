package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CreatedProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.UpdatedProcessFileDTO;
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
    private final String _coreSelectID;
    private final String _coreSelect;
    private final String _coreSelectByCycle;
    private final String _coreSelectByCycleAutoZero;
    private final String _coreUpdateListener;
    private final String _coreInsert;
    private final String _coreInsertAutomaticProcess;
    private final String _coreUpdateStatusByIdProccessFile;
    private final String _coreSelectByCycleAutomaticProcess;

    public ListenerProcessFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectListener = "SELECT * FROM (SELECT LISTENER_PROCESS_FILE.ID, TO_CHAR(DATE_INIT,'YYYY-MM-DD HH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END,'YYYY-MM-DD HH:MI:SS AM') AS DATE_END,LISTENER_PROCESS_FILE.STATUS,NAME_STATUS,CYCLE,RECURRENT,NAME_COMPANY,AUTOMATIC_PROCESS,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT WHERE INVOICE_PROCESS_PRINT.IDPROCESS=LISTENER_PROCESS_FILE.ID AND TYPE=1) AS PRINT_INVOICE FROM LISTENER_PROCESS_FILE JOIN INVOICE_CONFIG_STATUS ON(STATUS=ID_STATUS) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE CYCLE IS NOT NULL AND AUTOMATIC_PROCESS=0 ORDER BY LISTENER_PROCESS_FILE.ID DESC) WHERE ROWNUM<=50";
        _coreSelectID = "SELECT ID,CYCLE,'' AS DATE_INIT, '' AS DATE_END, STATUS, '' AS NAME_STATUS, RECURRENT,'' AS NAME_COMPANY, AUTOMATIC_PROCESS, '' AS PRINT_INVOICE FROM LISTENER_PROCESS_FILE WHERE CYCLE=? AND AUTOMATIC_PROCESS=0 AND COUNT_FILES>0";
        _coreUpdateListener = "UPDATE LISTENER_PROCESS_FILE SET STATUS=? WHERE ID=?";
        _coreInsert = "INSERT INTO LISTENER_PROCESS_FILE(PATH,CYCLE,COMPANY,PROCESS_DATE,CREATED_BY) VALUES(?,?,?,(TO_DATE(?, 'dd/mm/yyyy hh24:mi:ss')),?)";
        _coreInsertAutomaticProcess = "INSERT INTO LISTENER_PROCESS_FILE(PATH,CYCLE,STATUS,RECURRENT,COMPANY,COUNT_FILES,AUTOMATIC_PROCESS) VALUES(?,?,12,1,1,0,1)";
        _coreSelect = "SELECT ID, DATE_INIT , DATE_END, STATUS, '' AS NAME_STATUS, CYCLE, RECURRENT, '' AS NAME_COMPANY,AUTOMATIC_PROCESS,PRINT_INVOICE FROM LISTENER_PROCESS_FILE WHERE ID = ";
        _coreSelectByCycle = "SELECT ID, DATE_INIT , DATE_END, STATUS, '' AS NAME_STATUS, CYCLE, RECURRENT, '' AS NAME_COMPANY,AUTOMATIC_PROCESS,'' AS PRINT_INVOICE FROM LISTENER_PROCESS_FILE WHERE CYCLE = ? AND AUTOMATIC_PROCESS =0 AND ROWNUM<51";

        _coreSelectByCycleAutoZero = "SELECT ID, DATE_INIT , DATE_END, STATUS, '' AS NAME_STATUS, CYCLE, RECURRENT, '' AS NAME_COMPANY,AUTOMATIC_PROCESS,'' AS PRINT_INVOICE FROM LISTENER_PROCESS_FILE WHERE CYCLE = ? ORDER BY AUTOMATIC_PROCESS ASC";
        _coreUpdateStatusByIdProccessFile = "UPDATE LISTENER_PROCESS_FILE SET STATUS = ? WHERE ID = ?";
        _coreSelectByCycleAutomaticProcess = "SELECT ID, DATE_INIT , DATE_END, STATUS, '' AS NAME_STATUS, CYCLE, RECURRENT, '' AS NAME_COMPANY,AUTOMATIC_PROCESS,'' AS PRINT_INVOICE FROM LISTENER_PROCESS_FILE WHERE CYCLE = ? AND AUTOMATIC_PROCESS =0 AND ROWNUM<51";
        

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
                dto.setNameStatus(rs.getString("NAME_STATUS"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setRecurrent(rs.getLong("RECURRENT"));
                dto.setCompany(rs.getString("NAME_COMPANY"));
                dto.setAutomaticProcess(rs.getString("AUTOMATIC_PROCESS"));
                dto.setPrintInvoice(rs.getLong("PRINT_INVOICE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getAllListenerProcessFile method: Used to obtain all rows as LIST of ListenerProcessFileDTO from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getAllListenerProcessFile() throws PersistenceException {
        return executeSelectStatement(_coreSelectListener);
    }

    public final ListenerProcessFileDTO getCycleByIdProcess(String idProcess) throws PersistenceException {
        List<ListenerProcessFileDTO> tempDTO = executeSelectStatement(_coreSelectID, idProcess);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    /*getListenerProcessFile method: Used to obtain a LIST of ListenerProcessFileDTO by status from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getListenerProcessFile(String status) throws PersistenceException {
        return executeSelectStatement(_coreSelect + status);
    }

    /*getListenerProcessFileByCycle method: Used to obtain a LIST of ListenerProcessFileDTO by cicle from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getListenerProcessFileByCycle(String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectByCycle, cycle);
    }

    /*getListenerProcessFileByCycleAutoZero method: Used to obtain a LIST of ListenerProcessFileDTO by cicle and automatic process 0 from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getListenerProcessFileByCycleAutoZero(String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectByCycleAutoZero, cycle);
    }
    
    /*getListenerProcessFileByCycleAutoZero method: Used to obtain a LIST of ListenerProcessFileDTO by cycle and automatic process 0 from LISTENER_PROCESS_FILE table */
    public final List<ListenerProcessFileDTO> getListenerProcessFileByCycleAutomaticProcess(String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectByCycleAutomaticProcess, cycle);
    }

    /*updateListenerProcessFile method: Used to update status of an ListenerProcessFileDTO by id on LISTENER_PROCESS_FILE table */
    public final void updateListenerProcessFile(final UpdatedProcessFileDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdateListener, dto.getStatus(), dto.getId());
    }

    /*insertNewCiclo method: Used to insert a ListenerProcessFileDTO on LISTENER_PROCESS_FILE table */
    public final void insertNewCiclo(CreatedProcessFileDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreInsert, dto.getPath(), dto.getCycle(), dto.getCompany(), dto.getProcessDate(), dto.getCreatedBy());
    }

    /*insertAutoMaticProcess method: Used to insert a ListenerProcessFileDTO with automatic process from LISTENER_PROCESS_FILE table */
    public final Long insertAutoMaticProcess(ListenerProcessFileDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsertAutomaticProcess, dto.getPath(), dto.getCycle());
        List<ListenerProcessFileDTO> last = executeSelectStatement(_coreSelect + "(SELECT max(ID) FROM LISTENER_PROCESS_FILE)");
        return last.get(0).getId();
    }

    /**
     * Método encargado de retornar un número si se actualizo correctamente o no
     *
     * @param id_proccess_file
     * @param status
     * @return int
     * @throws PersistenceException
     */
    public final int updateStatusListenerProccessFileById(final String id_proccess_file, final String status) throws PersistenceException {

        return executeUpdateStatement(this._coreUpdateStatusByIdProccessFile, Long.parseLong(status), Long.parseLong(id_proccess_file));
    }

}
