package hn.com.tigo.nexus.crm.core.controller;

import java.net.UnknownHostException;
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
import hn.com.tigo.nexus.crm.core.dto.ParametrosPlantillaDto;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.ParametrosPlantillaModel;
import hn.com.tigo.nexus.crm.core.service.ParametrosPlantillaService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * ParametrosPlantillaController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-14-2019 04:36:40 PM 2019
 */
@RestController
@RequestMapping("/nxs/parameters")
@Api(value = "NXS Product Parameters microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for NXS Product Parameters")
public class ParametrosPlantillaController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ParametrosPlantillaController.class);

	/** Attribute that determine service. */
	@Autowired
	private ParametrosPlantillaService service;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * Gets the by id.
	 *
	 * @param id the id
	 * @return the by id
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_GET, response = ParametrosPlantillaModel.class, value = "Retrieves PARAMETROS_PLANTILLA by id from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success retrieving data by id"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ParametrosPlantillaModel.class)
	public ResponseEntity<ParametrosPlantillaModel> getById(
			@ApiParam(name = "id", required = true, value = "List PARAMETROS_PLANTILLA by Id") @PathVariable Long id)
			throws BusinessLayerException {
		final ParametrosPlantillaModel response = this.service.getPlantillaById(id);
		LOGGER.info("List PARAMETROS_PLANTILLA by id: {}", id);
		if (response == null) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List all.
	 *
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = ParametrosPlantillaModel.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all PARAMETROS_PLANTILLA from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve PARAMETROS_PLANTILLA successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ParametrosPlantillaModel.class)
	public ResponseEntity<List<ParametrosPlantillaModel>> listAll() throws BusinessLayerException {
		LOGGER.info("List all PARAMETROS_PLANTILLA");
		final List<ParametrosPlantillaModel> response = this.service.listAll();
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New plantilla parameter.
	 *
	 * @param parametrosPlantillaDto the parametros plantilla dto
	 * @param request                the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Inserts new PARAMETROS_PLANTILLA registry to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PARAMETROS_PLANTILLA created correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newPlantillaParameter(
			@ApiParam(name = "ParametrosPlantillaDto", required = true, value = "ParametrosPlantillaDto object") @Valid @RequestBody ParametrosPlantillaDto parametrosPlantillaDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_PLANTILLA_PARAMETERS);
		String description = HttpStatus.FOUND.getReasonPhrase();
		try {
			final ParametrosPlantillaModel exist = this.service.getPlantillaParametrosByName(
					parametrosPlantillaDto.getParamName(), parametrosPlantillaDto.getParamProductId());
			if (exist != null) {
				throw new BusinessLayerException(description);
			}
			this.savePlantillaParameters(parametrosPlantillaDto, 0);
			description = CrmCoreConstants.ADD_PLANTILLA_PARAMETERS;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, parametrosPlantillaDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PARAMETERS, null, request.getRemoteAddr(),
					GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Update plantilla parameter.
	 *
	 * @param parametrosPlantillaDto the parametros plantilla dto
	 * @param request                the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Updates a PARAMETROS_PLANTILLA registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PARAMETROS_PLANTILLA updated correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> updatePlantillaParameter(
			@ApiParam(name = "ParametrosPlantillaDto", required = true, value = "ParametrosPlantillaDto object") @Valid @RequestBody ParametrosPlantillaDto parametrosPlantillaDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_PLANTILLA_PARAMETERS);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final long id = parametrosPlantillaDto.getId();
			final ParametrosPlantillaModel exist = this.service.getPlantillaById(id);
			if (exist == null) {
				throw new BusinessLayerException(description);
			}
			this.savePlantillaParameters(parametrosPlantillaDto, id);
			description = CrmCoreConstants.EDIT_PLANTILLA_PARAMETERS;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, parametrosPlantillaDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PARAMETERS, null, request.getRemoteAddr(),
					GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Delete plantilla producto.
	 *
	 * @param parametrosPlantillaDto the parametros plantilla dto
	 * @param request                the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.DELETE)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Deletes a PARAMETROS_PLANTILLA registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PARAMETROS_PLANTILLA deleted correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> deletePlantillaProducto(
			@ApiParam(name = "ParametrosPlantillaDto", required = true, value = "ParametrosPlantillaDto object") @Valid @RequestBody ParametrosPlantillaDto parametrosPlantillaDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.DELETE_PLANTILLA_PARAMETERS);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final long id = parametrosPlantillaDto.getId();
			final ParametrosPlantillaModel entity = this.service.getPlantillaById(id);
			if (entity == null) {
				throw new BusinessLayerException(description);
			}
			this.service.deleteParametrosPlantilla(entity);
			description = CrmCoreConstants.DELETE_PLANTILLA_PARAMETERS;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, parametrosPlantillaDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PARAMETERS, null, request.getRemoteAddr(),
					GrantsEnum.DE.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Save plantilla parameters.
	 *
	 * @param parametrosPlantillaDto the parametros plantilla dto
	 * @param id                     the id
	 */
	private void savePlantillaParameters(final ParametrosPlantillaDto parametrosPlantillaDto, long id) {
		final ParametrosPlantillaModel response = new ParametrosPlantillaModel();
		if (id != 0) {
			response.setId(id);
		}
		response.setParamName(parametrosPlantillaDto.getParamName());
		response.setParamProductId(parametrosPlantillaDto.getParamProductId());
		response.setParamType(parametrosPlantillaDto.getParamType());
		response.setParamTypeValues(parametrosPlantillaDto.getParamTypeValues());
		this.service.savePlantilla(response);
	}

	/**
	 * Get Parameters By IdProduct
	 * 
	 * @param id th idProduct
	 * @return
	 * @throws BusinessLayerException
	 */
	@GetMapping("/product" + CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = ParametrosPlantillaModel.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves PARAMETROS_PLANTILLA by from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve PARAMETROS_PLANTILLA successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ParametrosPlantillaModel.class)
	public ResponseEntity<List<ParametrosPlantillaModel>> getParametrosByIdProduct(
			@ApiParam(name = "id", required = true, value = "List PARAMETROS_PLANTILLA by idProduct") @PathVariable Long id)
			throws BusinessLayerException {
		LOGGER.info("List all PARAMETROS_PLANTILLA by idProduct");
		final List<ParametrosPlantillaModel> response = this.service.listByProduct(id);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
