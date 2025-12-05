package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceListResume;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListParamEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class InvoiceListResumeParamEntity extends EntityBase<InvoiceListResume> {

    private final String _coreSelectNoFactura;
    private final String _coreSelectVoucher;
    private final String _coreSelectUuid;
    private final String _coreSelectSubscriber;
    private final String _coreSelectAcctCode;
    private final String _coreSelectIdentidadByCycle;
    private final String _coreSelectIdentidadInCycle;
    private final String _coreSelectCustCode;
    private final String _coreSelectCustCodeDate;
    private final String _coreSelectAcctCodeDate;
    private final String _coreSelectCustId;
    private final String _coreSelectCustCodeAndBillCycle;
    private final String _coreSelectAcctCodeAndBillCycle;
    private final String _coreSelectCustIdAndBillCycle;
    
    public InvoiceListResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectUuid = "SELECT TOTAL_AMOUNT,BILLING_GROUP,UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE UUID = ?";
        _coreSelectVoucher = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE idvoucherservice = ?";
        _coreSelectNoFactura = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE invoiceno = ?";
        _coreSelectSubscriber = "SELECT TOTAL_AMOUNT,BILLING_GROUP,UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE PRIMARYIDENTITY = ? AND PROCESS_RESUME=? AND ROWNUM < 51";
        _coreSelectAcctCode = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectIdentidadByCycle = "SELECT TOTAL_AMOUNT,BILLING_GROUP,UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,LISTENER_DIST_FILE_RESUME.CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(INVOICE_LIST_RESUME.CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,LISTENER_DIST_FILE_RESUME.PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,LISTENER_DIST_FILE_RESUME.ACCTCODE,INVOICEDATE,LISTENER_DIST_FILE_RESUME.PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO \n" +
"FROM INVOICE_LIST_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(INVOICE_LIST_RESUME.IDPROCESS=LISTENER_DIST_FILE_RESUME.ID) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE ID_PROCESS_FILE=? AND LISTENER_DIST_FILE_RESUME.ACCTCODE = ? AND ACCOUNT_INFO_3=?";
        _coreSelectIdentidadInCycle = "SELECT TOTAL_AMOUNT,BILLING_GROUP,UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,LISTENER_DIST_FILE_RESUME.CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(INVOICE_LIST_RESUME.CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,LISTENER_DIST_FILE_RESUME.PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,LISTENER_DIST_FILE_RESUME.ACCTCODE,INVOICEDATE,LISTENER_DIST_FILE_RESUME.PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO \n" +
"FROM INVOICE_LIST_RESUME JOIN LISTENER_DIST_FILE_RESUME ON(INVOICE_LIST_RESUME.IDPROCESS=LISTENER_DIST_FILE_RESUME.ID) JOIN INVOICE_COMPANIES ON(COMPANY=INVOICE_COMPANIES.ID) WHERE ID_PROCESS_FILE=? AND LISTENER_DIST_FILE_RESUME.ACCTCODE = ? AND ROWNUM < 51";
        _coreSelectCustCodeDate = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE custCode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectAcctCodeDate = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM < 51 ORDER BY CREATED DESC";
       _coreSelectCustCode = "SELECT TOTAL_AMOUNT,BILLING_GROUP,UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND PROCESS_RESUME=? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectCustId = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectCustCodeAndBillCycle = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND BILLINGCYCLEID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectAcctCodeAndBillCycle = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND BILLINGCYCLEID = ? AND ROWNUM < 2 ORDER BY CREATED DESC";
        _coreSelectCustIdAndBillCycle = "SELECT TOTAL_AMOUNT,BILLING_GROUP,uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,PROCESS_RESUME,'del_'||TO_CHAR(TO_DATE(BILLCYCLEBEGIN, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY')||'_al_'||TO_CHAR(TO_DATE(BILLCYCLEEND, 'YYYY-MM-DD HH24:MI:SS'), 'DD-MM-YYYY') AS PERIODO_FACTURADO FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND BILLINGCYCLEID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
    }

    @Override
    protected final ArrayList<InvoiceListResume> fillList(ResultSet result) throws PersistenceException {
        InvoiceListResume dto;
        ArrayList<InvoiceListResume> lista = new ArrayList<InvoiceListResume>();
        try {
            while (result.next()) {
                dto = new InvoiceListResume();
                dto.setTotalAmount(result.getString("TOTAL_AMOUNT"));
                dto.setBillingGroup(result.getString("BILLING_GROUP"));
                dto.setUuid(result.getString("UUID"));
                dto.setBillingcycleid(result.getString("BILLINGCYCLEID"));
                dto.setBillingtype(result.getString("BILLINGTYPE"));
                dto.setCompany(result.getString("NAME_COMPANY"));
                dto.setCustcode(result.getString("CUSTCODE"));
                dto.setEmailaddr(result.getString("EMAILADDR"));
                dto.setExchangerate(result.getString("EXCHANGERATE"));
                dto.setIdprocess(result.getLong("IDPROCESS"));
                dto.setSmsaddr(result.getString("SMSADDR"));
                dto.setCreatedString(result.getString("CREATED"));
                dto.setPrimaryidentity(result.getString("PRIMARYIDENTITY"));
                dto.setBillCycleBegin(result.getString("BILLCYCLEBEGIN"));
                dto.setBillCyleEnd(result.getString("BILLCYCLEEND"));
                dto.setName(result.getString("NAME"));
                dto.setAddress(result.getString("ADDRESS"));
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setInvoiceDate(result.getString("INVOICEDATE"));
                dto.setProcessResume(result.getInt("PROCESS_RESUME"));
                dto.setPeriodoFacturado(result.getString("PERIODO_FACTURADO"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<InvoiceListResume> getInvoiceNoFactura(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFactura, id);
    }
    
    public final List<InvoiceListResume> getInvoiceUuid(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectUuid, id);
    }
    
     public final List<InvoiceListResume> getInvoiceVoucher(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectVoucher, id);
    }
    
    public final List<InvoiceListResume> getInvoiceSubscriber(final int type,final String subscriber, final String current) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        if ("1".equals(current)) {
            sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        } else {
            sql = sql + " AND ROWNUM < 51 ORDER BY CREATED DESC";
        }
        return executeSelectStatement(sql, subscriber,type);
    }
    
    public final List<InvoiceListResume> getInvoiceResumeByAcctCode(final String idProcess,final String acctCode,final String group) throws PersistenceException {
        return executeSelectStatement(_coreSelectIdentidadByCycle,idProcess,acctCode,group);
    }
    
    public final List<InvoiceListResume> getAcctCodeInCycle(final String idProcess,final String acctCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectIdentidadInCycle,idProcess,acctCode);
    }
    
    public final List<InvoiceListResume> getInvoiceMsisdn(final String subscriber) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        return executeSelectStatement(sql, subscriber);
    }
    
    public final List<InvoiceListResume> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCode, acctCode, dateInit, dateEnd);
    }
    
    public final List<InvoiceListResume> getInvoiceCustCodeDate(final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeDate, custCode, dateInit, dateEnd);
    }

    public final List<InvoiceListResume> getInvoiceAcctCodeDate(final String integrationId, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeDate, integrationId, dateInit, dateEnd);
    }
            
    public final List<InvoiceListResume> getInvoiceCustCode(final int type, final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCode,custCode,type);
    }

    public final List<InvoiceListResume> getInvoiceCustId(final String custId) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustId, custId);
    }

    public final List<InvoiceListResume> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeAndBillCycle, custCode, billCycle);
    }
            
    public final List<InvoiceListResume> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeAndBillCycle, acctCode, billCycle);
    }

    public final List<InvoiceListResume> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustIdAndBillCycle, custId, billCycle);
    }
}
