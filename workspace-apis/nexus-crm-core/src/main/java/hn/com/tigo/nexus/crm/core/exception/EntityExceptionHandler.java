package hn.com.tigo.nexus.crm.core.exception;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import hn.com.tigo.nexus.common.exceptions.BusinessLayerException;
import hn.com.tigo.nexus.common.exceptions.ExceptionResponse;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.common.utils.NexusUtils;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;

/**
 * EntityExceptionHandler.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 09:47:27 AM 2019
 */
@ControllerAdvice
@RestController
public class EntityExceptionHandler extends ResponseEntityExceptionHandler {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOG = LogManager.getLogger(EntityExceptionHandler.class);

	/**
	 * Handle exceptions.
	 *
	 * @param ex      the ex
	 * @param request the request
	 * @return the response entity
	 */
	@ExceptionHandler(Exception.class)
	public final ResponseEntity<ExceptionResponse> handleExceptions(Exception ex, WebRequest request) {
		final String message = ex.getMessage();
		final ExceptionResponse response = NexusUtils.buildExceptionResponse(message, request.getDescription(false));
		response.setCode(500);
		LOG.error(message, ex);
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	/**
	 * Handle business exceptions.
	 *
	 * @param ex      the ex
	 * @param request the request
	 * @return the response entity
	 */
	@ExceptionHandler(BusinessLayerException.class)
	public final ResponseEntity<ExceptionResponse> handleBusinessExceptions(BusinessLayerException ex,
			WebRequest request) {
		final String message = ex.getMessage();
		final ExceptionResponse response = NexusUtils.buildExceptionResponse(message, request.getDescription(false));
		LOG.error(message, ex);
		switch (message) {
		case CommonConstants.NOT_FOUND:
		case CrmCoreConstants.PRODUCT_NOT_FOUND:
			response.setCode(404);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		case CommonConstants.FOUND:
			response.setCode(302);
			return new ResponseEntity<>(response, HttpStatus.FOUND);
		case CrmCoreConstants.VALIDATE_AMOUNT_BUDGET:
		case CrmCoreConstants.VALIDITY_DATE_BUDGET:
		case CrmCoreConstants.AMOUNT_BUDGET_UNDER_VALUE + CrmCoreConstants.BALANCE_F:
		case CrmCoreConstants.AMOUNT_BUDGET_UNDER_VALUE + CrmCoreConstants.BALANCE_U:
			response.setCode(409);
			return new ResponseEntity<>(response, HttpStatus.CONFLICT);
		default:
			break;
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.springframework.web.servlet.mvc.method.annotation.
	 * ResponseEntityExceptionHandler#handleMethodArgumentNotValid(org.
	 * springframework.web.bind.MethodArgumentNotValidException,
	 * org.springframework.http.HttpHeaders, org.springframework.http.HttpStatus,
	 * org.springframework.web.context.request.WebRequest)
	 */
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		String message = ex.getMessage();
		if (message.contains(CrmCoreConstants.OPERATION_MESSAGE_VALIDATION)) {
			message = CrmCoreConstants.OPERATION_MESSAGE_VALIDATION;
		} else if (message.contains(CrmCoreConstants.BUDGET_MESSAGE_VALIDATION)) {
			message = CrmCoreConstants.BUDGET_MESSAGE_VALIDATION;
		} else if (message.contains(CrmCoreConstants.ACTION_MESSAGE_VALIDATION)) {
			message = CrmCoreConstants.ACTION_MESSAGE_VALIDATION;
		}
		final ExceptionResponse response = NexusUtils.buildExceptionResponse(message, request.getDescription(false));
		response.setCode(400);
		LOG.error(message, ex);
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

}
