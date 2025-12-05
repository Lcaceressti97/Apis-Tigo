package hn.com.tigo.balance.api.manager;

import java.util.HashMap;

import javax.sql.DataSource;

import hn.com.tigo.balance.api.entity.ParametersEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class QueryBalanceManager extends SessionBase {
	
	  public QueryBalanceManager(final DataSource dataSource) throws PersistenceException {
	        super(dataSource);
	    }

	  // get all config params from database
	    public HashMap<String, String> listAllParam() throws PersistenceException {
	        ParametersEntity entity = null;
	        try {
	            entity = new ParametersEntity(this);
	            HashMap<String, String> response = entity.listAllParam();
	            return response;
	        } catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
	        }
	    }
}
