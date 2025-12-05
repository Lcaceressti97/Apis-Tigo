/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.session;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.AccountBillDTO;
import hn.tigo.com.ecofactura.dto.ExcludedListDto;
import hn.tigo.com.ecofactura.dto.GroupDto;
import hn.tigo.com.ecofactura.dto.InvoiceDto;
import hn.tigo.com.ecofactura.dto.InvoiceList;
import hn.tigo.com.ecofactura.dto.ListenerDistFileDTO;
import hn.tigo.com.ecofactura.dto.ListenerDistFilePrintDTO;
import hn.tigo.com.ecofactura.dto.LogEcofacturaDto;
import hn.tigo.com.ecofactura.dto.NotifySendingEcoFacturaDto;
import hn.tigo.com.ecofactura.dto.PrintInvoiceFilesDTO;
import hn.tigo.com.ecofactura.dto.QueryConfigAccountDto;
import hn.tigo.com.ecofactura.dto.QueryGroupDto;
import hn.tigo.com.ecofactura.entity.AccountBillEntity;
import hn.tigo.com.ecofactura.entity.ExcludedGroupListEntity;
import hn.tigo.com.ecofactura.entity.ExcludedListEntity;
import hn.tigo.com.ecofactura.entity.GroupEntity;
import hn.tigo.com.ecofactura.entity.InvoiceEntity;
import hn.tigo.com.ecofactura.entity.InvoiceListEntity;
import hn.tigo.com.ecofactura.entity.InvoiceListParamEntity;
import hn.tigo.com.ecofactura.entity.ListenerDistFileEntity;
import hn.tigo.com.ecofactura.entity.ListenerDistFilePrintEntity;
import hn.tigo.com.ecofactura.entity.LogEcofacturaEntity;
import hn.tigo.com.ecofactura.entity.NotifySendingEcoFacturaEntity;
import hn.tigo.com.ecofactura.entity.ParametersEntity;
import hn.tigo.com.ecofactura.entity.PrintInvoiceFilesEntity;
import hn.tigo.com.ecofactura.entity.QueryConfigAccountEntity;
import hn.tigo.com.ecofactura.entity.QueryGroupEntity;
import hn.tigo.com.ecofactura.request.Configuration;
import hn.tigo.com.ecofactura.request.LogQuery;
import java.util.HashMap;
import java.util.List;
import javax.sql.DataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Edwin.Zambrano
 */
