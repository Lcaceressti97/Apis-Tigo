package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the view V_PERIODOS_CICLOS db INVOICE_CONFIG
 * Class AllPerCiclosEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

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
    // getAllPerCiclos method: it is used to obtain all rows of AllPerCiclosDTO from the table V_PERIODOS_CICLOS
    public final List<AllPerCiclosDTO> getAllPerCiclos() throws PersistenceException {
        return executeSelectStatement(_coreSelectAllPerCiclos);
    }
}
