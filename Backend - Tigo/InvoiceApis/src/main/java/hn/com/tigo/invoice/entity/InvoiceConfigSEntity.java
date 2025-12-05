/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceConfigSDTO;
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
 * @author htc
 */
public class InvoiceConfigSEntity extends EntityBase<InvoiceConfigSDTO> {
    private final String _coreSelectStatusInvoice;

    public InvoiceConfigSEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStatusInvoice = "SELECT ID,ID_STATUS,NAME_STATUS FROM INVOICE_CONFIG_STATUS";
    }
    
    @Override
    protected final ArrayList<InvoiceConfigSDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceConfigSDTO dto;
        ArrayList<InvoiceConfigSDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new InvoiceConfigSDTO();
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
    public final List<InvoiceConfigSDTO> getStatusInvoice() throws PersistenceException {
        return executeSelectStatement(_coreSelectStatusInvoice);
    }
}
