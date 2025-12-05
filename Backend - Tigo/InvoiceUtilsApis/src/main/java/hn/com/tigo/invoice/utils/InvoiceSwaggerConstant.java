package hn.com.tigo.invoice.utils;

/**
 * Class InvoiceSwaggerConstant Used for swagger definitions on apis
 * @author HIGHTECH
 */
public class InvoiceSwaggerConstant {
    /*PARAMS*/
    public static final String STATUS = "status";
    public static final String NOMBRE_M = "nombreMen";
    public static final String QUERY = "query";
    public static final String VALID_QUERY = "Valid name for a directory";
    public static final String REFERENCE_VALID_DIR="value a valid name for a directory";
    public static final String CICLO = "ciclo";
    public static final String ID = "id";
    public static final String CLIENTE = "cliente";
    public static final String USER = "user";
    public static final String COMMENT = "comment";
    public static final String ID_PROCESS = "idProcess";
    public static final String VALUE_CLIENTE = "Customer name";
    public static final String PERIODO = "periodo";
    public static final String FORMAT_PERIODO = "format value yyyymm";
    public static final String TIPO = "tipo";
    public static final String TIPO_VALUE_ALL_ID = "tipo all or id acuse";    
    public static final String SUBSCRIBER = "subscriber";
    public static final String PARAM = "param";
    public static final String CYCLE = "cycle";
    public static final String FORMAT_CYCLE = "format value yyyyMMdd";
    public static final String UUID = "uuid";    
    public static final String FORMAT_UUID = "format UUID";
    public static final String CUSTCODE = "custCode";
    public static final String FORMAT_CUSTCODE = "only format ID-RTN";
    public static final String CUSTID = "custId";
    public static final String BILLCYCLE = "billCycle";
    public static final String CURRENT = "current";
    public static final String DATE_INIT = "dateInit";
    public static final String DATE_END = "dateEnd";
    public static final String ACCT_CODE = "acctCode";
    public static final String MSISDN = "msisdn";
    public static final String INTEGRATION_ID = "integrationId";
    public static final String FORMAT_NO_INVOICE = "format 000-000-00-00000000 OR 00000000";
    public static final String TYPE = "type";
    public static final String TYPE_APROBACION = "typeAprobacion"; 
    public static final String ID_CICLE = "idCycle";     
    public static final String TYPE_CICLE = "tCycle";
    public static final String TYPE_BUSQUEDA = "tBusqueda";        
    public static final String FORMAT_TYPE = "Valid: billing - payable - receibable";
    public static final String FORMAT_TYPE_NOINVOICE = "Valid: invoiceno - idvoucherservice";
    public static final String BILLING = "billing";
    public static final String PAYABLE = "payable";
    public static final String RECEIBABLE = "receibable";
    public static final String PATH = "path";
    public static final String ID_TRX = "idTrx";
    public static final String FORMAT_PATH = "format value /path/to/xm/file/";
    public static final String FORMAT_STATUS = "format value 1 - 0";
    public static final String TYPE_PROCESS = "typeProcess";
    public static final String VALID_NUMERIC = "Numeric type";
    public static final String VALID_STRING = "String allowed";
    
    /** Attribute that determine the Constant ERROR_302_MESSAGE. */
    public static final String ERROR_302_MESSAGE = "Found";
    
    /** Attribute that determine the Constant ERROR_400_MESSAGE. */
    public static final String ERROR_400_MESSAGE = "Bad request";
    
    /** Attribute that determine the Constant ERROR_401_MESSAGE. */
    public static final String ERROR_401_MESSAGE = "Unauthorized";
    
    /** Attribute that determine the Constant ERROR_403_MESSAGE. */
    public static final String ERROR_403_MESSAGE = "Forbidden";
    
    /** Attribute that determine the Constant ERROR_404_MESSAGE. */
    public static final String ERROR_404_MESSAGE = "Not Found";
    
    /** Attribute that determine the Constant ERROR_500_MESSAGE. */
    public static final String ERROR_500_MESSAGE = "Internal server error";
    
    /** Attribute that determine the Constant CREATE_NOTE_200. */
    public static final String EMAILS_NOTIFY_200 = "EmailsNotify completed successfully";
    
    /** Attribute that determine the Constant CREATE_NOTE_200. */
    public static final String CREATE_NOTE_200 = "createNotes completed successfully";
    
