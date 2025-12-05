package hn.com.tigo.invoice.manager;

import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.invoice.dto.AllStatsDTO;
import hn.com.tigo.invoice.dto.CycleStatsFtpDTO;
import hn.com.tigo.invoice.dto.GruposResumeDTO;
import hn.com.tigo.invoice.entity.ListenerProcessFileResumeEntity;
import hn.com.tigo.invoice.dto.InvoiceListResume;
import hn.com.tigo.invoice.dto.InvoiceListResumeAccountsDTO;
import hn.com.tigo.invoice.dto.InvoiceListResumeB64DTO;
import hn.com.tigo.invoice.dto.InvoiceStats;
import hn.com.tigo.invoice.dto.ListGroupFilesPrintDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.invoice.dto.UpdateProcessFileResumeDTO;
import hn.com.tigo.invoice.entity.AccountBillEntity;
import hn.com.tigo.invoice.entity.AllStatsResumeEntity;
import hn.com.tigo.invoice.entity.CyclesStatsFtpResumeEntity;
import hn.com.tigo.invoice.entity.GruposResumeEntity;
import hn.com.tigo.invoice.entity.InvoiceListProformaEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.invoice.entity.InvoiceListResumeEntity;
import hn.com.tigo.invoice.entity.InvoiceListResumeParamEntity;
import hn.com.tigo.invoice.entity.InvoiceListResumeParamPrintEntity;
import hn.com.tigo.invoice.entity.InvoiceStatsResumeEntity;
import hn.com.tigo.invoice.entity.ListGroupFilesPrintEntity;
import hn.com.tigo.invoice.entity.ListenerDistFileParamEntity;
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

    public String getInvoiceB64Resume(final String uuid) throws PersistenceException {
        InvoiceListResumeEntity entity = null;
        try {
            entity = new InvoiceListResumeEntity(this);
            List<InvoiceListResumeB64DTO> response = entity.getInvoiceB64(uuid);
            if (response.isEmpty()) {
                return null;
            }
            return response.get(0).getInvoicebase64();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public List<InvoiceListResume> getInvoiceCustCodeResume(final int type, final String custCode) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceListResume> response = entity.getInvoiceCustCode(type, custCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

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

    public List<InvoiceListResume> getInvoiceResumeSubscriber(final int type, final String subscriber, final String current) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceListResume> response = entity.getInvoiceSubscriber(type, subscriber, current);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<InvoiceListResume> getInvoiceResumeByAcctCode(final String idProcess, final String identidad,final String group) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceListResume> response = entity.getInvoiceResumeByAcctCode(idProcess, identidad,group);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<InvoiceListResume> getLocalitiesResumeByAcctCode(final String idProcess, final String identidad,final String group) throws PersistenceException {
        InvoiceListResumeParamPrintEntity entity = null;
        try {
            entity = new InvoiceListResumeParamPrintEntity(this);
            List<InvoiceListResume> response = entity.getLocalidadesAcctGroup(idProcess, identidad,group);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<InvoiceListResume> getAcctCodeInCycle(final String idProcess, final String identidad) throws PersistenceException {
        InvoiceListResumeParamEntity entity = null;
        try {
            entity = new InvoiceListResumeParamEntity(this);
            List<InvoiceListResume> response = entity.getAcctCodeInCycle(idProcess, identidad);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    public ListenerDistFileParamDTO getListenerDistFileByIdProcessFile(final long idProcessFile) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            return entity.selectByIdProcessFile(idProcessFile);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void updateListProcessFileResume(final UpdateProcessFileResumeDTO dto) throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            entity.updateListenerProcessFileResume(dto.getStatus(),dto.getId());
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<InvoiceListResumeAccountsDTO> getCuentasProforma(final String documentNumber,final String billCycleInvoice) throws PersistenceException {
        InvoiceListProformaEntity entity = null;
        try {
            entity = new InvoiceListProformaEntity(this);
            List<InvoiceListResumeAccountsDTO> response = entity.getCuentasProforma(documentNumber,billCycleInvoice);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    } 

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
    
    public List<ListenerProcessFileResumeDTO> ListenerProcessFileResume(final long Status) throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            List<ListenerProcessFileResumeDTO> response = entity.getAllListenerProcessFileResum(Status);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void deleteListenerProcessFileResume(final String Cycle) throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            entity.deleteListenerProcessFileResume(Cycle);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<ListenerProcessFileResumeDTO> ListenerProcessFileResumePrint() throws PersistenceException {
        ListenerProcessFileResumeEntity entity = null;
        try {
            entity = new ListenerProcessFileResumeEntity(this);
            List<ListenerProcessFileResumeDTO> response = entity.getAllListenerProcessFileResumPrint();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public List<ListGroupFilesPrintDTO> getFilesByGroupName(final String idProcessFile,final String nameGroup) throws PersistenceException {
        ListGroupFilesPrintEntity entity = null;
        try {
            entity = new ListGroupFilesPrintEntity(this);
            List<ListGroupFilesPrintDTO> response = null;
            if ("allGroups_".equals(nameGroup)) {
                response = entity.getAllFilesByIdProcess(idProcessFile);
            }else{
                response = entity.getFilesByGroupName(idProcessFile,nameGroup);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    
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
    
    public List<AllStatsDTO> getAllStatsResume() throws PersistenceException {
        AllStatsResumeEntity entity = null;
        try {
            entity = new AllStatsResumeEntity(this);
            List<AllStatsDTO> response = entity.getAllStats();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    public List<InvoiceStats> getStatsCycleResume(final String billCycle) throws PersistenceException {
        InvoiceStatsResumeEntity entity = null;
        try {
            entity = new InvoiceStatsResumeEntity(this);
            List<InvoiceStats> response = entity.getStatsCycle(billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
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
    
    public List<GruposResumeDTO> getGruoupsByCycle(final String idProcess,final String acctCode) throws PersistenceException {
        GruposResumeEntity entity = null;
        try {
            entity = new GruposResumeEntity(this);
            List<GruposResumeDTO> response = null;
            if("".equalsIgnoreCase(acctCode)){
                response = entity.getGruoupsByCycle(idProcess);
            }else{
                response = entity.getGruoupsByCycleAndAcctCode(idProcess,acctCode);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
}
