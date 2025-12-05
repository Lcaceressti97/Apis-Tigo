package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.OceProcessDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OceProcessDetailEntity extends EntityBase<OceProcessDetailDTO> {

    private final String _coreSelect;
    private final String _coreUpdate;
    private final String _coreInsert;

    public OceProcessDetailEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID,ERROR,ID_OCE_PROCESS,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,STATUS,PRIMARYIDENTITY,ACCTCODE,ACCOUNT_INFO1 FROM OCE_PROCESS_DETAIL WHERE ID_OCE_PROCESS=?";
        _coreUpdate = "UPDATE OCE_PROCESS_DETAIL SET STATUS=?,ERROR=? WHERE ID=?";
        _coreInsert = "INSERT INTO OCE_PROCESS_DETAIL(ID_OCE_PROCESS,PRIMARYIDENTITY,ACCTCODE,ACCOUNT_INFO1) VALUES(?,?,?,?)";
    }

    @Override
    protected List<OceProcessDetailDTO> fillList(ResultSet rs) throws PersistenceException {
        OceProcessDetailDTO dto;
        ArrayList<OceProcessDetailDTO> lista = new ArrayList<OceProcessDetailDTO>();
        dto = new OceProcessDetailDTO();
        try {
            while (rs.next()) {
                dto = new OceProcessDetailDTO();
                dto.setId(rs.getLong("ID"));
                dto.setIdOcepProcess(rs.getString("ID_OCE_PROCESS"));
                dto.setCreated(rs.getString("CREATED"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setPrimaryIdentity(rs.getString("PRIMARYIDENTITY"));
                dto.setAcctCode(rs.getString("ACCTCODE"));
                dto.setAccountInfo1(rs.getString("ACCOUNT_INFO1"));
                dto.setError(rs.getString("ERROR"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<OceProcessDetailDTO> getDetailOceByIdProcess(final String idProcess) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idProcess);
    }
    
    public final void setDetailOceProcess(final OceProcessDetailDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert,dto.getIdOcepProcess(),dto.getPrimaryIdentity(),dto.getAcctCode(),dto.getAccountInfo1());
    }
    
    public final void updateDetailOceProcess(final OceProcessDetailDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdate,dto.getStatus(),dto.getError(),dto.getId());
    }
}
