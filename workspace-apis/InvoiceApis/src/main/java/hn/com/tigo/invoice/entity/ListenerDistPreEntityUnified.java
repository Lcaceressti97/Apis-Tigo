package hn.com.tigo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.invoice.dto.ListenerDistPreDTOUnified;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ListenerDistPreEntityUnified extends EntityBase<ListenerDistPreDTOUnified> {
    private final String _coreSelectRowDistFileByCustCode;
    private final String _coreSelectRowDistFileByPrimary;
    private boolean xml=true;

    public ListenerDistPreEntityUnified(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectRowDistFileByCustCode = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML, ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND CUSTCODE=?";
        _coreSelectRowDistFileByPrimary = "SELECT ID,CUSTCODE,PRIMARYIDENTITY,SUBTOTAL,TOTAL,XML, ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=?";
    }
    
    @Override
    protected final ArrayList<ListenerDistPreDTOUnified> fillList(ResultSet result) throws PersistenceException {
    	ListenerDistPreDTOUnified dto;
        ArrayList<ListenerDistPreDTOUnified> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistPreDTOUnified();
                dto.setId(result.getLong("ID"));
                dto.setCustcode(result.getString("CUSTCODE"));
                dto.setPrimaryidentity(result.getString("PRIMARYIDENTITY"));                
                dto.setSubtotal(result.getString("SUBTOTAL"));                
                dto.setTotal(result.getString("TOTAL"));
                if(xml){
                    dto.setXml(result.getString("XML"));
                }
                dto.setInvoiceType("Normal");
                if(result.getString("ACCOUNT_INFO_5")!= null) {
                	if(result.getString("ACCOUNT_INFO_5").contains("Unificada")) {
                		dto.setInvoiceType("Unificada");
                	}
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getListenerDistFileByCustCode method: Used to obtain a LIST of ListenerDistPreDTO by customer code and ciclo from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTOUnified> getListenerDistFileByCustCode(final String ciclo,final String custcode) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectRowDistFileByCustCode,ciclo,custcode);
    }
    
    /*getListenerDistFileByPrimary method: Used to obtain a LIST of ListenerDistPreDTO by primary and ciclo from LISTENER_DIST_FILE table */
    public final List<ListenerDistPreDTOUnified> getListenerDistFileByPrimary(final String ciclo,final String primary) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectRowDistFileByPrimary, ciclo,primary);
    }
}
