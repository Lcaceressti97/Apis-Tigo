package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the view V_PERIODOS_CICLOS db INVOICE_CONFIG
 * Class AllPerCiclosEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class StatsDistFilesEntity extends EntityBase<AllPerCiclosDTO> {

    private final String _coreSelectStatsCiclos;
    private final String _coreSelectStatsPrintCiclos;
    private final String _coreSelectStatsPrintCiclosReprocess;
    private final String _coreSelectStatsPrintResumen;
    private final String _coreSelectStatsPrintResumenReprocess;
    private final String _coreSelectStatsPrintExo;
    private final String _coreSelectStatsPrintExoReprocess;
    private final String _coreSelectStatsPrintResumeClient;
    private final String _coreSelectStatsPrintResumeClientReprocess;
    private final String _coreSelectStatsPrintResumeClientGroup;
    private final String _coreSelectStatsPrintResumeClientGroupReprocess;

    public StatsDistFilesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectStatsCiclos = "SELECT '['||(SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||LISTENER_DIST_FILE_EXONERADOS.STATUS||'\\\"]',',')WITHIN GROUP (ORDER BY LISTENER_DIST_FILE_EXONERADOS.STATUS)||']' AS r FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? GROUP BY LISTENER_DIST_FILE_EXONERADOS.STATUS)||','|| (SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_STATUS||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_STATUS)||']' AS r FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_EXONERADOS.STATUS= 1 GROUP BY NOTIFY_STATUS)||']' AS r FROM DUAL";
        
        _coreSelectStatsPrintCiclos = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' AS r FROM LISTENER_PROCESS_FILE JOIN LISTENER_DIST_FILE ON(LISTENER_PROCESS_FILE.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE.STATUS=1 KKK AND ACCOUNT_CATEGORY=? GROUP BY NOTIFY_PRINT";
        
        _coreSelectStatsPrintCiclosReprocess = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT_RE||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT_RE)||']' AS r FROM LISTENER_PROCESS_FILE JOIN LISTENER_DIST_FILE ON(LISTENER_PROCESS_FILE.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE.STATUS=1 KKK AND ACCOUNT_CATEGORY=? GROUP BY NOTIFY_PRINT_RE";
        
        _coreSelectStatsPrintResumen = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_RESUME.STATUS=1 KKK GROUP BY NOTIFY_PRINT";
        
        _coreSelectStatsPrintResumenReprocess = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT_RE||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT_RE)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_RESUME.STATUS=1 KKK GROUP BY NOTIFY_PRINT_RE";
        
        _coreSelectStatsPrintExo = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\\\\\"'||NOTIFY_PRINT||'\\\\\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' AS r FROM LISTENER_PROCESS_FILE_EXO JOIN LISTENER_DIST_FILE_EXONERADOS ON(LISTENER_PROCESS_FILE_EXO.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_EXONERADOS.STATUS=1 KKK AND ACCOUNT_CATEGORY=? GROUP BY NOTIFY_PRINT";
        
        _coreSelectStatsPrintExoReprocess = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\\\\\"'||NOTIFY_PRINT_RE||'\\\\\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT_RE)||']' AS r FROM LISTENER_PROCESS_FILE_EXO JOIN LISTENER_DIST_FILE_EXONERADOS ON(LISTENER_PROCESS_FILE_EXO.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND LISTENER_DIST_FILE_EXONERADOS.STATUS=1 KKK AND ACCOUNT_CATEGORY=? GROUP BY NOTIFY_PRINT_RE";
        
        
        _coreSelectStatsPrintResumeClient = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND ACCTCODE=? AND LISTENER_DIST_FILE_RESUME.STATUS=1 GROUP BY NOTIFY_PRINT";
        
        _coreSelectStatsPrintResumeClientReprocess = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT_RE||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT_RE)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND ACCTCODE=? AND LISTENER_DIST_FILE_RESUME.STATUS=1 GROUP BY NOTIFY_PRINT_RE";
        
        _coreSelectStatsPrintResumeClientGroup = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND ACCTCODE=? AND ACCOUNT_INFO_3=? AND LISTENER_DIST_FILE_RESUME.STATUS=1 GROUP BY NOTIFY_PRINT";
        
        _coreSelectStatsPrintResumeClientGroupReprocess = "SELECT '['||LISTAGG('['||COUNT(*)||',\\\"'||NOTIFY_PRINT_RE||'\\\"]',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT_RE)||']' AS r FROM LISTENER_PROCESS_FILE_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(LISTENER_PROCESS_FILE_RESUME.ID=ID_PROCESS_FILE) WHERE ID_PROCESS_FILE = ? AND ACCTCODE=? AND ACCOUNT_INFO_3=? AND LISTENER_DIST_FILE_RESUME.STATUS=1 GROUP BY NOTIFY_PRINT_RE";
    }

    @Override
    protected List<AllPerCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AllPerCiclosDTO dto;
        ArrayList<AllPerCiclosDTO> lista = new ArrayList<AllPerCiclosDTO>();
        dto = new AllPerCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AllPerCiclosDTO();
                dto.setStatsCiclos(rs.getString("r"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*getStatsCiclos method: Used obtain a List of AllPerCiclosDTO by cycle on V_PERIODOS_CICLOS table */
    public final List<AllPerCiclosDTO> getStatsCiclos(final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectStatsCiclos,cycle,cycle);
    }
    
    public final List<AllPerCiclosDTO> getStatsPrintCiclos(final String cycle,String routeId, final long company) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintCiclos.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintCiclos.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        
        return executeSelectStatement(sql,cycle,company);
    }
    public final List<AllPerCiclosDTO> getStatsPrintCiclosReProcess(final String cycle,String routeId, final long company) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintCiclosReprocess.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintCiclosReprocess.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        
        return executeSelectStatement(sql,cycle,company);
    }
    public final List<AllPerCiclosDTO> getStatsPrintResume(final String cycle,String routeId) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintResumen.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintResumen.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        return executeSelectStatement(sql,cycle);
    }
    public final List<AllPerCiclosDTO> getStatsPrintResumeReProcess(final String cycle,String routeId) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintResumenReprocess.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintResumenReprocess.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        return executeSelectStatement(sql,cycle);
    }
    public final List<AllPerCiclosDTO> getStatsPrintExo(final String cycle,String routeId, final long company) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintExo.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintExo.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        return executeSelectStatement(sql,cycle,company);
    }
    public final List<AllPerCiclosDTO> getStatsPrintExoReProcess(final String cycle,String routeId, final long company) throws PersistenceException {
        String sql="";
        if("all".equalsIgnoreCase(routeId)){
            routeId="'01','02','03'";
            sql=_coreSelectStatsPrintExoReprocess.replace("KKK","AND ROUTE_ID IN("+routeId+")");
        }else{
            sql=_coreSelectStatsPrintExoReprocess.replace("KKK","AND ROUTE_ID ="+routeId);
        }
        return executeSelectStatement(sql,cycle);
    }
    
    
    public final List<AllPerCiclosDTO> getStatsPrintResumeClientGroup(final String cycle, final String client, final String group, final boolean reprocess) throws PersistenceException {
        
        if(reprocess){
            return executeSelectStatement(_coreSelectStatsPrintResumeClientGroupReprocess,cycle,client,group);
        }else{
            return executeSelectStatement(_coreSelectStatsPrintResumeClientGroup,cycle,client,group);
        }
    }
    
     public final List<AllPerCiclosDTO> getStatsPrintResumeClient(final String cycle, final String client, final boolean reprocess) throws PersistenceException {
        if(reprocess){
            return executeSelectStatement(_coreSelectStatsPrintResumeClientReprocess,cycle,client);
        }else{
            return executeSelectStatement(_coreSelectStatsPrintResumeClient,cycle,client);
        }
    }
}
