package hn.com.tigo.invoice.manager;

import hn.com.tigo.core.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.invoice.dto.AcuseAllMensajerosDTO;
import hn.com.tigo.invoice.dto.AcuseAllMotivosDTO;
import hn.com.tigo.invoice.dto.AllPerCiclosDTO;
import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.InvoiceStats;
import hn.com.tigo.invoice.dto.CiclosInvoiceLogsDTO;
import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
import hn.com.tigo.invoice.dto.CyclesCompaniesDTO;
import hn.com.tigo.invoice.dto.InvoiceConfigStatusDTO;
import hn.com.tigo.core.invoice.entity.InvoiceLogProcessEntity;
import hn.com.tigo.core.invoice.model.DetailInvoiceResponseModel;
import hn.com.tigo.invoice.dto.AccountBillFileDTO;
import hn.com.tigo.invoice.dto.CreatedProcessFileDTO;
import hn.com.tigo.invoice.dto.CyclesListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.GroupAccountDTO;
import hn.com.tigo.invoice.dto.GroupsDTO;
import hn.com.tigo.invoice.dto.InfoNotifyStatusDTO;
import hn.com.tigo.invoice.dto.InvoiceConfigSDTO;
import hn.com.tigo.invoice.dto.InvoiceListFileDTO;
import hn.com.tigo.invoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileNotifyStatusDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerDistFilePrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileResumePrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTO;
import hn.com.tigo.invoice.dto.ListenerDistPreDTOUnified;
import hn.com.tigo.invoice.dto.ListenerFileJoinProcessAndDistDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileStatusDTO;
import hn.com.tigo.invoice.dto.LogAnnotationDTO;
import hn.com.tigo.invoice.dto.LogProcessEventDTO;
import hn.com.tigo.invoice.dto.NotasModel;
import hn.com.tigo.invoice.dto.ProcessCycleAndSubscriber;
import hn.com.tigo.invoice.dto.ReExclusionMassiveFileDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDetailModel;
import hn.com.tigo.invoice.dto.ReProcessFileNotifySinInvoiceDTO;
import hn.com.tigo.invoice.dto.ReProcessModel;
import hn.com.tigo.invoice.dto.ReProcessNotifyDetailDTO;
import hn.com.tigo.invoice.dto.ReProcessNotifyDetailValidateRequest;
import hn.com.tigo.invoice.dto.ReProcessNotifyModel;
import hn.com.tigo.invoice.dto.RequestHistoryPrint;
import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import hn.com.tigo.invoice.dto.UpdatedProcessFileDTO;
import hn.com.tigo.invoice.entity.AS400Entity;
import hn.com.tigo.invoice.entity.AccountBillEntity;
import hn.com.tigo.invoice.entity.AccountBillFileEntity;
import hn.com.tigo.invoice.entity.AcuseListMensajerosEntity;
import hn.com.tigo.invoice.entity.AcuseListMotivosEntity;
import hn.com.tigo.invoice.entity.AllPerCiclosEntity;
import hn.com.tigo.invoice.entity.AllStatsEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.invoice.entity.InvoiceListEntity;
import hn.com.tigo.invoice.entity.InvoiceListParamEntity;
import hn.com.tigo.invoice.entity.InvoiceStatsEntity;
import hn.com.tigo.invoice.entity.AllStatsResumeEntity;
import hn.com.tigo.invoice.entity.CiclosInvoiceEntity;
import hn.com.tigo.invoice.entity.CyclesCompaniesEntity;
import hn.com.tigo.invoice.entity.CyclesListenerProcessFileEntity;
import hn.com.tigo.invoice.entity.CyclesStatsFtpEntity;
import hn.com.tigo.invoice.entity.GroupAccounEntity;
import hn.com.tigo.invoice.entity.GroupsEntity;
import hn.com.tigo.invoice.entity.InfoNotifyStatusEntity;
import hn.com.tigo.invoice.entity.InvoiceConfigSEntity;
import hn.com.tigo.invoice.entity.InvoiceConfigStatusEntity;
import hn.com.tigo.invoice.entity.InvoiceListFileEntity;
import hn.com.tigo.invoice.entity.InvoiceProcessPrintEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileNotifyStatusEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileParamEntity;
import hn.com.tigo.invoice.entity.ListenerDistFilePrintEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileResumeParamEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileResumePrintEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileResumeXmlEntity;
import hn.com.tigo.invoice.entity.ListenerDistPreEntity;
import hn.com.tigo.invoice.entity.ListenerDistPreEntityUnified;
import hn.com.tigo.invoice.entity.ListenerDistPreExoEntity;
import hn.com.tigo.invoice.entity.ListenerFileJoinProcessAndDistEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileExoEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileResumeEntity;
import hn.com.tigo.invoice.entity.ListenerProcessFileStatusEntity;
import hn.com.tigo.invoice.entity.LogAnnotationEntity;
import hn.com.tigo.invoice.entity.NotasEntity;
import hn.com.tigo.invoice.entity.ParametersEntity;
import hn.com.tigo.invoice.entity.ReExclusionMassiveFileEntity;
import hn.com.tigo.invoice.entity.ReProcessFileNotifyEntity;
import hn.com.tigo.invoice.entity.ReProcessFileNotifySinInvoiceEntity;
import hn.com.tigo.invoice.entity.ReProcessNotifyDetailEntity;
import hn.com.tigo.invoice.entity.StatsClientGroupsEntity;
import hn.com.tigo.invoice.entity.StatsDistFilesEntity;
import hn.com.tigo.invoice.entity.StatusNotifyEntity;
import hn.com.tigo.invoice.responses.ReProcessFileNotifyDetailResponse;
import hn.com.tigo.invoice.utils.Utils;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.ArrayList;
import java.util.Date;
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

    // Used to obtain an invoice by subscriber and cycle
    public String getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            List<InvoiceList> response = entity.getInvoice(subscriber, cycle);
            if (response.isEmpty()) {
                response = entity.getInvoiceExo(subscriber, cycle);
                if (response.isEmpty()) {
                    return null;
                }
            }
            return response.get(0).getInvoicebase64();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Used to obtain a base64 invoice string
    public String getInvoiceB64(final String uuid) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            List<InvoiceList> response = entity.getInvoiceB64(uuid);
            if (response.isEmpty()) {
                return null;
            }
            return response.get(0).getInvoicebase64();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Used to obtain a base64 invoice string by id
    public String getInvoiceB64ByNo(final String id) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            List<InvoiceList> response = entity.getInvoiceB64ByNo(id);
            if (response.isEmpty()) {
                return null;
            }
            return response.get(0).getInvoicebase64();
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

    // Used to obtain a List of InvoiceList by subscriber
    public List<InvoiceList> getInvoiceSubscriber(final String subscriber, final String current)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceSubscriber(subscriber, current);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Used to obtain a List of InvoiceList by msisdn
    public List<InvoiceList> getInvoiceMsisdn(final String subscriber) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceMsisdn(subscriber);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Insert new listener process file resume cicle
    public void insertNewCicloResume(final ListenerProcessFileResumeDTO dto) throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            entity.insertNewCicloResume(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<NotasModel> getInvoiceCustCodeDateNote(final String type, final String custCode, final Date dateInit,
            final Date dateEnd) throws PersistenceException {
        try {
            List<NotasModel> response = null;
            if ("Debit Note".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getInvoiceReceibablePayable(custCode, "ND", dateInit, dateEnd);
            }
            if ("Credit Note".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getInvoiceReceibablePayable(custCode, "NC", dateInit, dateEnd);
            }
            if ("all".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getAllNotes(custCode, dateInit, dateEnd);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<ListenerProcessFileResumeDTO> existResume(final String cycle, final long type)
            throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            return entity.existResume(cycle, type);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void insertNewCicloExo(final ListenerProcessFileExoDTO dto) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            entity.saveProcess(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<ListenerProcessFileExoDTO> existExo(final String cycle) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            return entity.existExo(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<InvoiceList> getInvoiceCustCode(final String custCode, final String cycle) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustCode(custCode, cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    /*   
    // Obtain a invoice by customer code
    public List<InvoiceList> getInvoiceCustCode(final String custCode) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustCode(custCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
     */
    // Obtain a List of InvoiceList filtering by account code on a range of dates
    public List<InvoiceList> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceAcctCode(acctCode, dateInit, dateEnd);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Obtain a List of InvoiceList filtering by customer id
    public List<InvoiceList> getInvoiceCustId(final String custId) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustId(custId);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of InvoiceList filtering by customer code and bill
    // cicle
    public List<InvoiceList> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustCodeAndBillCycle(custCode, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of InvoiceList filtering by account code and bill cicle
    public List<InvoiceList> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceAcctCodeAndBillCycle(acctCode, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of InvoiceList by customer id and bill cycle
    public List<InvoiceList> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustIdAndBillCycle(custId, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of InvoiceStats by bill cycle
    public List<InvoiceStats> getStatsCycle(final String billCycle) throws PersistenceException {
        InvoiceStatsEntity entity = null;
        try {
            entity = new InvoiceStatsEntity(this);
            List<InvoiceStats> response = entity.getStatsCycle(billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a List of CycleStatsFtpDTO by cycle
    public List<CycleStatsFtpDTO> getStatsByCycleFtp(final String cycle) throws PersistenceException {
        CyclesStatsFtpEntity entity = null;
        try {
            entity = new CyclesStatsFtpEntity(this);
            List<CycleStatsFtpDTO> response = entity.getStatsCycleftp(cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a all AllStatsDTO
    public List<AllStatsDTO> lastStatsCycles() throws PersistenceException {
        AllStatsEntity entity = null;
        try {
            entity = new AllStatsEntity(this);
            List<AllStatsDTO> response = entity.lastStatsCycles();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Method for get a all AllStatsDTO resumed from cycles
    public List<AllStatsDTO> lastStatsResumeCycles() throws PersistenceException {
        AllStatsResumeEntity entity = null;
        try {
            entity = new AllStatsResumeEntity(this);
            List<AllStatsDTO> response = entity.lastStatsResumeCycles();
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

    // Method it is used to obtain all rows of AllPerCiclosDTO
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

    // It is used to obtain all rows of AllPerCiclosDTO by cycle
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

    // Obtain a list of StatsNotifyStatusDTO filtering by cycle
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

    // Obtain a list of StatsNotifyStatusDTO filtering by cycle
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

    // Obtain a List of ListenerProcessFileDTO
    public List<ListenerProcessFileDTO> ListenerProcessFile() throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            List<ListenerProcessFileDTO> response = entity.getAllListenerProcessFile();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistPreDTO filtering by ciclo and param
    public List<ListenerDistPreDTOUnified> ListenerDistFile(final String query, final String ciclo, final String param)
            throws PersistenceException {
        ListenerDistPreEntityUnified entity = null;
        try {
            entity = new ListenerDistPreEntityUnified(this);
            List<ListenerDistPreDTOUnified> response = null;
            if ("custcode".equals(query)) {
                response = entity.getListenerDistFileByCustCode(ciclo, param);
            }
            if ("primaryidentity".equals(query)) {
                response = entity.getListenerDistFileByPrimary(ciclo, param);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistPreDTO filtering by ciclo and subscriber
    public List<ListenerDistPreDTO> geXmlByCycleSubs(final String ciclo, final String subs)
            throws PersistenceException {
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

    // Obtain a List of ListenerDistFileParamDTO filtering by customer code or
    // subscriber
    public List<ListenerDistFileParamDTO> ListenerDistFileParam(final String query, final String param,
            final String cycle) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            List<ListenerDistFileParamDTO> response = null;
            if ("custcode".equals(query)) {
                response = entity.getDistParamByCustCode(param, cycle);
            }
            if ("primaryidentity".equals(query)) {
                response = entity.getDistParamBySubs(param, cycle);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFileParamDTO ListenerDistFileByAcctCycle(final String cycle, final String acctCode)
            throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            ListenerDistFileParamDTO response = entity.selectByAcctCode(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFilePrintDTO ListenerDistNormalPrintByAcctCycle(final String cycle, final String acctCode)
            throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileNormalAcctAndCycle(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFilePrintDTO ListenerDistExoPrintByAcctCycle(final String cycle, final String acctCode)
            throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileExoAcctAndCycle(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFileResumePrintDTO ListenerDistResumePrintByAcctCycle(final String cycle, final String acctCode)
            throws PersistenceException {
        ListenerDistFileResumePrintEntity entity = null;
        try {
            entity = new ListenerDistFileResumePrintEntity(this);
            ListenerDistFileResumePrintDTO response = entity.getDistFileResumeAcctAndCycle(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistFileParamDTO fileting by subscriber or sms
    public List<ListenerDistFileParamDTO> getDistBySms(final String param) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            List<ListenerDistFileParamDTO> response = null;
            response = entity.getDistParamBySubsNoCycle(param);
            if (response.isEmpty()) {
                response = entity.getDistBySms(param);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of ListenerDistFileParamDTO filtering by subscrition
    public List<ListenerDistFileParamDTO> getDistParamBySubs(final String param, final String cycle)
            throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            List<ListenerDistFileParamDTO> response = null;
            response = entity.getDistParamBySubs(param, cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a List of InvoiceConfigStatusDTO
    public List<InvoiceConfigSDTO> getAllStatusInvoices() throws PersistenceException {
        InvoiceConfigSEntity entity = null;
        try {
            entity = new InvoiceConfigSEntity(this);
            List<InvoiceConfigSDTO> response = entity.getStatusInvoice();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Update a list of proccess file status
    public void updateListProcessFile(final UpdatedProcessFileDTO dto) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            entity.updateListenerProcessFile(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Insert invoice logs ciclos
    public void insertLogCiclos(final CiclosInvoiceLogsDTO dto) throws PersistenceException {
        CiclosInvoiceEntity entity = null;
        try {
            entity = new CiclosInvoiceEntity(this);
            entity.insertLogCiclos(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Insert new Listener process file ciclo
    public void insertNewCiclo(final CreatedProcessFileDTO dto) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            entity.insertNewCiclo(dto);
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

    // Metgod for get one CyclesCompaniesDTO by id
    public CyclesCompaniesDTO getCompanyById(final Integer id) throws PersistenceException {
        CyclesCompaniesEntity entity = null;

        try {
            entity = new CyclesCompaniesEntity(this);
            CyclesCompaniesDTO company = entity.getCompanyById(id);

            return company;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /////////////////////////////////////////////// ECOFACTURA
    // Get a AccountBillDTO by id
    public AccountBillDTO selectByIdIntegration(final String id) throws PersistenceException {
        AccountBillEntity entity = null;
        try {
            entity = new AccountBillEntity(this);
            AccountBillDTO response = entity.selectByIdIntegration(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a AccountBillDTO finded by client id
    public AccountBillDTO selectByIdClient(final String id) throws PersistenceException {
        AccountBillEntity entity = null;
        try {
            entity = new AccountBillEntity(this);
            AccountBillDTO response = entity.selectByIdClient(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a List of InvoiceList finded by invoice number
    public List<InvoiceList> getInvoiceNoFactura(final String id) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceVoucher(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a List of InvoiceList finded by uuid
    public List<InvoiceList> getInvoiceUuid(final String id) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceUuid(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a List of InvoiceList finded by invoice number or voucher
    public List<InvoiceList> NoAndVoucherInvoice(final String type, final String id, final String acctCode)
            throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = null;
            if ("invoiceno".equals(type)) {
                if (acctCode == null) {
                    response = entity.getInvoiceNoFactura(id);
                    if (response.isEmpty()) {
                        response = entity.getInvoiceNoFacturaExo(id);
                    }
                } else {
                    response = entity.getInvoiceNoFacturaAndAcctCode(id, acctCode);
                    if (response.isEmpty()) {
                        response = entity.getInvoiceNoFacturaAndAcctCodeExo(id, acctCode);
                    }
                }
            }
            if ("idvoucherservice".equals(type)) {
                response = entity.getInvoiceVoucher(id);
                if (response.isEmpty()) {
                    response = entity.getInvoiceVoucherExo(id);
                }
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a List of InvoiceList finded by customer code and date ranges
    public List<InvoiceList> getInvoiceCustCodeDate(final String type, final String custCode, final Date dateInit,
            final Date dateEnd) throws PersistenceException {
        try {
            List<InvoiceList> response = null;
            if ("billing".equals(type)) {
                InvoiceListParamEntity entity = null;
                entity = new InvoiceListParamEntity(this);
                response = entity.getInvoiceCustCodeDate(custCode, dateInit, dateEnd);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // get a List of InvoiceList finded by account code and date ranges
    public List<InvoiceList> getInvoiceAcctCodeDate(final String type, final String integrationId, final Date dateInit,
            final Date dateEnd) throws PersistenceException {
        try {
            List<InvoiceList> response = null;
            if ("Billing".equals(type)) {
                InvoiceListParamEntity entity = null;
                entity = new InvoiceListParamEntity(this);
                response = entity.getInvoiceAcctCodeDate(integrationId, dateInit, dateEnd);
            }
            return response;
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

    // get a List of ListenerProcessFileDTO filtering by cycle
    // getCycleByIdProcess
    public List<ListenerProcessFileDTO> getListenerProcessFileCycle(final String cycle) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.getListenerProcessFileByCycle(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // get a List of ListenerProcessFileDTO filtering by cycle with automatic
    // process zero
    public List<ListenerProcessFileDTO> getListenerProcessFileByCycle(final String cycle) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.getListenerProcessFileByCycleAutoZero(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // get a List of ListenerProcessFileDTO filtering by cycle with automatic
    // process zero
    public List<ListenerProcessFileDTO> getListenerProcessFileByCyclePro(final String cycle) throws PersistenceException {
        ListenerProcessFileEntity entity = null;
        try {
            entity = new ListenerProcessFileEntity(this);
            return entity.getListenerProcessFileByCycleAutomaticProcess(cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // get a ListenerDistFileParamDTO finded by id
    //
    public ListenerDistFileParamDTO getListenerDistFileByIdProcessFile(final long idProcessFile)
            throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            return entity.selectByIdProcessFile(idProcessFile);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Update the status of a listener dist file
    public void updateDistStatus(final long status, final long id) throws PersistenceException {
        ListenerDistFileEntity entity = null;
        try {
            entity = new ListenerDistFileEntity(this);
            entity.updateDistStatus(status, id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<AllPerCiclosDTO> getStatsPrintCiclos(final String cycle, final String reprocess, final String routeId,
            final long company) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if ("0".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintCiclos(cycle, routeId, company);
            } else if ("1".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintCiclosReProcess(cycle, routeId, company);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<AllPerCiclosDTO> getStatsPrintExo(final String cycle, final String reprocess, final String routeId,
            final long company) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if ("0".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintExo(cycle, routeId, company);
            } else if ("1".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintExoReProcess(cycle, routeId, company);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<AllPerCiclosDTO> getStatsPrintResume(final String cycle, final String reprocess, final String routeId)
            throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if ("0".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintResume(cycle, routeId);
            } else if ("1".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintResumeReProcess(cycle, routeId);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<AllPerCiclosDTO> getStatsClientGroups(final String idProcess, final String type)
            throws PersistenceException {
        StatsClientGroupsEntity entity = null;
        try {
            entity = new StatsClientGroupsEntity(this);
            List<AllPerCiclosDTO> response = null;
            if ("5".equalsIgnoreCase(type)) {
                response = entity.getStatsClientGroups(idProcess);
            } else if ("7".equalsIgnoreCase(type)) {
                response = entity.getStatsClient(idProcess);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<AllPerCiclosDTO> getStatsPrintResumeGroups(final String cycle, final String reprocess,
            final String client, final String group) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            boolean rePro = true;
            if ("0".equals(reprocess)) {
                rePro = false;
            }
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if (!"".equals(client) && !"".equals(group)) {
                response = entity.getStatsPrintResumeClientGroup(cycle, client, group, rePro);
            } else if (!"".equals(client)) {
                response = entity.getStatsPrintResumeClient(cycle, client, rePro);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<AllPerCiclosDTO> getStatsPrintResumeExo(final String cycle, final String reprocess,
            final String routeId, final long company) throws PersistenceException {
        StatsDistFilesEntity entity = null;
        try {
            entity = new StatsDistFilesEntity(this);
            List<AllPerCiclosDTO> response = null;
            if ("0".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintExo(cycle, routeId, company);
            } else if ("1".equalsIgnoreCase(reprocess)) {
                response = entity.getStatsPrintExoReProcess(cycle, routeId, company);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void saveInvoiceProcessPrint(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        InvoiceProcessPrintEntity entity = null;
        try {
            entity = new InvoiceProcessPrintEntity(this);
            if (dto.getReprocess() == 1) {
                entity.UpdateInvoiceProcessPrintCycle(dto);
                switch (dto.getTypeProcess()) {
                    case 1:
                        entity.updateReprocessDistNormal(dto);
                        break;
                    case 2:
                        entity.updateReprocessDistExo(dto);
                        break;
                    case 3:
                        entity.updateReprocessDistResume(dto);
                        break;
                    default:
                        break;
                }
                if ("all".equalsIgnoreCase(dto.getRouteId())) {
                    entity.UpdateInvoiceProcessAllPrintCycle(dto);
                }
            }
            if ("all".equalsIgnoreCase(dto.getRouteId())) {
                entity.saveInvoiceProcessPrint(dto, "01", dto.getCompanyCat());
                entity.saveInvoiceProcessPrint(dto, "02", dto.getCompanyCat());
                entity.saveInvoiceProcessPrint(dto, "03", dto.getCompanyCat());
            } else {
                entity.saveInvoiceProcessPrint(dto, dto.getRouteId(), dto.getCompanyCat());
            }
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // TODO
    public List<InvoiceProcessPrintDTO> getHistoryPrintById(final long idProcess, final long type, final long billType,
            final String client, final String group, final boolean reprocess) throws PersistenceException {
        InvoiceProcessPrintEntity entity = null;
        try {
            entity = new InvoiceProcessPrintEntity(this);
            List<InvoiceProcessPrintDTO> response = null;
            if ((!"".equals(group) && group != null) && (!"".equals(client) && client != null)) {
                response = entity.getHistoryPrintGroupClient(idProcess, type, client, group, reprocess);
            } else if (!"".equals(group) && group != null) {
                response = entity.getHistoryPrintGroup(idProcess, type, billType, client, group, reprocess);
            } else if (!"".equals(client) && client != null) {
                response = entity.getHistoryPrintClient(idProcess, type, client, reprocess);
            } else {
                response = entity.getHistoryPrintById(idProcess, type, billType, reprocess);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public void deleteInvoiceListDist(final long id) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            entity.deleteDist(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void deleteDist(final long id) throws PersistenceException {
        ListenerDistFileEntity entity = null;
        try {
            entity = new ListenerDistFileEntity(this);
            entity.deleteDist(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void deleteInvoiceListDistExo(final long id) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            entity.deleteDistExo(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void deleteListDistFileExo(final long id) throws PersistenceException {
        ListenerDistPreExoEntity entity = null;
        try {
            entity = new ListenerDistPreExoEntity(this);
            entity.deleteDistFileExo(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerProcessFileExoDTO getListProcessFileExoById(final int id) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            return entity.getListProcessFileExoById(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateListProcessFileExo(final ListenerProcessFileExoDTO dto) throws PersistenceException {
        ListenerProcessFileExoEntity entity = null;
        try {
            entity = new ListenerProcessFileExoEntity(this);
            entity.updateProcessExoStatus(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFileDTO getListDistFileByAcctCodeAndCycle(final String acctCode, final String cycle)
            throws PersistenceException {
        ListenerDistFileEntity entity = null;
        try {
            entity = new ListenerDistFileEntity(this);
            return entity.getListDistFileByAcctCodeAndCycle(acctCode, cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public GroupsDTO getGroupAccountByBillingAndCug(final String grupCug, final String billingAccount)
            throws PersistenceException {
        GroupsEntity entity = null;
        try {
            entity = new GroupsEntity(this);
            GroupsDTO response = entity.getGroupAccountByBillingAndCug(grupCug, billingAccount);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<GroupAccountDTO> getGroupAccountByGroupClient(final long groupClient) throws PersistenceException {
        GroupAccounEntity entity = null;
        try {
            entity = new GroupAccounEntity(this);
            List<GroupAccountDTO> response = entity.getGroupAccountByGroupClient(groupClient);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<ListenerDistFileResumeParamDTO> getDistFileResumePrintByAcctAndGrupo(final String idDist,
            final String acctCode, final String groupName) throws PersistenceException {
        ListenerDistFileResumeParamEntity entity = null;
        try {
            entity = new ListenerDistFileResumeParamEntity(this);
            List<ListenerDistFileResumeParamDTO> response = entity.getDistFileResumePrintByAcctAndGrupo(idDist,
                    acctCode, groupName);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public ListenerDistFileResumeParamDTO getDistFileResumeXml(final String uuid) throws PersistenceException {
        ListenerDistFileResumeXmlEntity entity = null;
        try {
            entity = new ListenerDistFileResumeXmlEntity(this);
            ListenerDistFileResumeParamDTO response = entity.distResumeXmlByUuid(uuid);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public ListenerDistFilePrintDTO ListenerDistExoPrintByIdProcess(final long idProcess) throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileExoByIdProcess(idProcess);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public ListenerDistFilePrintDTO ListenerDistNormalPrintByIdProcess(final long idProcess)
            throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileNormalByIdProcess(idProcess);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<LogAnnotationDTO> getLogAnnotationByDate(final String api, final Date dateInit, final Date dateEnd)
            throws PersistenceException {
        LogAnnotationEntity entity = null;
        try {
            entity = new LogAnnotationEntity(this);
            List<LogAnnotationDTO> response = entity.getLogAnnotationByDate(api, dateInit, dateEnd);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public LogAnnotationDTO getLogAnnotationByIdApp(final String idapp) throws PersistenceException {
        LogAnnotationEntity entity = null;
        try {
            entity = new LogAnnotationEntity(this);
            LogAnnotationDTO response = entity.getLogAnnotationByIdApp(idapp);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public DetailInvoiceResponseModel getInvoiceNoAS400(final String CCTIPD, final String CCLDOC, final String CCNDOC,
            final String TCNFOL) throws PersistenceException {
        AS400Entity entity = null;
        try {
            entity = new AS400Entity(this);
            DetailInvoiceResponseModel response = entity.getByInvoiceNoAS400(CCTIPD, CCLDOC, CCNDOC, TCNFOL);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public DetailInvoiceResponseModel getInvoiceNoAS400FXX(final String CCTIPD, final String CCLDOC,
            final String CCNDOC, final String TCNFOL) throws PersistenceException {
        AS400Entity entity = null;
        try {
            entity = new AS400Entity(this);
            DetailInvoiceResponseModel response = entity.getByInvoiceNoAS400FXX(CCTIPD, CCLDOC, CCNDOC, TCNFOL);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public DetailInvoiceResponseModel getInvoiceNoAS400ById(final String id) throws PersistenceException {
        AS400Entity entity = null;
        try {
            entity = new AS400Entity(this);
            DetailInvoiceResponseModel response = entity.getByInvoiceNoAS400ById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public DetailInvoiceResponseModel getInvoiceNoAS400ByNoEBS(final String id) throws PersistenceException {
        AS400Entity entity = null;
        try {
            entity = new AS400Entity(this);
            DetailInvoiceResponseModel response = entity.getByInvoiceNoAS400ByNoEBS(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Tener en cuenta
    public void updateBase64ByIdProcess(final String base64, final long idProcess) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            entity.updateBase64ByIdProcess(base64, idProcess);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public InfoNotifyStatusDTO getInfoNotifyStatus(final String subscriber, final String cycle)
            throws PersistenceException {
        InfoNotifyStatusEntity entity = null;
        try {
            entity = new InfoNotifyStatusEntity(this);
            InfoNotifyStatusDTO response = entity.getStatusInvoice(subscriber, cycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Obtain a invoice by acct code
    public List<InvoiceList> getInvoiceAcctCode(final String acctCode) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceAcctCode(acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Nuevos métodos
    /**
     * Método encargado de actualizar el Notify_Status a 0 según el
     * id_process_file
     *
     *
     * @param id_process_file
     * @return
     * @throws PersistenceException
     */
    public int getInvoiceNotifyStatudByIdProcessFile(final long id_process_file) throws PersistenceException {

        ListenerDistFileNotifyStatusEntity entity = null;

        try {

            entity = new ListenerDistFileNotifyStatusEntity(this);

            List<ListenerDistFileNotifyStatusDTO> validateInvoiceStatus = entity
                    .selectCountNotifyStatus(id_process_file);

            // Validamos si hay registros con ese id_procces
            if (validateInvoiceStatus == null) {
                return 0;
            }

            // entity.updateStatus(id_process_file);
            return validateInvoiceStatus.size();

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * M{etodo que nos valida si el suscriptor pertenece al ciclo
     *
     * @param cycle string
     * @param primaryIdentity string
     * @return
     * @throws PersistenceException
     */
    public ListenerFileJoinProcessAndDistDTO validateCycleAndSubscriber(final String cycle,
            final String primaryIdentity) throws PersistenceException {
        ListenerFileJoinProcessAndDistEntity entity = null;

        try {

            entity = new ListenerFileJoinProcessAndDistEntity(this);

            ListenerFileJoinProcessAndDistDTO existSubscriberInCycle = entity.selectByCycleAndPrimaryIdentity(cycle,
                    primaryIdentity);

            return existSubscriberInCycle;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Metodo que actualiza el notify_status según el id_process_file y
     * notify_status = -1 de la tabla LISTENER_DIST_FILE
     *
     * @param id_process_file
     * @throws PersistenceException
     */
    public void updateStatus(final long id_process_file) throws PersistenceException {
        ListenerDistFileNotifyStatusEntity entity = null;
        try {
            entity = new ListenerDistFileNotifyStatusEntity(this);
            entity.updateStatus(id_process_file);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Obtain a List en el cual demuestra si el ciclo esta en status 8 para ser
     * actualizado, este método se usa para validar
     *
     * @param cycle
     * @throws PersistenceException
     */
    public int validateCycleFromListenerProcessFile(final String cycle) throws PersistenceException {

        ListenerProcessFileStatusEntity entity = null;

        try {

            entity = new ListenerProcessFileStatusEntity(this);

            List<ListenerProcessFileStatusDTO> listenerDTO = entity.selectByCycleAndEqualEight(cycle);

            if (listenerDTO == null) {
                return -1;
            }

            return 0;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Se obtienen los datos a través del ciclo
     *
     * @param cycle
     * @return
     * @throws PersistenceException
     */
    public List<ListenerProcessFileStatusDTO> selectBycleFromListenerProcessFile(final String cycle)
            throws PersistenceException {

        ListenerProcessFileStatusEntity entity = null;

        try {

            entity = new ListenerProcessFileStatusEntity(this);

            List<ListenerProcessFileStatusDTO> listenerDTO = entity.selectByCycleAndEqualEight(cycle);

            if (listenerDTO == null) {
                return null;
            }

            return listenerDTO;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Obtain a int of update h
     *
     * @param status
     * @param id_proccess_file int
     * @throws PersistenceException
     */
    // Parte 2
    public int updatetInvoiceStatus(final long id_proccess_file) throws PersistenceException {

        ListenerProcessFileStatusEntity entity = null;

        try {

            entity = new ListenerProcessFileStatusEntity(this);

            ListenerProcessFileStatusDTO listenerDTO = entity.selectById(id_proccess_file);

            if (listenerDTO == null) {
                return -1;
            }

            entity.updateStatus(listenerDTO);
            return 0;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    // Métodos de la tabla RE_PROCESS_FILE_NOTIFY
    /**
     * Método encargado de obtener todos los registros de forma ascendente por
     * el campo process_date limitado a un número máximo de 100 registros
     *
     * @return List<ReProcessFileNotifyDTO>
     * @throws PersistenceException
     */
    public List<ReProcessFileNotifyDTO> getAllReProcessFileNotify() throws PersistenceException {
        ReProcessFileNotifyEntity entity = null;

        try {

            entity = new ReProcessFileNotifyEntity(this);

            List<ReProcessFileNotifyDTO> listReProcessFileNotifyDto = entity.getAllLog();

            return listReProcessFileNotifyDto;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Método encargado de obtener todos los registros de forma ascendente por
     * el campo process_date limitado a un número máximo de 100 registros sin
     * Invoice
     *
     * @return List<ReProcessFileNotifyDTO>
     * @throws PersistenceException
     */
    public List<ReProcessFileNotifySinInvoiceDTO> getAllReProcessFileNotifySinInvoice() throws PersistenceException {
        ReProcessFileNotifySinInvoiceEntity entity = null;

        try {

            entity = new ReProcessFileNotifySinInvoiceEntity(this);

            List<ReProcessFileNotifySinInvoiceDTO> listReProcessFileNotifyDto = entity.getAllLog();

            return listReProcessFileNotifyDto;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Método encargado de obtener un registro por id
     *
     * @param id long
     * @return ReProcessFileNotifyDTO
     * @throws PersistenceException
     */
    public ReProcessFileNotifyDTO getReProcessFileNotifyById(final long id) throws PersistenceException {
        ReProcessFileNotifyEntity entity = null;

        try {

            entity = new ReProcessFileNotifyEntity(this);

            ReProcessFileNotifyDTO reProcessFileNotifyDto = entity.selectById(id);

            if (reProcessFileNotifyDto == null) {
                reProcessFileNotifyDto.setId(0L);
                reProcessFileNotifyDto.setCycle("Not found cycle");
                reProcessFileNotifyDto.setProcessDate(new Date());
                reProcessFileNotifyDto.setProcessUser("Not found user");
                reProcessFileNotifyDto.setFileName("Not found fileName");
                reProcessFileNotifyDto.setInvoiceBase64("Not found file");
            }

            return reProcessFileNotifyDto;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Metodo encargado de insertar un registro en la tabla
     * RE_PROCESS_FILE_NOTIFY
     *
     * @param cycle string
     * @param processUser string
     * @param fileName string
     * @param invoiceBase64 string
     * @throws PersistenceException
     */
    public long insertReProcessFileNotify(String cycle, String processUser, String fileName, String invoiceBase64)
            throws PersistenceException {
        ReProcessFileNotifyEntity entity = null;
        try {
            entity = new ReProcessFileNotifyEntity(this);

            List<ReProcessFileNotifyDTO> listDTO = entity.getLikeFileName(fileName);

            // Agregamos el corelativo
            fileName = Utils.insertNumberFileName(fileName, listDTO);

            // Validamos si el ciclo no supera el corelativo "_999"
            if (fileName == null) {
                return -1;
            }

            entity.insertReProcessFileNotify(cycle, processUser, fileName, invoiceBase64);

            ReProcessFileNotifyDTO reProcessFile = entity.selectByFileName(fileName);

            if (reProcessFile == null) {
                return 0;
            }

            return reProcessFile.getId();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Nos ayuda a actualizar el estado de la tabla RE_PROCESS_FILE_NOTIFY
     *
     * @param id long
     * @param status int
     * @throws PersistenceException
     */
    public void updateReProcessFileNotifyColumnStatusById(final long id) throws PersistenceException {
        ReProcessFileNotifyEntity entity = null;
        try {
            entity = new ReProcessFileNotifyEntity(this);

            entity.updateStatusById(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // RE_PROCESS_NOTIFY_DETAIL
    /**
     * Metodo encargado de insertar un registro en la tabla
     * RE_PROCESS_NOTIFY_DETAIL
     *
     * @param idProcessFileNotify
     * @param cycle
     * @param subscriber
     * @return int
     * @throws PersistenceException
     */
    public int insertReProcessNotifyDeatail(final long idReProcessFileNotify, final ReProcessNotifyModel request)
            throws PersistenceException {
        ReProcessNotifyDetailEntity entity = null;
        try {
            entity = new ReProcessNotifyDetailEntity(this);
            List<ReProcessModel> validateData = request.getReprocess();
            for (ReProcessModel notify : validateData) {
                String validationBody = "";
                validationBody = notify.getValidateCycle() + notify.getValidateSubscriber();
                entity.insertListReProcessNotifyDetail(idReProcessFileNotify, String.valueOf(notify.getCycle()),
                        String.valueOf(notify.getSubscriber()), validationBody,
                        Long.parseLong(notify.getNotifyStatus()), notify.getBillMedium());

            }

            return 0;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Nos devuelve un ListenerProcessFileStatusDTO by id
     *
     * @param id long
     * @return ListenerProcessFileStatusDTO
     * @throws PersistenceException
     */
    public ListenerProcessFileStatusDTO validateStatusAndAutomaticProcess(final long id) throws PersistenceException {
        ListenerProcessFileStatusEntity entity = null;
        try {
            entity = new ListenerProcessFileStatusEntity(this);

            ListenerProcessFileStatusDTO retorno = entity.selectById(id);

            if (retorno == null) {
                return null;
            }

            return retorno;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Método encargado de actualizar los estados de la notificación validas y
     * el estado de la tabla padre
     *
     * @param cycle
     * @param subscriber
     * @return
     * @throws PersistenceException
     */
    // Primero
    public long updateNotifyStatusAndStatus(final String cycle, final String subscriber) throws PersistenceException {

        ListenerDistFileNotifyStatusEntity entity = null;
        try {
            entity = new ListenerDistFileNotifyStatusEntity(this);

            List<ListenerProcessFileStatusDTO> validate = this.selectBycleFromListenerProcessFile(cycle);

            if (validate != null) {

                ListenerProcessFileStatusDTO exist = validate.get(0);

                if (exist.getAutomaticProcess() == 0) {

                    entity.updateNotifyStatusByIdProcessFileAndPrimaryIdentity(exist.getId(), subscriber);

                    return exist.getId();
                    // this.updatetInvoiceStatus(exist.getId());
                } else {
                    return 1;
                }

            } else {
                return 1;
            }

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Pendiente
    /**
     * Método encargado de verificar y actualizar: - Los notify_status a 0 según
     * el primeryIdentity - El status a 7 por el id_process_file - El status a 1
     * por el id en REPROCESS_FILE_NOTIFY
     *
     * @param id
     * @param cycle
     * @param primaryIdentities
     * @return
     * @throws PersistenceException
     */
    public long updateNotifyStatusAndStatusReprocessFile(final long id, final String cycle,
            final String primaryIdentities) throws PersistenceException {

        ReProcessFileNotifyEntity entity = null;

        try {
            entity = new ReProcessFileNotifyEntity(this);
            List<ListenerProcessFileStatusDTO> validate = this.selectBycleFromListenerProcessFile(cycle);

            if (validate != null) {

                ListenerProcessFileStatusDTO exist = validate.get(0);

                if (exist.getAutomaticProcess() == 0) {

                    // Actualizamos los valores con el in
                    // entity.updateNotifyStatusByIdProcessFileAndPrimaryIdentityIn(exist.getId(),
                    // primaryIdentities);
                    this.updateNotifyStatusListDistFile(exist.getId(), primaryIdentities);

                    // Actualizamos el estado a 7
                    this.updatetInvoiceStatus(exist.getId());

                    // Actualizamos el status a 1
                    entity.updateStatusById(id);
                    // this.updateStatusReprocessFile(id);

                    return 0;
                } else {
                    return 1;
                }

            } else {
                return 1;
            }
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    public void updateNotifyStatusListDistFile(final long id, final String primaryIdentities)
            throws PersistenceException {

        ListenerDistFileNotifyStatusEntity entity = null;

        try {
            entity = new ListenerDistFileNotifyStatusEntity(this);

            // Actualizamos los valores con el in
            entity.updateNotifyStatusByIdProcessFileAndPrimaryIdentityIn(String.valueOf(id), primaryIdentities);

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Método encargado de actualizar todo lo de la pantalla Reproceso manual de
     * notificaciones modal
     *
     * @param idReProcessFileNotify long
     * @param request ReProcessNotifyModel
     * @return
     * @throws PersistenceException
     */
    public long updateNotifyStatusAndStatusAll(final long id, final String cycle,
            final ReProcessFileNotifyDetailModel request) throws PersistenceException {

        ReProcessFileNotifyEntity entity = null;
        try {
            entity = new ReProcessFileNotifyEntity(this);

            List<ReProcessNotifyDetailDTO> validateData = request.getRequest();
            long valueReturn = 0;
            for (ReProcessNotifyDetailDTO notify : validateData) {

                // entity.updateNotifyStatusByIdProcessFileAndPrimaryIdentity(exist.getId(),
                // notify.getSubscriber());
                valueReturn = this.updateNotifyStatusAndStatus(cycle, notify.getSubscriber());

                if (valueReturn == 1) {
                    break;
                }

            }

            if (valueReturn != 0 && valueReturn != 1) {
                entity.updateStatusById(id);
                return valueReturn;
            }
            entity.updateStatusById(id);
            return valueReturn;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    // Listo
    /**
     * Método encargado de actualizar el status de 0 a 1 en la tabla:
     * REPROCESS_FILE_NOTIFY
     *
     * @param id
     * @throws PersistenceException
     */
    public void updateStatusReprocessFile(final long id) throws PersistenceException {

        ReProcessFileNotifyEntity entity = null;
        try {
            entity = new ReProcessFileNotifyEntity(this);

            entity.updateStatusById(id);

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Método encargado de obtener los registros por id
     *
     * @param id long
     * @return ReProcessFileNotifyDTO
     * @throws PersistenceException
     */
    public List<ReProcessNotifyDetailDTO> getReProcessNotifyDetailById(final long id) throws PersistenceException {
        ReProcessNotifyDetailEntity entity = null;

        try {

            entity = new ReProcessNotifyDetailEntity(this);

            List<ReProcessNotifyDetailDTO> reProcessFileNotifyDto = entity.selectById(id);

            return reProcessFileNotifyDto;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Método encargado de validar si el número pertenece al cycle y también
     * validar si el acctcode existe en la tabla INVOICE_LIST
     *
     * @param id long
     * @return ReProcessFileNotifyDTO
     * @throws PersistenceException
     */
    public InvoiceListFileDTO getInvoiceListFile(final String cycle, final String subscriber)
            throws PersistenceException {
        InvoiceListFileEntity entity = null;

        try {

            entity = new InvoiceListFileEntity(this);

            InvoiceListFileDTO invoiceListDTO = entity.selectById(cycle, subscriber);

            return invoiceListDTO;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Método encargado de insertar todas las validaciones
     *
     * @param id long
     * @return ReProcessFileNotifyDTO
     * @throws PersistenceException
     */
    public List<ReProcessModel> validateTramaReprocessNotifyDetail(final long idReProcessFileNotify,
            final ReProcessNotifyModel request) throws PersistenceException {
        AccountBillFileEntity entity = null;

        try {

            entity = new AccountBillFileEntity(this);

            List<ReProcessModel> validateData = request.getReprocess();

            List<ReProcessModel> retorno = new ArrayList<>();

            InvoiceListFileDTO invoiceDto = null;

            // Bucle for para recorrer cada posición del array
            for (ReProcessModel notify : validateData) {

                // Validamos si los que están en status -1 tiene un billmedium
                if (notify.getNotifyStatus().equals("-1")) {

                    // Validamos si cumple con los 8 digitos
                    if (notify.getCycle().length() == 8 && notify.getSubscriber().length() == 8) {

                        // Obtenemos el acctcode, también se valida que el número exista acorde a su
                        // ciclo
                        invoiceDto = this.getInvoiceListFile(String.valueOf(notify.getCycle()),
                                String.valueOf(notify.getSubscriber()));

                        if (invoiceDto != null) {

                            // Buscamos el email y billmedium
                            AccountBillFileDTO accountBillDto = entity.selectByIntegrationId(invoiceDto.getAcctcode());

                            if (accountBillDto != null) {

                                if (accountBillDto.getBillMedium() != null) {
                                    notify.setBillMedium(accountBillDto.getBillMedium());
                                } else {
                                    String actualValidate = notify.getValidateSubscriber();
                                    String updateValidate = actualValidate
                                            + "II,-El suscriptor no tiene un billmedium;";
                                    notify.setValidateSubscriber(updateValidate);
                                    notify.setBillMedium("Sin definir");
                                }
                            }

                        }
                    }

                } else {

                    ListenerFileJoinProcessAndDistDTO existSubscriberInCycle = this
                            .validateCycleAndSubscriber(notify.getCycle(), notify.getSubscriber());

                    if (existSubscriberInCycle != null) {

                        String actualValidate1 = notify.getValidateSubscriber();
                        String updateValidate1 = actualValidate1 + "CC,-El suscriptor sí pertenece a este ciclo;";
                        notify.setValidateSubscriber(updateValidate1);

                        // Obtenemos el acctcode, también se valida que el número exista acorde a su
                        // ciclo
                        invoiceDto = this.getInvoiceListFile(notify.getCycle(), notify.getSubscriber());

                        if (invoiceDto != null) {
                            // Buscamos el email y billmedium
                            AccountBillFileDTO accountBillDto = entity.selectByIntegrationId(invoiceDto.getAcctcode());

                            if (accountBillDto != null) {

                                // Validamos que exista la cuenta pero no posee estos dos valores
                                if (accountBillDto.getEmail() == null && accountBillDto.getBillMedium() == null) {
                                    String actualValidate = notify.getValidateSubscriber();
                                    String updateValidate = actualValidate
                                            + "II,-El número del suscriptor no posee email ó no tiene un billmedium;";
                                    notify.setValidateSubscriber(updateValidate);
                                    notify.setNotifyStatus("-1");

                                } else {

                                    // Validamos que el email y el billMedium no vengan null ni que sea Solo Física
                                    if (accountBillDto.getEmail() == null
                                            || accountBillDto.getBillMedium().equals("Solo Física")) {
                                        String actualValidate = notify.getValidateSubscriber();
                                        String updateValidate = actualValidate
                                                + "II,-El número del suscriptor pertenece al billMedium 'Solo Física';";
                                        notify.setValidateSubscriber(updateValidate);
                                        notify.setNotifyStatus("-1");
                                        notify.setBillMedium(accountBillDto.getBillMedium());

                                    } else {
                                        String actualValidate = notify.getValidateSubscriber();
                                        String updateValidate = actualValidate
                                                + "CC,-El número del suscriptor es diferente de 'Solo Física';";
                                        notify.setValidateSubscriber(updateValidate);

                                        notify.setBillMedium(accountBillDto.getBillMedium());
                                        notify.setNotifyStatus("0");
                                    }
                                }
                            } else {
                                String actualValidate = notify.getValidateSubscriber();
                                String updateValidate = actualValidate
                                        + "II,-El suscriptor no posee email ni billmedium;";
                                notify.setValidateSubscriber(updateValidate);
                                notify.setNotifyStatus("-1");
                            }

                        } else {
                            String actualValidate = notify.getValidateSubscriber();
                            String updateValidate = actualValidate + "II,-El suscriptor no posee email ni billmedium;";
                            notify.setValidateSubscriber(updateValidate);
                            notify.setNotifyStatus("-1");
                        }

                    } else {
                        String actualValidate = notify.getValidateSubscriber();
                        String updateValidate = actualValidate + "II,-El suscriptor no pertenece a este ciclo;";
                        notify.setValidateSubscriber(updateValidate);
                        notify.setNotifyStatus("-1");
                    }

                }

                retorno.add(notify);

            }

            return retorno;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }

    }

    /**
     * Metodo encargado de insertar un registro en la tabla
     * RE_EXCLUSION_MASS_FILE
     *
     * @param cycle string
     * @param processUser string
     * @param fileName string
     * @param invoiceBase64 string
     * @throws PersistenceException
     */
    public long insertReExclusionMassiveFile(String processUser, String fileName, String invoiceBase64)
            throws PersistenceException {
        ReExclusionMassiveFileEntity entity = null;
        try {
            entity = new ReExclusionMassiveFileEntity(this);

            List<ReExclusionMassiveFileDTO> listDTO = entity.getLikeFileName(fileName);

            // Agregamos el corelativo
            fileName = Utils.insertNumberFileNameReExclusionMassFile(fileName, listDTO);

            // Validamos si el ciclo no supera el corelativo "_999"
            if (fileName == null) {
                return -1;
            }

            entity.insertReExclusionMassiveFile(processUser, fileName, invoiceBase64);

            ReExclusionMassiveFileDTO reProcessFile = entity.selectByFileName(fileName);

            if (reProcessFile == null) {
                return 0;
            }

            return reProcessFile.getId();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    /**
     * Método encargado de actualizar el report a 0
     *
     * @param id String
     * @return Long
     * @throws PersistenceException
     */
    public long updateReportById(String id) throws PersistenceException {
        InvoiceProcessPrintEntity entity = null;
        try {
            entity = new InvoiceProcessPrintEntity(this);

            InvoiceProcessPrintDTO data = entity.getHistoryPrintGroupID(id);

            if (data == null) {
                return -1;
            }

            entity.updateReportById(id);
            return 0;

        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<CyclesListenerProcessFileDTO> getCycles() throws PersistenceException {
        CyclesListenerProcessFileEntity entity = null;
        try {
            entity = new CyclesListenerProcessFileEntity(this);
            List<CyclesListenerProcessFileDTO> response = entity.getCycles();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

}
