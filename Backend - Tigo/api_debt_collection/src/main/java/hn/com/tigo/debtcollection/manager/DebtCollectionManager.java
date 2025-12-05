
package hn.com.tigo.debtcollection.manager;

import hn.com.tigo.debtcollection.dto.AllPerCiclosDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogFilesDTO;
import hn.com.tigo.debtcollection.dto.ProcessLogsDTO;
import hn.com.tigo.debtcollection.dto.TotalDbLogDTO;
import hn.com.tigo.debtcollection.entity.AllPerCiclosEntity;
import hn.com.tigo.debtcollection.entity.ProcessLogEntity;
import hn.com.tigo.debtcollection.entity.ProcessLogFechasEntity;
import hn.com.tigo.debtcollection.entity.ProcessLogFilesEntity;
import hn.com.tigo.debtcollection.entity.TotalDbLogEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;
import javax.sql.DataSource;

public class DebtCollectionManager extends SessionBase {
    public DebtCollectionManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }
    
    public List<ProcessLogFilesDTO> getFileName(final long cycle) throws PersistenceException {
        ProcessLogFilesEntity entity = null;
        try {
            entity = new ProcessLogFilesEntity(this);
            List<ProcessLogFilesDTO> response = entity.getFileName(cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<ProcessLogsDTO> getByfileName(final String fileName) throws PersistenceException {
        ProcessLogFechasEntity entity = null;
        try {
            entity = new ProcessLogFechasEntity(this);
            List<ProcessLogsDTO> response = entity.getByfileName(fileName);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
     public List<ProcessLogsDTO> getRangos(final String fecha1,final String fecha2,final long limit1,final long limit2) throws PersistenceException {
        ProcessLogFechasEntity entity = null;
        try {
            entity = new ProcessLogFechasEntity(this);
            List<ProcessLogsDTO> response = entity.getRangos(fecha1,fecha2,limit1,limit2);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
     
    public List<ProcessLogsDTO> getCycleSubs(final long cycle,final String subs) throws PersistenceException {
        ProcessLogFechasEntity entity = null;
        try {
            entity = new ProcessLogFechasEntity(this);
            List<ProcessLogsDTO> response = entity.getCycleSubs(cycle,subs);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<AllPerCiclosDTO> getAllPerCiclos() throws PersistenceException {
        AllPerCiclosEntity entity = null;
        try {
            entity = new AllPerCiclosEntity(this);
            List<AllPerCiclosDTO> response = entity.getAllPerCiclos();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<TotalDbLogDTO> getTDb(final String fecha1,final String fecha2) throws PersistenceException {
        TotalDbLogEntity entity = null;
        try {
            entity = new TotalDbLogEntity(this);
            List<TotalDbLogDTO> response = entity.getTDb(fecha1,fecha2);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
}
