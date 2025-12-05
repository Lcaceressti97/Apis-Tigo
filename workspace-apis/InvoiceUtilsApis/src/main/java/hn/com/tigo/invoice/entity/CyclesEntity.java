/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CyclesDTO;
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
 * Class CyclesEntity.
 * 
 * @author Kerim Fortin
 * @since 06/4/2022
 */

public class CyclesEntity extends EntityBase<CyclesDTO> {
    private final String _coreSelectNormal;
    private final String _coreSelectExonerados;
    private final String _coreSelectResumen;
    private final String _coreSelectProforma;
    
    public CyclesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectNormal = "SELECT * FROM(SELECT ID,CYCLE FROM LISTENER_PROCESS_FILE WHERE AUTOMATIC_PROCESS=0 AND STATUS>2 ORDER BY CREATED_DATE DESC) WHERE ROWNUM<51";
        _coreSelectExonerados = "SELECT * FROM(SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE AUTOMATIC_PROCESS=1 ORDER BY CREATED_DATE DESC) WHERE ROWNUM<51";
        _coreSelectResumen = "SELECT * FROM(SELECT * FROM LISTENER_PROCESS_FILE_RESUME WHERE PROCESS_RESUME=1 ORDER BY CREATED_DATE DESC) WHERE ROWNUM<51";
        _coreSelectProforma = "SELECT * FROM(SELECT * FROM LISTENER_PROCESS_FILE_RESUME WHERE PROCESS_RESUME=0 ORDER BY CREATED_DATE DESC) WHERE ROWNUM<51";
    }
    
    @Override
    protected final ArrayList<CyclesDTO> fillList(ResultSet result) throws PersistenceException {
        CyclesDTO dto;
        ArrayList<CyclesDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new CyclesDTO();
                dto.setId(result.getLong("ID"));
                dto.setCycle(result.getString("CYCLE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<CyclesDTO> getCycles(final String tCycle) throws PersistenceException {
        String sql="";
        if("N".equalsIgnoreCase(tCycle)){
            sql = _coreSelectNormal;
        }else if("E".equalsIgnoreCase(tCycle)){
            sql = _coreSelectExonerados;
        }else if("R".equalsIgnoreCase(tCycle)){
            sql = _coreSelectResumen;
        }else if("P".equalsIgnoreCase(tCycle)){
            sql = _coreSelectProforma;
        }
        return executeSelectStatement(sql);
    }
}
