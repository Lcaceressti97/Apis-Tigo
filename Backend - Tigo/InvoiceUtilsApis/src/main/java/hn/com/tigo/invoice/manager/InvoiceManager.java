package hn.com.tigo.invoice.manager;

import hn.com.tigo.invoice.dto.AcuseAllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.invoice.dto.AprobacionCiclosDTO;
import hn.com.tigo.invoice.dto.AprobadoresCiclosDTO;
import hn.com.tigo.invoice.dto.ConfigDashboardDTO;
import hn.com.tigo.invoice.dto.CorreosAprobadoresDTO;
import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
import hn.com.tigo.invoice.dto.CyclesCompaniesDTO;
import hn.com.tigo.invoice.dto.CyclesDTO;
import hn.com.tigo.invoice.dto.FilesCycleDTO;
import hn.com.tigo.invoice.dto.GrafStatsCycleDTO;
import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.InvoiceNotifyStatusDTO;
import hn.com.tigo.invoice.dto.InvoiceNotifyStatusExoDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileErrorDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ProcessEmailNotifyCycleDTO;
import hn.com.tigo.invoice.dto.ProcessEmailNotifyDTO;
import hn.com.tigo.invoice.dto.ReProcessHistoryDTO;
import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UpdateNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UpdateNotifyStatusExoDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileExoDTO;
import hn.com.tigo.invoice.entity.AllPerCiclosEntity;
import hn.com.tigo.invoice.entity.AllStatsEntity;
import hn.com.tigo.invoice.entity.AprobacionCiclosEntity;
import hn.com.tigo.invoice.entity.AprobadoresCiclosEntity;
import hn.com.tigo.invoice.entity.ConfigDashboardEntity;
import hn.com.tigo.invoice.entity.CorreosAprobadoresEntity;
import hn.com.tigo.invoice.entity.CyclesCompaniesEntity;
import hn.com.tigo.invoice.entity.CyclesEntity;
import hn.com.tigo.invoice.entity.CyclesStatsFtpResumeEntity;
import hn.com.tigo.invoice.entity.FilesCycleEntity;
import hn.com.tigo.invoice.entity.GrafStatsCycleEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.invoice.entity.InvoiceListResumeEntity;
import hn.com.tigo.invoice.entity.InvoiceListResumeParamEntity;
import hn.com.tigo.invoice.entity.InvoiceNotifyStatusEntity;
import hn.com.tigo.invoice.entity.InvoiceNotifyStatusExoEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileParamEntity;
import hn.com.tigo.invoice.entity.ListenerDistPreEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileErrorEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileExoEntity;
import hn.com.tigo.invoice.entity.ParametersEntity;
import hn.com.tigo.invoice.entity.ProcessEmailNotifyCycleEntity;
import hn.com.tigo.invoice.entity.ProcessEmailNotifyEntity;
import hn.com.tigo.invoice.entity.ReProcessHistoryEntity;
import hn.com.tigo.invoice.entity.StatsDistFilesEntity;
import hn.com.tigo.invoice.entity.StatusNotifyEntity;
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

    // Obtain a base64 string of invoice finded by uuid
    public String getInvoiceB64Resume(final String uuid) throws PersistenceException {
        InvoiceListResumeEntity entity = null;
        try {
            entity = new InvoiceListResumeEntity(this);
            List<InvoiceList> response = entity.getInvoiceB64(uuid);
            if (response.isEmpty()) {
                return null;
            }
            return response.get(0).getInvoicebase64();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Obtain a List of InvoiceList filtering by customer code and type
    public List<InvoiceList> getInvoiceCustCodeResume(final int type, final String custCode) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustCode(type, custCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<ListenerDistPreDTO> geXmlByCycleSubs(final String ciclo, final String subs) throws PersistenceException {
        ListenerDistPreEntity entity = null;
        try {
            entity = new ListenerDistPreEntity(this);
            List<ListenerDistPreDTO> response = null;
            response = entity.geXmlByCycleSubs(ciclo, subs);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistPreDTO filtering by ciclo and subscriber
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

    // Obtain a List of InvoiceList resume filtering by type, subscriber and current
    public List<InvoiceList> getInvoiceResumeSubscriber(final int type, final String subscriber, final String current) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceSubscriber(type, subscriber, current);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of CyclesCompaniesDTO
    public List<CyclesCompaniesDTO> getCompanies() throws PersistenceException {
        CyclesCompaniesEntity entity = null;
        try {
            entity = new CyclesCompaniesEntity(this);
            List<CyclesCompaniesDTO> response = entity.getCompanies();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistPreDTO filtering by id
    public List<ListenerDistPreDTO> geXmlById(final String id) throws PersistenceException {
        ListenerDistPreEntity entity = null;
        try {
            entity = new ListenerDistPreEntity(this);
            List<ListenerDistPreDTO> response = null;
            response = entity.geXmlById(id);
            return response;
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

    // Obtain a List of CycleStatsFtpDTO filtering by cycle
    public List<CycleStatsFtpDTO> getStatsByCycleFtpResume(final String cycle) throws PersistenceException {
        CyclesStatsFtpResumeEntity entity = null;
        try {
            entity = new CyclesStatsFtpResumeEntity(this);
            List<CycleStatsFtpDTO> response = entity.getStatsCycleftp(cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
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

    // Method for get all stats
    public List<AllStatsDTO> getAllStats() throws PersistenceException {
        AllStatsEntity entity = null;
        try {
            entity = new AllStatsEntity(this);
            List<AllStatsDTO> response = entity.getAllStats();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void insertProcessEmailNotify(ProcessEmailNotifyDTO dto) throws PersistenceException {
        ProcessEmailNotifyEntity entity = null;
        try {
            entity = new ProcessEmailNotifyEntity(this);
            entity.insertProcessEmailNotify(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void reProcessCycle(final long id, int type, String user, String comment) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            entity.reProcessCycle(id, type, user, comment);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public ReProcessHistoryDTO getHistoryReProcess(final long cycle, final int type) throws PersistenceException {
        ReProcessHistoryEntity entity = null;
        try {
            entity = new ReProcessHistoryEntity(this);
            ReProcessHistoryDTO response = entity.getHistoryReProcess(cycle, type);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<GrafStatsCycleDTO> getGrafStatsCycle(final String idCycle) throws PersistenceException {
        GrafStatsCycleEntity entity = null;
        try {
            entity = new GrafStatsCycleEntity(this);
            List<GrafStatsCycleDTO> response = entity.getGrafStatsCycle(idCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Used to obtain a ListenerDistFileParamDTO by id
    public ListenerDistFileParamDTO selectById(final long id, final boolean isExo) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            ListenerDistFileParamDTO response = entity.selectById(id, isExo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerProcessFileDTO getCycleByIdProcess(final String idProcess) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            ListenerProcessFileDTO response = entity.getCycleByIdProcess(idProcess);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<StatsNotifyStatusDTO> getStatsNotifyStatusByCycle(long cycle) throws PersistenceException {
        StatusNotifyEntity entity = null;
        try {
            entity = new StatusNotifyEntity(this);
            List<StatsNotifyStatusDTO> response = entity.getStatsNotifyStatusByCycle(cycle);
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

    public List<ListenerProcessFileDTO> ListenerProcessFile(final String type) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            List<ListenerProcessFileDTO> response = entity.getAllListenerProcessFile(type);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<ListenerProcessFileErrorDTO> listenerProcessFileError(final String type) throws PersistenceException {
        ListenerProcessFileErrorEntity entity = null;
        try {
            entity = new ListenerProcessFileErrorEntity(this);
            List<ListenerProcessFileErrorDTO> response = entity.listenerProcessFileError(type);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public AprobacionCiclosDTO getSolicitudAprobacion(int idProcess, int typeCycle) throws PersistenceException {
        AprobacionCiclosEntity entity = null;
        try {
            entity = new AprobacionCiclosEntity(this);
            AprobacionCiclosDTO response = entity.getSolicitudAprobacion(idProcess, typeCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public AprobadoresCiclosDTO existAprobadorCiclo(final String user) throws PersistenceException {
        AprobadoresCiclosEntity entity = null;
        try {
            entity = new AprobadoresCiclosEntity(this);
            AprobadoresCiclosDTO response = entity.getAprobador(user);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void insertAprobacionCiclo(final String cycle, final String type, final String user, final String comment) throws PersistenceException {
        AprobacionCiclosEntity entity = null;
        try {
            entity = new AprobacionCiclosEntity(this);
            entity.insertAprobacion(cycle, type, user, comment);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void updateAprobacionCiclo(final String cycle, final String type, final String user, final String comment) throws PersistenceException {
        AprobacionCiclosEntity entity = null;
        try {
            entity = new AprobacionCiclosEntity(this);
            entity.upadteAprobacion(cycle, type, user, comment);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public CorreosAprobadoresDTO getCorreosAprobadores() throws PersistenceException {
        CorreosAprobadoresEntity entity = null;
        try {
            entity = new CorreosAprobadoresEntity(this);
            CorreosAprobadoresDTO response = entity.getCorreosAprobadores();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<CyclesDTO> getCycles(final String tCycle) throws PersistenceException {
        CyclesEntity entity = null;
        try {
            entity = new CyclesEntity(this);
            List<CyclesDTO> response = null;
            response = entity.getCycles(tCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<FilesCycleDTO> getFilesCycle(final long idCycle, final String tCycle, final String tBusqueda, final String param) throws PersistenceException {
        FilesCycleEntity entity = null;
        try {
            entity = new FilesCycleEntity(this);
            List<FilesCycleDTO> response = null;
            response = entity.getFilesCycle(idCycle, tCycle, tBusqueda, param);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<ProcessEmailNotifyCycleDTO> getInfoReportInvoice(final long idCycle) throws PersistenceException {
        ProcessEmailNotifyCycleEntity entity = null;
        try {
            entity = new ProcessEmailNotifyCycleEntity(this);
            List<ProcessEmailNotifyCycleDTO> response = null;
            response = entity.getInfoReportInvoice(idCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateStatusNotify(final UpdateNotifyStatusDTO dto) throws PersistenceException {
        InvoiceNotifyStatusEntity entity = null;
        try {
            entity = new InvoiceNotifyStatusEntity(this);
            entity.updateNotifyStatus(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateStatus(final UpdateProcessFileDTO dto) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            entity.updateStatus(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateStatusNotifyExo(final UpdateNotifyStatusExoDTO dto) throws PersistenceException {
        InvoiceNotifyStatusExoEntity entity = null;
        try {
            entity = new InvoiceNotifyStatusExoEntity(this);
            entity.updateNotifyStatusExo(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateStatusExo(final UpdateProcessFileExoDTO dto) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            entity.updateStatusExo(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}
