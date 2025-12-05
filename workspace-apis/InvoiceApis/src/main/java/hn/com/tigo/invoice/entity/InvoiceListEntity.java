package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListEntity.
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class InvoiceListEntity extends EntityBase<InvoiceList> {

    private final String _coreSelect;
    private final String _coreSelectAnyCycle;
    private final String _coreSelectAnyCycleExo;
    private final String _coreSelectByUUID;
    private final String _coreSelectByNo;
    private final String _coreDelete;
    private final String _coreDeleteExo;
    private final String _coreUpdateByIdProcess;
    
    public InvoiceListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAnyCycle = "SELECT invoicebase64 FROM INVOICE_LIST JOIN LISTENER_DIST_FILE ON(IDPROCESS=LISTENER_DIST_FILE.ID) JOIN LISTENER_PROCESS_FILE ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE INVOICE_LIST.PRIMARYIDENTITY = ? and BILLINGCYCLEID LIKE '<r>%' ";
        _coreSelectAnyCycleExo = "SELECT invoicebase64 FROM INVOICE_LIST JOIN LISTENER_DIST_FILE_EXONERADOS ON(IDPROCESS=LISTENER_DIST_FILE_EXONERADOS.ID) JOIN LISTENER_PROCESS_FILE_EXO ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) WHERE INVOICE_LIST.PRIMARYIDENTITY = ? and BILLINGCYCLEID LIKE '<r>%' ";
        _coreSelect = "SELECT invoicebase64 FROM INVOICE_LIST WHERE PRIMARYIDENTITY = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT invoicebase64 FROM INVOICE_LIST WHERE UUID = ?";
        _coreUpdateByIdProcess = "UPDATE INVOICE_LIST SET invoicebase64 = ? WHERE IDPROCESS = ?";
        _coreSelectByNo = "SELECT invoicebase64 FROM INVOICE_LIST WHERE idvoucherservice = ?";
        _coreDelete = "DELETE (SELECT * FROM INVOICE_LIST JOIN LISTENER_DIST_FILE ON (LISTENER_DIST_FILE.ID=IDPROCESS)) WHERE ID_PROCESS_FILE = ?";
        _coreDeleteExo = "DELETE (SELECT * FROM INVOICE_LIST JOIN LISTENER_DIST_FILE_EXONERADOS ON (LISTENER_DIST_FILE_EXONERADOS.ID=IDPROCESS)) WHERE ID_PROCESS_FILE = ?";;
    }

    @Override
    protected final ArrayList<InvoiceList> fillList(ResultSet result) throws PersistenceException {
        InvoiceList dto;
        ArrayList<InvoiceList> lista = new ArrayList<InvoiceList>();
        try {
            while (result.next()) {
                dto = new InvoiceList();
                dto.setInvoicebase64(result.getString("invoicebase64"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    /*getInvoice method: it is used to obtain the invoice, from the List InvoiceList of the 
    INVOICE_LIST table*/
    public final List<InvoiceList> getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectAnyCycle.replace("<r>", cycle), subscriber);
    }
    
    public final List<InvoiceList> getInvoiceExo(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectAnyCycleExo.replace("<r>", cycle), subscriber);
    }
    
    /*getInvoice method: it is used to obtain the invoice by base 64, from the List InvoiceList of the 
    INVOICE_LIST table*/
    public final List<InvoiceList> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    /*getInvoiceB64ByNo method: it is used to obtain the invoice base 64 by number, from the List InvoiceList of the 
    INVOICE_LIST table*/   
    public final List<InvoiceList> getInvoiceB64ByNo(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectByNo, id);
    }
    
    /*deleteDist method: Used to delete a list of ListenerDistFileDTO status from LISTENER_DIST_FILE table */
    public final void deleteDist(final long id) throws PersistenceException {
        executeUpdateStatement(_coreDelete, id);
    }
    
    public final void deleteDistExo(final long id) throws PersistenceException {
        executeUpdateStatement(_coreDeleteExo, id);
    }
    public final void updateBase64ByIdProcess(final String base64, final long idProcess) throws PersistenceException {
        executeUpdateStatement(_coreUpdateByIdProcess, base64, idProcess);
    }
}
