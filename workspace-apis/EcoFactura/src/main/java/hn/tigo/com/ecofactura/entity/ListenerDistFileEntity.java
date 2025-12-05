package hn.tigo.com.ecofactura.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.ListenerDistFileDTO;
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
    private String _coreInsert;
    private String _coreUpdate;
    private String _coreUpdateStatus;

    public ListenerDistFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT NOTIFY_JSON FROM LISTENER_DIST_FILE";
        //_coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,PATH,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML, CUSTCODE, INVOICEID, PRIMARYIDENTITY) VALUES (?,?,?,?,?,?,?,sysdate,?,?,?,?,?) ";
        _coreUpdate = "UPDATE LISTENER_DIST_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, REQUESTVOUCHER = ?, SUBTOTAL = ?, TOTAL = ? WHERE ID = ? ";
        _coreUpdateStatus = "UPDATE LISTENER_DIST_FILE SET STATUS = ? WHERE ID = ? ";
    }

    @Override
    protected final ArrayList<ListenerDistFileDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileDTO dto;
        ArrayList<ListenerDistFileDTO> lista = new ArrayList<ListenerDistFileDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileDTO();
                dto.setNotifyJson(result.getString("NOTIFY_JSON"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //selectByIdProcess Methods: Used to obtain one ListenerDistFileDTO finded by id from LISTENER_DIST_FILE table
    public final ListenerDistFileDTO selectByIdProcess(final int id) throws PersistenceException {
        String sql = _coreSelect + " where ID=?";
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    //selectDistFileByAcctcode Methods: Used to obtain one ListenerDistFileDTO finded by account code from LISTENER_DIST_FILE table
    public final ListenerDistFileDTO selectDistFileByAcctcode(final String acctCode) throws PersistenceException {
        String sql = _coreSelect + " JOIN INVOICE_LIST ON(ID=IDPROCESS) WHERE ACCTCODE=?";
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, acctCode);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    //getListDistFile Methods: Used to obtain one List of ListenerDistFileDTO finded by distribution id from LISTENER_DIST_FILE table
    public final List<ListenerDistFileDTO> getListDistFile(final long idDist) throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
}
