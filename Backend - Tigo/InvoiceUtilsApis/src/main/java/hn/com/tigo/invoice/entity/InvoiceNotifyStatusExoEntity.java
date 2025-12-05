/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceNotifyStatusExoDTO;
import hn.com.tigo.invoice.dto.UpdateNotifyStatusExoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * this class is linked to the table INVOICE_NOTIFY_STATUS_EXO db INVOICE_CONFIG
 * Class InvoiceNotifyStatusExoEntity.
 *
 * @author Laurent G. Caceres <mailto:laurent.caceres@baas.hn />
 * @since 01/03/2023
 */
public class InvoiceNotifyStatusExoEntity extends EntityBase<InvoiceNotifyStatusExoDTO> {

    private String _coreUpdateNotifyStatusExo;

    public InvoiceNotifyStatusExoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreUpdateNotifyStatusExo = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET NOTIFY_STATUS = 0 WHERE NOTIFY_STATUS = -1 AND ID IN (SELECT DISTINCT(n.ID) FROM INVOICE_NOTIFY_STATUS_EXO n WHERE n.RESPONSE_EMAIL like '%\"code\":\"601\"%' AND n.CYCLE = ?)";

    }

    @Override
    protected final ArrayList<InvoiceNotifyStatusExoDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceNotifyStatusExoDTO dto;
        ArrayList<InvoiceNotifyStatusExoDTO> lista = new ArrayList<InvoiceNotifyStatusExoDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceNotifyStatusExoDTO();
                dto.setId(result.getLong("ID"));
                dto.setCreated(result.getString("CREATED"));
                dto.setStatusEmail(result.getLong("STATUS_EMAIL"));
                dto.setStatusSms(result.getLong("STATUS_SMS"));
                dto.setStatusPrint(result.getLong("STATUS_PRINT"));
                dto.setCycle(result.getString("CYCLE"));
                dto.setErrorEmail(result.getString("ERROR_EMAIL"));
                dto.setErrorSms(result.getString("ERROR_SMS"));
                dto.setErrorPrint(result.getString("ERROR_PRINT"));
                dto.setResponseEmail(result.getString("RESPONSE_EMAIL"));
                dto.setResponseSms(result.getString("RESPONSE_SMS"));
                dto.setTypeNotification(result.getString("TYPE_NOTIFICATION"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*updateNotifyStatusExo method: Used to obtain a InvoiceNotifyStatusExoDTO status from LISTENER_DIST_FILE_EXONERADOS table */
    public final void updateNotifyStatusExo(final UpdateNotifyStatusExoDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdateNotifyStatusExo, dto.getCycle());
    }
}
