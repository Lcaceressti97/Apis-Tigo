/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListGroupFilesPrintDTO;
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
public class ListGroupFilesPrintEntity extends EntityBase<ListGroupFilesPrintDTO> {

    private String _coreSelect;
    private String _coreSelectAll;

    public ListGroupFilesPrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT COUNT(*) AS FILES,ACCOUNT_INFO_3,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT WHERE INVOICE_PROCESS_PRINT.GROUP_NAME=ACCOUNT_INFO_3 AND TYPE=6) AS PRINT_INVOICE FROM LISTENER_DIST_FILE_RESUME WHERE ACCOUNT_INFO_3='K' AND ID_PROCESS_FILE=? GROUP BY ACCOUNT_INFO_3";
        
        _coreSelectAll="SELECT COUNT(*) AS FILES,ACCOUNT_INFO_3,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT WHERE INVOICE_PROCESS_PRINT.GROUP_NAME=ACCOUNT_INFO_3 AND TYPE=6) AS PRINT_INVOICE FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND ACCOUNT_INFO_3 IS NOT NULL GROUP BY ACCOUNT_INFO_3 ";
    }

    @Override
    protected List<ListGroupFilesPrintDTO> fillList(ResultSet rs) throws PersistenceException {
        ListGroupFilesPrintDTO dto;
        ArrayList<ListGroupFilesPrintDTO> lista = new ArrayList<ListGroupFilesPrintDTO>();
        dto = new ListGroupFilesPrintDTO();
        try {
            while (rs.next()) {
                dto = new ListGroupFilesPrintDTO();
                dto.setCount(rs.getLong("FILES"));
                dto.setGroup(rs.getString("ACCOUNT_INFO_3"));
                dto.setPrintInvoice(rs.getLong("PRINT_INVOICE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<ListGroupFilesPrintDTO> getFilesByGroupName(final String idProcessFile,final String groupName) throws PersistenceException {
        return executeSelectStatement(_coreSelect.replace("K",groupName),idProcessFile);
    }
    
    public final List<ListGroupFilesPrintDTO> getAllFilesByIdProcess(final String idProcessFile) throws PersistenceException {
        return executeSelectStatement(_coreSelectAll,idProcessFile);
    }
}

