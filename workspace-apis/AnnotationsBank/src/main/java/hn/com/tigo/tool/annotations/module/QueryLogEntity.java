/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.tool.annotations.module;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.tool.annotations.constants.LogEntity;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author David Arnulfo Mejía Morales
 */

public class QueryLogEntity extends EntityBase<LogEntity> {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(QueryLogEntity.class);
    
    private final String _coreInsert;

    public QueryLogEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO DA_LOG_ANNOTATION (DATASOURCE, START_DATE, END_DATE, REQUEST, RESPONSE, METHOD, API_METHOD, HTTP_RESPONSE_CODE, URI) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected List<LogEntity> fillList(ResultSet r) throws PersistenceException {
        LogEntity dto;
        ArrayList<LogEntity> lista = new ArrayList<LogEntity>();
        try {
            while (r.next()) {
                dto = new LogEntity();
                
                Clob request = r.getClob("REQUEST");
                Clob response = r.getClob("RESPONSE");
                
                dto.setDataSource(r.getString("DATASOURCE"));
                dto.setStartDate(r.getString("START_DATE"));
                dto.setEndDate(r.getString("END_DATE"));
                dto.setRequest(request.toString());
                dto.setResponse(response.toString());
                dto.setMethod(r.getString("METHOD"));
                dto.setApiMethod(r.getString("API_METHOD"));
                dto.setHttpResponseCode("HTTP_RESPONSE_CODE");
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public long insertLog(final LogEntity log) {

        int result = 0;
        Connection conx = null;

        try {
            conx = getConnection();
            PreparedStatement stmt = conx.prepareStatement(_coreInsert);
            stmt.setObject(1, log.getDataSource());
            stmt.setObject(2, log.getStartDate());
            stmt.setObject(3, log.getEndDate());
            stmt.setObject(4, log.getRequest());
            stmt.setObject(5, log.getResponse());
            stmt.setObject(6, log.getMethod());
            stmt.setObject(7, log.getApiMethod());
            stmt.setObject(8, log.getHttpResponseCode());
            stmt.setObject(9, log.getUri());
            result = stmt.executeUpdate();
            
        } catch (SQLException e) {
            LOGGER.error(e.getLocalizedMessage(), e);
            result = 0;
        } finally {
            try {
                if (conx != null && !conx.isClosed()) {
                    conx.commit();
                    conx.close();
                }
            } catch (SQLException e) {
                LOGGER.error(e.getLocalizedMessage(), e);
            }
        }
        return result;
    }
}
