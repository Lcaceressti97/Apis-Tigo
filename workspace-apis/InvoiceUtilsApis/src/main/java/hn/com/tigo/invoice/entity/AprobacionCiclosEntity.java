package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AprobacionCiclosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * this class is linked to the table APROBACION_CICLOS db INVOICE_CONFIG
 * Class AprobacionCiclosEntity.
 * @author Kerim Fortin
 * @since 09/2/2022
 */
public class AprobacionCiclosEntity extends EntityBase<AprobacionCiclosDTO> {
    private final String _coreSelect;
    private final String _coreInsert;
    private final String _coreUpdate;
    
    public AprobacionCiclosEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT UUID, ID_PROCESS, CYCLE_TYPE, USER_REQUEST, TO_CHAR(DATE_REQUEST, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_REQUEST_STRING, COMMENT_REQUEST, USER_APPROVE,TO_CHAR(DATE_APPROVE, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_APPROVE_STRING, COMMENT_APPROVE, STATUS FROM APROBACION_CICLOS WHERE ID_PROCESS=? AND CYCLE_TYPE=? AND STATUS=0";
        _coreInsert="INSERT INTO APROBACION_CICLOS(UUID,ID_PROCESS,CYCLE_TYPE,USER_REQUEST,COMMENT_REQUEST) VALUES(?,?,?,?,?)";
        _coreUpdate="UPDATE APROBACION_CICLOS SET USER_APPROVE=?,COMMENT_APPROVE=?,STATUS=1,DATE_APPROVE=SYSDATE WHERE ID_PROCESS=? AND CYCLE_TYPE=?";
    }
    
    @Override
    protected List<AprobacionCiclosDTO> fillList(ResultSet rs) throws PersistenceException {
        AprobacionCiclosDTO dto;
        ArrayList<AprobacionCiclosDTO> lista = new ArrayList<AprobacionCiclosDTO>();
        dto = new AprobacionCiclosDTO();
        try {
            while (rs.next()) {
                dto = new AprobacionCiclosDTO();
                dto.setUuid(rs.getString("UUID"));                
                dto.setIdProcess(rs.getLong("ID_PROCESS"));
                dto.setCycleType(rs.getInt("CYCLE_TYPE"));
                dto.setUserRequest(rs.getString("USER_REQUEST"));
                dto.setDateRequestString(rs.getString("DATE_REQUEST_STRING"));
                dto.setCommentRequest(rs.getString("COMMENT_REQUEST"));
                dto.setUserApprove(rs.getString("USER_APPROVE"));
                dto.setDateApproveString(rs.getString("DATE_APPROVE_STRING"));
                dto.setCommentApprove(rs.getString("COMMENT_APPROVE"));
                dto.setStatus(rs.getInt("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final AprobacionCiclosDTO getSolicitudAprobacion(int idProcess,int typeCycle) throws PersistenceException {
        List<AprobacionCiclosDTO> aprobaciones = executeSelectStatement(_coreSelect, idProcess,typeCycle);
        return !aprobaciones.isEmpty() ? aprobaciones.get(0) : null;
    }
    
    public final void insertAprobacion(final String cycle , final String type, final String user, final String comment) throws PersistenceException{
        executeInsertStatement(_coreInsert, UUID.randomUUID().toString(),cycle, type,user,comment);
    }
    
    public final void upadteAprobacion(final String cycle , final String type, final String user, final String comment) throws PersistenceException{
        executeInsertStatement(_coreUpdate,user, comment,cycle,type);
    }
    
}
