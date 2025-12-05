package hn.tigo.com.ecofactura.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.InvoiceList;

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

public class InvoiceListParamEntity extends EntityBase<InvoiceList> {

    private final String _coreSelectNoFactura;
    private final String _coreSelectVoucher;
    private final String _coreSelectSubscriber;
    private final String _coreSelectAcctCode;
    private final String _coreSelectCustCode;
    private final String _coreSelectCustCodeDate;
    private final String _coreSelectCustId;
    private final String _coreSelectCustCodeAndBillCycle;
    private final String _coreSelectAcctCodeAndBillCycle;
    private final String _coreSelectCustIdAndBillCycle;

    public InvoiceListParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectVoucher = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE idvoucherservice = ?";
        _coreSelectNoFactura = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE invoiceno = ?";
        _coreSelectSubscriber = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE PRIMARYIDENTITY = ?";
        _coreSelectAcctCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? ORDER BY CREATED DESC";
        _coreSelectCustCodeDate = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE custCode = ? AND CREATED BETWEEN ? AND ? ORDER BY CREATED DESC";
       _coreSelectCustCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectCustId = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectCustCodeAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND BILLINGCYCLEID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectAcctCodeAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax,ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND BILLINGCYCLEID = ? AND ROWNUM < 2 ORDER BY CREATED DESC";
        _coreSelectCustIdAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND BILLINGCYCLEID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";   
    }

    @Override
    protected final ArrayList<InvoiceList> fillList(ResultSet result) throws PersistenceException {
        InvoiceList dto;
        ArrayList<InvoiceList> lista = new ArrayList<InvoiceList>();
        try {
            while (result.next()) {
                dto = new InvoiceList();
                dto.setUuid(result.getString("uuid"));
                dto.setBillingcycleid(result.getString("billingcycleid"));
                dto.setBillingtype(result.getString("billingtype"));
                dto.setCompany(result.getString("name_company"));
                dto.setCustcode(result.getString("custcode"));
                dto.setCustid(result.getString("custid"));
                dto.setCusttype(result.getString("custtype"));
                dto.setEmailaddr(result.getString("emailaddr"));
                dto.setExchangerate(result.getString("exchangerate"));
                dto.setIdprocess(result.getLong("idprocess"));
                dto.setSmsaddr(result.getString("smsaddr"));
                dto.setInvoiceid(result.getString("invoiceid"));
                dto.setBillmedium(result.getString("billmedium"));
                dto.setCharge(result.getString("change"));
                dto.setCreatedString(result.getString("created"));
                dto.setPrimaryidentity(result.getString("primaryidentity"));
                dto.setPrevbalance(result.getString("prevbalance"));
                dto.setBillCycleBegin(result.getString("billcyclebegin"));
                dto.setBillCyleEnd(result.getString("billcycleend"));
                dto.setName(result.getString("name"));
                dto.setAddress(result.getString("address"));
                dto.setSubTotal(result.getString("subtotal"));
                dto.setAcctCode(result.getString("acctcode"));
                dto.setInvoiceDate(result.getString("invoicedate"));
                dto.setInvoiceNo(result.getString("invoiceno"));
                dto.setIdVoucherService(result.getString("idvoucherservice"));
                dto.setCai(result.getString("cai"));
                dto.setItems(result.getString("items"));
                dto.setTax(result.getString("tax"));
		        dto.setTypeDocument("Billing");
                dto.setAccountInfo5(result.getString("ACCOUNT_INFO_5"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //getInvoiceNoFactura Methods: Used to obtain one List of InvoiceList finded by id from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceNoFactura(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFactura, id);
    }
    
    //getInvoiceVoucher Methods: Used to obtain one List of InvoiceList finded by voucher id from INVOICE_LIST table
     public final List<InvoiceList> getInvoiceVoucher(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectVoucher, id);
    }
    
    //getInvoiceSubscriber Methods: Used to obtain one List of InvoiceList finded by subscriber from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceSubscriber(final String subscriber, final String current) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        if ("1".equals(current)) {
            sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        } else {
            sql = sql + " AND ROWNUM < 7 ORDER BY CREATED DESC";
        }
        return executeSelectStatement(sql, subscriber);
    }
    
    //getInvoiceAcctCode Methods: Used to obtain one List of InvoiceList finded by account code and date range from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCode, acctCode, dateInit, dateEnd);
    }
    
    //getInvoiceCustCodeDate Methods: Used to obtain one List of InvoiceList finded by customer code and date range from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceCustCodeDate(final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeDate, custCode, dateInit, dateEnd);
    }

    //getInvoiceCustCode Methods: Used to obtain one List of InvoiceList finded by customer code from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceCustCode(final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCode, custCode);
    }

    //getInvoiceCustId Methods: Used to obtain one List of InvoiceList finded by customer id from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceCustId(final String custId) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustId, custId);
    }

    //getInvoiceCustCodeAndBillCycle Methods: Used to obtain one List of InvoiceList finded by customer code and bill cycle from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeAndBillCycle, custCode, billCycle);
    }

    //getInvoiceAcctCodeAndBillCycle Methods: Used to obtain one List of InvoiceList finded by account code and bill cycle from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeAndBillCycle, acctCode, billCycle);
    }

    //getInvoiceCustIdAndBillCycle Methods: Used to obtain one List of InvoiceList finded by custId and bill cycle from INVOICE_LIST table
    public final List<InvoiceList> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustIdAndBillCycle, custId, billCycle);
    }
}
