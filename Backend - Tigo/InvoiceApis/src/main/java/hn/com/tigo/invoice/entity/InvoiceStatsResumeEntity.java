package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceStats;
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
 * Class InvoiceStatsEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class InvoiceStatsResumeEntity extends EntityBase<InvoiceStats> {

    private final String _coreSelectStatsCycles;

    public InvoiceStatsResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStatsCycles = "SELECT translate (count(A.status) using nchar_cs) AS COUNT,translate(A.ERROR using nchar_cs)  AS ERROR,translate(A.status using nchar_cs) AS STATUS FROM listener_dist_file_resume A INNER JOIN LISTENER_PROCESS_FILE_RESUME B ON A.ID_PROCESS_FILE=B.ID WHERE B.ID=? AND ERROR NOT LIKE '%IDReference%' group by A.status, B.CYCLE,A.ERROR UNION ALL SELECT translate(count(*) using nchar_cs) AS COUNT ,translate('Error IDReference' using nchar_cs) AS ERROR,translate('-1' using nchar_cs) AS STATUS FROM listener_dist_file_resume A INNER JOIN LISTENER_PROCESS_FILE_RESUME B ON A.ID_PROCESS_FILE=B.ID WHERE B.ID=? AND A.STATUS=-1 AND ERROR LIKE '%IDReference%'";
    }

    @Override
    protected final ArrayList<InvoiceStats> fillList(ResultSet result) throws PersistenceException {
        InvoiceStats dto;
        ArrayList<InvoiceStats> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new InvoiceStats();
                dto.setCount(result.getLong("COUNT"));
                dto.setStrerror(result.getString("ERROR"));
                dto.setStatus(result.getString("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getStatsCycle method: Used to obtain the stats as List of InvoiceStats by bill cycle from LISTENER_DIST_FILE and LISTENER_PROCESS_FILE table */
    public final List<InvoiceStats> getStatsCycle(final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectStatsCycles, billCycle,billCycle);
    }

}
