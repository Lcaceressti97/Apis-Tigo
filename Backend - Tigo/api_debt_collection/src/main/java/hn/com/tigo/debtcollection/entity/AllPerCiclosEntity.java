
package hn.com.tigo.debtcollection.entity;

import hn.com.tigo.debtcollection.dto.AllPerCiclosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AllPerCiclosEntity extends EntityBase<AllPerCiclosDTO> {

    private final String _coreSelectAllPerCiclos;

    public AllPerCiclosEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAllPerCiclos = "SELECT periodos,ciclos FROM V_PERIODOS_CICLOS";
    }

    @Override
    protected List<AllPerCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AllPerCiclosDTO dto;
        ArrayList<AllPerCiclosDTO> lista = new ArrayList<AllPerCiclosDTO>();
        dto = new AllPerCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AllPerCiclosDTO();
                dto.setResPeriodo(rs.getString("periodos"));
                dto.setResCiclos(rs.getString("ciclos"));

                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<AllPerCiclosDTO> getAllPerCiclos() throws PersistenceException {
        return executeSelectStatement(_coreSelectAllPerCiclos);
    }
}