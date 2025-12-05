/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.util;

import hn.tigo.com.ecofactura.request.Configuration;
import hn.tigo.com.ecofactura.request.LogQuery;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.utils.ErrorCode;
import tigo.com.invoice.utils.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.validation.ValidateGeneric;

/**
 *
 * @author edwin.zambrano
 */
public class Validate {

    public static void validateConfig(Configuration data) throws GenericException {
        ValidateGeneric.validateParameter("billingAccount", data.getBillingAccount(), Constants.ALFANUMERIC_ALL, true);

    }

    public static void validateLog(LogQuery data) throws GenericException {
        ValidateGeneric.validateParameterLength("account", data.getAccount(), Constants.ALFANUMERIC, true, 6, 12);
        ValidateGeneric.validateParameterLength("user", data.getUser(), Constants.ALFANUMERIC_ALL, false, 4, 30);
        ValidateGeneric.validateParameterLength("init", data.getInit(), Constants.ALFANUMERIC_ALL, true, 12, 17);
        ValidateGeneric.validateParameterLength("end", data.getEnd(), Constants.ALFANUMERIC_ALL, true, 12, 17);
        ValidateGeneric.validateParameterLength("event", data.getEvent(), Constants.ALFANUMERIC, true, 5, 6);
    }

}
