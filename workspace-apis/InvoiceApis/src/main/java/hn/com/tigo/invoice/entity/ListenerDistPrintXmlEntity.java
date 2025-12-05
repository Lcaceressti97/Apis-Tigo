package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerDistResumeXmlDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;


public class ListenerDistPrintXmlEntity  extends EntityBase<ListenerDistResumeXmlDTO> {

    private String _coreSelect;

    public ListenerDistPrintXmlEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT XML FROM LISTENER_DIST_FILE_RESUME WHERE ID=?";
    }

    @Override
    protected final ArrayList<ListenerDistResumeXmlDTO> fillList(ResultSet result) throws PersistenceException {
    	ListenerDistResumeXmlDTO dto;
        ArrayList<ListenerDistResumeXmlDTO> lista = new ArrayList<ListenerDistResumeXmlDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistResumeXmlDTO();
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ListenerDistResumeXmlDTO getListDistResumeXml(final long id) throws PersistenceException {
    	List<ListenerDistResumeXmlDTO> tempDTO= executeSelectStatement(_coreSelect, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
