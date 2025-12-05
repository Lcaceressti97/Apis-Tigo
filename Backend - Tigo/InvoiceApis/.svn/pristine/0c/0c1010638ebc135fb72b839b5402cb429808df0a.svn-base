/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.GroupAccountDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables GROUP_ACCOUNT db INVOICE_CONFIG
 * Class GroupAccounEntity
 * @author htc
 */
public class GroupAccounEntity extends EntityBase<GroupAccountDTO> {
    private String _coreSelectAcctClient;
    private String _coreSelectGroupClient;

    public GroupAccounEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAcctClient = "SELECT * FROM GROUP_ACCOUNT WHERE ACCTCLIENT=?";
        _coreSelectAcctClient = "SELECT * FROM GROUP_ACCOUNT WHERE GROUPCLIENT=?";
    }

    @Override
    protected final ArrayList<GroupAccountDTO> fillList(ResultSet result) throws PersistenceException {
        GroupAccountDTO dto;
        ArrayList<GroupAccountDTO> lista = new ArrayList<GroupAccountDTO>();
        try {
            while (result.next()) {
                dto = new GroupAccountDTO();
                dto.setIdgc(result.getString("IDGC"));
                dto.setAcctClient(result.getString("ACCTCLIENT"));
                dto.setGroupClient(result.getString("GROUPCLIENT"));
                dto.setSelected(result.getString("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    /*getGroupAccountByAcctClient method: it is used to obtain the group account by client, 
    from the List GroupAccountDTO of the GROUP_ACCOUNT table*/
    public final List<GroupAccountDTO> getGroupAccountByAcctClient(final String acctClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctClient,acctClient);
    }
    /*getGroupAccountByGroupClient method: it is used to obtain the group account by group client, 
    from the List GroupAccountDTO of the GROUP_ACCOUNT table*/   
    public final List<GroupAccountDTO> getGroupAccountByGroupClient(final long groupClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctClient,groupClient);
    }
}
