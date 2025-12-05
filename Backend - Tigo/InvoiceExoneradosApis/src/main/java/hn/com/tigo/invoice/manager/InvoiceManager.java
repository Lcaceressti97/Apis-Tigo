package hn.com.tigo.invoice.manager;

/**
 * This class makes use of the DTO call that comes from the database.
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see
 * @since 12-17-2019 04:33:45 PM 2018
 */

import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileExoneradosDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.OceProcessDTO;
import hn.com.tigo.invoice.dto.OceProcessDetailDTO;
import hn.com.tigo.invoice.dto.UsersProcessOceDTO;
import hn.com.tigo.invoice.entity.ListenerDistPreEntity;
import hn.com.tigo.invoice.entity.ListenerDistPreExoEntity;
import hn.com.tigo.invoice.entity.ListenerDistPreExoXMLEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileExoEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileResumeEntity;
import hn.com.tigo.invoice.entity.OceProcessDetail2Entity;
import hn.com.tigo.invoice.entity.OceProcessDetailEntity;
import hn.com.tigo.invoice.entity.OceProcessEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.invoice.entity.ParametersEntity;
import hn.com.tigo.invoice.entity.StatsDistFilesEntity;
import hn.com.tigo.invoice.entity.UsersProcessOceEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.ArrayList;
import java.util.HashMap;

public class InvoiceManager extends SessionBase {

    public InvoiceManager(final DataSource dataSource) throws PersistenceException {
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

    // Save a listener process distribution file
    public List<ListenerDistPreDTO> ListenerDistFile(final String query,final String ciclo,final String param) throws PersistenceException {
        ListenerDistPreEntity entity = null;
        try {
            entity = new ListenerDistPreEntity(this);
            List<ListenerDistPreDTO> response = null;
            if ("custcode".equals(query)) {
                response = entity.getListenerDistFileByCustCode(ciclo,param);
            } 
            if ("primaryidentity".equals(query)) {
                response = entity.getListenerDistFileByPrimary(ciclo,param);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    //Get List of ListenerProcessFileExoDTO filtering by cycle
    public List<ListenerProcessFileExoDTO> existExo(final String cycle) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            return entity.existExo(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Obtain a List of ListenerProcessFileExoDTO
    public List<ListenerProcessFileExoDTO> ListenerProcessFileExo() throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            List<ListenerProcessFileExoDTO> response = entity.getListProcessFileExo();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Update a list of process file exonerado status
    public int updateListProcessFileExoStatus(final ListenerProcessFileExoDTO dto) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            return entity.updateProcessExoStatus(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Insert new Listener process file exonerado ciclo
    public void insertNewCicloExo(final ListenerProcessFileExoDTO dto) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            entity.saveProcess(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Used to obtain a List of ListenerDistFileExoneradosDTO by id
    public List<ListenerDistFileExoneradosDTO> selectExoById(final String id) throws PersistenceException {
        ListenerDistPreExoXMLEntity entity = null;
        try {
            entity = new ListenerDistPreExoXMLEntity(this);
            List<ListenerDistFileExoneradosDTO> response = entity.geXmlById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public ListenerProcessFileExoDTO getListProcessFileExoById(final long id) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            ListenerProcessFileExoDTO response = entity.getListProcessFileExoById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    //Obtain a List of ListenerDistFileExoneradosDTO filtering by ciclo and param 
    public List<ListenerDistFileExoneradosDTO> ListenerDistFileExo(final String query,final String ciclo,final String param) throws PersistenceException {
        ListenerDistPreExoEntity entity = null;
        try {
            entity = new ListenerDistPreExoEntity(this);
            List<ListenerDistFileExoneradosDTO> response = null;
            if ("custcode".equals(query)) {
                response = entity.getListenerDistFileByCustCode(ciclo,param);
            } 
            if ("primaryidentity".equals(query)) {
                response = entity.getListenerDistFileByPrimary(ciclo,param);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<AllPerCiclosDTO> getStatsCiclos(final String cycle) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = entity.getStatsCiclos(cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<AllPerCiclosDTO> getStatsPrintExo(final String cycle,final String reprocess,final String routeId,final long company) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if("0".equalsIgnoreCase(reprocess)){
                response = entity.getStatsPrintExo(cycle,routeId,company);
            }else if("1".equalsIgnoreCase(reprocess)){
                response = entity.getStatsPrintExoReProcess(cycle,routeId,company);    
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public void insertNewCicloResume(final ListenerProcessFileResumeDTO dto) throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            entity.insertNewCicloResume(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void setProcessOce(final OceProcessDTO dto) throws PersistenceException {
        OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            entity.setProcess(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void setProcessDetailOce(final OceProcessDetailDTO dto) throws PersistenceException {
        OceProcessDetailEntity entity = null;
        try {
            entity = new OceProcessDetailEntity(this);
            entity.setDetailOceProcess(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<OceProcessDTO> getProcessByCycle(final String cycle) throws PersistenceException {
    	OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            return entity.getProcessByCycle(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<OceProcessDTO> getLastProcessByCycle(final String cycle) throws PersistenceException {
    	OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            return entity.getProcessByCycle(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<OceProcessDetailDTO> getDetailOceProcessById(final String id) throws PersistenceException {
    	OceProcessDetailEntity entity = null;
        try {
            entity = new OceProcessDetailEntity(this);
            return entity.getDetailOceByIdProcess(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public ArrayList<String> getDetailOceProcessById2(final String id) throws PersistenceException {
    	OceProcessDetail2Entity entity = null;
        try {
            entity = new OceProcessDetail2Entity(this);
            return entity.getDetailOceByIdProcess(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    
    public List<OceProcessDTO> getCsvProcessById(final String id) throws PersistenceException {
    	OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            return entity.getCsvProcessById(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void updateStatusOceProcess(final OceProcessDTO dto) throws PersistenceException {
        OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            entity.updateStatusOceProcess(dto.getId());
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<OceProcessDTO> findFileNameOce(final String cycle,final String fileName) throws PersistenceException {
        OceProcessEntity entity = null;
        try {
            entity = new OceProcessEntity(this);
            return entity.findFileNameOce(cycle, fileName);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<UsersProcessOceDTO> getUserProcessOce(final String user) throws PersistenceException {
        UsersProcessOceEntity entity = null;
        try {
            entity = new UsersProcessOceEntity(this);
            return entity.getUserProcessOce(user);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}
