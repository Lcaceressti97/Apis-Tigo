package hn.tigo.com.group.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.ClientByGroupDTO;
import java.util.List;


/**
 * this class is linked to the table CLIENT_BY_GROUP db INVOICE_CONFIG
 * Class ClientByGroupEntity. 
 * @author Leonardo Vijil
 */

public class ClientByGroupEntity extends EntityBase<ClientByGroupDTO> {

    private String _coreSelectIdgc;
    private String _coreSelectClient;
    private String _coreSelectClientAndIdGc;
     private String _coreInsert;
    private String _coreUpdate;
    private String _coreDelete;
    
    public ClientByGroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectIdgc = "SELECT * FROM CLIENT_BY_GROUP WHERE IDGC=?";
        _coreSelectClient = "SELECT * FROM CLIENT_BY_GROUP WHERE CLIENT=?";
        _coreSelectClientAndIdGc = "SELECT * FROM CLIENT_BY_GROUP WHERE IDGC=? and CLIENT=?";
        _coreInsert = "INSERT INTO CLIENT_BY_GROUP (IDGC,CLIENT,SUBSCRIBER) "
                + " VALUES (?,?,?)";
        _coreDelete = "DELETE FROM CLIENT_BY_GROUP WHERE IDGC = ? ";
    }

    @Override
    protected final ArrayList<ClientByGroupDTO> fillList(ResultSet result) throws PersistenceException {
        ClientByGroupDTO dto;
        ArrayList<ClientByGroupDTO> lista = new ArrayList<ClientByGroupDTO>();
        try {
            while (result.next()) {
                dto = new ClientByGroupDTO();
                dto.setIdgc(result.getLong("IDGC"));
                dto.setClient(result.getString("CLIENT"));
                dto.setSubscriber(result.getString("SUBSCRIBER"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getClientByIdgc method: Used to get a ClientByGroupDTO by idgc from CLIENT_BY_GROUP table */
    public final ClientByGroupDTO getClientByIdgc(final String idgc) throws PersistenceException {
        List<ClientByGroupDTO> tempDTO = executeSelectStatement(_coreSelectIdgc, idgc);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    /*getClientAndIdgc method: Used to get a ClientByGroupDTO by idgc and client from CLIENT_BY_GROUP table */
    public final ClientByGroupDTO getClientAndIdgc(final long idgc, final String client) throws PersistenceException {
        List<ClientByGroupDTO> tempDTO = executeSelectStatement(_coreSelectClientAndIdGc, idgc, client);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    /*getClientByClient method: Used a get to list of ClientByGroupDTO by client from CLIENT_BY_GROUP table */
    public final List<ClientByGroupDTO> getClientByClient(final String client) throws PersistenceException {
        return executeSelectStatement(_coreSelectClient,client);
    }
    
    /*InsertClientByGroupAccount method: Used to insert a ClientByGroupDTO on CLIENT_BY_GROUP table */
    public final int InsertClientByGroupAccount(final long idGC, final String client, final String subscriber) throws PersistenceException {
        return executeUpdateStatement(_coreInsert, idGC, client, subscriber);
    }
    
    /*DeleteClientByGroupAccount method: Used to delete a ClientByGroupDTO by idgc on CLIENT_BY_GROUP table */
    public final int DeleteClientByGroupAccount(final long idGC) throws PersistenceException {
        return executeDeleteStatement(_coreDelete, idGC);
    }
}
