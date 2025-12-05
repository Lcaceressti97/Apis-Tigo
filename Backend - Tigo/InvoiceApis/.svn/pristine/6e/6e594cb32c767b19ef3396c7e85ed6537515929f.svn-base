package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables LISTENER_DIST_FILE, LISTENER_PROCESS_FILE db INVOICE_CONFIG
 * Class AllStatsEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class AllStatsEntity extends EntityBase<AllStatsDTO> {

    private final String _coreSelectAllStats;
    private final String _coreSelectLastStats;

    public AllStatsEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAllStats = "SELECT * FROM (SELECT CYCLE,ID,'' AS STATS FROM LISTENER_PROCESS_FILE WHERE AUTOMATIC_PROCESS=0 ORDER BY ID DESC) WHERE ROWNUM<51";
        _coreSelectLastStats = "SELECT * FROM (SELECT row_number() OVER (ORDER BY B.CREATED_DATE DESC) line_number,CYCLE,B.ID,(SELECT LISTAGG('[\"'||STATUS||'\",'||COUNT(STATUS)||']',',')WITHIN GROUP (ORDER BY ID_PROCESS_FILE) FROM listener_dist_file WHERE ID_PROCESS_FILE=B.ID group by STATUS,ID_PROCESS_FILE) AS STATS FROM listener_dist_file A INNER JOIN LISTENER_PROCESS_FILE B ON A.ID_PROCESS_FILE=B.ID WHERE AUTOMATIC_PROCESS=0 group by B.CYCLE,B.ID,B.CREATED_DATE) WHERE ROWNUM<6";
    }

    @Override
    protected List<AllStatsDTO> fillList(ResultSet rs) throws PersistenceException {
        AllStatsDTO dto;
        ArrayList<AllStatsDTO> lista = new ArrayList<AllStatsDTO>();
        dto = new AllStatsDTO();
        try {
            while (rs.next()) {
                dto = new AllStatsDTO();
                dto.setIdProcess(rs.getLong("ID"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setStats(rs.getString("STATS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    // getAllStats method: Used to obtain all records as List of AllStatsDTO from the LISTENER_DIST_FILE table
    public final List<AllStatsDTO> getAllStats() throws PersistenceException {
        return executeSelectStatement(_coreSelectAllStats);
    }
    // lastStatsCycles method: Used to obtain stats cycles List of AllStatsDTO from the LISTENER_DIST_FILE table
    public final List<AllStatsDTO> lastStatsCycles() throws PersistenceException {
        return executeSelectStatement(_coreSelectLastStats);
    }
}
