package hn.com.tigo.invoice.entity;


import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_DIST_FILE db INVOICE_CONFIG
 * Class ListenerDistPreEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistPreEntity extends EntityBase<ListenerDistPreDTO> {
    private final String _coreSelectXmlById;
    private final String _coreSelectRowDistFileByCustCode;
    private final String _coreSelectRowDistFileByPrimary;
    private final String _coreSelectXmlCycleSubs;
    private boolean xml=true;

    public ListenerDistPreEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectXmlById="SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE WHERE ID=?";
        _coreSelectXmlCycleSubs="SELECT LISTENER_DIST_FILE.ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON (LISTENER_PROCESS_FILE.ID=LISTENER_DIST_FILE.ID_PROCESS_FILE) WHERE LISTENER_PROCESS_FILE.CYCLE=? AND PRIMARYIDENTITY=? AND ROWNUM =1 ORDER BY LISTENER_PROCESS_FILE.CREATED_DATE DESC";
        _coreSelectRowDistFileByCustCode = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND CUSTCODE=?";
        _coreSelectRowDistFileByPrimary = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=?";
    }
    
    @Override
    protected final ArrayList<ListenerDistPreDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistPreDTO dto;
        ArrayList<ListenerDistPreDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistPreDTO();
                dto.setId(result.getLong("ID"));
                dto.setCustcode(result.getString("CUSTCODE"));
                dto.setPrimaryidentity(result.getString("PRIMARYIDENTITY"));                
                dto.setSubtotal(result.getString("SUBTOTAL"));                
                dto.setTotal(result.getString("TOTAL"));
                if(xml){
                    dto.setXml(result.getString("XML"));
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getListenerDistFileByCustCode method: Used to obtain a LIST of ListenerDistPreDTO by customer code and ciclo from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTO> getListenerDistFileByCustCode(final String ciclo,final String custcode) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectRowDistFileByCustCode,ciclo,custcode);
    }
    
    /*getListenerDistFileByPrimary method: Used to obtain a LIST of ListenerDistPreDTO by primary and ciclo from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTO> getListenerDistFileByPrimary(final String ciclo,final String primary) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectRowDistFileByPrimary, ciclo,primary);
    }
    
    /*geXmlByCycleSubs method: Used to obtain a LIST of ListenerDistPreDTO by subscriber and ciclo from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTO> geXmlByCycleSubs(final String ciclo,final String subs) throws PersistenceException {
        return executeSelectStatement(_coreSelectXmlCycleSubs,ciclo,subs);
    }
    
    /*geXmlById method: Used to obtain a LIST of ListenerDistPreDTO by id from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTO> geXmlById(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectXmlById,id);
    }
}
