package hn.com.tigo.invoice.entity;

import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_DIST_FILE db INVOICE_CONFIG Class
 * ListenerDistFileEntity.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistFileEntity extends EntityBase<ListenerDistFileDTO> {

    private String _coreSelect;
    private String _coreSelectByAcctAndCycle;
    private String _coreInsert;
    private String _coreUpdate;
    private String _coreUpdateStatus;
    private final String _coreDelete;

    public ListenerDistFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT XML FROM LISTENER_DIST_FILE";
        _coreSelectByAcctAndCycle="SELECT XML FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(LISTENER_PROCESS_FILE.ID=ID_PROCESS_FILE) JOIN INVOICE_LIST ON (LISTENER_DIST_FILE.ID=IDPROCESS) WHERE CYCLE=? AND ACCTCODE=?";
        //_coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,PATH,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML, CUSTCODE, INVOICEID, PRIMARYIDENTITY) VALUES (?,?,?,?,?,?,?,sysdate,?,?,?,?,?) ";
        _coreUpdate = "UPDATE LISTENER_DIST_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, REQUESTVOUCHER = ?, SUBTOTAL = ?, TOTAL = ? WHERE ID = ? ";
        _coreUpdateStatus = "UPDATE LISTENER_DIST_FILE SET STATUS = ? WHERE ID = ? ";
        _coreDelete = "DELETE FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE = ?";
    }

    @Override
    protected final ArrayList<ListenerDistFileDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileDTO dto;
        ArrayList<ListenerDistFileDTO> lista = new ArrayList<ListenerDistFileDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileDTO();
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*selectById method: Used to obtain one ListenerDistFileDTO by id from LISTENER_DIST_FILE table */
    public final ListenerDistFileDTO selectById(final long id) throws PersistenceException {
        String sql = _coreSelect + " where id=?";
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    /*getListDistFile method: Used to obtain a List of ListenerDistFileDTO from LISTENER_DIST_FILE table */
    public final List<ListenerDistFileDTO> getListDistFile(final long idDist) throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
    
    /*getListDistFile method: Used to obtain a List of ListenerDistFileDTO from LISTENER_DIST_FILE table */
    public final ListenerDistFileDTO getListDistFileByAcctCodeAndCycle(final String acctCode, final String cycle) throws PersistenceException {
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(_coreSelectByAcctAndCycle,acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    /*public final void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getPath(), dto.getFileName(), dto.getError(), dto.getProcessDate(), dto.getCreatedDate(), dto.getStatus(), dto.getXml());
	}*/

    /*saveDist method: Used to insert ListenerDistFileDTO to LISTENER_DIST_FILE table */
    public final void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getProcessDate(), dto.getCreatedDate(), dto.getStatus(), dto.getXml(), dto.getCustCode(), dto.getInvoiceId(), dto.getPrimaryIdentity());
    }

    /*updateDist method: Used to update a ListenerDistFileDTO on LISTENER_DIST_FILE table */
    public final void updateDist(final ListenerDistFileDTO dto, final String request, final String subTotal, final String total) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), request, subTotal, total, dto.getId());
    }
    
    /*updateDistStatus method: Used to obtain a ListenerDistFileDTO status from LISTENER_DIST_FILE table */
    public final void updateDistStatus(final long status, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatus, status, id);
    }
    
    /*deleteDist method: Used to delete a list of ListenerDistFileDTO status from LISTENER_DIST_FILE table */
    public final void deleteDist(final long id) throws PersistenceException {
        executeUpdateStatement(_coreDelete, id);
    }
}
