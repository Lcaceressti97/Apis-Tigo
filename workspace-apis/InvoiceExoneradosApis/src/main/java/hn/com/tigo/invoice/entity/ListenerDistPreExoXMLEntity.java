package hn.com.tigo.invoice.entity;


import hn.com.tigo.invoice.dto.ListenerDistFileExoneradosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_DIST_FILE_EXONERADOS db INVOICE_CONFIG
 * Class ListenerDistPreEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistPreExoXMLEntity extends EntityBase<ListenerDistFileExoneradosDTO> {
    private final String _coreSelectXmlById;
    

    public ListenerDistPreExoXMLEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectXmlById="SELECT XML FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID=?";
    }
    
    @Override
    protected final ArrayList<ListenerDistFileExoneradosDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileExoneradosDTO dto;
        ArrayList<ListenerDistFileExoneradosDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileExoneradosDTO();
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /*geXmlById method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by id from LISTENER_DIST_FILE_EXONERADOS table */
   public final List<ListenerDistFileExoneradosDTO> geXmlById(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectXmlById,id);
    }
}
