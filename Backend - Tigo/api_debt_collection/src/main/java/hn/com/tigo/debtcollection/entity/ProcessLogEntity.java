/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.debtcollection.entity;

import hn.com.tigo.debtcollection.dto.ProcessLogDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProcessLogEntity extends EntityBase<ProcessLogDTO> {
    private String _coreSelectFileName;
     
    public ProcessLogEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectFileName = "SELECT DISTINCT(filename) AS filename FROM PROCESS_LOG WHERE cycle=?";
    }
     
    @Override
    protected final ArrayList<ProcessLogDTO> fillList(ResultSet result) throws PersistenceException {
        ProcessLogDTO dto;
        ArrayList<ProcessLogDTO> lista = new ArrayList<ProcessLogDTO>();
        try {
            while (result.next()) {
                dto = new ProcessLogDTO();
                dto.setFileName(result.getString("filename"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    } 
    
    public final List<ProcessLogDTO> getFileName(final long cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectFileName, cycle);
    }
}
