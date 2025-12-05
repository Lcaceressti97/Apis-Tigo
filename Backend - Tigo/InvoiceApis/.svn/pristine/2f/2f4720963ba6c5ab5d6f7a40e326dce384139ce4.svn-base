/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class CyclesStatsFtpResumeEntity extends EntityBase<CycleStatsFtpDTO> {
    private final String _coreSelectStats;
    
    public CyclesStatsFtpResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStats = "SELECT (SELECT '[['||LISTAGG(COUNT(MESSAGE))WITHIN GROUP (ORDER BY MESSAGE)||'],['||LISTAGG('\"'||MESSAGE||'\"') WITHIN GROUP (ORDER BY MESSAGE)||']]' FROM LISTENER_PROCESS_FILE_RESUME JOIN LOG_INVOICE_PROCESS_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_INVOICE) WHERE LISTENER_PROCESS_FILE_RESUME.ID=? AND LOG_INVOICE_PROCESS_RESUME.STATUS=0 GROUP BY MESSAGE) AS ERRORES,(SELECT SUM(COUNT_FILES) FROM LISTENER_PROCESS_FILE_RESUME WHERE LISTENER_PROCESS_FILE_RESUME.ID=?) AS TOTAL_FILES,(SELECT COUNT(*) FROM LISTENER_DIST_FILE_RESUME JOIN LISTENER_PROCESS_FILE_RESUME ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_RESUME.ID) WHERE LISTENER_PROCESS_FILE_RESUME.ID=?) AS TOTALES FROM DUAL";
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

    /*getStatsCycleftp method: Used to obtain all stats as List of CycleStatsFtpDTO from the LISTENER_PROCESS_FILE_RESUME table filter by cycle*/
    public final List<CycleStatsFtpDTO> getStatsCycleftp(final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectStats,cycle,cycle,cycle);
    }
}
