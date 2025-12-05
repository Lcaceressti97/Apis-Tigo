package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceListResumeAccountsDTO;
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

public class InvoiceListProformaEntity extends EntityBase<InvoiceListResumeAccountsDTO> {

    private final String _coreSelect;
    private final String _coreSelectByUUID;

    public InvoiceListProformaEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT NAME,TOTAL_AMOUNT, ISSUE_DATE, ACCOUNTS FROM INVOICE_LIST_RESUME WHERE INVOICE_ID = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT INVOICEBASE64 FROM INVOICE_LIST_RESUME WHERE UUID = ?";
    }

    @Override
    protected final ArrayList<InvoiceListResumeAccountsDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceListResumeAccountsDTO dto;
        ArrayList<InvoiceListResumeAccountsDTO> lista = new ArrayList<InvoiceListResumeAccountsDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceListResumeAccountsDTO();
                dto.setCustomerName(result.getString("NAME"));
                dto.setTotalAmount(result.getString("TOTAL_AMOUNT"));
                dto.setIssueDate(result.getString("ISSUE_DATE"));
                dto.setAccounts(result.getString("ACCOUNTS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<InvoiceListResumeAccountsDTO> getCuentasProforma(final String documentNumber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, documentNumber, cycle);
    }

    public final List<InvoiceListResumeAccountsDTO> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    
}
