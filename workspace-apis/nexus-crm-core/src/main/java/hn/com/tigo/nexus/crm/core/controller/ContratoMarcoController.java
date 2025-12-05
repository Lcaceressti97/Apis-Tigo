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
import hn.com.tigo.nexus.common.response.GeneralResponse;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.common.utils.GrantsEnum;
import hn.com.tigo.nexus.common.utils.NexusUtils;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.ContratoMarco;
import hn.com.tigo.nexus.crm.core.service.ContratoMarcoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * ContratoMarcoController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 10:21:00 AM 2019
 */
@RestController
@RequestMapping("/contrato")
@Api(value = "Contrato Marco microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "Contrato Marco API")
public class ContratoMarcoController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ContratoMarcoController.class);

	/** Attribute that determine service. */
	@Autowired
	private ContratoMarcoService service;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * Gets the id client.
	 *
	 * @param id the id
	 * @return the id client
	 * @throws BusinessLayerException
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = ContratoMarco.class, value = "Returns Contrato Marco List by Client", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Client listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ContratoMarco.class)
	public ResponseEntity<List<ContratoMarco>> getIdClient(
			@ApiParam(name = "id", required = true, value = CrmCoreConstants.CONTRATO_ID) @PathVariable String id)
			throws BusinessLayerException {
		LOGGER.info("Contrato Marco List by Client");
		final List<ContratoMarco> response = this.service.getIdClient(id);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New contrato marco.
	 *
	 * @param contratoMarco the contrato marco
	 * @param request       the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = ContratoMarco.class, value = "Insert a new contrato marco to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Contrato marco inserted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ContratoMarco.class)
	public ResponseEntity<ContratoMarco> newContratoMarco(
			@ApiParam(name = "ContratoMarco", required = true, value = "ContratoMarco object") @Valid @RequestBody ContratoMarco contratoMarco,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_CONTRATO);
		final ContratoMarco response;
		try {
			final Date date = Calendar.getInstance().getTime();
			contratoMarco.setDate(date);
			response = this.service.saveOrUpdate(contratoMarco);
		} finally {
			final LogEvent event = NexusUtils.buildLog(CrmCoreConstants.ADD_CONTRATO, contratoMarco.getUser(),
					CrmCoreConstants.RESOURCE_CONTRATO, null, request.getRemoteAddr(), GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Edits the contrato marco.
	 *
	 * @param contratoMarco the contrato marco
	 * @param request       the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = ContratoMarco.class, value = "Updates a contrato marco from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Contrato marco updated successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ContratoMarco.class)
	public ResponseEntity<ContratoMarco> editContratoMarco(
			@ApiParam(name = "ContratoMarco", required = true, value = "ContratoMarco object") @Valid @RequestBody ContratoMarco contratoMarco,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_CONTRATO);
		final ContratoMarco response;
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final ContratoMarco exist = this.service.getById(contratoMarco.getId());
			if (exist == null) {
				throw new BusinessLayerException(description);
			}
			contratoMarco.setDate(exist.getDate());
			response = this.service.saveOrUpdate(contratoMarco);
			description = CrmCoreConstants.EDIT_CONTRATO;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, contratoMarco.getUser(),
					CrmCoreConstants.RESOURCE_CONTRATO, null, request.getRemoteAddr(), GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Delete contrato marco.
	 *
	 * @param contratoMarco the contrato marco
	 * @param request       the request
	 * @return the response entity
	 * @throws BusinessLayerException  the business layer exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws JsonProcessingException the json processing exception
	 */
	@PostMapping(CommonConstants.DELETE)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = GeneralResponse.class, value = "Deletes contrato marco to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Contrato marco deleted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> deleteContratoMarco(
			@ApiParam(name = "ContratoMarco", required = true, value = "ContratoMarco object") @Valid @RequestBody ContratoMarco contratoMarco,
			HttpServletRequest request) throws BusinessLayerException, UnknownHostException, JsonProcessingException {
		LOGGER.info(CrmCoreConstants.DELETE_CONTRATO);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		final ContratoMarco entity = this.service.getById(contratoMarco.getId());
		try {
			if (entity == null) {
				throw new BusinessLayerException(description);
			}
			this.service.deletContratoMarco(entity);
			description = CrmCoreConstants.DELETE_CONTRATO;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, contratoMarco.getUser(),
					CrmCoreConstants.RESOURCE_CONTRATO, null, request.getRemoteAddr(), GrantsEnum.DE.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = new GeneralResponse();
		response.setCode(0);
		response.setMessage(CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Get Contrato Vigente by IdClient
	 * 
	 * @param id
	 * @param contratoMarco the contrato marco
	 * @param request       the request
	 * @return the response entity
	 * @throws BusinessLayerException  the business layer exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws JsonProcessingException the json processing exception
	 */
	@GetMapping("/vigente" + CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = ContratoMarco.class, value = "Returns Contrato Marco List by Client", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Client listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ContratoMarco.class)
	public ResponseEntity<List<ContratoMarco>> getContratoVigente(
			@ApiParam(name = "id", required = true, value = CrmCoreConstants.CONTRATO_ID) @PathVariable String id)
			throws BusinessLayerException {
		final List<ContratoMarco> response = this.service.getContratoVigente(id);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
