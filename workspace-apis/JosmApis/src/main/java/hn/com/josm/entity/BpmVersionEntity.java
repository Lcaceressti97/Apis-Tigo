package hn.com.josm.entity;

import hn.com.josm.dto.GatewayLogDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables BPM_VERSION 
 * Class BpmVersionEntity.
 * 
 * @author Kerim Fortin
 * @since 11/4/2021
 */

public class BpmVersionEntity extends EntityBase<GatewayLogDTO> {

    private final String _coreUpdate;

    public BpmVersionEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreUpdate = "UPDATE K.BPM_VERSION SET BPM_XML=? WHERE BPM_VERSION_ID=?";
    }

    @Override
    protected List<GatewayLogDTO> fillList(ResultSet rs) throws PersistenceException {
        GatewayLogDTO dto;
        ArrayList<GatewayLogDTO> lista = new ArrayList<GatewayLogDTO>();
        dto = new GatewayLogDTO();
        try {
            while (rs.next()) {
                dto = new GatewayLogDTO();
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public int updateBpm(final int name,final String txt,final String esquema) throws PersistenceException {
        return executeUpdateStatement(_coreUpdate.replace("K", esquema),txt,name);
    }

}
