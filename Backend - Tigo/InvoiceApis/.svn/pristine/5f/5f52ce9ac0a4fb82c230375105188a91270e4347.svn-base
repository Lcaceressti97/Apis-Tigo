/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InfoNotifyStatusDTO;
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
 * @author Kerim Fortin
 */
public class InfoNotifyStatusEntity extends EntityBase<InfoNotifyStatusDTO> {
    private final String _coreSelect;

    public InfoNotifyStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT NOTIFY_STATUS,NOTIFY_PRINT,SMSADDR,FILE_NAME_DTA,ERROR_PRINT,\n" +
"(SELECT  BILLMEDIUM||'-'||EMAIL FROM ACCOUNT_BILL WHERE INTEGRATIONID=ACCTCODE AND ROWNUM<2) AS ACCOUNT_BILL,\n" +
"(SELECT ''||STATUS_EMAIL||','||STATUS_SMS||','||STATUS_PRINT||',-'||ERROR_EMAIL||'-'||ERROR_SMS||'-'||ERROR_PRINT||'-'||RESPONSE_EMAIL||'-'||RESPONSE_SMS\n" +
"FROM INVOICE_NOTIFY_STATUS WHERE ID=LISTENER_DIST_FILE.ID AND ROWNUM<2) AS RESPONSE_NOTIFY_STATUS\n" +
"FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=IDPROCESS) WHERE LISTENER_DIST_FILE.PRIMARYIDENTITY=? \n" +
"AND INVOICE_LIST.BILLINGCYCLEID=? AND ROWNUM<2";
    }
    
    @Override
    protected final ArrayList<InfoNotifyStatusDTO> fillList(ResultSet result) throws PersistenceException {
        InfoNotifyStatusDTO dto;
        ArrayList<InfoNotifyStatusDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new InfoNotifyStatusDTO();
                dto.setNotifyStatus(result.getString("NOTIFY_STATUS"));                
                dto.setNotifyPrint(result.getString("NOTIFY_PRINT"));
                dto.setSmsAddress(result.getString("SMSADDR"));
                dto.setNameDta(result.getString("FILE_NAME_DTA"));
                dto.setAccountBill(result.getString("ACCOUNT_BILL"));
                dto.setResponseNotifyStatus(result.getString("RESPONSE_NOTIFY_STATUS"));
                dto.setErrorPrint(result.getString("ERROR_PRINT"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final InfoNotifyStatusDTO getStatusInvoice(final String subscriber,final String cycle) throws PersistenceException {
        List<InfoNotifyStatusDTO> tempDTO = executeSelectStatement(_coreSelect,subscriber,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
