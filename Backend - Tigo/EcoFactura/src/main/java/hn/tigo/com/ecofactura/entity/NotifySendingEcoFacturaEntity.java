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
import hn.tigo.com.ecofactura.dto.NotifySendingEcoFacturaDto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Class NotifySendingEcoFacturaEntity.
 * This class is linked to the NOTIFY_SENDING_ECOFACTURA db INVOICE_CONFIG table
 * @author htc
 *
 */
public class NotifySendingEcoFacturaEntity extends EntityBase<NotifySendingEcoFacturaDto> {
    private final String _coreSelect;
    private final String _coreInsert;
    private final String _coreUpdate;
    
    public NotifySendingEcoFacturaEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM NOTIFY_SENDING_ECOFACTURA";
        _coreInsert = "INSERT INTO NOTIFY_SENDING_ECOFACTURA (UUID,SENDTYPE,JSON) VALUES (?,?,?) ";
        _coreUpdate = "UPDATE NOTIFY_SENDING_ECOFACTURA SET STATUS=? WHERE UUID=?";
    }
    
    @Override
    protected final ArrayList<NotifySendingEcoFacturaDto> fillList(ResultSet r) throws PersistenceException {
        NotifySendingEcoFacturaDto dto;
        ArrayList<NotifySendingEcoFacturaDto> lista = new ArrayList<NotifySendingEcoFacturaDto>();
        try {
            while (r.next()) {
                dto = new NotifySendingEcoFacturaDto();
                dto.setUuid(r.getString("UUID"));
                dto.setCreated(r.getDate("CREATED"));
                dto.setStatus(r.getString("STATUS"));
                dto.setSendType(r.getString("SENDTYPE"));
                dto.setJson(r.getString("JSON"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    //InsertSendingEcoFactura Methods: Used to insert one NotifySendingEcoFacturaDto on NOTIFY_SENDING_ECOFACTURA table
    public final void InsertSendingEcoFactura(final NotifySendingEcoFacturaDto dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getUuid(), dto.getSendType(), dto.getJson());
    }
    
    //UpdateSendingEcoFactura Methods: Used to update one NotifySendingEcoFacturaDto on NOTIFY_SENDING_ECOFACTURA table
    public final void UpdateSendingEcoFactura(final NotifySendingEcoFacturaDto dto) throws PersistenceException {
        executeInsertStatement(_coreUpdate,dto.getStatus(),dto.getUuid());
    }
}
