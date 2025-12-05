package hn.tigo.com.group.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.AccountDto;
import tigo.com.hn.gruopsinvoice.model.RequestCreateAccount;

/**
 * this class is linked to the table ACCOUNT_BILL db INVOICE_CONFIG
 * Class AccountEntity. 
 * @author htc
 */

public class AccountEntity extends EntityBase<AccountDto> {

    private final String _coreSelect;
    private final String _coreSelectByClient;
    private final String _coreSelectGroup;
    private final String _coreInsert;
    private final String _coreUpdate;

    public AccountEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM ACCOUNT_BILL where INTEGRATIONID = ?";
        _coreSelectByClient = "SELECT * FROM ACCOUNT_BILL where client = ?";
        _coreSelectGroup = "SELECT * FROM ACCOUNT_BILL where INTEGRATIONID = ?";
        _coreInsert = "INSERT INTO ACCOUNT_BILL (IDACCOUNT,INTEGRATIONID,CLIENT,NAME,IDENTIFY,RTN,ADRESS,CYCLE,PHONE,TYPE,EXONERATED,DIPLOMAT,CARNET,FACTURADORA,AGRUPADORA,UNIFICADA,EMAIL,BILLMEDIUM,TYPEACCOUNT) "
                + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        _coreUpdate = "UPDATE ACCOUNT_BILL SET SELECTED = ? WHERE ID = ?";

    }

    @Override
    protected final ArrayList<AccountDto> fillList(ResultSet r) throws PersistenceException {
        AccountDto dto;
        ArrayList<AccountDto> lista = new ArrayList<AccountDto>();
        try {
            while (r.next()) {
                dto = new AccountDto();
                dto.setId(r.getString("id"));
                dto.setIdaccount(r.getString("idaccount"));
                dto.setIntegrationid(r.getString("integrationid"));
                dto.setClient(r.getString("client"));
                dto.setName(r.getString("name"));
                dto.setCycle(r.getString("cycle"));
                dto.setPhone(r.getString("phone"));
                dto.setEmail(r.getString("email"));
                dto.setBillmedium(r.getString("billmedium"));
                dto.setSelected(r.getLong("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getConfigAccount method: Used to obtain a List of AccountDto by billingAccount from ACCOUNT_BILL table */
    public final List<AccountDto> getConfigAccount(final String billingAccount) throws PersistenceException {
        List<AccountDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list;
    }
    
    /*getAccountByClient method: Used to obtain a List of AccountDto by client from ACCOUNT_BILL table */
    public final List<AccountDto> getAccountByClient(final String client) throws PersistenceException {
        List<AccountDto> list = executeSelectStatement(_coreSelectByClient, client);
        return list.isEmpty() ? null : list;
    }

    /*InsertAccount method: Used to insert one AccountDto on ACCOUNT_BILL table */
    public final int InsertAccount(final RequestCreateAccount data) throws PersistenceException {
        return executeUpdateStatement(_coreInsert, data.getIdCuentaFacturacion(), data.getIdIntegration(), data.getIdCuentaCliente(),
                data.getNombreComercial(), data.getIdentificacion(), data.getRtn(), data.getDireccion(), data.getCiclo(), data.getTelefono(),
                data.getTipoPago(), data.getExonerado(), data.getDiplomatico(), data.getCarnet(), data.getCuentaFacturadora(), data.getCuentaAgrupadora(),
                data.getCuentaUnificada(), data.getEmail(), data.getBillMedium(), data.getTipoCuenta());
    }
    
    /*UpdateAccount method: Used to update status of AccountDto by id on ACCOUNT_BILL table */
    public final int UpdateAccount(final long status, final String id) throws PersistenceException {
        return executeUpdateStatement(_coreUpdate, status, id);
    }

    /*findAccount method: Used to find one AccountDto by billingAccount from ACCOUNT_BILL table */
    public final AccountDto findAccount(final String billingAccount) throws PersistenceException {
        List<AccountDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list.get(0);
    }

}
