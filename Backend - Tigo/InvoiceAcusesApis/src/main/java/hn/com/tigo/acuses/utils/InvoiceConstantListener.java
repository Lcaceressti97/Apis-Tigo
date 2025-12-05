package hn.com.tigo.acuses.utils;

/**
 * The Class InvoiceConstantListener.
 * 
 * @author Leonardo Vijil
 * @version
 */
public final class InvoiceConstantListener {	
	
	/** Attribute that determine the Constant DATASOURCE_CPE. */
	public static final String DATASOURCE_CPE = "Invoice";
	 
	/** Attribute that determine the Constant MESSAGE_ERROR_PROCESS. */
	public static final String MESSAGE_ERROR_PROCESS = " Processing error";
	
	/** Attribute that determine the Constant MESSAGE_ERROR_PERSISTENCE. */
	public static final String MESSAGE_ERROR_PERSISTENCE = " Error Connection.";
	
	/** Attribute that determine the Constant NAME_LISTENER. */
	public static final String NAME_LISTENER = "InvoiceProcessListener ";
	
	/** Attribute that determine the Constant MESSAGE_REQUEST_PROCESS. */
	public static final String MESSAGE_REQUEST_PROCESS = "processed request";
	
	/** Attribute that determine the Constant RUN_INIT. */
	public static final String RUN_INIT = "ProcessQueueWorker.run()";
	
	/** Attribute that determine the Constant TERMINATE_EXCEPTION. */
	public static final String TERMINATE_EXCEPTION = "terminated. Exception: ";
	
	/** Attribute that determine the Constant CODE_EXITO. */
	public static final String CODE_EXITO = "0";
        
	/** Attribute that determine the Constant CODE_ERROR. */
	public static final String ERROR_CODE = "1";
	
        /** Attribute that determine the Constant CODE_NO_DATA. */
	public static final String CODE_NO_DATA = "100";
	
        
	/** Attribute that determine the Constant MESSAGE_NO_DATA. */
	public static final String MESSAGE_NO_DATA = "No data found.";
        
        /** Attribute that determine the Constant MESSAGE_SUCESS. */
	public static final String MESSAGE_SUCESS = "Operation successful.";
        
        /** Attribute that determine the Constant MESSAGE_ERROR_DB. */
	public static final String MESSAGE_ERROR_DB = "Error ocurred in data base";
	
	/** Attribute that determine the Constant INIT_PROCESS_LOGER. */
	public static final String INIT_PROCESS_LOGER = "Init process: ";
        
        /** Attribute that determine the Constant END_PROCESS_LOGER. */
	public static final String END_PROCESS_LOGER = "End process: ";
	
        /** Attribute that determine the Constant INVOICE_NOT_FOUND. */
	public static final String INVOICE_NOT_FOUND = "No data Invoice";
	
        /** Attribute that determine the Constant INVOICE_FOUND. */
	public static final String INVOICE_FOUND = "Invoice found.";
        
        /** Attribute that determine the Constant STATUS 12 PENDING_GENERATE_INVOICE. */
	public static final String STATUS_PENDING_GENERATE_INVOICE = "12";
        
        /** Attribute that determine the Constant STATUS 13 INVOICE_GENERATED. */
	public static final String STATUS_INVOICE_GENERATED = "13";
        
        public static final String STATUS_INVOICE_GENERATED_4 = "4";
        
        /** Attribute that determine the Constant MSG_PENDING_GENERATE_INVOICE. */
	public static final String MSG_PENDING_GENERATE_INVOICE = "Pending generate invoice.";
        
        /** Attribute that determine the Constant MSG_INVOICE_GENERATED. */
	public static final String MSG_INVOICE_GENERATED = "Invoice generated.";
	
        
        /** Attribute that determine the Constant PREINVOICE_NOT_FOUND. */
	public static final String PREINVOICE_NOT_FOUND = "No Pre-invoice found";
	
        /** Attribute that determine the Constant CURRENT_INVALID. */
	public static final String CURRENT_INVALID = "current no valid.";
	
        
        /** Attribute that determine the Constant INVOICE_NOT_ACCOUNT_BILL. */
	public static final String INVOICE_NOT_ACCOUNT_BILL = "No information was found in AccountBill";
	        
        /** Attribute that determine the Constant MAJOR_START_DATE. */
	public static final String MAJOR_START_DATE = "Start date cannot be greater than the end date.";
	
