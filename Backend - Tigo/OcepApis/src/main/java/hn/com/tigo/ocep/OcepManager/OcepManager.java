package hn.com.tigo.ocep.OcepManager;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;
import hn.com.tigo.ocep.entity.LogProcessEventEntity;
import java.util.List;
import javax.sql.DataSource;

public class OcepManager extends SessionBase {

    public OcepManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public List<LogProcessEventDTO> selectLogProcessEvent(final String idT) throws PersistenceException {
        LogProcessEventEntity entity = null;
        try {
            entity = new LogProcessEventEntity(this);
            List<LogProcessEventDTO> response = entity.selectLogProcessEvent(idT);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
}
