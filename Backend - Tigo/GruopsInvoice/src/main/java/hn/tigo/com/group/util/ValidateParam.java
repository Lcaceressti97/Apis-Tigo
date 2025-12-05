/**
 * this class validate the input parameters in the api.
 * Class ValidateParam.
 * 
 * @author Fernanda Reyes
 * @since 18/6/2021
 */
package hn.tigo.com.group.util;

import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.validation.ValidateGeneric;

public class ValidateParam {
    public ValidateParam(){}
    
    public void validateCreateAccount(final String idCuentaFacturacion, final String idIntegration, final String identificacion, final String telefono)throws GenericException{
        ValidateGeneric.validateParameter("idCuentaFacturacion", idCuentaFacturacion, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("idIntegration", idIntegration, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("identificacion", identificacion, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("telefono", telefono, Constants.NUMERIC, false);
    }
}
