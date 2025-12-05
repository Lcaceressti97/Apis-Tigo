/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.tool.annotations.module;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.constants.LogEntity;
import java.util.HashMap;
import javax.sql.DataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author David Arnulfo Mejía Morales
 */

public class LogManager extends SessionBase {
    

    private static final Logger LOGGER = LoggerFactory.getLogger(LogManager.class);

    public LogManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public void insertLog(final LogEntity dto) throws PersistenceException {
        QueryLogEntity entity = null;
        try {
            entity = new QueryLogEntity(this);
            if(entity.insertLog(dto) == 1){
                LOGGER.info("Registros insertados en la tabla LOG_ANNOTATION correcta!");
            } else {
                LOGGER.info("No se pudo realizar el insert en la tabla LOG_ANNOTATION");
            }
        } catch (PersistenceException e) {
            LOGGER.error(e.getMessage(), e);
        }
    }
    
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
    
    public ConfigLogAnnotationDTO getStatusMethod(final String project, final String method) throws PersistenceException {
        ConfigLogAnnotationEntity entity = null;
        try {
            entity = new ConfigLogAnnotationEntity(this);
            ConfigLogAnnotationDTO response = entity.getStatusMethod(project, method);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}
