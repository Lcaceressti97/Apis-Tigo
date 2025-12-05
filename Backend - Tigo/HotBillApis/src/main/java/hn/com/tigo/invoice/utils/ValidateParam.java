/**
 * this class validate the input parameters in the api.
 * Class ValidateParam.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
package hn.com.tigo.invoice.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.validation.ValidateGeneric;

public class ValidateParam {
    public ValidateParam(){}
    
    public static String decodeValue(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException(ex.getCause());
        }
    }
    
    public void validateListProcessFileAutomatic(final String path, final String cycle, final String nameFile)throws GenericException{
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("nameFile", nameFile, Constants.ALFANUMERIC_EXTENDED, true);
    }
        
    public void validateIdProcessFile(final String id)throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }
}
