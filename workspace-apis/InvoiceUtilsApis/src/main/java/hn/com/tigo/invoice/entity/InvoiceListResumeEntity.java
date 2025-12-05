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
 * 
 * @author Kerim Fortin
 * @since 10/12/2020
 */

public class InvoiceListResumeEntity extends EntityBase<InvoiceList> {

    private final String _coreSelect;
    private final String _coreSelectByUUID;

    public InvoiceListResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT INVOICEBASE64 FROM INVOICE_LIST_RESUME WHERE PRIMARYIDENTITY = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT INVOICEBASE64 FROM INVOICE_LIST_RESUME WHERE UUID = ?";
    }

    @Override
    protected final ArrayList<InvoiceList> fillList(ResultSet result) throws PersistenceException {
        InvoiceList dto;
        ArrayList<InvoiceList> lista = new ArrayList<InvoiceList>();
        try {
            while (result.next()) {
                dto = new InvoiceList();
                dto.setInvoicebase64(result.getString("INVOICEBASE64"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getInvoice method: it is used to obtain the invoice by subscriber, from the List InvoiceList 
    of the INVOICE_LIST_RESUME table*/  
    public final List<InvoiceList> getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, subscriber, cycle);
    }

    /*getInvoiceB64 method: it is used to obtain the invoice base64 by uuid, from the List InvoiceList 
    of the INVOICE_LIST_RESUME table*/  
    public final List<InvoiceList> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    
}
