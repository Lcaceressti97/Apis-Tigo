/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tigo.com.invoice.utils;

/**
 *
 * @author edwin.zambrano
 */
public final class Constants {
    
    public static final String DATASOURCE = "Invoice";

    public static final String QUERYERROR = "error executing query";

    public static final int CODEQUERYERROR = 1;

    public static final String SUCCESS = "Successful";
    
    public static final String DONTEXIST = "Don't exist";

    public static final int CODESUCCESS = 0;

    public static final String NORECORDS = "No records";
    
    public static final String STATUS_GROUPS = "Inactive Groups";
    
    public static final String NORECORDS_GROUPS = "No records Groups";
    
    public static final String NORECORDS_ACCOUNT = "No records Account"; 
    
     public static final String NORECORDSSERVICE = "Don't exist Service";
    
    public static final String EXISTRECORDS = "Not exist records";
    
    public static final String NOT_EXISTRECORDS = "Not exist records";

    public static final int CODENORECORDS = 1;
    
    public static final int CODEERROR = -1;

    public static final String NODATA = "Invalid request";
    
    public static final String LABEL_GRUPO_CUG = "GRUPO_CUG";
    
    public static final String LABEL_ID_INTEGRATION = "ID_INTEGRATION";
    
    public static final String LABEL_SUBSCRIBER = "SUBSCRIBER";
    
    public static final String LABEL_OPERACION = "OPERACION";
            
    public static final String LABEL_ALTA = "ALTA";
    
    public static final String STATUS_0 = "0";
    
    public static final String STATUS_1 = "1";
    
    public static final String BILLMEDIUMNOVALID = "BILLMEDIUMNOVALID";

    /**
     * DECIMAL constant of type string.
     */
    public static final String ERRORDESCRIPTION = "VALIDATION ERROR";
  
    /**
     * EMPTY constant of type String.
     */
    public static final String EMPTY = "";

    /**
     * NUMERIC constant of type string.
     */
    public static final String NUMERIC = "^[0-9]+$";

    /**
     * DECIMAL constant of type string.
     */
    public static final String DECIMAL = "^\\-{0,1}\\d+\\.{0,1}[0-9]+$";

    /**
     * ALFANUMERIC constant of type string.
     */
    public static final String ALFANUMERIC = "^[a-zA-Z0-9\\_]+$";

    /**
     * ALFANUMERIC constant of type string.
     */
    public static final String ALFANUMERIC_SPECIAL = "^[a-zA-Z0-9�����������������������������������������������\\u00f1\\u00d1\\.\\_\\ ]+$";

    /**
     * ALFANUMERIC constant of type string.
     */
    //public static final String ALFANUMERIC_EXTENDED = "^[a-zñA-ZÑ0-9\\_\\/\\-\\s\\=\\>\\@\\ \\<\\!\\¡\\:\\.\\&\\,\\;\\*\\¿\\?\\#\\+]+$";
    public static final String ALFANUMERIC_EXTENDED = "^[a-zñA-ZÑ0-9\\_\\/\\-\\s\\=\\>\\@\\ \\<\\!\\¡\\:\\.\\&\\,\\;\\*\\¿\\?\\#\\+]+$";

    public static final String NUMERICO_DATE_EXTENDED = "^([0-9]{4})-([0-1][0-9])-([0-3][0-9])\\s([0-1][0-9]|[2][0-3]):([0-5][0-9]):([0-5][0-9])$";

    /**
     * EMAIL constant of type string.
     */
    public static final String EMAIL = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+(?:\\.[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+)*@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$";
    public static final String EMAIL2 = "^[\\\\w-+]+(\\\\.[\\\\w-]{1,62}){0,126}@[\\\\w-]{1,63}(\\\\.[\\\\w-]{1,62})+/[\\\\w-]+$";

    public static final String PATTERN_EMAIL = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
            + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    /**
     * ALFANUMERIC ALL constant of type string.
     */
    public static final String ALFANUMERIC_ALL = "(.*?)|(.*?(\\n))+.*?";

    /**
     * Attribute that determine a Constant of BOOLEAN.
     */
    public static final String BOOLEAN = "([T,t][R,r][U,u][E,e])|([F,f][A,a][L,l][S,s][E,e])";
    
    /**
     * Attribute that determine a Constant of 4 digits.
     */
    public static final String DIGITS_4 = "^([0-9]{4})$";
    
    /**
     * Attribute that determine a Constant of 2 digits.
     */
    public static final String DIGITS_2 = "^([0-9]{2})$";

    /**
     * Attribute that determine the constant missing parameter message.
     */
    public static final String MSG_MISSING_PARAMETER = "Missing parameter [%s]";

    /**
     * Attribute that determine the constant invalid parameter message.
     */
    public static final String MSG_INVALID_PARAMETER = "Parameter [%s] value is invalid";

    public static final String MSG_INVALID_PARAMETER_NULL = "Parameter [%s] value is empty or null";

    public static final String MSG_INVALID_PARAMETER_RANGE = "Parameter [%s] value is out of range";

    /**
     * Attribute that determine the constant invalid parameter message.
     */
    public static final String MSG_INVALID_PARAMETER_COMPARE_DATE = "Parameter [%s] value cannot be greater than Parameter [%s]";

    /**
     * Attribute that determine the Constant MSG_INVALID_PARAMETER.
     */
    public static final String MSG_INVALID_PARAMETER_LENGTH = "Maximum length is [%s] characters for [%s] parameter";

    /**
     * Attribute that determine the Constant
     * MSG_INVALID_PARAMETER_LENGTH_BETWEEN.
     */
    public static final String MSG_INVALID_BETWEEN = "Length must be between  %s and %s characters for %s parameter";
    public static final String CONFIG = "CONFIG";
    public static final String NOTIFY = "NOTIFY";
    public static final String G = "G";
    public static final String GRP = "GRP";
    public static final String NO_VALID_TYPE = "No valid type.";
    public static final String BILLING_ACCOUNT = "billingAccount";
    public static final String CLIENT_ACCOUNT = "clientAccount";
    public static final String SERVICE_ACCOUNT = "serviceAccount";
    public static final String DATE_FORMAT = "yyyyMMdd";
    public static final String SOLO_FISICA = "Solo Física";
    public static final String SOLO_ECOFACTURA = "Solo Ecofactura";
    public static final String ECO_Y_FISICA = "Eco Factura y Factura física";
    public static final String COUNTRY_CODE_HN = "504";
    public static final String BASE_64_DATA = "data:application/pdf;base64,";
    public static final String BASE_64_MYME = "data:application/pdf;base64";
    public static final String MOVIL_INVOICING = "MOVIL_INVOICING";
    public static final String PRINT_INVOICING = "PRINT_INVOICING";
    public static final String INVOICE_ECOFACTURA = "Invoice Eco Factura";
    public static final String INVOICE_ECOFACTURA_FILE = "Invoice Eco Factura file: : ";
    public static final String PDF_EXTENSION = ".pdf";
    public static final String DTA_EXTENSION = ".DTA";
    public static final String DTA_REPLACE = "<REPLACE>";
    /**
     * Instantiates a new adapter constants.
     */
    private Constants() {

    }
 

}
