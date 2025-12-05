package hn.com.tigo.notes.manager;

import hn.com.tigo.core.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.notes.dto.AccountBillDTO;
import hn.com.tigo.notes.dto.InvoiceList;
import hn.com.tigo.core.invoice.entity.InvoiceLogProcessEntity;
import hn.com.tigo.notes.dto.ListenerDistFileParamDTO;
import hn.com.tigo.notes.dto.NotasModel;
import hn.com.tigo.notes.entity.AccountBillEntity;
import java.util.List;
import javax.sql.DataSource;
import hn.com.tigo.notes.entity.InvoiceListEntity;
import hn.com.tigo.notes.entity.InvoiceListParamEntity;
import hn.com.tigo.notes.entity.ListenerDistFileEntity;
import hn.com.tigo.notes.entity.ListenerDistFileParamEntity;
import hn.com.tigo.notes.entity.NotasEntity;
import hn.com.tigo.notes.entity.ParametersEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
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

    //Used to obtain an invoice by subscriber and cycle
    public String getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        InvoiceListEntity entity = null;
        try {
            entity = new InvoiceListEntity(this);
            List<InvoiceList> response = entity.getInvoice(subscriber, cycle);
            if (response.isEmpty()) {
                return null;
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
    public ListenerDistFileParamDTO selectById(final long id) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            ListenerDistFileParamDTO response = entity.selectById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

    // Used to obtain a List of InvoiceList by subscriber
    public List<InvoiceList> getInvoiceSubscriber(final String subscriber, final String current) throws PersistenceException {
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
    
    // Used to obtain a NotasModel by id
    public NotasModel selectByNoteId(final String id) throws PersistenceException {
        NotasEntity entity = null;
        try {
            entity = new NotasEntity(this);
            NotasModel response = entity.selectByNoteId(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }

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
    
    public List<NotasModel> getNotesByRan(final String integratioId,final String tipoDocumento,final Date dateInit,final Date dateEnd) throws PersistenceException {
        NotasEntity entity = null;
        try {
            entity = new NotasEntity(this);
            List<NotasModel> response = entity.postInvoiceReceibablePayable(integratioId,tipoDocumento,dateInit,dateEnd);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Obtain a list of notes by a range of dates
    public List<InvoiceList> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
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

    // Method for get a List of InvoiceList filtering by customer code and bill cicle
    public List<InvoiceList> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustCodeAndBillCycle(custCode, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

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

     // Method for get a List of InvoiceList filtering by account code and bill cicle
    public List<InvoiceList> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = entity.getInvoiceCustIdAndBillCycle(custId, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // Obtain a List of ListenerDistFileParamDTO filtering by customer code or subscriber
    public List<ListenerDistFileParamDTO> ListenerDistFileParam(final String query,final String param) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            List<ListenerDistFileParamDTO> response = null;
            if ("custcode".equals(query)) {
                response = entity.getDistParamByCustCode(param);
            } 
            if ("primaryidentity".equals(query)) {
                response = entity.getDistParamBySubs(param);
            }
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
            response = entity.getDistParamBySubs(param);
            if(response.isEmpty()){
                response = entity.getDistBySms(param);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    // Obtain a List of ListenerDistFileParamDTO fileting by subscriber or sms
    public List<ListenerDistFileParamDTO> getDistParamBySubs(final String param) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            List<ListenerDistFileParamDTO> response = null;
            response = entity.getDistParamBySubs(param);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
    //Insert one Note
    public void insertNotes(final NotasModel dto) throws PersistenceException {
        NotasEntity entity = null;
        try {
            entity = new NotasEntity(this);
            entity.insertNotes(dto);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
    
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
    public List<InvoiceList> NoAndVoucherInvoice(final String type,final String id) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceList> response = null;
            if ("invoiceno".equals(type)) {
                response = entity.getInvoiceNoFactura(id);
            } 
            if ("idvoucherservice".equals(type)) {
                response = entity.getInvoiceVoucher(id);
            }
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // get a List of InvoiceList finded by customer code and date ranges
    public List<InvoiceList> getInvoiceCustCodeDate(final String type,final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        try {
            List<InvoiceList> response = null;
            if ("Billing".equals(type)) {
                InvoiceListParamEntity entity = null;
                entity = new InvoiceListParamEntity(this);
                response = entity.getInvoiceCustCodeDate(custCode,dateInit,dateEnd);
            } 
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // get a List of InvoiceList finded by account code and date ranges
    public List<InvoiceList> getInvoiceAcctCodeDate(final String type,final String integrationId, final Date dateInit, final Date dateEnd) throws PersistenceException {
        try {
            List<InvoiceList> response = null;
            if ("Billing".equals(type)) {
                InvoiceListParamEntity entity = null;
                entity = new InvoiceListParamEntity(this);
                response = entity.getInvoiceAcctCodeDate(integrationId,dateInit,dateEnd);
            } 
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
    
    // get a List of NotasModel finded by customer code and date ranges
    public List<NotasModel> getInvoiceCustCodeDateNote(final String type,final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        try {
            List<NotasModel> response = null;
            if ("Debit Note".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getInvoiceReceibablePayable(custCode,"ND",dateInit,dateEnd);
            }
            if ("Credit Note".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getInvoiceReceibablePayable(custCode,"NC",dateInit,dateEnd);
            }
            if ("all".equals(type)) {
                NotasEntity entity = null;
                entity = new NotasEntity(this);
                response = entity.getAllNotes(custCode,dateInit,dateEnd);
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
    
    // get a ListenerDistFileParamDTO finded by id
    public ListenerDistFileParamDTO getListenerDistFileByIdProcessFile(final String idProcessFile) throws PersistenceException {
        ListenerDistFileParamEntity entity = null;
        try {
            entity = new ListenerDistFileParamEntity(this);
            return entity.selectByIdProcessFile(Long.parseLong(idProcessFile));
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
}
