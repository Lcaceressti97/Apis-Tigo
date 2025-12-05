package hn.com.tigo.core.invoice.utils;

/**
 * Class InvoiceConstantListener 
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public final class InvoiceConstantListener {	
	
	/** Attribute that determine the Constant DATASOURCE_CPE. */
	public static final String DATASOURCE_CPE = "Invoice";
	 
       /** Attribute that determine the Constant DATASOURCE_CPE. */
	public static final String NO_DATA_INVOICE = "No data invoice for: "; 
        
        /** Attribute that determine the Constant DATASOURCE_CPE. */
	public static final String STATUS_REPROCESS_INVOICE = "3"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_01. */
	public static final String STATUS_BILL_NORMAL_01 = "01"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_05. */
	public static final String STATUS_BILL_NORMAL_05 = "05"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_25. */
	public static final String STATUS_BILL_NORMAL_25 = "25"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_04. */
	public static final String STATUS_BILL_NORMAL_04 = "04"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_16. */
	public static final String STATUS_BILL_NORMAL_16= "16"; 
        
        /** Attribute that determine the Constant STATUS_BILL_NORMAL_26. */
	public static final String STATUS_BILL_NORMAL_26 = "26"; 
        
        /** Attribute that determine the Constant STATUS_BILL_EXO_94. */
	public static final String STATUS_BILL_EXO_94 = "94"; 
        
        /** Attribute that determine the Constant ECO_FISICA. */
	public static final String SOLO_FISICA = "Solo Física"; 
        
        /** Attribute that determine the Constant STATUS_BILL_EXO_94. */
	public static final String SOLO_ECO = "Solo Ecofactura";
        
        /** Attribute that determine the Constant STATUS_BILL_EXO_94. */
	public static final String ECO_FISICA = "Eco Factura y Factura física";
        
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
        
        /** Attribute that determine the Constant NEW_CHARGE_AND_ACCOUNT_TOTAL_EQUALS_SPECIAL_CHARGES. */
        public static final String  NEW_CHARGE_AND_ACCOUNT_TOTAL_EQUALS_SPECIAL_CHARGES ="New Charge and Account Total equals Special Rental";
	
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
        
        /** Attribute that determine the Constant PLECA. */
        public static final String PLECA ="/";
	
	/** Attribute that determine the Constant MESSAGE_ERROR. */
	public static final String MESSAGE_ERROR = "ERROR TRANSACTION: ";
	
        /** */
         public static final String INVALID_STATUS = "Transaction invalid status is 100";
         
        /** Attribute that determine the Constant MESSAGE_CLOSE_DB. */
	public static final String MESSAGE_CLOSE_DB = "Could not close the database";
        
        /** Attribute that determine the Constant SIMPLE_DARE_FORMAT. */
	public static final String SIMPLE_DARE_FORMAT = "yyyyMMddhhmmss"; 
        
        public static final String LOG_DATE_FORMAT = "yyyy-MM-dd hh:mm:ss"; 
        
        public static final String DATE_FORMAT_CYCLE = "dd/MM/yyyy hh:mm"; 
        
        public static final int MIN_ADD_PROCESS_BILLRUM = 5; 
        
        /** Attribute that determine the Constant DATE_FORMAT. */
        public static final String DATE_FORMAT = "yyyy-MM-dd";
        
        /** Attribute that determine the Constant DATE_INVALID. */
        public static final String DATE_INVALID = "Parameter [fecha] value is invalid";
        
        /** Attribute that determine the Constant SIMPLE_DARE_FORMAT. */
	public static final String SIMPLE_DATE_YYYMMDD = "yyyyMMdd";
        
        /** Attribute that determine the Constant SIMPLE_DARE_FORMAT. */
	public static final String SIMPLE_DATE_YYYMM = "yyyyMM";
        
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
        
        /** Attribute that determine the Constant EXTENSION_PDF. */
	public static final String EXTENSION_PDF = ".pdf";
        
        /** Attribute that determine the Constant LABEL_FILE. */
	public static final String LABEL_FILE = "file: ";
        
         /** Attribute that determine the Constant MIME_TYPE_PDF. */
	public static final String MIME_TYPE_PDF = "data:application/pdf;base64,";
        
         /** Attribute that determine the Constant MYME_TYPE_PDF2. */
	public static final String MYME_TYPE_PDF2 ="data:application/pdf;base64";
        
         /** Attribute that determine the Constant PREFIX_PHONE. */
	public static final String PREFIX_PHONE ="504";
        
         /** Attribute that determine the Constant LABEL_INVOICE_ECOFACTURA. */
        public static final String LABEL_INVOICE_ECOFACTURA="Invoice Eco Factura";
        
        /** Attribute that determine the Constant LABEL_INVOICE_ECOFACTURA_FILE. */
        public static final String LABEL_INVOICE_ECOFACTURA_FILE="Invoice Eco Factura file: ";
        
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
	public static final int constMarginZero = 0;
	public static final int constDocumentMarginTop = 1;
	public static final int constDocumentMarginDown = 5;
	public static final int maximumRegistrationPage = 40;
	public static final int paramXHeaderInvoiceCallsDetail = 30;
	public static final int paramYHeaderInvoiceCallsDetail = 780;
	public static final int paramWidthHeaderInvoiceCallsDetail = 160;
	public static final int paramWidthBodyInvoiceCallsDetail = 520;
	public static final int paramWidthBodyInvoiceCallsDetailTotal = 500;
	public static final int marginLeftBodyInvoiceCallsDetail = 46;
	public static final int marginTopBodyInvoiceCallsDetail = 55;
	public static final int marginRightPlanDescription = 600;
	public static final int marginWidthPlanDescription = 500;
	public static final int marginHeghPlanDescription = 200;
	public static final int planGeneralNumberV = 35;
	public static final int marginWidthPlanTotalDescription = 500;
	public static final int sizeCostumerInformations = 7;
	public static final int marginLeftCostumerInformations = 130;
	public static final int marginTopCostumerInformations = -2;
	public static final int sizeFullName = 9;
	public static final int marginLeftFullName = 155;
	public static final int marginTopFullName = 49;
	public static final int tenGeneral = 11;
	public static final int marginLeftPaydayLimit = 155;
	public static final int marginTopPaydayLimit = 54;
	public static final int eighGeneral = 8;
	public static final int marginLeftGeneralBillDataAndDate = 100;
	public static final int marginTopBillDataAndDate = -6;
	public static final int sizePayValue = 15;
	public static final int marginLeftPayValue = 486;
	public static final int marginTopPayValue = -65;
	public static final int paramYNewPageFooter = 710;
	public static final int paramXNewPageFooter = 2;
	public static final int paramYNewPageHeader = 750;
	public static final int sizeCellDetail = 14;
	public static final int marginLeftTotalTitle=18;
	public static final int marginTotalMinutesPlan=155;
	public static final int marginTopTotalTitle=238;
	public static final int paramXplanTotalSubDescription = 35;
	public static final int paramYplanTotalSubDescription = 260;
	public static final int paramWidthplanTotalSubDescription = 500;
	public static final String mensageLoggerFirtPage = "processing the general invoice information page";
	public static final String mensageLoggerCallsProcess = "processing the general invoice information page";
	public static final String imagenFooter="./properties/InvoiceProcessListener/97594203F201908-001.jpg";
	public static final String imagenHeader="./properties/InvoiceProcessListener/original.jpg";
	public static final String imagenFooterNav="./properties/InvoiceProcessListener/nav.jpg";
	/** Attribute that determine a Constant of SCHEMA. */
	public static final String SCHEMA = "INVOICE_CONFIG";
	
	/** Attribute that determine a Constant of HIBERNATE_LAZY_INITIALIZER. */
	public static final String HIBERNATE_LAZY_INITIALIZER = "hibernateLazyInitializer";

	/** Attribute that determine a Constant of HANDLER. */
	public static final String HANDLER = "handler";
        
        /////////////////////////////////////////////////////////
        public static final String  DATE_TIME_FORMAT = "yyyyMMdd hh:mm:ss";
        public static final String  DATE_FORMAT_SLACH = "dd/MM/yyyy";
        public static final String  TIME_FORMAT = "HH:mm:ss";
        public static final String  XML = "xml";
        public static final String  YES = "yes";
        public static final String  UTF_8 = "UTF-8";
        public static final String  FORMAT_DOUBLE_2 = "%.2f";
        public static final String  FORMAT_DOUBLE_4 = "%.4f";
        public static final String  Z_DELIMITER = "\\Z";
        public static final String  CERO_1 = "0";
        public static final String  FTP_XML = "FTP XMl no contiene SUBS_INFO o CROSS_PAY_SUBS";
        public static final String  GENERAL_RESPONSE = "Config Invalid nodeId";
        public static final String  NEGATIVO_UNO = "-1";
        public static final String  DELIMITER_SLASH = "/";
        public static final String  S_ENVELOPE = "S:Envelope";
        public static final String  S_BODY = "S:Body";
        public static final String  NSL = "ns1:Fault";
        public static final String  NSL_REASON = "ns1:Reason";
        public static final String  NSL_TEXT = "ns1:Text";
        public static final String  DATASOURCE_AS400 = "AS400_DS";
        public static final String  INVOICE_NO = "invoiceno";
        public static final String  ID_VOUCHER = "idvoucherservice";
        public static final String  AS400 = "AS400";
        public static final String  EBS = "EBS";
        public static final String  BILLING = "94";
        public static final String  FORMAT = "%02d";
        public static final String  MONTHS = "12";
         /** Attributes that determine a Constant of LETTERS FOR NUMBERS. */
        public static final String CERO = "Cero ";
        public static final String MIL = "Mil ";
        public static final String MILLON = "Millon ";
        public static final String MILLONES = "Milllones ";
        public static final String CIEN = "Cien ";
        public static final String CIENTO = "Ciento ";
        public static final String DOSCIENTOS = "Doscientos ";
        public static final String TRESCIENTOS = "Trescientos ";
        public static final String CUATROCIENTOS = "Cuatrocientos ";
        public static final String QUINIENTOS = "Quinientos ";
        public static final String SEISCIENTOS = "Seiscientos ";
        public static final String SETECIENTOS = "Setecientos ";
        public static final String OCHOCIENTOS = "Ochocientos ";
        public static final String NUEVECIENTOS = "Novecientos ";
        public static final String DIEZ = "Diez ";
        public static final String ONCE = "Once ";
        public static final String DOCE = "Doce ";
        public static final String TRECE = "Trece ";
        public static final String CATORCE = "Catorce ";
        public static final String QUINCE = "Quince ";
        public static final String DIECI = "Dieci ";
        public static final String VEINTE = "Veinte ";
        public static final String VEINTI = "Veinti ";
        public static final String TREINTA = "Treinta ";
        public static final String CUARENTA = "Cuarenta ";
        public static final String CINCUENTA = "Cincuenta ";
        public static final String SESENTA = "Sesenta ";
        public static final String SETENTA = "Setenta ";
        public static final String OCHENTA = "Ochenta ";
        public static final String NOVENTA = "Noventa ";
        public static final String Y = "y ";
 
        public static final String UN = "Un ";
        public static final String DOS = "Dos ";
        public static final String TRES = "Tres ";
        public static final String CUATRO = "Cuatro ";
        public static final String CINCO = "Cinco ";
        public static final String SEIS = "Seis ";
        public static final String SIETE = "Siete ";
        public static final String OCHO = "Ocho ";
        public static final String NUEVE = "Nueve ";
        public static final String DECIMAL_FORMAT = "###,###.##";   
        ///////////////////////////////////////////////////////
        /** Attribute that determine the Constant addVoucher. */
	public static final String ADD_VAUCHER = "addVoucher";
}
