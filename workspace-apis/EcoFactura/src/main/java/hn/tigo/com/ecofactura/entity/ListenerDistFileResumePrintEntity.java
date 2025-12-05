
package hn.tigo.com.ecofactura.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.ListenerDistFileResumePrintDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Kerim Fortin
 */
public class ListenerDistFileResumePrintEntity extends EntityBase<ListenerDistFileResumePrintDTO>{
    
    private String _coreSelect;
    
    private String _coreSelectGroups;

    public ListenerDistFileResumePrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT XML,CYCLE FROM LISTENER_DIST_FILE_RESUME JOIN LISTENER_PROCESS_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE)";
        
        _coreSelectGroups = "SELECT XML,CYCLE FROM LISTENER_DIST_FILE_RESUME JOIN LISTENER_PROCESS_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE)";

    }

    @Override
    protected final ArrayList<ListenerDistFileResumePrintDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileResumePrintDTO dto;
        ArrayList<ListenerDistFileResumePrintDTO> lista = new ArrayList<ListenerDistFileResumePrintDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileResumePrintDTO();
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final ListenerDistFileResumePrintDTO getDistFileResumeAcctAndCycle(final String cycle,final String acctCode) throws PersistenceException {
        String sql = _coreSelect + "  WHERE ACCTCODE=? AND CYCLE=?";
        List<ListenerDistFileResumePrintDTO> tempDTO = executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
