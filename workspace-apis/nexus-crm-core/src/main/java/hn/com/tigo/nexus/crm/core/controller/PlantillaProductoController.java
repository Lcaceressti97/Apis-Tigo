/**
 * 
 */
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
import hn.com.tigo.nexus.crm.core.dto.AccountServiceViewDto;
import hn.com.tigo.nexus.crm.core.dto.ParametersProductList;
import hn.com.tigo.nexus.crm.core.dto.PlantillaProductoDto;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.AccountServiceView;
import hn.com.tigo.nexus.crm.core.model.PlantillaProductsModel;
import hn.com.tigo.nexus.crm.core.service.PlantillaProductsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * PlantillaProductoController.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see
 * @since Sep 30, 2019
 */
@RestController
@RequestMapping("/nxs/product")
@Api(value = "NXS Product microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for NXS Product")
public class PlantillaProductoController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(PlantillaProductoController.class);

	/** Attribute that determine service. */
	@Autowired
	private PlantillaProductsService service;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * Gets the Plantilla producto by id.
	 *
	 * @param id the id
	 * @return the Plantilla by Id
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_GET, response = AccountServiceViewDto.class, value = "Retrieves PlantillaProducts by id from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success retrieving datas by id"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = AccountServiceViewDto.class)
	public ResponseEntity<AccountServiceViewDto> getById(
			@ApiParam(name = "id", required = true, value = "List PlantillaProduct by Id") @PathVariable Long id)
			throws BusinessLayerException {
		final List<AccountServiceView> entity = this.service.getAccountProduct(id);
		LOGGER.info("List PLANTILLA_PRODUCTOS by id: {}", id);
		final AccountServiceViewDto response = new AccountServiceViewDto();

		if (entity != null && !entity.isEmpty()) {
			response.setIdProduct(entity.get(0).getIdProduct());
			response.setProductDescription(entity.get(0).getProductDescription());
			response.setProductName(entity.get(0).getProductName());

			for (AccountServiceView element : entity) {
				final String paramId = element.getParamId();
				if (paramId != null) {
					final ParametersProductList parameters = new ParametersProductList();
					parameters.setParamId(element.getParamId());
					parameters.setParamName(element.getParamName());
					parameters.setParamType(element.getParamType());
					parameters.setParamValues(element.getParamValues());
					response.getParametersList().add(parameters);
				}

			}
		}

		if (response.getIdProduct() == 0) {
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
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = PlantillaProductsModel.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all PLANTILLA_PRODUCTOS from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve PLANTILLA_PRODUCTOS successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = PlantillaProductsModel.class)
	public ResponseEntity<List<PlantillaProductsModel>> listAll() throws BusinessLayerException {
		LOGGER.info("List all PLANTILLA_PRODUCTOS");
		final List<PlantillaProductsModel> response = this.service.listAll();
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New plantilla producto.
	 *
	 * @param plantillaProductoDto the plantilla producto dto
	 * @param request              the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Inserts new PLANTILLA_PRODUCTOS registry to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PLANTILLA_PRODUCTOS created correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newPlantillaProducto(
			@ApiParam(name = "PlantillaProductoDto", required = true, value = "PlantillaProductoDto object") @Valid @RequestBody PlantillaProductoDto plantillaProductoDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_PLANTILLA_PRODUCT);
		String description = HttpStatus.FOUND.getReasonPhrase();
		try {
			final PlantillaProductsModel exist = this.service
					.getPlantillaProductsByName(plantillaProductoDto.getProductName());
			if (exist != null) {
				throw new BusinessLayerException(description);
			}
			this.savePlantillaProduct(plantillaProductoDto, 0);
			description = CrmCoreConstants.ADD_PLANTILLA_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, plantillaProductoDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PRODUCT, null, request.getRemoteAddr(),
					GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Update plantilla producto.
	 *
	 * @param plantillaProductoDto the plantilla producto dto
	 * @param request              the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Updates a PLANTILLA_PRODUCTOS registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PLANTILLA_PRODUCTOS updated correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> updatePlantillaProducto(
			@ApiParam(name = "PlantillaProductoDto", required = true, value = "PlantillaProductoDto Object") @Valid @RequestBody PlantillaProductoDto plantillaProductoDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_PLANTILA_PRODUCT);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final long id = plantillaProductoDto.getProductId();
			final PlantillaProductsModel exist = this.service.getPlantillaById(id);
			if (exist == null) {
				throw new BusinessLayerException(description);
			}
			this.savePlantillaProduct(plantillaProductoDto, id);
			description = CrmCoreConstants.EDIT_PLANTILA_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, plantillaProductoDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PRODUCT, null, request.getRemoteAddr(),
					GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Delete plantilla producto.
	 *
	 * @param plantillaProductoDto the plantilla producto dto
	 * @param request              the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.DELETE)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Deletes a PLANTILLA_PRODUCTOS registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "PLANTILLA_PRODUCTOS deleted correctly"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> deletePlantillaProducto(
			@ApiParam(name = "PlantillaProductoDto", required = true, value = "PlantillaProductoDto Object") @Valid @RequestBody PlantillaProductoDto plantillaProductoDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.DELETE_PLANTILLA_PRODUCT);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final long id = plantillaProductoDto.getProductId();
			final PlantillaProductsModel entity = this.service.getPlantillaById(id);
			if (entity == null) {
				throw new BusinessLayerException(description);
			}
			this.service.deletePlantillaProducts(entity);
			description = CrmCoreConstants.DELETE_PLANTILLA_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, plantillaProductoDto.getUser(),
					CrmCoreConstants.RESOURCE_PLANTILLA_PARAMETERS, null, request.getRemoteAddr(),
					GrantsEnum.DE.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Save plantilla product.
	 *
	 * @param plantillaProductoDto the plantilla producto dto
	 * @param id                   the id
	 */
	private void savePlantillaProduct(final PlantillaProductoDto plantillaProductoDto, final long id) {
		final PlantillaProductsModel response = new PlantillaProductsModel();
		if (id != 0) {
			response.setProductId(id);
		}
		response.setProductDescription(plantillaProductoDto.getProductDescription());
		response.setProductName(plantillaProductoDto.getProductName());
		this.service.savePlantilla(response);
	}

}
