package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerProcessFileErrorDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class ListenerProcessFileErrorEntity.
 * @author Kerim Fortin
 * @since 14/12/2021
 */

public class ListenerProcessFileErrorEntity extends EntityBase<ListenerProcessFileErrorDTO> {

    private final String _coreSelectNormal;
    private final String _coreSelectExo;
    private final String _coreSelectResume;

    public ListenerProcessFileErrorEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectNormal = "SELECT ID_INVOICE, CREATED, MESSAGE,GET_CYCLE_LOG_PROCESS(ID_INVOICE) AS CYCLE,'Factura Normal' AS TYPE FROM LOG_INVOICE_PROCESS WHERE STATUS=1 AND SUBSTR(GET_CYCLE_LOG_PROCESS(ID_INVOICE),-2)!='94' AND ROWNUM<51 ORDER BY CREATED DESC";
        _coreSelectExo="SELECT ID_INVOICE, CREATED, MESSAGE,GET_CYCLE_LOG_PROCESS(ID_INVOICE) AS CYCLE,'Factura Exonerados' AS TYPE FROM LOG_INVOICE_PROCESS WHERE STATUS=1 AND SUBSTR(GET_CYCLE_LOG_PROCESS(ID_INVOICE),-2)='94' AND ROWNUM<51 ORDER BY CREATED DESC";
        _coreSelectResume="SELECT LOG_INVOICE_PROCESS_RESUME.ID_INVOICE, LOG_INVOICE_PROCESS_RESUME.CREATED, LOG_INVOICE_PROCESS_RESUME.MESSAGE,LISTENER_PROCESS_FILE_RESUME.CYCLE,(CASE LOG_INVOICE_PROCESS_RESUME.PROCESS_RESUME WHEN 1 THEN 'Factura Resumen' ELSE 'Factura Proforma' END) AS TYPE FROM LOG_INVOICE_PROCESS_RESUME JOIN LISTENER_PROCESS_FILE_RESUME ON(ID_INVOICE=LISTENER_PROCESS_FILE_RESUME.ID) WHERE LOG_INVOICE_PROCESS_RESUME.STATUS=1 AND ROWNUM<51 ORDER BY CREATED DESC";
    }

    @Override
    protected List<ListenerProcessFileErrorDTO> fillList(ResultSet rs) throws PersistenceException {
        ListenerProcessFileErrorDTO dto;
        ArrayList<ListenerProcessFileErrorDTO> lista = new ArrayList<ListenerProcessFileErrorDTO>();
        dto = new ListenerProcessFileErrorDTO();
        try {
            while (rs.next()) {
                dto = new ListenerProcessFileErrorDTO();
                dto.setCreatedString(rs.getString("CREATED"));
                dto.setIdProcess(rs.getLong("ID_INVOICE"));
                dto.setType(rs.getString("TYPE"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setError(rs.getString("MESSAGE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    public final List<ListenerProcessFileErrorDTO> listenerProcessFileError(final String type) throws PersistenceException {
        String sql="";
        if("normal".equalsIgnoreCase(type)){
            sql=_coreSelectNormal;
        }if("resumenProforma".equalsIgnoreCase(type)){
            sql=_coreSelectResume;
        }if("exo".equalsIgnoreCase(type)){
            sql=_coreSelectExo;
        }
        return executeSelectStatement(sql);
    }
}
