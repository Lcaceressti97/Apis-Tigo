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

public class StatsClientGroupsEntity extends EntityBase<AllPerCiclosDTO> {

    private final String _coreSelect;
    
    private final String _coreSelectClient;

    public StatsClientGroupsEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT\n" +
"(SELECT COUNT(*) FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=PP.IDPROCESS AND ACCTCODE =PP.CLIENT AND ACCOUNT_INFO_3=PP.GROUP_NAME) AS COUNT,(SELECT '['||LISTAGG('['||COUNT(*)||',\"'||STATUS||'\"]',',')WITHIN GROUP (ORDER BY STATUS)||']' FROM INVOICE_PROCESS_PRINT_GROUP WHERE IDPROCESS =PP.ID GROUP BY STATUS) AS ESTADISTICAS\n" +
"FROM INVOICE_PROCESS_PRINT PP WHERE PP.ID=?";
        
        _coreSelectClient = "SELECT\n" +
"(SELECT COUNT(*) FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=PP.IDPROCESS AND ACCTCODE =PP.CLIENT) AS COUNT,(SELECT '['||LISTAGG('['||COUNT(*)||',\"'||STATUS||'\"]',',')WITHIN GROUP (ORDER BY STATUS)||']' FROM INVOICE_PROCESS_PRINT_GROUP WHERE IDPROCESS =PP.ID GROUP BY STATUS) AS ESTADISTICAS\n" +
"FROM INVOICE_PROCESS_PRINT PP WHERE PP.ID=?";
    }

    @Override
    protected List<AllPerCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AllPerCiclosDTO dto;
        ArrayList<AllPerCiclosDTO> lista = new ArrayList<AllPerCiclosDTO>();
        dto = new AllPerCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AllPerCiclosDTO();
                dto.setCount(rs.getString("COUNT"));
                dto.setStatsCiclos(rs.getString("ESTADISTICAS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*getStatsCiclos method: Used obtain a List of AllPerCiclosDTO by cycle on V_PERIODOS_CICLOS table */
    public final List<AllPerCiclosDTO> getStatsClientGroups(final String idprocess) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idprocess);
    }
    
    public final List<AllPerCiclosDTO> getStatsClient(final String idprocess) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idprocess);
    }
}
