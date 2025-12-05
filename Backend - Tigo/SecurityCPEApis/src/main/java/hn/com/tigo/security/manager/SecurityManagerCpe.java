package hn.com.tigo.security.manager;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.security.entity.SecurityAdaptersEntity;
import hn.com.tigo.securitycpe.dto.SecurityAdaptersDTO;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see
 * @since 31-07-2020
 */
public class SecurityManagerCpe extends SessionBase {

    public SecurityManagerCpe(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public SecurityAdaptersDTO getKeyDecrypt(final String adapter) throws PersistenceException {
        SecurityAdaptersEntity entity = null;
        try {
            entity = new SecurityAdaptersEntity(this);
            SecurityAdaptersDTO response = entity.getKeyDecrypt(adapter);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
}
