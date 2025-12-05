package hn.com.tigo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;

/**
 * Class AccountBillEntity.
 * This class is linked to the ACCOUNT_BILL db INVOICE_CONFIG table
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class AccountBillEntity extends EntityBase<AccountBillDTO> {

    private String _coreSelect;
    private String _coreSelectEmails;

    public AccountBillEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
    
        _coreSelect = "SELECT id,idaccount,integrationid,client,name,identify,rtn,adress,cycle,phone,type,exonerated,diplomat,carnet,facturadora,agrupadora,unificada,email,billmedium,typeaccount,selected FROM Account_bill ";
        _coreSelectEmails = "SELECT id,idaccount,integrationid,client,name,identify,rtn,adress,cycle,phone,type,exonerated,diplomat,carnet,facturadora,agrupadora,unificada,email,billmedium,typeaccount,selected FROM ACCOUNT_BILL WHERE AGRUPADORA='Y'";
    }
    
    @Override
    protected final ArrayList<AccountBillDTO> fillList(ResultSet result) throws PersistenceException {
        AccountBillDTO dto;
        ArrayList<AccountBillDTO> lista = new ArrayList<AccountBillDTO>();
        try {
            while (result.next()) {
                dto = new AccountBillDTO();
                dto.setId(result.getLong("id"));
                dto.setIdaccount(result.getString("idaccount"));
                dto.setIntegrationid(result.getString("integrationid"));
                dto.setClient(result.getString("client"));
                dto.setName(result.getString("name"));
                dto.setIdentify(result.getString("identify"));
                dto.setRtn(result.getString("rtn"));
                dto.setAdress(result.getString("adress"));
                dto.setCycle(result.getString("cycle"));
                dto.setPhone(result.getString("phone"));
                dto.setType(result.getString("type"));
                dto.setExonerated(result.getString("exonerated"));
                dto.setDiplomat(result.getString("diplomat"));
                dto.setCarnet(result.getString("carnet"));
                dto.setFacturadora(result.getString("facturadora"));
                dto.setAgrupadora(result.getString("agrupadora"));
                dto.setUnificada(result.getString("unificada"));
                dto.setEmail(result.getString("email"));
                dto.setBillmedium(result.getString("billmedium"));
                dto.setTypeaccount(result.getString("typeaccount"));
                dto.setSelected(result.getLong("selected"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    //Methods: Used to obtain one or more ArrayLists from the AccountBillDTO table
    public final List<AccountBillDTO> selectAccount_bill(final long id) throws PersistenceException {
        String sql = _coreSelect + " where id=?";
        return executeSelectStatement(sql, id);
    }
    //Methods: Used to obtain one or more ArrayLists from the AccountBillDTO table
    public final AccountBillDTO selectByIdIntegration(final String id) throws PersistenceException {
        String sql = _coreSelect + " where integrationid=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final AccountBillDTO getEmailsResumen(final String acctCode) throws PersistenceException {
        String sql = _coreSelect + " AND integrationid=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, acctCode);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final AccountBillDTO selectByIdClient(final String id) throws PersistenceException {
        String sql = _coreSelect + " where client=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<AccountBillDTO> getAll() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
}
