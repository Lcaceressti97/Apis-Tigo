
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ReProcessHistoryDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReProcessHistoryEntity extends EntityBase<ReProcessHistoryDTO>{
    private final String _coreSelectHistory;

    public ReProcessHistoryEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectHistory = "SELECT ID,CYCLE, TYPE, STATUS FROM RE_PROCESS_HISTORY WHERE CYCLE=? AND TYPE=? AND STATUS=0";
        
    }

    @Override
    protected List<ReProcessHistoryDTO> fillList(ResultSet rs) throws PersistenceException {
        ReProcessHistoryDTO dto;
        ArrayList<ReProcessHistoryDTO> lista = new ArrayList<ReProcessHistoryDTO>();
        dto = new ReProcessHistoryDTO();
        try {
            while (rs.next()) {
                dto = new ReProcessHistoryDTO();
                dto.setId(rs.getLong("ID"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setType(rs.getString("TYPE"));
                dto.setStatus(rs.getString("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final ReProcessHistoryDTO getHistoryReProcess(final long cycle,final int type) throws PersistenceException {
        List<ReProcessHistoryDTO> tempDTO= executeSelectStatement(_coreSelectHistory, cycle,type);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
