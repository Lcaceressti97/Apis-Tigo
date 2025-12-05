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
    private final String _coreSelectRowDistFileByCustCode;
    private final String _coreSelectRowDistFileByPrimary;

    public ListenerDistPreExoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectRowDistFileByCustCode = "SELECT LISTENER_DIST_FILE_EXONERADOS.ID,'Tigo Movil' AS COMPANY,CYCLE,TO_CHAR(LISTENER_PROCESS_FILE_EXO.CREATED_DATE, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED_DATE,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,INVOICEID,LISTENER_DIST_FILE_EXONERADOS.STATUS,ID_PROCESS_FILE FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) ";
        _coreSelectRowDistFileByPrimary = "SELECT LISTENER_DIST_FILE_EXONERADOS.ID,'Tigo Movil' AS COMPANY,CYCLE,TO_CHAR(LISTENER_PROCESS_FILE_EXO.CREATED_DATE, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED_DATE,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,INVOICEID,LISTENER_DIST_FILE_EXONERADOS.STATUS,ID_PROCESS_FILE FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) ";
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
                dto.setInvoiceId(result.getString("INVOICEID"));
                dto.setCreatedString(result.getString("CREATED_DATE"));
                dto.setCiclo(result.getString("CYCLE"));
                dto.setCompany(result.getString("COMPANY"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /*getListenerDistFileByCustCode method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by customer code and ciclo from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> getListenerDistFileByCustCode(final String ciclo,final String custcode) throws PersistenceException {
        if("all".equalsIgnoreCase(ciclo) ){
            String sql=_coreSelectRowDistFileByCustCode+"WHERE CUSTCODE=? AND ROWNUM<51";
            return executeSelectStatement(sql,custcode);
        }else{
            String sql=_coreSelectRowDistFileByCustCode+"WHERE ID_PROCESS_FILE=? AND CUSTCODE=? AND ROWNUM<51";
            return executeSelectStatement(sql,ciclo,custcode);
        }
    }
    
    /*getListenerDistFileByPrimary method: Used to obtain a LIST of ListenerDistFileExoneradosDTO by ciclo and primary from LISTENER_DIST_FILE_EXONERADOS table */
    public final List<ListenerDistFileExoneradosDTO> getListenerDistFileByPrimary(final String ciclo,final String primary) throws PersistenceException {
        if("all".equalsIgnoreCase(ciclo) ){
            String sql=_coreSelectRowDistFileByPrimary+"WHERE PRIMARYIDENTITY=? AND ROWNUM<51";
            return executeSelectStatement(sql,primary);
        }else{
            String sql=_coreSelectRowDistFileByPrimary+"WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=? AND ROWNUM<51";
            return executeSelectStatement(sql,ciclo,primary);
        }
    }   
}
