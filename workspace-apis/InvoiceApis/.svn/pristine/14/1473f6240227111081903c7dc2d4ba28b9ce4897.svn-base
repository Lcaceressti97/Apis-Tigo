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
public class ListenerDistPreExoEntity extends EntityBase<ListenerDistFileExoneradosDTO> {
    private final String _coreSelectXmlById;
    private final String _coreSelectRowDistFileByCustCode;
    private final String _coreSelectRowDistFileByPrimary;
    private final String _coreSelectXmlCycleSubs;
    private final String _coreDeleteListExo;
    
    public ListenerDistPreExoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectXmlById="SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID=?";
        _coreSelectXmlCycleSubs="SELECT LISTENER_DIST_FILE.ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON (LISTENER_PROCESS_FILE_EXO.ID=LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE) WHERE LISTENER_PROCESS_FILE_EXO.CYCLE=? AND PRIMARYIDENTITY=? AND ROWNUM =1 ORDER BY LISTENER_PROCESS_FILE_EXO.CREATED_DATE DESC";
        _coreSelectRowDistFileByCustCode = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=? AND CUSTCODE=?";
        _coreSelectRowDistFileByPrimary = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=?";
        _coreDeleteListExo = "DELETE FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ?";
    }
    
    @Override
    protected final ArrayList<ListenerDistFileExoneradosDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileExoneradosDTO dto;
        ArrayList<ListenerDistFileExoneradosDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileExoneradosDTO();
                dto.setId(result.getLong("ID"));
                dto.setCustCode(result.getString("CUSTCODE"));
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));                
                dto.setSubTotal(result.getString("SUBTOTAL"));                
                dto.setTotal(result.getString("TOTAL"));
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /*getListenerDistFileByCustCode method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by customer code and ciclo from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> getListenerDistFileByCustCode(final String ciclo,final String custcode) throws PersistenceException {
        return executeSelectStatement(_coreSelectRowDistFileByCustCode,ciclo,custcode);
    }
    
    /*getListenerDistFileByPrimary method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by ciclo and primary from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> getListenerDistFileByPrimary(final String ciclo,final String primary) throws PersistenceException {
        return executeSelectStatement(_coreSelectRowDistFileByPrimary, ciclo,primary);
    }   
    
    /*geXmlByCycleSubs method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by ciclo and subscriber from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> geXmlByCycleSubs(final String ciclo,final String subs) throws PersistenceException {
        return executeSelectStatement(_coreSelectXmlCycleSubs,ciclo,subs);
    }
    
    /*geXmlById method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by id from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> geXmlById(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectXmlById,id);
    }
    
    public final void deleteDistFileExo(final long id) throws PersistenceException {
        executeUpdateStatement(_coreDeleteListExo, id);
    }
}
