/**
 * 
 */
package hn.com.tigo.nexus.crm.core.controller;

import java.net.UnknownHostException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.nexus.common.events.LogEvent;
import hn.com.tigo.nexus.common.exceptions.BusinessLayerException;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.common.utils.GrantsEnum;
import hn.com.tigo.nexus.common.utils.NexusUtils;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.BlackListManagement;
import hn.com.tigo.nexus.crm.core.service.BlackListManagementService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * BlackListManagementController.
 *
 * @author Rene Orelana <mailto:rorellana@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 2019-12-11
 */
@RestController
@RequestMapping("/blackList")
@Api(value = "Black List Management microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for Black List Management")
public class BlackListManagementController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(BlackListManagementController.class);

	/** Attribute that determine service. */
	@Autowired
	private BlackListManagementService service;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * List all data.
	 *
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves all BLACK_LIST_MANAGEMENT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve BLACK_LIST_MANAGEMENT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<List<BlackListManagement>> list() throws BusinessLayerException {
		LOGGER.info("List all BlackListManagement");
		final List<BlackListManagement> response = this.service.listAll();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List by id.
	 *
	 * @param id the id
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves all BLACK_LIST_MANAGEMENT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve BLACK_LIST_MANAGEMENT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<BlackListManagement> listById(
			@ApiParam(name = "id", required = true, value = "The id data") @PathVariable long id)
			throws BusinessLayerException {
		LOGGER.info("List all BlackListManagement");
		final BlackListManagement response = this.service.listById(id);

		if (response == null) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List by account_service.
	 *
	 * @param account the account_service
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/show/accountService/{account}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves BLACK_LIST_MANAGEMENT by account service from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve BLACK_LIST_MANAGEMENT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<List<BlackListManagement>> listByAccountService(
			@ApiParam(name = "account", required = true, value = "The account service") @PathVariable String account)
			throws BusinessLayerException {
		LOGGER.info("List BlackListManagement by account service");
		final List<BlackListManagement> response = this.service.listByAccountService(account);

		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List by account_service.
	 *
	 * @param account the account_service
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/show/accountBilling/{account}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves BLACK_LIST_MANAGEMENT by account billing from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve BLACK_LIST_MANAGEMENT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<List<BlackListManagement>> listByAccountBilling(
			@ApiParam(name = "account", required = true, value = "The account billing") @PathVariable String account)
			throws BusinessLayerException {
		LOGGER.info("List BlackListManagement by account billing");
		final List<BlackListManagement> response = this.service.listByAccountBilling(account);

		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List by serie.
	 *
	 * @param serie the serie
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/show/serie/{serie}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves BLACK_LIST_MANAGEMENT by Serie from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve BLACK_LIST_MANAGEMENT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<List<BlackListManagement>> listBySerie(
			@ApiParam(name = "serie", required = true, value = "The serie") @PathVariable String serie)
			throws BusinessLayerException {
		LOGGER.info("List BlackListManagement by serie");
		final List<BlackListManagement> response = this.service.listBySerie(serie);

		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New blackListManagement.
	 *
	 * @param blackListManagement the black list management
	 * @param request             the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all BLACK_LIST_MANAGEMENT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "BLACK_LIST_MANAGEMENT created correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<BlackListManagement> newBlakList(
			@ApiParam(name = "BlackListManagement", required = true, value = "BlackListManagement object") @Valid @RequestBody BlackListManagement blackListManagement,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_BLACKLIST);
		final Date date = Calendar.getInstance().getTime();
		try {
			blackListManagement = this.saveList(blackListManagement, 0, date);
		} catch (Exception e) {
			throw new BusinessLayerException(e.getMessage());
		}

		return new ResponseEntity<>(blackListManagement, HttpStatus.OK);
	}

	/**
	 * Edit blackListManagement.
	 *
	 * @param blackListManagement the black list management
	 * @param request             the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = BlackListManagement.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all BLACK_LIST_MANAGEMENT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "BLACK_LIST_MANAGEMENT created correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = BlackListManagement.class)
	public ResponseEntity<BlackListManagement> editBlakList(
			@ApiParam(name = "BlackListManagement", required = true, value = "BlackListManagement object") @Valid @RequestBody BlackListManagement blackListManagement,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_BLACKLIST);
		final Date date = Calendar.getInstance().getTime();
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final Long id = blackListManagement.getId();
			final BlackListManagement exist = this.service.listById(id);
			if (exist == null) {
				throw new BusinessLayerException(description);
			}
			this.saveList(blackListManagement, id, date);
			description = CrmCoreConstants.EDIT_BLACKLIST;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, blackListManagement.getUsername(),
					CrmCoreConstants.RESOURCE_CONTRATO, null, request.getRemoteAddr(), GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}

		return new ResponseEntity<>(blackListManagement, HttpStatus.OK);
	}

	/**
	 * Save or update BlackListManagement.
	 *
	 * @param blacklist BlackListManagement
	 * @param id        the id
	 * @param created   Date
	 * @return the black list management
	 */
	private BlackListManagement saveList(final BlackListManagement blacklist, final long id, final Date created) {
		final BlackListManagement reponse = new BlackListManagement();
		if (id != 0) {
			reponse.setId(id);
		}
		reponse.setAccount_billing(blacklist.getAccount_billing());
		reponse.setAccount_services(blacklist.getAccount_services());
		reponse.setMsisdn(blacklist.getMsisdn());
		reponse.setSerie(blacklist.getSerie());
		reponse.setEntry_code(blacklist.getEntry_code());
		reponse.setReason_code(blacklist.getReason_code());
		reponse.setUsername(blacklist.getUsername());
		reponse.setStatus(blacklist.getStatus());
		reponse.setCreated(created);

		return this.service.saveOrUpdate(reponse);
	}
}
