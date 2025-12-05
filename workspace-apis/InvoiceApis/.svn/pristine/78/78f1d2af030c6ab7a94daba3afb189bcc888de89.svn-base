package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AcuseAllMensajerosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is linked to the table MENSAJEROS_ACUSES db INVOICE_CONFIG
 * Class AcuseListMensajerosEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class AcuseListMensajerosEntity extends EntityBase<AcuseAllMensajerosDTO> {

    private String _coreSelectMensajeros;

    public AcuseListMensajerosEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectMensajeros = "SELECT id_mensajero AS id,nombre_mensajero,LOCALIDAD FROM MENSAJEROS_ACUSES WHERE STATUS=1 ";
    }

    @Override
    protected List<AcuseAllMensajerosDTO> fillList(ResultSet rs) throws PersistenceException {
        AcuseAllMensajerosDTO dto;
        ArrayList<AcuseAllMensajerosDTO> lista = new ArrayList<AcuseAllMensajerosDTO>();
        dto = new AcuseAllMensajerosDTO();
        try {
            while (rs.next()) {
                dto = new AcuseAllMensajerosDTO();
                dto.setId(rs.getInt("id"));
                dto.setNombre_mensajero(rs.getString("nombre_mensajero"));
                dto.setLocalidad(rs.getString("localidad"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    //Method: Used to obtain a List from the MENSAJEROS_ACUSES table
    public final List<AcuseAllMensajerosDTO> getAllMensajeros() throws PersistenceException {
        return executeSelectStatement(_coreSelectMensajeros);
    }
    
    //Method: Used to obtain a List from the MENSAJEROS_ACUSES table filter by name
    public final List<AcuseAllMensajerosDTO> getMensajeroByName(final String name) throws PersistenceException {
        String sql=_coreSelectMensajeros+="and nombre_mensajero LIKE '<k>'";
        return executeSelectStatement(sql.replace("<k>", name));
    }
}
