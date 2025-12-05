package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.InvoiceDto;
import java.util.List;

/**
 * Class InvoiceEntity.
 * This class is linked to the INVOICE_LIST db INVOICE_CONFIG table
 * @author htc
 *
 */
public class InvoiceEntity extends EntityBase<InvoiceDto> {

    private final String _coreSelect;

    public InvoiceEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM INVOICE_LIST  where IDVOUCHERSERVICE = ?";
    }

    @Override
    protected final ArrayList<InvoiceDto> fillList(ResultSet r) throws PersistenceException {
        InvoiceDto dto;
        ArrayList<InvoiceDto> lista = new ArrayList<InvoiceDto>();
        try {
            while (r.next()) {
                dto = new InvoiceDto();
                dto.setEMAILADDR(r.getString("EMAILADDR"));
                dto.setBILLMEDIUM(r.getString("BILLMEDIUM"));
                dto.setSMSADDR(r.getString("SMSADDR"));
                dto.setAcctCode(r.getString("ACCTCODE"));
                dto.setUuid(r.getString("UUID"));
                dto.setPrimaryidentity(r.getString("primaryidentity"));
                dto.setBillingcycleid(r.getString("billingcycleid"));
                dto.setIdProcess(r.getInt("IDPROCESS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //findAccount Methods: Used to obtain one InvoiceDto finded by invoice number from GROUPS table
    public final InvoiceDto findAccount(final String noInvoice) throws PersistenceException {
        List<InvoiceDto> list = executeSelectStatement(_coreSelect, noInvoice);
        return list.isEmpty() ? null : list.get(0);
    }

}
