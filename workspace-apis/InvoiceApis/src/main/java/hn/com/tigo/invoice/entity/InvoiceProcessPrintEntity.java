package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceProcessPrintDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;
import java.util.UUID;

/**
 * Class InvoiceProcessPrintEntity. This class is linked to the
 * INVOICE_PROCESS_PRINT db INVOICE_CONFIG table
 *
 * @author Leonardo Vijil
 * @since 29/4/2021
 */
public class InvoiceProcessPrintEntity extends EntityBase<InvoiceProcessPrintDTO> {

    private final String _coreSelect;
    private final String _coreSelectById;

    private final String _coreSelectProcessCycleNormal;
    private final String _coreSelectProcessCycleNormalRe;
    private final String _coreSelectProcessCycleResum;
    private final String _coreSelectProcessCycleResumRe;
    private final String _coreSelectProcessCycleExoProcess;
    private final String _coreSelectProcessCycleExoProcessRe;

    private final String _coreupdateOldProcessCycle;
    private final String _coreupdateOldAllProcessCycle;
    private final String _coreSelectProcessGroup;
    private final String _coreSelectProcessClient;
    private final String _coreSelectProcessGroupClient;
    private final String _coreSelectProcessIndividual;
    private final String _coreInsert;
    private final String _coreUpdatePrintDistResume;
    private final String _coreUpdatePrintDistNormal;
    private final String _coreUpdatePrintDistExonerado;
    private final String _coreUpdateReportById;

    public InvoiceProcessPrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreSelect = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT";
        _coreSelectById = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE ID=?";
        _coreSelectProcessCycleNormal = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=IDPROCESS AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESC";

        _coreSelectProcessCycleNormalRe = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT_RE=1 AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESC";

