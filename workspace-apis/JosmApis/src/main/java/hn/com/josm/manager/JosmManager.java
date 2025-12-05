package hn.com.josm.manager;

import hn.com.josm.dto.GatewayLogDTO;
import hn.com.josm.dto.requestJosmModel;
import hn.com.josm.entity.BpmVersionEntity;
import hn.com.josm.entity.GatewayLog2Entity;
import hn.com.josm.entity.GatewayLogEntity;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Kerim Fortin
 * @version 1.0.0
 * @see
 * @since 16-2-2021
 */
public class JosmManager extends SessionBase {

    public JosmManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }
    
    public List<GatewayLogDTO> getGatewayLog(final requestJosmModel dto) throws PersistenceException {
        GatewayLogEntity entity = null;
        try {
            entity = new GatewayLogEntity(this);
            List<GatewayLogDTO> response=null;
            if("1".equalsIgnoreCase(String.valueOf(dto.getTypeBusqueda()))){
                response = entity.getlogGateway1(dto.getLogdate(),dto.getProductId(),dto.getSubsId(),dto.getOrderType());
            }else if("2".equalsIgnoreCase(String.valueOf(dto.getTypeBusqueda()))){
                response = entity.getlogGateway2(dto.getLogdate(),dto.getTransId());
            }else if("3".equalsIgnoreCase(String.valueOf(dto.getTypeBusqueda()))){
                response = entity.getlogGateway3(dto.getLogdate(),dto.getSubsId());
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<GatewayLogDTO> adicionalInfo(final requestJosmModel dto) throws PersistenceException {
        GatewayLog2Entity entity = null;
        try {
            entity = new GatewayLog2Entity(this);
            List<GatewayLogDTO> response=null;
             response = entity.getAditional(dto.getLogdate(),dto.getProductId(),dto.getSubsId(),dto.getOrderType());
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<GatewayLogDTO> adicionalInfo2(final requestJosmModel dto) throws PersistenceException {
        GatewayLog2Entity entity = null;
        try {
            entity = new GatewayLog2Entity(this);
            List<GatewayLogDTO> response=null;
             response = entity.getAditional2(dto.getLogdate(),dto.getTransId());
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<GatewayLogDTO> adicionalInfo3(final requestJosmModel dto) throws PersistenceException {
        GatewayLog2Entity entity = null;
        try {
            entity = new GatewayLog2Entity(this);
            List<GatewayLogDTO> response=null;
             response = entity.getAditional3(dto.getLogdate(),dto.getSubsId());
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int updateBpmnQa1(final int name,final String txt) throws PersistenceException, SQLException {
        BpmVersionEntity entity = null;
        try {
            entity = new BpmVersionEntity(this);
            return entity.updateBpm(name, txt,"JOSM");
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int updateBpmnQa2(final int name,final String txt) throws PersistenceException, SQLException {
        BpmVersionEntity entity = null;
        try {
            entity = new BpmVersionEntity(this);
            return entity.updateBpm(name, txt,"JOSM");
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int updateBpmnDev(final int name,final String txt) throws PersistenceException, SQLException {
        BpmVersionEntity entity = null;
        try {
            entity = new BpmVersionEntity(this);
            return entity.updateBpm(name, txt,"JOSM_DEV");
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
}
