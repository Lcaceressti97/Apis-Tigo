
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
    public static final String VALID_QUERY = "valid parameters custcode - primaryidentity";
    public static final String REFERENCE_CUSTCODE_PRIMARY_IDENTITY="value reference custcode or primaryidentity";
    public static final String CICLO = "ciclo";
    public static final String ID = "id";
    public static final String ID_PROCESS = "idProcess";
    public static final String PROCESS_UPDATE = "processUpdate";
    public static final String ID_APP = "idapp";
    public static final String CLIENTE = "cliente";
    public static final String CLIENT = "client";
    public static final String GROUP = "group";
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
    public static final String QUERY_TYPE = "QueryType";
    public static final String ROUTEID = "routeId";
    public static final String COMPANY = "company";
    public static final String TYPE_PROCESS = "typeProcess";
    public static final String FORMAT_TYPE = "Valid: billing - payable - receibable";
    public static final String FORMAT_TYPE_NOINVOICE = "Valid: invoiceno - idvoucherservice";
    public static final String FORMAT_AS400 = "Valid: AS400, EBS";
    public static final String BILLING = "billing";
    public static final String PAYABLE = "payable";
    public static final String RECEIBABLE = "receibable";
    public static final String PATH = "path";
    public static final String ID_TRX = "idTrx";
    public static final String FORMAT_PATH = "format value /path/to/xm/file/";
    public static final String FORMAT_STATUS = "format value 1 - 0";
    public static final String API = "api";
    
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
    public static final String CREATE_NOTE_200 = "createNotes completed successfully";
    
    /** Attribute that determine the Constant CREATE_NOTE_VALUE. */
    public static final String CREATE_NOTE_VALUE = "create new note, table NOTES db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GENERAL_INVOICE_200. */
    public static final String GENERAL_INVOICE_200 = "Find all invoices associated with that customer, completed successfully";
    
     /** Attribute that determine the Constant GENERAL_INVOICE_200. */
    public static final String CREATE_INVOICE_PROCESS_PRINT_200 = "Create new Process Invoice Printing";
    
    /** Attribute that determine the Constant GENERAL_INVOICE_VALUE. */
    public static final String GENERAL_INVOICE_VALUE = "Find all invoices associated with that customer, table ACCOUNT_BILL, LISTENER_DIST_FILE db INVOICE_CONFIG";
    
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
    
    /** Attribute that determine the Constant UPDATE_LISTENER_PROCESS_VALUE. */
    public static final String UPDATE_LISTENER_PROCESS_VALUE = "Update process files, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant NOTIFY_ECO_200. */
    public static final String NOTIFY_ECO_200 = "Notify ecofactura, completed successfully";
    
    /** Attribute that determine the Constant NOTIFY_ECO_VALUE. */
    public static final String NOTIFY_ECO_VALUE = "Notify ecofactura, table ACCOUNT_BILL, INVOICE_LIST db INVOICE_CONFIG";
    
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
    public static final String CREATE_NOTIFY_POST_200 ="Send invoices to clients., completed successfully";
    
    /** Attribute that determine the Constant CREATE_PROCESS_VALUE. */
    public static final String CREATE_NOTIFY_POST_VALUE = "sSend invoices to clients by list uuid, table INVOICE_LIST db INVOICE_CONFIG";
    
    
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
    
    /** Attribute that determine the Constant GET_XML_FILE. */
    public static final String GET_STATUS_PROCESS_FILE_200 = "Get status process file, completed successfully";
    
     /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String RE_PROCESS_FILE = "Process a specific invoice for a specific cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String RE_PROCESS_FILE_200 = "Process a specific invoice for a specific cycle, completed successfully";
    
    /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String GET_LISTENER_CYCLE_VALUE = "Get invoices for a given cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant RE_PROCESS_FILE. */
    public static final String GET_LISTENER_CYCLE_200 = "Get invoices for a given cycle, completed successfully";
    
    // GET //
    
    /** Attribute that determine the Constant GET_STATS_PRINT_200. */
    public static final String GET_STATS_PRINT_200 = "Get stats process print invoice, completed successfully";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_VALUE. */
    public static final String GET_STATS_PRINT_VALUE = "Get stats process print for Listener_Dist_File, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_VALUE. */
    public static final String GET_STATS_PRINT_VALUE_EXO = "Get stats process print for Listener_Dist_File_Exonerado, table LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_VALUE. */
    public static final String GET_STATS_PRINT_VALUE_RESUME = "Get stats process print for Listener_Dist_File_Resume, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_VALUE. */
    public static final String GET_STATS_PRINT_VALUE_CLIENT = "Get stats process print for Listener_Dist_File_Resume by ClientGroups, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_STATS_PRINT_VALUE. */
    public static final String GET_HISTORY_PRINT_VALUE = "Get stats process print for Listener_Dist_File by Process ID, table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_COMPANIES_200. */
    public static final String GET_ALL_STATS_200 = "Get all stats process invoice, completed successfully";
    
    /** Attribute that determine the Constant GET_COMPANIES_VALUE. */
    public static final String GET_ALL_STATS_VALUE = "Get all stats process invoice, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_COMPANIES_200. */
    public static final String EXIST_CYCLE_200 = "Verifies the existence of cycles, completed successfully";
    
    /** Attribute that determine the Constant GET_COMPANIES_VALUE. */
    public static final String EXIST_CYCLE_VALUE = "Verifies the existence of cycles, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
     /** Attribute that determine the Constant GET_COMPANIES_200. */
    public static final String GET_ALL_LAST_STATS_200 = "Get last stats process invoice, completed successfully";
    
    /** Attribute that determine the Constant GET_COMPANIES_VALUE. */
    public static final String GET_ALL_STATS_LAST_VALUE = "Get last stats process invoice, table LISTENER_PROCESS_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant GET_CONFIG_STATUS_200. */
    public static final String GET_CONFIG_STATUS_200 = "Get all invoice status, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_CONFIG_STATUS_VALUE = "Get all invoice status, table INVOICE_CONFIG_STATUS db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_LISTENER_DIST_FILE_200 = "Distribution of files by cycle and parameter to search, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_LISTENER_DIST_FILE_VALUE = "Get distribution of files by cycle and parameter to search, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String LISTENER_DIST_FILE_PRE_200 = "Get pre-invoice records, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String LISTENER_DIST_FILE_PRE_VALUE = "Get pre-invoice records, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String LISTENER_DIST_FILE_EXIST_200 = "Get records by primaryidentity, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String LISTENER_DIST_FILE_EXIST_VALUE = "Get records by primaryidentity, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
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
    public static final String GET_STATS_ACUSES_VALUE = "Get acuses by period and cycle, table REGISTROS_ACUSES db INVOICE_CONFIG";
    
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
    public static final String STATS_BY_CYCLE_VALUE = "Get all stats errors by cycle, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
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
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String UPDATE_INVOICE_PDF_BY_ID_200 = "Base64 by idProcess, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String PRE_INVOICE_PDF_BY_ID_VALUE = "Get Prefactura by id, table LISTENER_DIST_FILE db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_UPDATE_INVOICE_PDF_BY_ID_PROCESS = "Get base64 from invoice_list and update if updateProcess is 1, table INVOICE_LIST db INVOICE_CONFIG";
    
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String CONFIG_ACCOUNT_200 = "Config Account, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String CONFIG_ACCOUNT_VALUE = "Get config Account";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_NO_INVOICE_200 = "Invoice by id, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_NO_INVOICE_VALUE = "Get invoice by id, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_NO_INVOICE_VOUCHER_200 = "Invoice by id and voucher, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_NO_INVOICE_VOUCHER_VALUE = "Get invoice by id and voucher, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String PDF_INVOICE_BY_NO_200 = "Invoice PDF by id, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String PDF_INVOICE_BY_NO_VALUE = "Get invoice PDF by id, table INVOICE_LIST db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String QUERY_BY_INTEGRATIONID_200 = "Information from accountBill, completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String QUERY_BY_INTEGRATIONID_VALUE = "Information from accountBill, table ACCOUNT_BILL db INVOICE_CONFIG";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_200. */
    public static final String GET_INTEGRATIONID_200 = "Invoice by custId and billCycle completed successfully";
    
    /** Attribute that determine the Constant LOG_INVOICE_PROCESS_VALUE. */
    public static final String GET_INTEGRATIONID_VALUE = "Get invoice by custId and billCycle, table INVOICE_LIST db INVOICE_CONFIG";
}