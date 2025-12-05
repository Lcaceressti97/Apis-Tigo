package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG Class
 * InvoiceListParamEntity.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class InvoiceListParamEntity extends EntityBase<InvoiceList> {

    private final String _coreSelectNoFactura;
    private final String _coreSelectNoFacturaExo;
    private final String _coreSelectVoucher;
    private final String _coreSelectVoucherExo;
    private final String _coreSelectUuid;
    private final String _coreSelectSubscriber;
    private final String _coreSelectAcctCode;
    private final String _coreSelectCustCode;
    private final String _coreSelectCustCodeDate;
    private final String _coreSelectAcctCodeDate;
    private final String _coreSelectCustId;
    private final String _coreSelectCustCodeAndBillCycle;
    private final String _coreSelectAcctCodeAndBillCycle;
    private final String _coreSelectCustIdAndBillCycle;
    private final String _coreSelectNoFacturaAndAcctCode;
    private final String _coreSelectNoFacturaAndAcctCodeExo;
    private final String _coreSelectAcctCode2;

    public InvoiceListParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectUuid = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE uuid = ?";
        _coreSelectVoucher = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE.ACCOUNT_CATEGORY, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE.ID) WHERE INVOICE_LIST.idvoucherservice = ?";
        _coreSelectVoucherExo = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE_EXONERADOS ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE_EXONERADOS.ID) WHERE INVOICE_LIST.idvoucherservice = ?";
        _coreSelectNoFactura = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE.ACCOUNT_CATEGORY FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE.ID) WHERE INVOICE_LIST.invoiceno = ?";
        _coreSelectNoFacturaAndAcctCode = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE.ACCOUNT_CATEGORY FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE.ID) WHERE INVOICE_LIST.invoiceno = ? and INVOICE_LIST.acctcode = ?";
        _coreSelectNoFacturaExo = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE_EXONERADOS ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE_EXONERADOS.ID) WHERE INVOICE_LIST.invoiceno = ?";
        _coreSelectNoFacturaAndAcctCodeExo = "SELECT INVOICE_LIST.uuid,INVOICE_LIST.billingcycleid,INVOICE_LIST.billingtype,INVOICE_COMPANIES.name_company,INVOICE_LIST.custcode,INVOICE_LIST.custid,INVOICE_LIST.custtype,INVOICE_LIST.emailaddr,INVOICE_LIST.exchangerate,INVOICE_LIST.idprocess,INVOICE_LIST.smsaddr,INVOICE_LIST.invoiceid,INVOICE_LIST.billmedium,INVOICE_LIST.change,TO_CHAR(INVOICE_LIST.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,INVOICE_LIST.primaryidentity,INVOICE_LIST.prevbalance,INVOICE_LIST.billcyclebegin,INVOICE_LIST.billcycleend,INVOICE_LIST.name,INVOICE_LIST.address,INVOICE_LIST.subtotal,INVOICE_LIST.acctcode,INVOICE_LIST.invoicedate,INVOICE_LIST.invoiceno,INVOICE_LIST.idvoucherservice,INVOICE_LIST.cai,INVOICE_LIST.items,INVOICE_LIST.tax, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(INVOICE_LIST.COMPANY=INVOICE_COMPANIES.ID) JOIN LISTENER_DIST_FILE_EXONERADOS ON (INVOICE_LIST.idprocess = LISTENER_DIST_FILE_EXONERADOS.ID) WHERE INVOICE_LIST.invoiceno = ? and INVOICE_LIST.acctcode = ?";

        _coreSelectSubscriber = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE PRIMARYIDENTITY = ? ";
        _coreSelectAcctCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM<51 ORDER BY CREATED DESC";
        _coreSelectCustCodeDate = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE custCode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM<51 ORDER BY CREATED DESC";

        _coreSelectAcctCodeDate = "SELECT IL.uuid,IL.billingcycleid,IL.billingtype,name_company,IL.custcode,IL.custid,IL.custtype,IL.emailaddr,IL.exchangerate,IL.idprocess,IL.smsaddr,IL.invoiceid,IL.billmedium,IL.change,TO_CHAR(IL.created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,IL.primaryidentity,IL.prevbalance,IL.billcyclebegin,IL.billcycleend,IL.name,IL.address,IL.subtotal,IL.acctcode,IL.invoicedate,IL.invoiceno,IL.idvoucherservice,IL.cai,IL.items,IL.tax, LDF.DATECBS FROM INVOICE_LIST IL JOIN INVOICE_COMPANIES ON(COMPANY=ID) left join LISTENER_DIST_FILE LDF ON (LDF.ID = IL.IDPROCESS) WHERE IL.acctcode = ? AND CREATED BETWEEN ? AND ? AND ROWNUM<51 ORDER BY IL.CREATED DESC";
        //_coreSelectCustCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND ROWNUM < 101 ORDER BY CREATED DESC";

        _coreSelectCustCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND BILLINGCYCLEID = ? ORDER BY CREATED DESC";
        _coreSelectCustId = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectCustCodeAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND BILLINGCYCLEID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectAcctCodeAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND BILLINGCYCLEID = ? AND ROWNUM < 2 ORDER BY CREATED DESC";
        _coreSelectCustIdAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND BILLINGCYCLEID = ? AND ROWNUM < 51 ORDER BY CREATED DESC";
        _coreSelectAcctCode2 = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS createdStr,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5 FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE ACCTCODE = ? AND ROWNUM < 101 ORDER BY CREATED DESC";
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
                dto.setCreatedString(result.getString("createdStr"));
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
                if (hasColumn(result, "DATECBS")) {
                    dto.setDateCbs(result.getDate("DATECBS"));
                }
                if (hasColumn(result, "ACCOUNT_CATEGORY")) {
                    dto.setAccountCategory(result.getString("ACCOUNT_CATEGORY"));
                }

                if (hasColumn(result, "ACCOUNT_INFO_1")) {
                    dto.setAccountInfo1(result.getString("ACCOUNT_INFO_1"));
                }
                if (hasColumn(result, "ACCOUNT_INFO_2")) {
                    dto.setAccountInfo2(result.getString("ACCOUNT_INFO_2"));
                }
                if (hasColumn(result, "ACCOUNT_INFO_3")) {
                    dto.setAccountInfo3(result.getString("ACCOUNT_INFO_3"));
                }
                if (hasColumn(result, "ACCOUNT_INFO_4")) {
                    dto.setAccountInfo4(result.getString("ACCOUNT_INFO_4"));
                }
                if (hasColumn(result, "ACCOUNT_INFO_5")) {
                    dto.setAccountInfo5(result.getString("ACCOUNT_INFO_5"));
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public static boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData rsmd = rs.getMetaData();
        int columns = rsmd.getColumnCount();
        for (int x = 1; x <= columns; x++) {
            if (columnName.equals(rsmd.getColumnName(x))) {
                return true;
            }
        }
        return false;
    }

    /*getInvoiceNoFactura method: Used to obtain the invoices by number from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceNoFactura(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFactura, id);
    }

    /*getInvoiceNoFactura method: Used to obtain the invoices by number from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceNoFacturaAndAcctCode(final String id, final String acctCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFacturaAndAcctCode, id, acctCode);
    }

    /*getInvoiceNoFactura method: Used to obtain the invoices by number from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceNoFacturaExo(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFacturaExo, id);
    }

    /*getInvoiceNoFactura method: Used to obtain the invoices by number from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceNoFacturaAndAcctCodeExo(final String id, final String acctCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFacturaAndAcctCodeExo, id, acctCode);
    }

    /*getInvoiceUuid method: Used to obtain the invoices as List of InvoiceList by uuid from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceUuid(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectUuid, id);
    }

    /*getInvoiceVoucher method: Used to obtain the invoices as List of InvoiceList by voucher from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceVoucher(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectVoucher, id);
    }

    public final List<InvoiceList> getInvoiceVoucherExo(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectVoucherExo, id);
    }

    /*getInvoiceSubscriber method: Used to obtain the invoices as List of InvoiceList by subscriber from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceSubscriber(final String subscriber, final String current) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        if ("1".equalsIgnoreCase(current)) {
            sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        } else {
            sql = sql + " AND ROWNUM < 51 ORDER BY CREATED DESC";
        }
        return executeSelectStatement(sql, subscriber);
    }

    /*getInvoiceMsisdn method: Used to obtain the invoices as List of InvoiceList by msisdn from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceMsisdn(final String subscriber) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        return executeSelectStatement(sql, subscriber);
    }

    /*getInvoiceAcctCode method: Used to obtain the invoices as List of InvoiceList by account code from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCode, acctCode, dateInit, dateEnd);
    }

    /*getInvoiceCustCodeDate method: Used to obtain the invoices as List of InvoiceList by customer code from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceCustCodeDate(final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeDate, custCode, dateInit, dateEnd);
    }

    /*getInvoiceAcctCodeDate method: Used to obtain the invoices as List of InvoiceList by account code and date from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceAcctCodeDate(final String integrationId, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeDate, integrationId, dateInit, dateEnd);
    }

    /*getInvoiceCustCode method: Used to obtain the invoices as List of InvoiceList by customer code from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceCustCode(final String custCode, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCode, custCode, cycle);
    }

    /*
    public final List<InvoiceList> getInvoiceCustCode(final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCode, custCode);
    }
     */
 /*getInvoiceCustId method: Used to obtain the invoices as List of InvoiceList by customer id from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceCustId(final String custId) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustId, custId);
    }

    /*getInvoiceCustCodeAndBillCycle method: Used to obtain the invoices as List of InvoiceList by customer code and bill cicle from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeAndBillCycle, custCode, billCycle);
    }

    /*getInvoiceAcctCodeAndBillCycle method: Used to obtain the invoices as List of InvoiceList by account code and bill cicle from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeAndBillCycle, acctCode, billCycle);
    }

    /*getInvoiceCustIdAndBillCycle method: Used to obtain the invoices as List of InvoiceList by customer id and bill cicle from INVOICE_LIST table */
    public final List<InvoiceList> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustIdAndBillCycle, custId, billCycle);
    }

    public final List<InvoiceList> getInvoiceAcctCode(final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCode2, custCode);
    }
}
