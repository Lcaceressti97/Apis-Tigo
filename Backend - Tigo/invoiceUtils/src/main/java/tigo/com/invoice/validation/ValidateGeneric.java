/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tigo.com.invoice.validation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.ErrorCode;
import tigo.com.invoice.utils.GenericException;

/**
 *
 * @author edwin.zambrano
 */
public class ValidateGeneric {
    
     private static final Logger LOGGER = LoggerFactory.getLogger(ValidateGeneric.class);

    public static void validateParameter(final String paramName, final String paramValue, final String expression,
            final boolean required) throws GenericException {

        if (required && paramValue == null) {
            LOGGER.error(String.format(Constants.MSG_MISSING_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_MISSING_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

        if (required && paramValue.isEmpty()) {
            LOGGER.error(String.format(Constants.MSG_INVALID_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

        if (paramValue != null && !paramValue.isEmpty() && expression != null && !paramValue.matches(expression)) {
            LOGGER.error(String.format(Constants.MSG_INVALID_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

    }

    protected void validateParameterType(final String name, final String value, final String pattern)
            throws GenericException {
        if (!value.matches(pattern)) {
            final String message = String.format(Constants.MSG_INVALID_PARAMETER, name);
            LOGGER.error(message);
            throw new GenericException(ErrorCode.PARAMETERS_ERROR, message,
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }
    }

    public static void ValidateRange(final String paramValue) throws GenericException {
        int range = Integer.parseInt(paramValue);
        if (range > 24 || range < 0) {
            LOGGER.error(String.format(Constants.MSG_INVALID_PARAMETER_RANGE, "range"));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER_RANGE, "range"),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }
    }

    public static void validateParameterLength(final String paramName, final String paramValue, final String expression,
            final boolean required, final int paramSizeBegin, final int paramSizeEnd) throws GenericException {

        if (required && paramValue == null) {
            LOGGER.error(String.format(Constants.MSG_MISSING_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_MISSING_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

        if (required && paramValue.isEmpty()) {
            LOGGER.error(String.format(Constants.MSG_INVALID_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

        if (paramValue != null && !paramValue.isEmpty() && expression != null && !paramValue.matches(expression)) {
            LOGGER.error(String.format(Constants.MSG_INVALID_PARAMETER, paramName));
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER, paramName),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }

        if (paramValue != null) {
            if (paramValue.length() > paramSizeEnd || paramValue.length() < paramSizeBegin) {
                final String msg = String.format(Constants.MSG_INVALID_BETWEEN, paramSizeBegin,
                        paramSizeEnd, paramName);
                LOGGER.error(msg);
                throw new GenericException(ErrorCode.PARAMETERS_ERROR, msg,
                        String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
            }
        }
    }
    
}
