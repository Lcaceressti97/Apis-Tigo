package hn.com.tigo.ocep.manager;


import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.LogProcessErrorDTO;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;
import hn.com.tigo.ocep.entity.LogProcessErrorEntity;
import hn.com.tigo.ocep.entity.LogProcessEventEntity;
import hn.com.tigo.ocep.entity.ParameterEntity;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see 
 * @since 12-17-2019 04:33:45 PM 2018
 */
public class OcepManager extends SessionBase {

	public OcepManager(final DataSource dataSource) throws PersistenceException {
		 super(dataSource);
	}
	
	public void insertLogProcessError(final LogProcessErrorDTO dto) throws PersistenceException {
		LogProcessErrorEntity entity = null;
		try {
			entity = new LogProcessErrorEntity(this);
			entity.insertLogProcessError(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertLogProcessEvent(final LogProcessEventDTO dto) throws PersistenceException {
		LogProcessEventEntity entity = null;
		try {
			entity = new LogProcessEventEntity(this);
			entity.insertLogProcessEvent(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
        
        public int changeStateAllAgents(final String state) throws PersistenceException {
		ParameterEntity entity = null;
                int response=100;
		try {
                    int value=0;
                    if("start".equalsIgnoreCase(state)){
                        value=1;
                    }else if("stop".equalsIgnoreCase(state)){
                        value=0;
                    }else{
                        value=100;
                    }
                    if(value!=100){
                        entity = new ParameterEntity(this);
                        response = entity.updateAllAgentesState(value);
                    }
                    return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
}