    /** Attribute that determine the Constant CREATE_NOTE_VALUE. */
    public static final String CREATE_NOTE_VALUE = "create new note, table NOTES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GENERAL_INVOICE_200. */
    public static final String GENERAL_INVOICE_200 = "queryGeneralInvoice completed successfully";
    
    /** Attribute that determine the Constant GENERAL_INVOICE_VALUE. */
    public static final String GENERAL_INVOICE_VALUE = "";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String LOG_INVOICE_PROCESS_200 = "Log invoice process, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String LOG_INVOICE_PROCESS_VALUE = "create log invoice process, table LOG_INVOICE_PROCESS db INVOICE_CONFIG";

    /** Attribute that determine the Constant ADD_NEW_CYCLE_200. */
    public static final String ADD_NEW_CYCLE_200 = "Process files cycle cycle, completed successfully";
    
    /** Attribute that determine the Constant ADD_NEW_CYCLE_VALUE. */
    public static final String ADD_NEW_CYCLE_VALUE = "Create new process files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant UPDATE_LISTENER_PROCESS_200. */
    public static final String UPDATE_LISTENER_PROCESS_200 = "Process files, updated successfully";
    
    /** Attribute that determine the Constant UPDATE_GET_XML_File_200 */
    public static final String GET_XML_File_200 = "Get by FTP an xml searching for it by file path";
    
    /** Attribute that determine the Constant LISTENER_PROCESS_200. */
    public static final String LISTENER_PROCESS_200 = "FTP file list , successfully";
    
    /** Attribute that determine the Constant UPDATE_LISTENER_PROCESS_VALUE. */
    public static final String UPDATE_LISTENER_PROCESS_VALUE = "Update process files, table INVOICE_COMPANIES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant ADD_ACUSE_200. */
    public static final String ADD_ACUSE_200 = "postAddAcuse completed successfully";
    
    /** Attribute that determine the Constant ADD_ACUSE_VALUE. */
    public static final String ADD_ACUSE_VALUE = "Add acuse, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant UPDATE_ACUSE_200. */
    public static final String UPDATE_ACUSE_200 = "Update acuse, completed successfully";
    
    /** Attribute that determine the Constant UPDATE_ACUSE_VALUE. */
    public static final String UPDATE_ACUSE_VALUE = "Update acuse, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant DELETE_ACUSE_200. */
    public static final String DELETE_ACUSE_200 = "Delete acuse, completed successfully";
    
    /** Attribute that determine the Constant DELETE_ACUSE_VALUE. */
    public static final String DELETE_ACUSE_VALUE = "Delete acuse, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant CREATE_PROCESS_200. */
    public static final String CREATE_PROCESS_200 ="Process for an invoice created, completed successfully";
    
    /** Attribute that determine the Constant CREATE_PROCESS_VALUE. */
    public static final String CREATE_PROCESS_VALUE = "Create a process for an invoice that can be recurring and non-recurring";
    
    /** Attribute that determine the Constant CREATE_AUTOMATIC_PROCESS. */
    public static final String CREATE_AUTOMATIC_PROCESS = "Create a process automatic, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_LIST_SFTP_FILES. */
    public static final String GET_LIST_SFTP_FILES = "Get list of xml files in FTP server";
            
    /** Attribute that determine the Constant GET_XML_FILE. */
    public static final String GET_XML_FILE = "Get the xml file from the FTP server";
    
    /** Attribute that determine the Constant GET_XML_FILE. */
    public static final String GET_STATUS_PROCESS_FILE = "Get status process file";
    
     /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String RE_PROCESS_FILE = "Reprocess invoice bill run normal";

    /** Attribute that determine the Constant GET_COMPANIES_200. */
    public static final String GET_COMPANIES_200 = "Get all companies, completed successfully";
    
    /** Attribute that determine the Constant GET_COMPANIES_VALUE. */
    public static final String GET_COMPANIES_VALUE = "Get all companies, table INVOICE_COMPANIES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_COMPANIES_VALUE. */
    public static final String GET_GRAFT_VALUE = "Get cycle data for graft, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_CONFIG_STATUS_200. */
    public static final String GET_CONFIG_STATUS_200 = "Get all invoice status, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_CONFIG_STATUS_VALUE = "Get all invoice status, table INVOICE_CONFIG_STATUS db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_LISTENER_DIST_FILE_200 = "Distribution of files by cycle and parameter to search, completed successfully";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_200. */
    public static final String GET_STATS_RESUME_200 = "Get stats process invoice resume, completed successfully";
    