         /** Attribute that determine the Constant MAJOR_START_DATE. */
	public static final String LIMIT_DAYS = "The search limit cannot be more than 180 days.";
	
        
	/** Attribute that determine the Constant CODE_ERROR. */
	public static final String CODE_ERROR = "-1";
	
	/** Attribute that determine the Constant MESSAGE_ERROR. */
	public static final String MESSAGE_ERROR = "ERROR TRANSACTION: ";
	
        /** Attribute that determine the Constant MESSAGE_CLOSE_DB. */
	public static final String MESSAGE_CLOSE_DB = "Could not close the database";
        
        /** Attribute that determine the Constant SIMPLE_DARE_FORMAT. */
	public static final String SIMPLE_DARE_FORMAT = "yyyyMMddhhmmss"; 
        
        /** Attribute that determine the Constant DATE_FORMAT. */
        public static final String DATE_FORMAT = "yyyy-MM-dd";
        
        /** Attribute that determine the Constant DATE_INVALID. */
        public static final String DATE_INVALID = "Parameter [fecha] value is invalid";
        
        /** Attribute that determine the Constant SIMPLE_DARE_FORMAT. */
	public static final String SIMPLE_DATE_YYYMMDD = "yyyyMMdd";
        
        /** Attribute that determine the Constant ZERO_HOUR. */
	public static final String ZERO_HOUR = "000000";
        
        /** Attribute that determine the Constant HOUR_2359. */
	public static final String HOUR_2359 = "235959";
        
        
	/** Attribute that determine the Constant TITLE_COMMAND. */
	public static final String TITLE_COMMAND = "COMMAND";
	
	/** Attribute that determine the Constant TITLE_SLEEP. */
	public static final String TITLE_SLEEP = "TIME_SLEEP";
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final int CODE_ERROR_INT = 2;
	
	/** Attribute that determine the Constant ACL_ID. */
	public static final long ACL_ID = 22;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_DELETE = 0;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_EXIST = 1;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_NEW = 2;
	
	/** Attribute that determine the Constant MESSAGE_EXIST. */
	public static final String MESSAGE_EXIST = "Thread already ";
	
	/** Attribute that determine the Constant MESSAGE_EXIST. */
	public static boolean BOOLEAN_THREAD_ACTIVO = false;
        
        /** Attribute that determine the Constant PLECA. */
        public static final String PLECA ="/";
	
        // CONSTANTES CREATE NOTES
        public static final String LABEL_ENVELOPE = "S:Envelope";
        public static final String LABEL_BODY = "S:Body";
        public static final String LABEL_VOUCHER_RESPONSE = "VoucherResponse";
        public static final String LABEL_INTERNAL = "Internal";
        public static final String LABEL_NUMBER_DEI = "NumberDEI";
        public static final String LABEL_CAI = "CAI";
        // 
        public static final String LABEL_BILLING = "Billing";
        public static final String LABEL_PREFACT = "PreFact";
        public static final String SI = "SI";
        public static final String NO = "NO";
        
        public static final String FORMAT_DATE_INVALID = "Invalid date format.";
        public static final String PARAM_INVALID = "Invalid parameter. ";
        public static final String TRANSACTION_COMPLETE = "Transaction Complete!!!";
        public static final String PATH_NOT_EXIST = "Error, Path %s not exist!";
        public static final String FILE_NOT_EXIST = "Error, File %s not exist!";
        public static final String INVALID_FORMAT_NUMBER = "Invalid format number. ";
        
	public static final String KEY_SPACE = "invoice";
	public static final String TABLE_FILESTOPROCESS = "filesToProcess";
	public static final String TABLE_LOGPROCESS = "logProcess";
	public static final String TABLE_INVOICE = "invoice";
	public static final String TABLE_CREDNTIALSFTP = "credentialsftp";
	public static final String ERROR_CONECTION_CASSANDRA = "An error occurred with the cassandra server.";
	public static final String ERROR_JSON_CONVERT="Error with json conversion";
	public static final String  NO_FILES="There are no directories to process right now.";
	public static final String  STATUS="Process";
	public static final String  NO_EXISTS_DIRECTORY="There are no directories at this time.";
	public static final String  NO_FOUND_DIRECTORY="Directory does not exist.";
	public static final String  LOCAL_DIRECTORY="./properties/InvoiceProcessListener/";
	public static final String  INVALID_FILE="<-Invalid file-> ";
	public static final String  END_WITH =".XML";
	public static final String  PATH_NO_FOUND="There are no files in the path";
	public static final String  PROCESSING_FILE="Processing file==>";
	public static final String  PROCESS_ERROR="Process error";
}