        _coreSelectProcessCycleResum = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=IDPROCESS AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE_RESUME.STATUS=1) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESC";

        _coreSelectProcessCycleResumRe = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT_RE=1 AND LISTENER_DIST_FILE_RESUME.STATUS=1) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESCC";

        _coreSelectProcessCycleExoProcess = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE_EXONERADOS.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESC";

        _coreSelectProcessCycleExoProcessRe = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT_RE=1 AND LISTENER_DIST_FILE_EXONERADOS.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? ORDER BY CREATED DESC";

        _coreSelectProcessGroupClient = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT_GROUP WHERE ID=IDPROCESS AND STATUS=1) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? AND GROUP_NAME=? AND CLIENT=? <R> ORDER BY CREATED DESC";
        _coreSelectProcessGroup = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT_GROUP WHERE ID=IDPROCESS AND STATUS=1) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? AND GROUP_NAME=? <R> ORDER BY CREATED DESC";
        _coreSelectProcessClient = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM INVOICE_PROCESS_PRINT_GROUP WHERE ID=IDPROCESS AND STATUS=1) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? AND CLIENT=? <R> ORDER BY CREATED DESC";
        _coreSelectProcessIndividual = "SELECT ID,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,REPORT,OLDPROCESS,ROUTEID,COMPANY_CATEGORY,(SELECT COUNT(*) FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE=IDPROCESS  AND ROUTE_ID=ROUTEID AND NOTIFY_PRINT=1 AND LISTENER_DIST_FILE.STATUS=1 AND ACCOUNT_CATEGORY=COMPANY_CATEGORY) AS COUNT FROM INVOICE_PROCESS_PRINT WHERE IDPROCESS=? AND TYPE=? AND BILLTYPE=? <R> ORDER BY CREATED DESC";
        _coreInsert = "INSERT INTO INVOICE_PROCESS_PRINT (ID,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,GROUP_NAME,CLIENT,ROUTEID,COMPANY_CATEGORY) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";

        _coreupdateOldProcessCycle = "UPDATE INVOICE_PROCESS_PRINT SET OLDPROCESS=1 WHERE TYPE=? AND COMPANY_CATEGORY=? AND ROUTEID=? AND IDPROCESS=? AND REPROCESS=1";

        _coreupdateOldAllProcessCycle = "UPDATE INVOICE_PROCESS_PRINT SET OLDPROCESS=1 WHERE TYPE=? AND COMPANY_CATEGORY=? AND ROUTEID IN(KKK) AND IDPROCESS=? AND REPROCESS=1";

        _coreUpdatePrintDistResume = "UPDATE LISTENER_DIST_FILE_RESUME SET NOTIFY_PRINT_RE=0, ERROR_PRINT_RE=NULL,FILE_NAME_DTA_RE=NULL WHERE ID_PROCESS_FILE=?";
        _coreUpdatePrintDistNormal = "UPDATE LISTENER_DIST_FILE SET NOTIFY_PRINT_RE=0, ERROR_PRINT_RE=NULL,FILE_NAME_DTA_RE=NULL  WHERE ID_PROCESS_FILE=?";
        _coreUpdatePrintDistExonerado = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET NOTIFY_PRINT_RE=0, ERROR_PRINT_RE=NULL,FILE_NAME_DTA_RE=NULL WHERE ID_PROCESS_FILE=?";
        _coreUpdateReportById = "UPDATE INVOICE_PROCESS_PRINT SET REPORT=0 WHERE ID=?";
    }

    @Override
    protected final ArrayList<InvoiceProcessPrintDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceProcessPrintDTO dto;
        ArrayList<InvoiceProcessPrintDTO> lista = new ArrayList<InvoiceProcessPrintDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceProcessPrintDTO();
                dto.setId(result.getString("ID"));
                dto.setTypeProcess(result.getInt("TYPE"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setIdProcess(result.getLong("IDPROCESS"));
                dto.setBillType(result.getString("BILLTYPE"));
                dto.setCreatedBy(result.getString("CREATED_BY"));
                dto.setCreatedString(result.getString("CREATED"));
                dto.setReprocess(result.getLong("REPROCESS"));
                dto.setReport(result.getLong("REPORT"));
                dto.setOldProcess(result.getLong("OLDPROCESS"));
                dto.setRouteId(result.getString("ROUTEID"));
                dto.setCompanyCat(result.getString("COMPANY_CATEGORY"));
                dto.setCountDta(result.getLong("COUNT"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //Methods: Used to obtain one or more ArrayLists from the InvoiceProcessPrintDTO table
    public final InvoiceProcessPrintDTO selectInvoiceProcessPrintById(final long id) throws PersistenceException {
        String sql = _coreSelect + " where id=?";
        List<InvoiceProcessPrintDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<InvoiceProcessPrintDTO> getAllInvoiceProcessPrint() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }

    public final List<InvoiceProcessPrintDTO> getHistoryPrintById(final long idProcess, final long type, final long billType, final boolean reprocess) throws PersistenceException {
        String query = "";
        if (reprocess) {
            if (type == 1) {
                query = _coreSelectProcessCycleNormalRe;
            } else if (type == 2) {
                query = _coreSelectProcessCycleExoProcessRe;
            } else if (type == 3) {
                query = _coreSelectProcessCycleResumRe;
            }
        } else {
            if (type == 1) {
                query = _coreSelectProcessCycleNormal;
            } else if (type == 2) {
                query = _coreSelectProcessCycleExoProcess;
            } else if (type == 3) {
                query = _coreSelectProcessCycleResum;
            }
        }
        if (type <= 3) {
            return executeSelectStatement(query, idProcess, type);
        } else {
            return executeSelectStatement(query, idProcess, type, billType);
        }
    }

    public final List<InvoiceProcessPrintDTO> getHistoryPrintGroupClient(final long idProcess, final long type, final String client, final String group, final boolean reprocess) throws PersistenceException {
        String sql = _coreSelectProcessGroupClient.replace("<R>", "AND REPROCESS=0");
        if (reprocess) {
            sql = _coreSelectProcessGroupClient.replace("<R>", "AND REPROCESS=1");
        }
        return executeSelectStatement(sql, idProcess, type, group, client);
    }

    public final InvoiceProcessPrintDTO getHistoryPrintGroupID(final String id) throws PersistenceException {
        List<InvoiceProcessPrintDTO> tempDTO = executeSelectStatement(_coreSelectById,id);

        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }

    public final List<InvoiceProcessPrintDTO> getHistoryPrintGroup(final long idProcess, final long type, final long billType, final String client, final String group, final boolean reprocess) throws PersistenceException {
        String sql = _coreSelectProcessGroup.replace("<R>", "AND REPROCESS=0");
        if (reprocess) {
            sql = _coreSelectProcessGroup.replace("<R>", "AND REPROCESS=1");
        }
        return executeSelectStatement(sql, idProcess, type, group);
    }

    public final List<InvoiceProcessPrintDTO> getHistoryPrintClient(final long idProcess, final long type, final String client, final boolean reprocess) throws PersistenceException {
        String sql = _coreSelectProcessClient.replace("<R>", "AND REPROCESS=0");
        if (reprocess) {
            sql = _coreSelectProcessClient.replace("<R>", "AND REPROCESS=1");
        }
        return executeSelectStatement(sql, idProcess, type, client);
    }

    public final void saveInvoiceProcessPrint(final InvoiceProcessPrintDTO dto, final String routeID, final String company) throws PersistenceException {
        executeInsertStatement(_coreInsert, UUID.randomUUID().toString(), dto.getTypeProcess(), dto.getStatus(), dto.getIdProcess(), dto.getBillType(), dto.getCreatedBy(), dto.getReprocess(), dto.getGroupName(), dto.getClient(), routeID, company);
    }

    public final void UpdateInvoiceProcessPrintCycle(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreupdateOldProcessCycle, dto.getTypeProcess(), dto.getIdProcess(), dto.getCompanyCat(), dto.getRouteId());
    }

    public final void UpdateInvoiceProcessAllPrintCycle(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreupdateOldProcessCycle.replace("KKK", "'01','02','03'"), dto.getTypeProcess(), dto.getIdProcess(), dto.getCompanyCat(), dto.getRouteId());
    }

    public final void updateReprocessDistResume(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdatePrintDistResume, dto.getIdProcess());
    }

    public final void updateReprocessDistNormal(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdatePrintDistNormal, dto.getIdProcess());
    }

    public final void updateReprocessDistExo(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdatePrintDistExonerado, dto.getIdProcess());
    }
    
    public final void updateReportById(final String id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateReportById,id);
    }
    
}