    /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String GET_STATS_RESUME_VALUE = "Get stats invoice resume for a given cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_XML_DATABASE_FILE_200 = "Get from the database an xml";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_XML_FILE_VALUE = "get from the database an xml filtering id.";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_XML_FILE_VAL = "get from the database an xml filtering by subscription and cycle..";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_LISTENER_DIST_FILE_VALUE = "Get distribution of files by cycle and parameter to search, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String LISTENER_DIST_FILE_PRE_200 = "Get pre-invoice records, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String LISTENER_DIST_FILE_PRE_VALUE = "Get pre-invoice records, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String LISTENER_PROCESS_FILE_200 = "Get all processed files completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String LISTENER_PROCESS_FILE_VALUE = "Get all processed files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_EXIST_CLIENT_200 = "Exists client in accuses, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_EXIST_CLIENT_VALUE = "Exists client in accuses, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ACUSES_FULL_200 = "Get acuses names, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ACUSES_FULL_VALUE = "Get accuse names, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ACUSES_200 = "Get all acuses, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ACUSES_VALUE = "Get all accuse by period and cycle, table REGISTRO_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_STATS_MESS_200 = "Get stats messengers, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_STATS_MESS_VALUE = "Get stats messengers, table MENSAJEROS_ACUSES,REGISTROS_ACUESES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_STATS_ACUSES_200 = "Get acuses by period and cycle, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_STATS_ACUSES_VALUE = "Get acuses by period and cycle, table INVOICE_COMPANIES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ALL_PER_CYCLES_200 = "Get all periodos and ciclos, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ALL_PER_CYCLES_VALUE = "Get all period and cycles, table V_PERIODOS_CICLOS db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ALL_MESS_200 = "Get all messengers, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ALL_MESS_VALUE = "Get all messengers, table MENSAJEROS_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ALL_MOTIVOS_200 = "Get all the reasons accuse, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ALL_MOTIVOS_VALUE = "Get all the reasons accuse, table MOTIVOS_ACUSES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_INVOICE_PDF_SUBS_CYCLE_200 = "Invoice PDF, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_INVOICE_PDF_SUBS_CYCLE_VALUE = "Get Invoice PDF by subscriber and cycle, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_NOTES_RAN_200. */
    public static final String GET_NOTES_RAN_200 = "Get notes by date range, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_INVOICE_PDF_UUID_200 = "Invoice PDF by uuid, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_INVOICE_PDF_UUID_VALUE = "Get Invoice PDF by uuid, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String STATS_CYCLE_FTP_200 = "Ftp errors stats, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String STATS_CYCLE_FTP_VALUE = "Get ftp errors stats, tables LISTENER_DIST_FILE,LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String STATS_BY_CYCLE_200 = "All stats errors, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String STATS_BY_CYCLE_VALUE = "Get all stats errors by cycle, table INVOICE_COMPANIES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_ALL_STATS_200 = "Files processed error and success stats, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_ALL_STATS_VALUE = "Files processed error and success stats, table LISTENER_PROCESS_FILE, LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_CUSTCODE_200 = "Invoices by custCode, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_CUSTCODE_VALUE = "Get invoices by custCode, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_CUSTID_200 = "Invoices by custId, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_CUSTID_VALUE = "Get invoices by custId, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_CUSTC_CYCLE_200 = "Invoice by custCode completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_CUSTC_CYCLE_VALUE = "Get invoice by custCode and billCycle, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_CUSTID_CYCLE_200 = "Invoice by custId and billCycle completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_CUSTID_CYCLE_VALUE = "Get invoice by custId and billCycle, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_SUBS_200 = "Invoices by subscriber, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_SUBS_VALUE = "Get invoices by subscriber, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String INVOICE_STATUS_200 = "Invoice status by subscriber, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String INVOICE_STATUS_VALUE = "Get invoice status by subscriber, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_ACCTCODE_200 = "invoice by acctCode and start and end dates, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_ACCTCODE_VALUE = "Get invoice by acctCode and start and end dates, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String PRE_INVOICE_PDF_BY_ID_200 = "Prefactura by id, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String PRE_INVOICE_PDF_BY_ID_VALUE = "Get Prefactura by id, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String CONFIG_ACCOUNT_200 = "Config Account, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String CONFIG_ACCOUNT_VALUE = "Get config Account";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_NO_INVOICE_200 = "Invoice by id, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_NO_INVOICE_VALUE = "Get invoice by id, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String PDF_INVOICE_BY_NO_200 = "Invoice PDF by id, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String PDF_INVOICE_BY_NO_VALUE = "Get invoice PDF by id, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_INTEGRATIONID_200 = "queryByIntegrationId completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_INTEGRATIONID_VALUE = "";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_INTEGRATIONID_200 = "Invoice by custId and billCycle completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_INTEGRATIONID_VALUE = "Get invoice by custId and billCycle, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String RE_PROCESS_FILE_200 = "Process a specific invoice for a specific cycle, completed successfully";
    
