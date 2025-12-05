
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.NotesRequestDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table NOTES_REQUEST db INVOICE_CONFIG
 * Class NotesRequestEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class NotesRequestEntity extends EntityBase<NotesRequestDTO>{
    private final String _coreSelectAll;
    private final String _coreInsert;
    public NotesRequestEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAll = "SELECT id,createdate,request,base64note FROM NOTES_REQUEST";
        _coreInsert ="INSERT INTO NOTES_REQUEST(id,request,base64note) VALUES(?,?,?)";
    }
    
    @Override
    protected List<NotesRequestDTO> fillList(ResultSet rs) throws PersistenceException {
        NotesRequestDTO dto;
        ArrayList<NotesRequestDTO> lista = new ArrayList<NotesRequestDTO>();
        dto = new NotesRequestDTO();
        try {
            while (rs.next()) {
                dto = new NotesRequestDTO();
                dto.setId(rs.getInt("id"));
                dto.setCreateDate(rs.getDate("createdate"));
                dto.setRequest(rs.getString("request"));
                dto.setBase64Note(rs.getString("base64note"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getAllNotesRequest method: Used to obtain all rows as List of NotesRequestDTO from NOTES_REQUEST table */
    public final List<NotesRequestDTO> getAllNotesRequest() throws PersistenceException {
        return executeSelectStatement(_coreSelectAll);
    }
    
    /*insertNotesRequest method: Used to insert an NotesRequestDTO on NOTES_REQUEST table */
    public final void insertNotesRequest(final NotesRequestDTO dto) throws PersistenceException {
        executeSelectStatement(_coreInsert,dto.getId(),dto.getRequest(),dto.getBase64Note());
    }
}
