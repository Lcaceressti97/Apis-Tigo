
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerDistFilePrintDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Kerim Fortin
 */
public class ListenerDistFilePrintEntity extends EntityBase<ListenerDistFilePrintDTO>{
    
    private String _coreSelect;
    private String _coreSelectNormal_;
    private String _coreSelectNormal;

    public ListenerDistFilePrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.ID,XML,IDVOUCHERSERVICE,ID_PROCESS_FILE,FILE_NAME,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.SUBTOTAL,LISTENER_DIST_FILE_EXONERADOS.TOTAL,LISTENER_DIST_FILE_EXONERADOS.CUSTCODE,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS)";
        
        _coreSelectNormal_ = "SELECT LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.ID,XML,IDVOUCHERSERVICE,ID_PROCESS_FILE,FILE_NAME,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.SUBTOTAL,LISTENER_DIST_FILE.TOTAL,LISTENER_DIST_FILE.CUSTCODE,LISTENER_DIST_FILE.PRIMARYIDENTITY, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)";
        
        _coreSelectNormal = "SELECT LISTENER_DIST_FILE_EXONERADOS.ID,XML,IDVOUCHERSERVICE,ID_PROCESS_FILE,FILE_NAME,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.SUBTOTAL,LISTENER_DIST_FILE_EXONERADOS.TOTAL,LISTENER_DIST_FILE_EXONERADOS.CUSTCODE,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS)";

    }

    @Override
    protected final ArrayList<ListenerDistFilePrintDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFilePrintDTO dto;
        ArrayList<ListenerDistFilePrintDTO> lista = new ArrayList<ListenerDistFilePrintDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFilePrintDTO();
                dto.setId(result.getLong("ID"));
                dto.setXml(result.getString("XML"));
                dto.setRouteId(result.getString("XML"));
                dto.setNoFactura(result.getString("IDVOUCHERSERVICE"));
                dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
                dto.setFileName(result.getString("FILE_NAME"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setSubTotal(result.getString("SUBTOTAL")); 
                dto.setTotal(result.getString("TOTAL"));
                dto.setCustCode(result.getString("CUSTCODE"));
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
                dto.setNoFactura(result.getString("IDVOUCHERSERVICE"));
                dto.setCai(result.getString("CAI"));
                dto.setDeadLine(result.getString("DEAD_LINE"));
                dto.setDeiNumberStart(result.getString("DEI_NUMBER_START"));
                dto.setDeiNumberEnd(result.getString("DEI_NUMBER_STOP"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ListenerDistFilePrintDTO getDistFileNormalAcctAndCycle(final String cycle,final String acctCode) throws PersistenceException {
        String sql = _coreSelectNormal_ + " WHERE ACCTCODE=? AND BILLINGCYCLEID=?";
        List<ListenerDistFilePrintDTO> tempDTO = executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFilePrintDTO getDistFileNormalByIdProcess(final long idProcess) throws PersistenceException {
        String sql = _coreSelectNormal_ + " WHERE LISTENER_DIST_FILE.ID=?";
        List<ListenerDistFilePrintDTO> tempDTO = executeSelectStatement(sql, idProcess);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFilePrintDTO getDistFileNormalAcctAndCycle_(final String cycle,final String acctCode) throws PersistenceException {
        String sql = _coreSelectNormal + " WHERE ACCTCODE=? AND BILLINGCYCLEID=?";
        List<ListenerDistFilePrintDTO> tempDTO = executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFilePrintDTO getDistFileExoAcctAndCycle(final String cycle,final String acctCode) throws PersistenceException {
        String sql = _coreSelect + " WHERE ACCTCODE=? AND BILLINGCYCLEID=?";
        List<ListenerDistFilePrintDTO> tempDTO = executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFilePrintDTO getDistFileExoByIdProcess(final long idProcess) throws PersistenceException {
        String sql = _coreSelect + " WHERE LISTENER_DIST_FILE_EXONERADOS.ID=?";
        List<ListenerDistFilePrintDTO> tempDTO = executeSelectStatement(sql, idProcess);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
