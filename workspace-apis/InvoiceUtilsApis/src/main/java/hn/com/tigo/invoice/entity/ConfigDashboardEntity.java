
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ConfigDashboardDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ConfigDashboardEntity extends EntityBase<ConfigDashboardDTO> {

    private final String _coreSelect;

    public ConfigDashboardEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT VALUE FROM CONFIG_PARAMETERS WHERE NAME='JSON_CONFIG_DASHBOARD_APIS'";
    }

    @Override
    protected List<ConfigDashboardDTO> fillList(ResultSet rs) throws PersistenceException {
        ConfigDashboardDTO dto;
        ArrayList<ConfigDashboardDTO> lista = new ArrayList<ConfigDashboardDTO>();
        dto = new ConfigDashboardDTO();
        try {
            while (rs.next()) {
                dto = new ConfigDashboardDTO();
                dto.setConfig(rs.getString("VALUE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<ConfigDashboardDTO> getConfigDashboard() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
}