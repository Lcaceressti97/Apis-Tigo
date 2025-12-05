package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceListResumeB64DTO;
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

public class InvoiceListResumeEntity extends EntityBase<InvoiceListResumeB64DTO> {

    private final String _coreSelect;
    private final String _coreSelectByUUID;

    public InvoiceListResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT INVOICEBASE64 FROM INVOICE_LIST_RESUME WHERE PRIMARYIDENTITY = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT INVOICEBASE64 FROM INVOICE_LIST_RESUME WHERE UUID = ?";
    }

    @Override
    protected final ArrayList<InvoiceListResumeB64DTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceListResumeB64DTO dto;
        ArrayList<InvoiceListResumeB64DTO> lista = new ArrayList<InvoiceListResumeB64DTO>();
        try {
            while (result.next()) {
                dto = new InvoiceListResumeB64DTO();
                dto.setInvoicebase64(result.getString("INVOICEBASE64"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<InvoiceListResumeB64DTO> getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, subscriber, cycle);
    }

    public final List<InvoiceListResumeB64DTO> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    
}
