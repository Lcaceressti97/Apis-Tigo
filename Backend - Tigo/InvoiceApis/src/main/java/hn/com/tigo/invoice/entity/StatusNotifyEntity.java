
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_NOTIFY_STATUS db INVOICE_CONFIG
 * Class StatusNotifyEntity.
 * 
 * @author HIGHTECH
 * @since 26/6/2020
 */
public class StatusNotifyEntity extends EntityBase<StatsNotifyStatusDTO> {
    private final String _coreSelect;

    public StatusNotifyEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT (SELECT COUNT(*) FROM LISTENER_DIST_FILE JOIN INVOICE_NOTIFY_STATUS ON(LISTENER_DIST_FILE.ID=INVOICE_NOTIFY_STATUS.ID) WHERE ID_PROCESS_FILE=?)AS TOTAL," +
"'['|| (SELECT  '['||LISTAGG('['||STATUS_EMAIL||','||COUNT(STATUS_EMAIL)||']',',')WITHIN GROUP (ORDER BY STATUS_EMAIL)||']' FROM LISTENER_DIST_FILE JOIN INVOICE_NOTIFY_STATUS ON(LISTENER_DIST_FILE.ID=INVOICE_NOTIFY_STATUS.ID)" +
"WHERE ID_PROCESS_FILE=? GROUP BY STATUS_EMAIL)||'," +
"'|| (SELECT '['||LISTAGG('['||COUNT(ERROR_EMAIL)||',\"'||ERROR_EMAIL||'\"]',',')WITHIN GROUP (ORDER BY ERROR_EMAIL)||']' FROM LISTENER_DIST_FILE JOIN INVOICE_NOTIFY_STATUS ON(LISTENER_DIST_FILE.ID=INVOICE_NOTIFY_STATUS.ID)" +
"WHERE ID_PROCESS_FILE=? AND ERROR_EMAIL IS NOT NULL GROUP BY ERROR_EMAIL)||']' AS EMAIL, " +
"'['|| (SELECT  '['||LISTAGG('['||STATUS_SMS||','||COUNT(STATUS_SMS)||']',',')WITHIN GROUP (ORDER BY STATUS_SMS)||']'FROM LISTENER_DIST_FILE JOIN INVOICE_NOTIFY_STATUS ON(LISTENER_DIST_FILE.ID=INVOICE_NOTIFY_STATUS.ID)" +
"WHERE ID_PROCESS_FILE=? GROUP BY STATUS_SMS)||'," +
"'|| (SELECT '['||LISTAGG('['||COUNT(ERROR_SMS)||',\"'||ERROR_SMS||'\"]',',')WITHIN GROUP (ORDER BY ERROR_SMS)||']' FROM LISTENER_DIST_FILE JOIN INVOICE_NOTIFY_STATUS ON(LISTENER_DIST_FILE.ID=INVOICE_NOTIFY_STATUS.ID)" +
"WHERE ID_PROCESS_FILE=? AND ERROR_SMS IS NOT NULL GROUP BY ERROR_SMS)||']' SMS, " +
"'['|| (SELECT  '['||LISTAGG('['||NOTIFY_PRINT||','||COUNT(NOTIFY_PRINT)||']',',')WITHIN GROUP (ORDER BY NOTIFY_PRINT)||']' FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY IN(0,2) AND ROUTE_ID IN('01','02','03') GROUP BY NOTIFY_PRINT)||'" +
",'|| (SELECT '['||LISTAGG('['||COUNT(NOTIFY_PRINT)||',\"'||ERROR_PRINT||'\",\"'||NOTIFY_PRINT||'\"]',',')WITHIN GROUP (ORDER BY ERROR_PRINT)||']' FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=? AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY IN(0,2) AND ROUTE_ID IN('01','02','03') GROUP BY ERROR_PRINT,NOTIFY_PRINT)||']' PRINT FROM DUAL" +
"";
    }

    @Override
    protected List<StatsNotifyStatusDTO> fillList(ResultSet rs) throws PersistenceException {
        StatsNotifyStatusDTO dto;
        ArrayList<StatsNotifyStatusDTO> lista = new ArrayList<StatsNotifyStatusDTO>();
        dto = new StatsNotifyStatusDTO();
        try {
            while (rs.next()) {
                dto = new StatsNotifyStatusDTO();
                dto.setTotal(rs.getLong("TOTAL"));
                dto.setEmail(rs.getString("EMAIL").replaceAll("(?U)\\p{Cntrl}|\\p{Gc=Cf}", ""));
                dto.setSms(rs.getString("SMS").replaceAll("(?U)\\p{Cntrl}|\\p{Gc=Cf}", ""));
                dto.setPrint(rs.getString("PRINT").replaceAll("(?U)\\p{Cntrl}|\\p{Gc=Cf}", ""));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /*getStatsNotifyStatusByCycle method: Used obtain a List of StatsNotifyStatusDTO by cycle on INVOICE_NOTIFY_STATUS table */
    public final List<StatsNotifyStatusDTO> getStatsNotifyStatusByCycle(final long cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect,cycle,cycle,cycle,cycle,cycle,cycle,cycle);
    }
}
