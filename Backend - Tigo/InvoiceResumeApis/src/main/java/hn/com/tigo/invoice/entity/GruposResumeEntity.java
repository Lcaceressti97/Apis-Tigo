/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.GruposResumeDTO;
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
 * @author htc
 */
public class GruposResumeEntity extends EntityBase<GruposResumeDTO> {

    private final String _coreSelect;
    private final String _coreSelectCycleAndAcctCode;

    public GruposResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT DISTINCT ACCOUNT_INFO_1||' - '||ACCOUNT_INFO_3 AS ACCOUNT_INFO_3 FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND STATUS=1 AND ACCOUNT_INFO_3 IS NOT NULL";
        _coreSelectCycleAndAcctCode = "SELECT DISTINCT ACCOUNT_INFO_1||' - '||ACCOUNT_INFO_3 AS ACCOUNT_INFO_3 FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND ACCTCODE=? AND STATUS=1 AND ACCOUNT_INFO_3 IS NOT NULL";
    }

    @Override
    protected List<GruposResumeDTO> fillList(ResultSet rs) throws PersistenceException {
        GruposResumeDTO dto;
        ArrayList<GruposResumeDTO> lista = new ArrayList<GruposResumeDTO>();
        dto = new GruposResumeDTO();
        try {
            while (rs.next()) {
                dto = new GruposResumeDTO();
                dto.setNombreGrupo(rs.getString("ACCOUNT_INFO_3"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<GruposResumeDTO> getGruoupsByCycle(final String idProcess) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idProcess);
    }
    
    public final List<GruposResumeDTO> getGruoupsByCycleAndAcctCode(final String idProcess, final String acctCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectCycleAndAcctCode,idProcess,acctCode);
    }
}
