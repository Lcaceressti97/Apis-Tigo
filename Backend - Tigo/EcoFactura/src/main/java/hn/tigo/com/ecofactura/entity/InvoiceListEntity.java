/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.InvoiceList;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class InvoiceListEntity.
 * This class is linked to the INVOICE_LIST db INVOICE_CONFIG table
 * @author htc
 *
 */
public class InvoiceListEntity extends EntityBase<InvoiceList> {

    private final String _coreSelect;
    private final String _coreSelectByUUID;
    private final String _coreSelectByNo;

    public InvoiceListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT invoicebase64 FROM INVOICE_LIST WHERE PRIMARYIDENTITY = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT invoicebase64 FROM INVOICE_LIST WHERE UUID = ?";
        _coreSelectByNo = "SELECT invoicebase64 FROM INVOICE_LIST WHERE idvoucherservice = ?";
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

    //getInvoice Methods: Used to obtain one List of InvoiceList filter by subscriber from INVOICE_LIST table
    public final List<InvoiceList> getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, subscriber, cycle);
    }

    //getInvoiceB64 Methods: Used to obtain one List of InvoiceList filter by uuid from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    
    //getInvoiceB64ByNo Methods: Used to obtain one InvoiceList finded by id from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceB64ByNo(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectByNo, id);
    }

}
