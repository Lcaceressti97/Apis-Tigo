package hn.com.tigo.invoice.manager;

import hn.com.tigo.core.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.core.invoice.entity.InvoiceLogProcessEntity;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.invoice.entity.ListenerDistFileParamEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileEntity;
import hn.com.tigo.invoice.entity.ParametersEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.HashMap;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see
 * @since 12-17-2019 04:33:45 PM 2018
 */
public class InvoiceManager extends SessionBase {

    public InvoiceManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }
        // save log for process invoice
        public void saveLog(final InvoiceLogProcessDTO dto) throws PersistenceException {
        InvoiceLogProcessEntity entity = null;
        try {
            entity = new InvoiceLogProcessEntity(this);
            entity.saveLog(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
        
    // get a ListenerDistFileParamDTO finded by id
    public ListenerDistFileParamDTO getListenerDistFileByIdProcessFile(final long idProcessFile) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            return entity.selectByIdProcessFile(idProcessFile);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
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
    
    // insert a listener proces file
    public Long insertListProcessFile(final ListenerProcessFileDTO dto) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.insertAutoMaticProcess(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void updateListenerProcessFile(final ListenerProcessFileDTO dto) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            entity.updateListenerProcessFile(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Save a listener process distribution file
    public void saveDist(final hn.com.tigo.core.invoice.dto.ListenerDistFileDTO dto) throws PersistenceException {
        hn.com.tigo.core.invoice.entity.ListenerDistFileEntity entity = null;
        try {
            entity = new hn.com.tigo.core.invoice.entity.ListenerDistFileEntity(this);
            entity.saveDist(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // get a List of ListenerProcessFileDTO filtering by status
    public List<ListenerProcessFileDTO> getListenerProcessFile(final String status) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.getListenerProcessFile(status);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<ListenerProcessFileDTO> getAllListenerProcessFile() throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.getAllListenerProcessFile();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}
