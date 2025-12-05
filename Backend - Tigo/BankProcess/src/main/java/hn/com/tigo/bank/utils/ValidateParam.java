/**
 * this class validate the input parameters in the api.
 * Class ValidateParam.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
package hn.com.tigo.bank.utils;

import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.validation.ValidateGeneric;

public class ValidateParam {
    public ValidateParam(){}

    public void validateGetByUUID(final String cycle)throws GenericException{
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }
}
