
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.NotifyStatusDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_NOTIFY_STATUS db INVOICE_CONFIG
 * Class NotifyStatusEntity.
 * 
 * @author HIGHTECH
 * @since 26/6/2020
 */
public class NotifyStatusEntity extends EntityBase<NotifyStatusDTO> {
    private String _coreInsert;
    private String _coreSelect;

    public NotifyStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT id,status_email,status_sms,status_print INTO INVOICE_NOTIFY_STATUS() VALUES (?,?,?,?)";
        _coreSelect = "SELECT id,created,status_email,status_sms,status_print FROM INVOICE_NOTIFY_STATUS";
    }

    @Override
    protected final ArrayList<NotifyStatusDTO> fillList(ResultSet result) throws PersistenceException {
        NotifyStatusDTO dto;
        ArrayList<NotifyStatusDTO> lista = new ArrayList<NotifyStatusDTO>();
        try {
            while (result.next()) {
                dto = new NotifyStatusDTO();
                dto.setId(result.getLong("id"));                
                dto.setCreated(result.getDate("created"));
                dto.setEstatus_email(result.getString("status_email"));
                dto.setEstatus_sms(result.getString("status_sms"));
                dto.setEstatus_print(result.getString("status_print"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*insertNotifyStatus method: Used to insert a NotifyStatusDTO on INVOICE_NOTIFY_STATUS table */
    public void insertNotifyStatus(final String id,final String statusEmail,final String statusSms,final String statusPrint) throws PersistenceException {
        executeInsertStatement(_coreInsert,id,statusEmail,statusSms,statusPrint);
    }
}
