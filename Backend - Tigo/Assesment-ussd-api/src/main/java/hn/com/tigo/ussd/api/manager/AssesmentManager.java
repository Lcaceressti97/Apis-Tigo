package hn.com.tigo.ussd.api.manager;

import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ussd.api.dto.ConfigAssesmentUssdDTO;
import hn.com.tigo.ussd.api.dto.LogActivationUssdDTO;
import hn.com.tigo.ussd.api.entity.ConfigAssesmentUssdEntity;
import hn.com.tigo.ussd.api.entity.LogActivationUssdEntity;

public class AssesmentManager extends SessionBase {

    public AssesmentManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public List<ConfigAssesmentUssdDTO> listAllConfig(long id) throws PersistenceException {
        ConfigAssesmentUssdEntity entity = null;
        try {
            entity = new ConfigAssesmentUssdEntity(this);
            List<ConfigAssesmentUssdDTO> response = entity.listAllParam(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<ConfigAssesmentUssdDTO> getConfigAssesmentUssdById(final long id) throws PersistenceException {
        ConfigAssesmentUssdEntity entity = null;
        try {
            entity = new ConfigAssesmentUssdEntity(this);
            List<ConfigAssesmentUssdDTO> response = entity.getConfigAssesmentUssdById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void saveConfigAssesmentUssd(final ConfigAssesmentUssdDTO dto) throws PersistenceException {
        ConfigAssesmentUssdEntity entity = null;
        try {
            entity = new ConfigAssesmentUssdEntity(this);
            entity.saveConfigAssesmentUssd(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void updateConfigAssesmentUssd(final ConfigAssesmentUssdDTO dto) throws PersistenceException {
        ConfigAssesmentUssdEntity entity = null;
        try {
            entity = new ConfigAssesmentUssdEntity(this);
            entity.updateConfigAssesmentUssd(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void saveLogUssd(final LogActivationUssdDTO dto) throws PersistenceException {
        LogActivationUssdEntity entity = null;
        try {
            entity = new LogActivationUssdEntity(this);
            entity.saveLogUssd(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
}