public class EcoFacturaManager extends SessionBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(EcoFacturaManager.class);

    public EcoFacturaManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
    }

    public List<ExcludedListDto> getByBillingAccount(final String id) throws PersistenceException {
        ExcludedListEntity entity = null;
        try {
            entity = new ExcludedListEntity(this);
            List<ExcludedListDto> response = entity.getByBillingAccount(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<QueryGroupDto> getGroups(final String id) throws PersistenceException {
        QueryGroupEntity entity = null;
        try {
            entity = new QueryGroupEntity(this);
            List<QueryGroupDto> response = entity.getGroups(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<QueryGroupDto> getGroups(final String id, final String type) throws PersistenceException {
        QueryGroupEntity entity = null;
        try {
            entity = new QueryGroupEntity(this);
            List<QueryGroupDto> response = entity.getGroups(id, type);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    
    public GroupDto getGroupsByService(final String id) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            GroupDto response = entity.getGroupsByService(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public GroupDto getGroupsByGrupoCug(final String id) throws PersistenceException {
        GroupEntity entity = null;
        try {
            entity = new GroupEntity(this);
            GroupDto response = entity.getGroupsByGrupoCug(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public List<QueryConfigAccountDto> getConfigAccount(final String id) throws PersistenceException {
        QueryConfigAccountEntity entity = null;
        try {
            entity = new QueryConfigAccountEntity(this);
            List<QueryConfigAccountDto> response = entity.getConfigAccount(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public int updateAccount(final Configuration data) throws PersistenceException {
        QueryConfigAccountEntity entity = null;
        try {
            entity = new QueryConfigAccountEntity(this);
            return entity.updateAccount(data);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public int deleteAccount(final long id) throws PersistenceException {
        QueryConfigAccountEntity entity = null;
        try {
            entity = new QueryConfigAccountEntity(this);
            return entity.deleteAccount(id);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public QueryConfigAccountDto findAccount(final String id) throws PersistenceException {
        QueryConfigAccountEntity entity = null;
        try {
            entity = new QueryConfigAccountEntity(this);
            QueryConfigAccountDto response = entity.findAccount(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public boolean updateSelectedByIdgc(final int selected, final String client) throws PersistenceException {
        ExcludedListEntity entity = null;
        try {
            entity = new ExcludedListEntity(this);
            return entity.updateSelected(selected, client);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public Boolean updateGroupSelected(final int selected, final int idGroup) throws PersistenceException {
        ExcludedGroupListEntity entity = null;
        try {
            entity = new ExcludedGroupListEntity(this);
            return entity.updateSelected(selected, idGroup);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public InvoiceDto findNoInvoice(final String noInvoice) throws PersistenceException {
        InvoiceEntity entity = null;
        try {
            entity = new InvoiceEntity(this);
            InvoiceDto response = entity.findAccount(noInvoice);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public String selectNotifyByIdProcess(final int idProcess) throws PersistenceException {
        ListenerDistFileEntity entity = null;
        try {
            entity = new ListenerDistFileEntity(this);
            ListenerDistFileDTO response = entity.selectByIdProcess(idProcess);
            return response.getNotifyJson();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void insertLog(final LogEcofacturaDto dto) throws PersistenceException {
        LogEcofacturaEntity entity = null;
        try {
            entity = new LogEcofacturaEntity(this);
            entity.insertLog(dto);
        } catch (PersistenceException e) {
            LOGGER.error(e.getMessage(), e);
        }
    }

    public List<LogEcofacturaDto> GetLogByDate(final LogQuery data, boolean user) throws PersistenceException {
        LogEcofacturaEntity entity = null;
        try {
            entity = new LogEcofacturaEntity(this);
            List<LogEcofacturaDto> response = null;
            if (user) {
                response = entity.GetLogByDateUser(data);
            } else {
                response = entity.GetLogByDate(data);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public void InsertSendingEcoFactura(final NotifySendingEcoFacturaDto dto) throws PersistenceException {
        NotifySendingEcoFacturaEntity entity = null;
        try {
            entity = new NotifySendingEcoFacturaEntity(this);
            entity.InsertSendingEcoFactura(dto);
        } catch (PersistenceException e) {
            LOGGER.error(e.getMessage(), e);
        }
    }
    
    public List<InvoiceList> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceAcctCodeAndBillCycle(acctCode, billCycle);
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
    
    public List<AccountBillDTO> selectAccountBillByClient(final String client) throws PersistenceException {
        AccountBillEntity entity = null;
        try {
            entity = new AccountBillEntity(this);
            List<AccountBillDTO> response = entity.selectAccountBillByClient(client);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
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
    
    public ListenerDistFileDTO selectDistFileByAcctcode(final String acctCode) throws PersistenceException {
        ListenerDistFileEntity entity = null;
        try {
            entity = new ListenerDistFileEntity(this);
            ListenerDistFileDTO response = entity.selectDistFileByAcctcode(acctCode);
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
    
    public ListenerDistFilePrintDTO ListenerDistExoPrintByAcctCycle(final String cycle,final String acctCode) throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileExoAcctAndCycle(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    public ListenerDistFilePrintDTO ListenerDistNormalPrintByAcctCycle(final String cycle,final String acctCode) throws PersistenceException {
        ListenerDistFilePrintEntity entity = null;
        try {
            entity = new ListenerDistFilePrintEntity(this);
            ListenerDistFilePrintDTO response = entity.getDistFileNormalAcctAndCycle(cycle, acctCode);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }

    public void insertLogPrintEco(final PrintInvoiceFilesDTO dto) throws PersistenceException {
        PrintInvoiceFilesEntity entity = null;
        try {
                entity = new PrintInvoiceFilesEntity(this);
                entity.insertLogPrintEco(dto);
        } catch (PersistenceException e) {
                throw new PersistenceException(e.getMessage());

        }
    }
    
    public void insertLogEcofactura(final LogEcofacturaDto dto) throws PersistenceException {
    	LogEcofacturaEntity entity = null;
        try {
                entity = new LogEcofacturaEntity(this);
                entity.insertLogEcofactura(dto);
        } catch (PersistenceException e) {
                throw new PersistenceException(e.getMessage());

        }
    }
}


