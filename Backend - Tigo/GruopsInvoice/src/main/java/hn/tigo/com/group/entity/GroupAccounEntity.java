/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.group.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.GroupAccountDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

 /**
 * this class is linked to the table GROUP_ACCOUNT db INVOICE_CONFIG
 * Class GroupAccounEntity. 
 * @author htc
 */
public class GroupAccounEntity extends EntityBase<GroupAccountDTO> {
    private String _coreSelectAcctClient;
    private String _coreSelectAcctClientAndGroup;
    private String _coreSelectGroupClient;
    private String _coreInsert;
    private String _coreDelete;

    public GroupAccounEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAcctClient = "SELECT * FROM GROUP_ACCOUNT WHERE ACCTCLIENT=?";
        _coreSelectGroupClient = "SELECT * FROM GROUP_ACCOUNT WHERE GROUPCLIENT=? and SELECTED = 1";
        _coreSelectAcctClientAndGroup = "SELECT * FROM GROUP_ACCOUNT WHERE ACCTCLIENT=? and GROUPCLIENT=?";
        _coreInsert = "INSERT INTO GROUP_ACCOUNT (ACCTCLIENT,GROUPCLIENT) "
                + " VALUES (?,?)";
        _coreDelete = "DELETE FROM GROUP_ACCOUNT WHERE IDGC = ?";
    }

    @Override
    protected final ArrayList<GroupAccountDTO> fillList(ResultSet result) throws PersistenceException {
        GroupAccountDTO dto;
        ArrayList<GroupAccountDTO> lista = new ArrayList<GroupAccountDTO>();
        try {
            while (result.next()) {
                dto = new GroupAccountDTO();
                dto.setIdgc(result.getLong("IDGC"));
                dto.setAcctClient(result.getLong("ACCTCLIENT"));
                dto.setGroupClient(result.getLong("GROUPCLIENT"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /*getGroupAccountByAcctClient method: Used to get a List of GroupAccountDTO by client account from GROUP_ACCOUNT table */
    public final List<GroupAccountDTO> getGroupAccountByAcctClient(final String acctClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctClient,acctClient);
    }
    
    /*getGroupAccountandAcct method: Used to get a List oif GroupAccountDTO by client account and group client from GROUP_ACCOUNT table */
    public final List<GroupAccountDTO> getGroupAccountandAcct(final long acctClient, final long groupClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctClientAndGroup,acctClient,groupClient);
    }
    
    /*getGroupAccountByGroupClient method: Used to get a List of GroupAccountDTO by client group from GROUP_ACCOUNT table */
    public final List<GroupAccountDTO> getGroupAccountByGroupClient(final long groupClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectGroupClient,groupClient);
    }
    
    /*InsertGroupAccount method: Used to insert a GroupAccountDTO on GROUP_ACCOUNT table */
    public final int InsertGroupAccount(final long integrationId, final long groupId) throws PersistenceException {
        return executeUpdateStatement(_coreInsert, integrationId, groupId);
    }
    
    /*DeleteGroupAccount method: Used to remove a GroupAccountDTO GROUP_ACCOUNT table */
    public final int DeleteGroupAccount(final long idGc) throws PersistenceException {
        return executeDeleteStatement(_coreDelete, idGc);
    }
    
}
