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
 * Class StatsDistFilesEntity.
 * 
 * @author Kerim Fortin
 * @since 04/11/2021
 */

public class StatsDistFilesEntity extends EntityBase<AllPerCiclosDTO> {

    private final String _coreSelectStatsCiclos;

    public StatsDistFilesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStatsCiclos = "SELECT '['||(SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||LISTENER_DIST_FILE_RESUME.STATUS||'\\\"]',',')WITHIN GROUP (ORDER BY LISTENER_DIST_FILE_RESUME.STATUS)||']' AS r FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE = ? GROUP BY LISTENER_DIST_FILE_RESUME.STATUS)||','|| (SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_STATUS||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_STATUS)||']' AS r FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_RESUME.STATUS= 1 GROUP BY NOTIFY_STATUS)||']' AS r FROM DUAL";
        
    }

    @Override
    protected List<AllPerCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AllPerCiclosDTO dto;
        ArrayList<AllPerCiclosDTO> lista = new ArrayList<AllPerCiclosDTO>();
        dto = new AllPerCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AllPerCiclosDTO();
                dto.setStatsCiclos(rs.getString("r"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*getStatsCiclos method: Used obtain a List of AllPerCiclosDTO by cycle on V_PERIODOS_CICLOS table */
    public final List<AllPerCiclosDTO> getStatsCiclos(final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectStatsCiclos,cycle,cycle);
    }
}
