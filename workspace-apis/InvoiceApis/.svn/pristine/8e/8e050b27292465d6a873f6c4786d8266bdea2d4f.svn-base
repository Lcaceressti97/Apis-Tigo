
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceConfigStatusDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_CONFIG_STATUS_FILE db INVOICE_CONFIG
 * Class InvoiceConfigStatusEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class InvoiceConfigStatusEntity extends EntityBase<InvoiceConfigStatusDTO> {
    private final String _coreSelectStatusInvoice;

    public InvoiceConfigStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStatusInvoice = "SELECT ID,ID_STATUS,NAME_STATUS FROM INVOICE_CONFIG_STATUS";
    }
    
    @Override
    protected final ArrayList<InvoiceConfigStatusDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceConfigStatusDTO dto;
        ArrayList<InvoiceConfigStatusDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new InvoiceConfigStatusDTO();
                dto.setId(result.getLong("ID"));
                dto.setId_status(result.getString("ID_STATUS"));
                dto.setName_status(result.getString("NAME_STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    /*getStatusInvoice method: it is used to obtain the status by invoice, 
    from the List InvoiceConfigStatusDTO of the INVOICE_CONFIG_STATUS table*/
    public final List<InvoiceConfigStatusDTO> getStatusInvoice() throws PersistenceException {
        return executeSelectStatement(_coreSelectStatusInvoice);
    }
}
