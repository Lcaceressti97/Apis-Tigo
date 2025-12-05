package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.QueryConfigAccountDto;
import hn.tigo.com.ecofactura.request.Configuration;


/**
 * Class QueryConfigAccountEntity.
 * This class is linked to the ACCOUNT_BILL db INVOICE_CONFIG table
 * @author htc
 *
 */
public class QueryConfigAccountEntity extends EntityBase<QueryConfigAccountDto> {

    private final String _coreSelect;
    private final String _coreUpdate;
    private final String _coreDelete;

    public QueryConfigAccountEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID, IDACCOUNT, INTEGRATIONID, CLIENT, NAME, IDENTIFY, RTN, ADRESS, CYCLE, PHONE, TYPE, EXONERATED, DIPLOMAT, CARNET, FACTURADORA, AGRUPADORA, UNIFICADA, EMAIL, BILLMEDIUM, TYPEACCOUNT, CREATEDATE, SELECTED FROM ACCOUNT_BILL WHERE INTEGRATIONID = ? ORDER BY INTEGRATIONID ASC";
        _coreUpdate = "UPDATE ACCOUNT_BILL SET BILLMEDIUM = ?,EMAIL = ? WHERE INTEGRATIONID  = ?";
        _coreDelete = "DELETE FROM ACCOUNT_BILL WHERE ID = ?";
    }

    @Override
    protected final ArrayList<QueryConfigAccountDto> fillList(ResultSet r) throws PersistenceException {
        QueryConfigAccountDto dto;
        ArrayList<QueryConfigAccountDto> lista = new ArrayList<QueryConfigAccountDto>();
        try {
            while (r.next()) {
                dto = new QueryConfigAccountDto();
                dto.setId(r.getString("id"));
                dto.setIdaccount(r.getString("idaccount"));
                dto.setIntegrationid(r.getString("integrationid"));
                dto.setClient(r.getString("client"));
                dto.setName(r.getString("name"));
                dto.setCycle(r.getString("cycle"));
                dto.setPhone(r.getString("phone"));
                dto.setEmail(r.getString("email"));
                dto.setBillmedium(r.getString("billmedium"));
                
                dto.setAddress( r.getString("ADRESS") );
                dto.setType(r.getString("TYPE") );
                dto.setExonerated(r.getString("EXONERATED") );
                dto.setFacturadora(r.getString("FACTURADORA") );
                dto.setAgrupadora(r.getString("AGRUPADORA") );
                dto.setUnificada(r.getString("UNIFICADA") );
                dto.setCreateDate(r.getString("CREATEDATE") );
                dto.setSelected(r.getString("SELECTED") );
                
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //getConfigAccount Methods: Used to obtain one List of QueryConfigAccountDto finded by billingAccount from ACCOUNT_BILL table
    public final List<QueryConfigAccountDto> getConfigAccount(final String billingAccount) throws PersistenceException {
        List<QueryConfigAccountDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list;
    }

    //updateAccount Methods: Used to update on QueryConfigAccountDto on ACCOUNT_BILL table
    public final int updateAccount(final Configuration data) throws PersistenceException {
        return executeUpdateStatement(_coreUpdate, data.getMediaTypeNew(), data.getEmail(), data.getBillingAccount());
    }
    
    public final int deleteAccount(final long id) throws PersistenceException {
        return executeDeleteStatement(_coreDelete, id);
    }
    
    //findAccount Methods: Used to obtain one QueryConfigAccountDto finded by account billing from ACCOUNT_BILL table
    public final QueryConfigAccountDto findAccount(final String billingAccount) throws PersistenceException {
        List<QueryConfigAccountDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list.get(0);
    }

}
