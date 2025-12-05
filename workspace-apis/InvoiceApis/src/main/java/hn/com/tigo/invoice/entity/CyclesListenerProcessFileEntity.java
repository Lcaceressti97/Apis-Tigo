/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CyclesListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author laure
 */
public class CyclesListenerProcessFileEntity extends EntityBase<CyclesListenerProcessFileDTO> {

    private final String _coreSelectGetCycle;

    public CyclesListenerProcessFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreSelectGetCycle = "SELECT ID, CYCLE FROM LISTENER_PROCESS_FILE WHERE STATUS = 8 UNION ALL SELECT ID, CYCLE FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS = 8 ORDER BY CYCLE DESC";
    }

    @Override
    protected List<CyclesListenerProcessFileDTO> fillList(ResultSet rs) throws PersistenceException {
        CyclesListenerProcessFileDTO dto;
        ArrayList<CyclesListenerProcessFileDTO> lista = new ArrayList<CyclesListenerProcessFileDTO>();
        dto = new CyclesListenerProcessFileDTO();
        try {
            while (rs.next()) {
                dto = new CyclesListenerProcessFileDTO();
                dto.setId(rs.getLong("ID"));
                dto.setCycle(rs.getString("CYCLE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<CyclesListenerProcessFileDTO> getCycles() throws PersistenceException {
        return executeSelectStatement(_coreSelectGetCycle);
    }
}
