package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AcuseLocalidadDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is linked to the table LOCALIDADES_ACUSES db INVOICE_CONFIG
 * Class AcuseListLocalidadesEntity. 
 * @author Kerim Fortin
 * @since 11/2/2021
 */

public class AcuseListLocalidadesEntity extends EntityBase<AcuseLocalidadDTO> {

    private String _coreSelectLocalidades;

    public AcuseListLocalidadesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectLocalidades = "SELECT ID,LOCALIDAD FROM LOCALIDAD_ACUSES ";
    }

    @Override
    protected List<AcuseLocalidadDTO> fillList(ResultSet rs) throws PersistenceException {
        AcuseLocalidadDTO dto;
        ArrayList<AcuseLocalidadDTO> lista = new ArrayList<AcuseLocalidadDTO>();
        dto = new AcuseLocalidadDTO();
        try {
            while (rs.next()) {
                dto = new AcuseLocalidadDTO();
                dto.setId(rs.getInt("id"));
                dto.setLocalidad(rs.getString("LOCALIDAD"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    //getAllLocalidades method: Used to obtain one List from the LOCALIDADES_ACUSES table
    public final List<AcuseLocalidadDTO> getAllLocalidades(final String status) throws PersistenceException {
        String sql=_coreSelectLocalidades+="WHERE STATUS=?";
        return executeSelectStatement(sql,status);
    }
}
