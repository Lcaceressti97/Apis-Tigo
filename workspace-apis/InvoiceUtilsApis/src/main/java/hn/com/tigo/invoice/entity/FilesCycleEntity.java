
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CyclesDTO;
import hn.com.tigo.invoice.dto.FilesCycleDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables LISTENER_DIST_FILE, LISTENER_PROCESS_FILE db INVOICE_CONFIG
 * Class FilesCycleEntity.
 * 
 * @author Kerim Fortin
 * @since 06/4/2022
 */

public class FilesCycleEntity extends EntityBase<FilesCycleDTO> {
    private final String _coreSelectNormalCust;
    private final String _coreSelectNormalPrim;
    private final String _coreSelectExoneradosCust;
    private final String _coreSelectExoneradosPrim;
    private final String _coreSelectResumenAcct;
    private final String _coreSelectResumenCust;
    private final String _coreSelectProformaAcct;
    private final String _coreSelectProformaCust;
    
    public FilesCycleEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectNormalCust = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND CUSTCODE=?";
        _coreSelectNormalPrim = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=?";
        _coreSelectExoneradosCust = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=? AND CUSTCODE=?";
        _coreSelectExoneradosPrim = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=? AND PRIMARYIDENTITY=?";
        _coreSelectResumenAcct = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND PROCESS_RESUME=1 AND ACCTCODE=?";
        _coreSelectResumenCust = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND PROCESS_RESUME=1 AND CUSTCODE=?";
        _coreSelectProformaAcct = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND PROCESS_RESUME=0 AND ACCTCODE=?";
        _coreSelectProformaCust = "SELECT ID,PRIMARYIDENTITY,FILE_NAME, CASE STATUS WHEN 1 THEN 'Success' WHEN -1 THEN 'Error' END AS STATUS,ERROR FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=? AND PROCESS_RESUME=0 AND CUSTCODE=?";
    }
    
    @Override
    protected final ArrayList<FilesCycleDTO> fillList(ResultSet result) throws PersistenceException {
        FilesCycleDTO dto;
        ArrayList<FilesCycleDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new FilesCycleDTO();
                dto.setId(result.getLong("ID"));
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
                dto.setPath(result.getString("FILE_NAME"));
                dto.setStatus(result.getString("STATUS"));
                dto.setError(result.getString("ERROR"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<FilesCycleDTO> getFilesCycle(final long idCycle,final String tCycle,final String tBusqueda,final String param) throws PersistenceException {
        String sql="";
        if("N".equalsIgnoreCase(tCycle)){
            if("custCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectNormalCust;
            }else if("primary".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectNormalPrim;
            }
        }else if("E".equalsIgnoreCase(tCycle)){
            if("custCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectExoneradosCust;
            }else if("primary".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectExoneradosPrim;
            }
        }else if("R".equalsIgnoreCase(tCycle)){
            if("custCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectResumenCust;
            }else if("acctCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectResumenAcct;
            }
        }else if("P".equalsIgnoreCase(tCycle)){
            if("custCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectProformaCust;
            }else if("acctCode".equalsIgnoreCase(tBusqueda)){
                sql=_coreSelectProformaAcct;
            }
        }
        return executeSelectStatement(sql,idCycle,param);
    }
}
