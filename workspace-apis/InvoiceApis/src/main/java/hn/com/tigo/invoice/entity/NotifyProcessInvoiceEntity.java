/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.NotifyProcessInvoiceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table NOTIFY_PROCESS_INVOICE db INVOICE_CONFIG
 * Class NotifyProcessInvoiceEntity.
 * 
 * @author htc
 * @since 26/6/2020
 */
public class NotifyProcessInvoiceEntity extends EntityBase<NotifyProcessInvoiceDTO> {
    private final String _coreInsert;
    private final String _coreSelect;
    
    public NotifyProcessInvoiceEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO NOTIFY_PROCESS_INVOICE(CYCLE,IDPROCESS,MESSAGE,EMAIL,SEND_DATE) VALUES(?,?,?,?,?) ";
        _coreSelect = "SELECT CYCLE,IDPROCESS,MESSAGE,SEND_DATE,CREATED,STATUS FROM NOTIFY_PROCESS_INVOICE WHERE IDPROCESS=?";
    }
    
    @Override
    protected List<NotifyProcessInvoiceDTO> fillList(ResultSet rs) throws PersistenceException {
        NotifyProcessInvoiceDTO dto;
        ArrayList<NotifyProcessInvoiceDTO> lista = new ArrayList<NotifyProcessInvoiceDTO>();
        dto = new NotifyProcessInvoiceDTO();
        try {
            while (rs.next()) {
                dto = new NotifyProcessInvoiceDTO();
                dto.setCycle(rs.getString("CYCLE"));
                dto.setIdProcess(rs.getLong("IDPROCESS"));
                dto.setMessage(rs.getString("MESSAGE"));
                dto.setSendDate(rs.getDate("SEND_DATE"));
                dto.setCreated(rs.getDate("CREATED"));
                dto.setStatus(rs.getLong("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*insertNotifyProcessInvoice method: Used to insert a NotifyProcessInvoiceDTO on NOTIFY_PROCESS_INVOICE table */
    public void insertNotifyProcessInvoice(final NotifyProcessInvoiceDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert,dto.getCycle(),dto.getIdProcess(),dto.getMessage(),dto.getEmail(),dto.getSendDate());
    }

}