    public static final String XML_EXAMPLE = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>n<BILL_INFO>n<XML_INFO>n<RELEASE>3.0</RELEASE>n<RELEASE_DT>20140301 00:00:00</RELEASE_DT>n</XML_INFO>n<OPER_INFO>n<OPER_ADDR>n<ADDR1/>n<ZONE/>n<MUNCIPAL/>n<DEPARTMENT/>n<REGION/>n<COUNTRY/>n<FULL_ADD><![CDATA[       ]]></FULL_ADD>n</OPER_ADDR>n<OPER_VATNO/>n<OPER_NRC/>n<OPER_URL/>n<AUTH_TEXT/>n</OPER_INFO>n<BILL_CYCLE_INFO>n<BILL_CYCLE_ID>20210126</BILL_CYCLE_ID>n<BILL_CYCLE_BEGIN>20210126 00:00:00</BILL_CYCLE_BEGIN>n<BILL_CYCLE_END>20210226 00:00:00</BILL_CYCLE_END>n<DUE_DATE>20210328 00:00:00</DUE_DATE>n</BILL_CYCLE_INFO>n<BILL_RUN>n<BILL_CYCLE_INFO>n<BILL_CYCLE_ID>20210126</BILL_CYCLE_ID>n<BILL_CYCLE_BEGIN>20210126 00:00:00</BILL_CYCLE_BEGIN>n<BILL_CYCLE_END>20210226 00:00:00</BILL_CYCLE_END>n<DUE_DATE>20210328 00:00:00</DUE_DATE>n<PERIOD_SERVICE>202102</PERIOD_SERVICE>n</BILL_CYCLE_INFO>n<BILL_PROP>n<INVOICE_ID>751000000009123224</INVOICE_ID>n<INVOICE_NO>19123224</INVOICE_NO>n<INVOICE_DATE>20210226 00:00:00</INVOICE_DATE>n<FROM_DATE>20210126 00:00:00</FROM_DATE>n<TO_DATE>20210226 00:00:00</TO_DATE>n<DUE_DATE>20210328 00:00:00</DUE_DATE>n<LANG>Spanish</LANG>n<CURRENCY>USD</CURRENCY>n<BILL_MEDIUM>1000000000</BILL_MEDIUM>n<BILL_INSERT>0000000000</BILL_INSERT>n<BILL_TYPE>Normal Bill Run</BILL_TYPE>n<PRINT_CORR_ID> 0</PRINT_CORR_ID>n<TAX_CORR_ID> 0</TAX_CORR_ID>n<EXCHANGE_RATE>24.2402</EXCHANGE_RATE>n<AUTH_TEXT/>n<NPE>020700000345017327961191232246</NPE>n<NET>1732796119123224</NET>n<NPE_TTP/>n</BILL_PROP>n<CUSTOM_INFO>n<CUST_GENDER>masculino</CUST_GENDER>n<CUST_TYPE>Cliente Corporativo</CUST_TYPE>n<CUST_LEVEL>estándar</CUST_LEVEL>n<CUST_ID>101520000130194552</CUST_ID>n<COMP_REGISTRATION_ID>08019012525344</COMP_REGISTRATION_ID>n<CUST_CODE>528362ASHN</CUST_CODE>n<COMPANY_NAME><![CDATA[ ]]></COMPANY_NAME>n<CUST_NAME>n<TITLE/>n<FIRST_NAME><![CDATA[TODOMOVIL SA DE CV]]></FIRST_NAME>n<FULL_NAME><![CDATA[TODOMOVIL SA DE CV  ]]></FULL_NAME>n</CUST_NAME>n</CUSTOM_INFO>n<ACCT_INFO>n<ACCT_PROP>n<ACCT_ID>101520000942288141</ACCT_ID>n<ACCT_CODE>6017327961</ACCT_CODE>n<ACCT_NAME>n<TITLE><![CDATA[Mr.]]></TITLE>n<FIRST_NAME/>n<FULL_NAME><![CDATA[  ]]></FULL_NAME>n</ACCT_NAME>n<ADDRESSTYPE>n<ADDR1/>n<ZONE/>n<MUNCIPAL/>n<DEPARTMENT/>n<REGION/>n<COUNTRY/>n<FULL_ADD><![CDATA[       ]]></FULL_ADD>n</ADDRESSTYPE>n<ACCOUNT_CURR>USD</ACCOUNT_CURR>n<ACCOUNT_CATEGORY><![CDATA[0]]></ACCOUNT_CATEGORY>n<BUSINESS_UNIT><![CDATA[0]]></BUSINESS_UNIT>n<ROUTE_ID><![CDATA[301]]></ROUTE_ID>n<PAY_METHOD>pago activa</PAY_METHOD>n<PRINT_VATNO/>n<PRINT_RTN/>n<CREDIT_LIMIT_TYPE>InitialCreditLimitPOS</CREDIT_LIMIT_TYPE>n<CREDIT_LIMIT>60.00</CREDIT_LIMIT>n<TAX_POLICY_TYPE/>n<ACCOUNT_INFO_1/>n<ACCOUNT_INFO_2/>n<ACCOUNT_INFO_3><![CDATA[94606422]]></ACCOUNT_INFO_3>n<ACCOUNT_INFO_4/>n<ACCOUNT_INFO_5/>n<SERVICE_TYPE>0</SERVICE_TYPE>n<ACC_PRIMARY_IDENTIFIER/>n<ACC_SUBSCRIBER_IDENTIFIER/>n<SUBS_COUNT>2</SUBS_COUNT>n<TAX_CORRELATIVE_TYPE/>n</ACCT_PROP>n<ACCT_SUMFEE>n<CHG_FEE>3.45</CHG_FEE>n<DESC><![CDATA[Account Total]]></DESC>n<CURRENCY>USD</CURRENCY>n</ACCT_SUMFEE>n<BILLED_CHARGE_SUMM>n<DISP_FEE_CATEGORY DISP_FEE_CATEGORY=\"C_SMS_SERVICES\">n<CATEGORY_CHARGE_SUMM>n<DISP_FEE_ITEM_GROUP>C_SUPP_SMS</DISP_FEE_ITEM_GROUP>n<CHG_FEE_WOTAX>0.00</CHG_FEE_WOTAX>n<CHG_FEE_WTAX>0.00</CHG_FEE_WTAX>n<DESC><![CDATA[PLAN USSD CORPORATE]]></DESC>n<CURRENCY>USD</CURRENCY>n<CYCLENO>20210126</CYCLENO>n<STARTDATE>20210126 00:00:00</STARTDATE>n<ENDDATE>20210225 23:59:59</ENDDATE>n<RATINGTAX1>0</RATINGTAX1>n<RATINGTAX2>0</RATINGTAX2>n<RATINGTAX3>0</RATINGTAX3>n<RATINGTAX4>0</RATINGTAX4>n<DISC1>0.00</DISC1>n<DISC2>0.00</DISC2>n<DISC3>0.00</DISC3>n<QUANTITY>1</QUANTITY>n<DURATION_VOLUME/>n<CYCLES>0</CYCLES>n<TOTALCYCLES>0</TOTALCYCLES>n</CATEGORY_CHARGE_SUMM>n<CATEGORY_CHARGE_SUMM>n<DISP_FEE_ITEM_GROUP>C_SMS_ONNET</DISP_FEE_ITEM_GROUP>n<CHG_FEE_WOTAX>3.00</CHG_FEE_WOTAX>n<CHG_FEE_WTAX>3.45</CHG_FEE_WTAX>n<DESC><![CDATA[Mensajes enviados adicionales]]></DESC>n<CURRENCY>USD</CURRENCY>n<CYCLENO>20210126</CYCLENO>n<STARTDATE/>n<ENDDATE/>n<RATINGTAX1>0</RATINGTAX1>n<RATINGTAX2>0</RATINGTAX2>n<RATINGTAX3>0</RATINGTAX3>n<RATINGTAX4>0</RATINGTAX4>n<DISC1>0.00</DISC1>n<DISC2>0.00</DISC2>n<DISC3>0.00</DISC3>n<QUANTITY>20</QUANTITY>n<DURATION_VOLUME>20Items</DURATION_VOLUME>n<CYCLES/>n<TOTALCYCLES/>n</CATEGORY_CHARGE_SUMM>n<CATEGORY_CHARGE_SUMM_SUBTOTAL>n<CHG_FEE_SUBTOTAL>3.00</CHG_FEE_SUBTOTAL>n<CURRENCY>USD</CURRENCY>n</CATEGORY_CHARGE_SUMM_SUBTOTAL>n<CATEGORY_BILLING_TAX>n<TAX_AMT>0.00</TAX_AMT>n<TAXID>C_TAX_RAFFLE</TAXID>n<DESC><![CDATA[Raffle TAX Charge Code]]></DESC>n<CURRENCY>USD</CURRENCY>n</CATEGORY_BILLING_TAX>n<CATEGORY_BILLING_TAX>n<TAX_AMT>0.45</TAX_AMT>n<TAXID>C_TAX_IVA</TAXID>n<DESC><![CDATA[IVA TAX Charge Code]]></DESC>n<CURRENCY>USD</CURRENCY>n</CATEGORY_BILLING_TAX>n</DISP_FEE_CATEGORY>n<CATEGORY_CHARGE_SUMM_TOTAL>n<CHG_FEE_SUBTOTAL>3.45</CHG_FEE_SUBTOTAL>n<CURRENCY>USD</CURRENCY>n</CATEGORY_CHARGE_SUMM_TOTAL>n</BILLED_CHARGE_SUMM>n<DETAIL_CHARGE>n<CHG_FEE_WOTAX>0.45</CHG_FEE_WOTAX>n<CHG_FEE_WTAX>0.45</CHG_FEE_WTAX>n<DESC><![CDATA[other billItem charge]]></DESC>n<CATEGORY>C08</CATEGORY>n<SUBCATEGORY/>n<CYCLENO>20210126</CYCLENO>n<SERVICETYPE/>n<CHARGECODE>C_TAX_IVA_1</CHARGECODE>n<ITEMID/>n<RATINGTAX1>0</RATINGTAX1>n<RATINGTAX2>0</RATINGTAX2>n<RATINGTAX3>0</RATINGTAX3>n<RATINGTAX4>0</RATINGTAX4>n<DISC1>0.00</DISC1>n<DISC2>0.00</DISC2>n<DISC3>0.00</DISC3>n<STARTDATE>20210126</STARTDATE>n<ENDDATE>20210226</ENDDATE>n<CURRENCY>USD</CURRENCY>n</DETAIL_CHARGE>n<CUST_CHARGE>n</CUST_CHARGE>n<PREV_BILL>n<PREV_BALANCE>5.07</PREV_BALANCE>n<BALANCE_FWD>5.07</BALANCE_FWD>n</PREV_BILL>n<CUR_BILL>n<CHARGE>8.52</CHARGE>n<NEW_CHARGE_WORDS>TRES DOLARES CON 45/100</NEW_CHARGE_WORDS>n<NEW_CHARGE>3.45</NEW_CHARGE>n<DEBITS>3.45</DEBITS>n<AR_CREDIT>0.00</AR_CREDIT>n<SPECIALCHARGES>0.00</SPECIALCHARGES>n<NEW_CHARGE_INV>3.45</NEW_CHARGE_INV>n<NEW_CHARGE_INV_WORDS>TRES DOLARES CON 45/100</NEW_CHARGE_INV_WORDS>n</CUR_BILL>n<BILL_BALANCE>n<CHARGE_OPEN>0.45</CHARGE_OPEN>n<NEW_CHARGE>4.62</NEW_CHARGE>n<CHARGE_CLOSE>5.07</CHARGE_CLOSE>n<NEW_CREDIT>0.00</NEW_CREDIT>n<SALDO>0.45</SALDO>n</BILL_BALANCE>n</ACCT_INFO>n<MKT_MSG>n<MSG_LINE>n<CAPTION><![CDATA[Test Market Message]]></CAPTION>n<CONTENT/>n<FONT/>n<SIZE/>n<COLOR/>n</MSG_LINE>n</MKT_MSG>n</BILL_RUN>n</BILL_INFO>";
}