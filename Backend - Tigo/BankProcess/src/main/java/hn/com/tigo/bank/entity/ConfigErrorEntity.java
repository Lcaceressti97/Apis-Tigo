package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.ConfigErrorDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConfigErrorEntity extends EntityBase<ConfigErrorDTO>{
    private final String _coreSelect;

    public ConfigErrorEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT id,idbank,code,description FROM config_error ";
    }
    
    @Override
    protected List<ConfigErrorDTO> fillList(ResultSet rs) throws PersistenceException {
        ConfigErrorDTO dto;
        ArrayList<ConfigErrorDTO> lista = new ArrayList<ConfigErrorDTO>();
        dto = new ConfigErrorDTO();
        try {
            while (rs.next()) {
                dto = new ConfigErrorDTO();
                dto.setId(rs.getLong("id"));
                dto.setIdBank(rs.getLong("idbank"));
                dto.setCode(rs.getString("code"));
                dto.setDescription(rs.getString("description"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final ConfigErrorDTO getConfigError(final long idBank, final String code) throws PersistenceException {
        String sql = _coreSelect + " where idbank = ? and code = ?";
        List<ConfigErrorDTO> tempDTO = executeSelectStatement(sql, idBank, code);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
