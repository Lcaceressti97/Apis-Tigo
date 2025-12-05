package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.ConfigCycleDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConfigCycleEntity extends EntityBase<ConfigCycleDTO> {
    private final String _coreSelect;
    
    public ConfigCycleEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT CURRENT_CYCLE_AS400,BILL_CYCLE_TYPE,CODE_CYCLE_BAC,DAY_INIT_CYCLE,DAY_END_CYCLE,BU,FORMAT_BILLING_CYCLE FROM CONFIG_CYCLE";
    }
    
     @Override
     protected final ArrayList<ConfigCycleDTO> fillList(ResultSet result) throws PersistenceException {
        ConfigCycleDTO dto;
        ArrayList<ConfigCycleDTO> lista = new ArrayList<ConfigCycleDTO>();
        try {
            while (result.next()) {
                dto = new ConfigCycleDTO();
                dto.setCurrentCycleAs400(result.getString("CURRENT_CYCLE_AS400"));
                dto.setBillCycleType(result.getString("BILL_CYCLE_TYPE"));
                dto.setCodeCycleBac(result.getString("CODE_CYCLE_BAC"));
                dto.setDayInitCycle(result.getLong("DAY_INIT_CYCLE"));
                dto.setDayEndCycle(result.getLong("DAY_END_CYCLE"));                
                dto.setBu(result.getString("BU"));
                dto.setFormatBillingCycle(result.getString("FORMAT_BILLING_CYCLE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
     
     public final ConfigCycleDTO getAllCyclesConfig(final String id) throws PersistenceException {
        String sql = _coreSelect + " where BILL_CYCLE_TYPE=?";
	List<ConfigCycleDTO> tempDTO= executeSelectStatement(sql, id);
	return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
}
