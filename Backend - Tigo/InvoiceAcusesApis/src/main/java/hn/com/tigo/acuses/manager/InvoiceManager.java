package hn.com.tigo.acuses.manager;

import hn.com.tigo.acuses.dto.AcuseBycicloPerClienteDTO;
import hn.com.tigo.acuses.dto.AcuseAllMensajerosDTO;
import hn.com.tigo.acuses.dto.AcuseAllMotivosDTO;
import hn.com.tigo.acuses.dto.AcuseAllPerCiclosDTO;
import hn.com.tigo.acuses.dto.AcuseAllStatsDTO;
import hn.com.tigo.acuses.dto.AllstatsMensByPerCicloDTO;
import hn.com.tigo.acuses.dto.AcuseListDTO;
import hn.com.tigo.acuses.dto.AcuseRowDTO;
import hn.com.tigo.acuses.dto.AcuseLocalidadDTO;
import hn.com.tigo.acuses.dto.DeleteAcuseDTO;
import hn.com.tigo.acuses.entity.AcuseByCicloPerClienteEntity;
import hn.com.tigo.acuses.entity.AcuseListLocalidadesEntity;
import hn.com.tigo.acuses.entity.AcuseListMensajerosEntity;
import hn.com.tigo.acuses.entity.AcuseListMotivosEntity;
import hn.com.tigo.acuses.entity.AcuseStatsMensByPerCicloEntity;
import hn.com.tigo.acuses.entity.AllAcusesByPerCicloEntity;
import hn.com.tigo.acuses.entity.AllPerCiclosEntity;
import hn.com.tigo.acuses.entity.AllStatsAcusesEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.acuses.entity.AcusesParamEntity;
import hn.com.tigo.acuses.entity.RowAcusesListEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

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

    // Method it is used to obtain all rows of AcuseAllPerCiclosDTO
    public List<AcuseAllPerCiclosDTO> getAllPerCiclos() throws PersistenceException {
        AllPerCiclosEntity entity = null;
        try {
            entity = new AllPerCiclosEntity(this);
            List<AcuseAllPerCiclosDTO> response = entity.getAllPerCiclos();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get all mensajeros
    public List<AcuseAllMensajerosDTO> getAllMensajeros() throws PersistenceException {
        AcuseListMensajerosEntity entity = null;
        try {
            entity = new AcuseListMensajerosEntity(this);
            List<AcuseAllMensajerosDTO> response = entity.getAllMensajeros();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get all motivos
    public List<AcuseAllMotivosDTO> getAllMotivos() throws PersistenceException {
        AcuseListMotivosEntity entity = null;
        try {
            entity = new AcuseListMotivosEntity(this);
            List<AcuseAllMotivosDTO> response = entity.getAllMotivos();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get all stats acuses filtering by periodo and ciclo
    public List<AcuseAllStatsDTO> getAllStatsAcuses(final String periodo, final String ciclo) throws PersistenceException {
        AllStatsAcusesEntity entity = null;
        try {
            entity = new AllStatsAcusesEntity(this);
            List<AcuseAllStatsDTO> response = entity.getAllStatasAcuses(periodo, ciclo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // Method for get all localidades acuses filtering by status
    public List<AcuseLocalidadDTO> getAllLocalidadesAcuses(final String status) throws PersistenceException {
        AcuseListLocalidadesEntity entity = null;
        try {
            entity = new AcuseListLocalidadesEntity(this);
            List<AcuseLocalidadDTO> response = entity.getAllLocalidades(status);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // Obtain a List of AllstatsMensByPerCicloDTO filtering by periodo and ciclo
    public List<AllstatsMensByPerCicloDTO> getAllStatsMensajeros(final String periodo, final String ciclo) throws PersistenceException {
        AcuseStatsMensByPerCicloEntity entity = null;
        try {
            entity = new AcuseStatsMensByPerCicloEntity(this);
            List<AllstatsMensByPerCicloDTO> response = entity.getAllStatsMensajeros(periodo, ciclo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // Obtain a List or one row of AcuseListDTO filtering by periodo and ciclo
    public List<AcuseListDTO> getAcuses(final String periodo, final String ciclo, final String tipo) throws PersistenceException {
        AllAcusesByPerCicloEntity entity = null;
        try {
            entity = new AllAcusesByPerCicloEntity(this);
            List<AcuseListDTO> response;
            if ("all".equals(tipo)) {
                response = entity.getAllAcuses(periodo, ciclo);
            } else {
                response = entity.getRowAcuses(periodo, ciclo, tipo);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain all or one row of AcuseRowDTO filtering by periodo and ciclo
    public List<AcuseRowDTO> getAllRowAcuses(final String periodo, final String ciclo, final String tipo) throws PersistenceException {
        RowAcusesListEntity entity = null;
        try {
            entity = new RowAcusesListEntity(this);
            List<AcuseRowDTO> response;
            if ("all".equals(tipo)) {
                response = entity.getAllAcuses(periodo, ciclo);
            } else {
                response = entity.getRowAcuse(periodo, ciclo, tipo);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of AcuseBycicloPerClienteDTO filtering by periodo, ciclo, client and id
    public List<AcuseBycicloPerClienteDTO> getExisteCliente(final String periodo, final String ciclo, final String cliente, final String id) throws PersistenceException {
        AcuseByCicloPerClienteEntity entity = null;
        try {
            entity = new AcuseByCicloPerClienteEntity(this);
            List<AcuseBycicloPerClienteDTO> response = entity.getExisteCliente(periodo, ciclo, cliente, id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Insert one AcuseListDTO
    public void insertAcuseForm(final AcuseListDTO dto) throws PersistenceException {
        AcusesParamEntity entity = null;
        try {
            entity = new AcusesParamEntity(this);
            try {
              int idMensajero = Integer.parseInt(dto.getMensajeroFinal());
              dto.setIdMensajero(idMensajero);
              entity.insertAcuseForm(dto);
            } catch (NumberFormatException e) {
              dto.setIdMensajero(0);
              entity.insertAcuseFormOtroMensajero(dto);
            }
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    //Update one AcuseListDTO
    public void updateAcuseForm(final AcuseListDTO dto) throws PersistenceException {
        AcusesParamEntity entity = null;
        try {
            entity = new AcusesParamEntity(this);
            entity.updateAcuseForm(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Remove one AcuseListDTO
    public void deleteAcuseForm(final DeleteAcuseDTO dto) throws PersistenceException {
        AcusesParamEntity entity = null;
        try {
            entity = new AcusesParamEntity(this);
            entity.deleteAcuseForm(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Method for get a List of AcuseAllMensajerosDTO filtering by name
    public List<AcuseAllMensajerosDTO> getMensajeroByName(final String name) throws PersistenceException {
        AcuseListMensajerosEntity entity = null;
        try {
            entity = new AcuseListMensajerosEntity(this);
            List<AcuseAllMensajerosDTO> response = entity.getMensajeroByName(name);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }  
  
}
