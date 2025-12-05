package hn.com.tigo.nexusApis.utils;

/**
 * Class NexusConstantListener.
 * 
 * @author Kerim Fortin
 * @since 08/03/2022
 */
public final class NexusConstantListener {	
	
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
        
        /** Attribute that determine the Constant URL_SERVICE_CBSQUERY_CUSTOMER_INFO. */
        public static final String URL_SERVICE_CBSQUERY_CUSTOMER_INFO = "http://192.168.128.50:7004/CBSQueryCustomerInfoTask/CBSQueryCustomerInfoTaskService";
        
        /** Attribute that determine the Constant URL_SERVICE_CBSQUERY_CUSTOMER_INFO. */
        public static final String REQUEST_SERVICE_CBSQUERY_CUSTOMER_INFO = "{\"queryObj\":{\"acctAccessCode\":{\"primaryIdentity\":\"primaryIdentity_replace\",\"payType\":\"2\"}}}";
        
        /** Attribute that determine the Constant NAME_KEY_REQUEST. */
        public static final String NAME_KEY_REQUEST = "JSON";
        
}