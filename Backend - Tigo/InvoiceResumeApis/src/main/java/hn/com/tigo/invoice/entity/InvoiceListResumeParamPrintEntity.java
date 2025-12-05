package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceListResume;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListParamEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class InvoiceListResumeParamPrintEntity extends EntityBase<InvoiceListResume> {
    
    private final String _coreSelectIdentidadByCycle;
    
    public InvoiceListResumeParamPrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectIdentidadByCycle = "Select DISTINCT ROUTE_ID FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND ACCTCODE=? AND ACCOUNT_INFO_3=?";
    }

    @Override
    protected final ArrayList<InvoiceListResume> fillList(ResultSet result) throws PersistenceException {
        InvoiceListResume dto;
        ArrayList<InvoiceListResume> lista = new ArrayList<InvoiceListResume>();
        try {
            while (result.next()) {
                dto = new InvoiceListResume();                
                dto.setLocalidades(result.getString("ROUTE_ID"));

                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<InvoiceListResume> getLocalidadesAcctGroup(final String idProcess,final String acctCode,final String group) throws PersistenceException {
        return executeSelectStatement(_coreSelectIdentidadByCycle,idProcess,acctCode,group);
    }
}
