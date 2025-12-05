package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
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
 * Class CyclesStatsFtpEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class CyclesStatsFtpEntity extends EntityBase<CycleStatsFtpDTO> {
    private final String _coreSelectStats;
    
    public CyclesStatsFtpEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStats = "SELECT (SELECT '[['||LISTAGG(COUNT(MESSAGE))WITHIN GROUP (ORDER BY MESSAGE)||'],['||LISTAGG('\"'||MESSAGE||'\"') WITHIN GROUP (ORDER BY MESSAGE)||']]' FROM LISTENER_PROCESS_FILE JOIN LOG_INVOICE_PROCESS ON(LISTENER_PROCESS_FILE.ID=ID_INVOICE) WHERE LISTENER_PROCESS_FILE.ID=? AND LOG_INVOICE_PROCESS.STATUS=0 GROUP BY MESSAGE) AS ERRORES,(SELECT SUM(COUNT_FILES) FROM LISTENER_PROCESS_FILE WHERE LISTENER_PROCESS_FILE.ID=?) AS TOTAL_FILES,(SELECT COUNT(*) FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE LISTENER_PROCESS_FILE.ID=?) AS TOTALES FROM DUAL";
    }
    
    @Override
    protected final ArrayList<CycleStatsFtpDTO> fillList(ResultSet result) throws PersistenceException {
        CycleStatsFtpDTO dto;
        ArrayList<CycleStatsFtpDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new CycleStatsFtpDTO();
                dto.setCountTotalFiles(result.getLong("TOTAL_FILES"));
                dto.setCountErrores(result.getString("ERRORES"));
                dto.setCountSuccess(result.getLong("TOTALES"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    /*getStatsCycleftp method: it is used to obtain the status by cycle ftp, from the List CycleStatsFtpDTO 
    of the LISTENER_PROCESS_FILE table*/
    public final List<CycleStatsFtpDTO> getStatsCycleftp(final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectStats,cycle,cycle,cycle);
    }
}
