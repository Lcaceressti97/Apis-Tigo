/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileExoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG
 * Class ListenerProcessFileExoEntity.
 *
 * @author Laurent G. Caceres <mailto:laurent.caceres@baas.hn />
 * @since 01/03/2023
 */
public class ListenerProcessFileExoEntity extends EntityBase<ListenerProcessFileExoDTO> {

    private final String _coreUpdateStatusExo;

    public ListenerProcessFileExoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreUpdateStatusExo = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = 7 WHERE STATUS = 8 AND ID = ?";

    }

    @Override
    protected List<ListenerProcessFileExoDTO> fillList(ResultSet rs) throws PersistenceException {
        ListenerProcessFileExoDTO dto;
        ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
        dto = new ListenerProcessFileExoDTO();
        try {
            while (rs.next()) {
                dto = new ListenerProcessFileExoDTO();
                dto.setId(rs.getLong("ID"));
                dto.setDateInit(rs.getString("DATE_INIT"));
                dto.setDateEnd(rs.getString("DATE_END"));
                dto.setStatus(rs.getString("STATUS"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setRecurrent(rs.getLong("RECURRENT"));
                dto.setCompany(rs.getString("NAME_COMPANY"));
                dto.setAutomaticProcess(rs.getString("AUTOMATIC_PROCESS"));
                dto.setNameStatus(rs.getString("NAME_STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final void updateStatusExo(final UpdateProcessFileExoDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatusExo, dto.getId());
    }

}
