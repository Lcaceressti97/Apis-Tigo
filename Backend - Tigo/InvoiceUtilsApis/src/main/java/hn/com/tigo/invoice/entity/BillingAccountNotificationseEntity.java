/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.BillingAccountNotificationsDTO;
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
 * @author Laurent G. Caceres
 * @since 14/07/2022
 */
public class BillingAccountNotificationseEntity extends EntityBase<BillingAccountNotificationsDTO> {

    private final String _coreSelectNotificationsBillingByAcctCode;
    private final String _coreSelectNotificationsBillingByCustCode;

    public BillingAccountNotificationseEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectNotificationsBillingByAcctCode = "SELECT account_bill.INTEGRATIONID, invoice_list.SMSADDR , invoice_notify_status.STATUS_SMS, \n" +
"    invoice_notify_status.ERROR_SMS, invoice_notify_status.RESPONSE_SMS,\n" +
"    listener_dist_file.NOTIFY_JSON, listener_dist_file.ERROR_PRINT, listener_dist_file.FILE_NAME_DTA,\n" +
"    invoice_list.EMAILADDR, invoice_notify_status.STATUS_EMAIL, invoice_notify_status.ERROR_EMAIL\n" +
"    \n" +
"    from listener_dist_file inner join invoice_list on listener_dist_file.id = invoice_list.idprocess \n" +
"    inner join account_bill on invoice_list.acctcode = integrationid inner join invoice_notify_status on listener_dist_file.id = invoice_notify_status.id \n" +
"    WHERE INVOICE_LIST.ACCTCODE=?";
        _coreSelectNotificationsBillingByCustCode = "SELECT account_bill.INTEGRATIONID, invoice_list.SMSADDR , invoice_notify_status.STATUS_SMS, \n" +
"    invoice_notify_status.ERROR_SMS, invoice_notify_status.RESPONSE_SMS,\n" +
"    listener_dist_file.NOTIFY_JSON, listener_dist_file.ERROR_PRINT, listener_dist_file.FILE_NAME_DTA,\n" +
"    invoice_list.EMAILADDR, invoice_notify_status.STATUS_EMAIL, invoice_notify_status.ERROR_EMAIL\n" +
"    \n" +
"    from listener_dist_file inner join invoice_list on listener_dist_file.id = invoice_list.idprocess \n" +
"    inner join account_bill on invoice_list.acctcode = integrationid inner join invoice_notify_status on listener_dist_file.id = invoice_notify_status.id \n" +
"    WHERE INVOICE_LIST.CUSTCODE=?";;
    }

    @Override
    protected List<BillingAccountNotificationsDTO> fillList(ResultSet rs) throws PersistenceException {

        BillingAccountNotificationsDTO dto;
        ArrayList<BillingAccountNotificationsDTO> list = new ArrayList<BillingAccountNotificationsDTO>();
        dto = new BillingAccountNotificationsDTO();

        try {
            while (rs.next()) {
                dto = new BillingAccountNotificationsDTO();
                dto.setId(rs.getInt(1));
                dto.setIntegrationId(rs.getString("INTEGRATIONID"));
                dto.setSmsDDR(rs.getString("SMSADDR"));
                dto.setStatusSMS(rs.getString("STATUS_SMS"));
                dto.setErrorSMS(rs.getString("ERROR_SMS"));
                dto.setResponseSMS(rs.getString("RESPONSE_SMS"));
                dto.setNotifyJSON(rs.getString("NOTIFY_JSON"));
                dto.setErrorPRINT(rs.getString("ERROR_PRINT"));
                dto.setFileNameDTA(rs.getString("FILE_NAME_DTA"));
                dto.setEmailADDR(rs.getString("EMAILADDR"));
                dto.setStatusEmail(rs.getString("STATUS_EMAIL"));
                dto.setErrorEmail(rs.getString("ERROR_EMAIL"));
                list.add(dto);
            }
            return list;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<BillingAccountNotificationsDTO> getNotificationsBilling(final String param, final boolean byAcctCode) throws PersistenceException {
        String sql = _coreSelectNotificationsBillingByCustCode;
        if (byAcctCode) {
            sql = _coreSelectNotificationsBillingByAcctCode;
            
        }
        return executeSelectStatement(sql, param);
    }

}
