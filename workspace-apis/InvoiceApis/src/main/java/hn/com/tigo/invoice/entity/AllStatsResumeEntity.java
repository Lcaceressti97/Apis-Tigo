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

public class AllStatsResumeEntity extends EntityBase<AllStatsDTO> {

    private final String _coreSelectAllStats;
    private final String _coreSelectLastStats;

    public AllStatsResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAllStats = "SELECT CYCLE,B.ID,'' AS STATS FROM listener_dist_file_resume A INNER JOIN LISTENER_PROCESS_FILE_RESUME B ON A.ID_PROCESS_FILE=B.ID group by B.CYCLE,B.ID";
        _coreSelectLastStats = "SELECT * FROM (SELECT CYCLE,B.ID,(SELECT LISTAGG('[\"'||STATUS||'\",'||COUNT(STATUS)||']',',')WITHIN GROUP (ORDER BY ID_PROCESS_FILE) FROM listener_dist_file_resume WHERE ID_PROCESS_FILE=B.ID group by STATUS,ID_PROCESS_FILE) AS STATS FROM listener_dist_file_resume A INNER JOIN LISTENER_PROCESS_FILE_RESUME B ON A.ID_PROCESS_FILE=B.ID group by B.CYCLE,B.ID) WHERE ROWNUM<6";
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
    /*getAllStats method: Used to obtain all rows as List of AllStatsDTO from the LISTENER_DIST_FILE_RESUME table*/
    public final List<AllStatsDTO> getAllStats() throws PersistenceException {
        return executeSelectStatement(_coreSelectAllStats);
    }
    /*lastStatsResumeCycles method: Used to obtain last status of the resume cycles List AllStatsDTO 
    from the LISTENER_DIST_FILE_RESUME table*/
    public final List<AllStatsDTO> lastStatsResumeCycles() throws PersistenceException {
        return executeSelectStatement(_coreSelectLastStats);
    }
}
