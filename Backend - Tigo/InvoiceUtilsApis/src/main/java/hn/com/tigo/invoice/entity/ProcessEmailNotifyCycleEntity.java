
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ProcessEmailNotifyCycleDTO;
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
 * @author Maria Fernanda
 */
public class ProcessEmailNotifyCycleEntity extends EntityBase<ProcessEmailNotifyCycleDTO>{
    private final String _coreSelect;
    
    public ProcessEmailNotifyCycleEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect="SELECT (SELECT TYPE_INVOICE FROM PROCESS_EMAIL_NOTIFY WHERE ID=? AND TYPE_INVOICE=1 AND TRUNC(CREATED)=TRUNC(SYSDATE)) AS INVOICE,(SELECT TYPE_INVOICE FROM PROCESS_EMAIL_NOTIFY WHERE ID=? AND TYPE_INVOICE=2 AND TRUNC(CREATED)=TRUNC(SYSDATE)) AS NOTIFY FROM DUAL";
    }
    
    @Override
    protected List<ProcessEmailNotifyCycleDTO> fillList(ResultSet result) throws PersistenceException {
        ProcessEmailNotifyCycleDTO dto;
        ArrayList<ProcessEmailNotifyCycleDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ProcessEmailNotifyCycleDTO();
                if(result.getString("INVOICE")== null){
                    dto.setReportInvoice(false); 
                }else{
                    dto.setReportInvoice(true); 
                }
                if(result.getString("NOTIFY") == null){
                    dto.setReportNotify(false);
                }else{
                    dto.setReportNotify(true);
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final List<ProcessEmailNotifyCycleDTO> getInfoReportInvoice(final long idCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, idCycle,idCycle);
    }
    
}
