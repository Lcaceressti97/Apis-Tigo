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
import hn.com.tigo.nexus.crm.core.dto.AccountServiceProductDto;
import hn.com.tigo.nexus.crm.core.dto.AccountServiceProductListDto;
import hn.com.tigo.nexus.crm.core.dto.ParametersDto;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.AccountServiceProduct;
import hn.com.tigo.nexus.crm.core.model.AccountServiceView;
import hn.com.tigo.nexus.crm.core.model.AccountView;
import hn.com.tigo.nexus.crm.core.service.AccountProductService;
import hn.com.tigo.nexus.crm.core.service.PlantillaProductsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * AccountServiceProductController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 11:00:03 AM 2019
 */
@RestController
@RequestMapping("/nxs/account")
@Api(value = "NXS Account Service microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for NXS Account Service")
public class AccountServiceProductController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(AccountServiceProductController.class);

	/** Attribute that determine service. */
	@Autowired
	private AccountProductService service;

	/** Attribute that determine plantillaProductsService. */
	@Autowired
	private PlantillaProductsService plantillaProductsService;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * List.
	 *
	 * @param accountServiceProductDto the account service product dto
	 * @param request                  the request
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = AccountServiceProductListDto.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all ACCOUNT_SERVICE_PRODUCT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve ACCOUNT_SERVICE_PRODUCT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = AccountServiceProductListDto.class)
	public ResponseEntity<AccountServiceProductListDto> list(
			@ApiParam(name = "AccountServiceProductDto", required = true, value = "AccountServiceProductDto object") @Valid @RequestBody AccountServiceProductDto accountServiceProductDto,
			HttpServletRequest request) throws BusinessLayerException {
		LOGGER.info("List all ACCOUNT_SERVICE_PRODUCT by Account and Product");
		final List<AccountView> entity = this.service.getList(accountServiceProductDto.getIdAccount(),
				accountServiceProductDto.getIdProduct());

		final AccountServiceProductListDto response = new AccountServiceProductListDto();
		if (entity != null && !entity.isEmpty() && entity.get(0).getIdAccount() != null) {
			response.setIdAccount(entity.get(0).getIdAccount());
			response.setIdProduct(entity.get(0).getIdProduct());
			for (AccountView element : entity) {
				final ParametersDto parametersDto = new ParametersDto();
				parametersDto.setIdParam(Long.parseLong(element.getParamId()));
				parametersDto.setName(element.getParamName());
				parametersDto.setValue(element.getParamValue());
				response.getParameters().add(parametersDto);
			}
		}

		if (response.getIdAccount() == null) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List byproduct.
	 *
	 * @param id the id
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = AccountServiceProduct.class, value = "Returns all the Account-Product relation by Product", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Relation Account-Product listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = AccountServiceProduct.class)
	public ResponseEntity<List<AccountServiceProduct>> listByproduct(
			@ApiParam(name = "id", required = true, value = "The product ID") @PathVariable long id)
			throws BusinessLayerException {
		LOGGER.info("Relation Account-Product List by Product");
		final List<AccountServiceProduct> response = this.service.listByproduct(id);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New account.
	 *
	 * @param accountServiceProductDto the account service product dto
	 * @param request                  the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Inserts new ACCOUNT_SERVICE_PRODUCT registry to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "ACCOUNT_SERVICE_PRODUCT created successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newAccount(
			@ApiParam(name = "AccountServiceProductDto", required = true, value = "AccountServiceProductDto object") @Valid @RequestBody AccountServiceProductDto accountServiceProductDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_ACCOUNT_PRODUCT);
		String description = HttpStatus.FOUND.getReasonPhrase();
		try {
			final String account = accountServiceProductDto.getIdAccount();
			final long product = accountServiceProductDto.getIdProduct();
			List<AccountServiceProduct> entityList = this.service.validate(account, product);
			if (entityList != null && !entityList.isEmpty()) {
				throw new BusinessLayerException(description);
			}

			final List<AccountServiceView> entityView = this.plantillaProductsService.getAccountProduct(product);

			if (entityView.isEmpty()) {
				description = CrmCoreConstants.PRODUCT_NOT_FOUND;
				throw new BusinessLayerException(description);
			}

			for (AccountServiceView element : entityView) {
				final AccountServiceProduct entity = new AccountServiceProduct();
				entity.setIdAccount(account);
				entity.setIdProduct(product);
				entity.setIdParam(Long.parseLong(element.getParamId()));
				entity.setValue(element.getParamValues());
				this.service.saveOrUpdate(entity);
			}

			description = CrmCoreConstants.ADD_ACCOUNT_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, accountServiceProductDto.getUser(),
					CrmCoreConstants.RESOURCE_ACCOUNT_PRODUCT, null, request.getRemoteAddr(),
					GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}

		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Edits the account.
	 *
	 * @param accountServiceProductDto the account service product dto
	 * @param request                  the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Updates a ACCOUNT_SERVICE_PRODUCT registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "ACCOUNT_SERVICE_PRODUCT updated successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> editAccount(
			@ApiParam(name = "AccountServiceProductDto", required = true, value = "AccountServiceProductDto object") @Valid @RequestBody AccountServiceProductDto accountServiceProductDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_ACCOUNT_PRODUCT);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final String account = accountServiceProductDto.getIdAccount();
			final long product = accountServiceProductDto.getIdProduct();
			final long parameter = accountServiceProductDto.getIdParam();
			AccountServiceProduct entity = this.service.validate(account, product, parameter);
			if (entity == null) {
				throw new BusinessLayerException(description);
			}
			entity.setValue(accountServiceProductDto.getValue());
			this.service.saveOrUpdate(entity);
			description = CrmCoreConstants.EDIT_ACCOUNT_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, accountServiceProductDto.getUser(),
					CrmCoreConstants.RESOURCE_ACCOUNT_PRODUCT, null, request.getRemoteAddr(),
					GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}

		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Delete account.
	 *
	 * @param accountServiceProductDto the account service product dto
	 * @param request                  the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.DELETE)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Deletes a ACCOUNT_SERVICE_PRODUCT registry from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "ACCOUNT_SERVICE_PRODUCT deleted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> deleteAccount(
			@ApiParam(name = "AccountServiceProductDto", required = true, value = "AccountServiceProductDto object") @Valid @RequestBody AccountServiceProductDto accountServiceProductDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.DELETE_ACCOUNT_PRODUCT);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final String account = accountServiceProductDto.getIdAccount();
			final long product = accountServiceProductDto.getIdProduct();
			final List<AccountServiceProduct> entity = this.service.validate(account, product);
			if (entity == null || entity.isEmpty()) {
				throw new BusinessLayerException(description);
			}
			this.service.delete(account, product);
			description = CrmCoreConstants.DELETE_ACCOUNT_PRODUCT;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, accountServiceProductDto.getUser(),
					CrmCoreConstants.RESOURCE_ACCOUNT_PRODUCT, null, request.getRemoteAddr(),
					GrantsEnum.DE.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * List.
	 *
	 * @param accountServiceProductDto the account service product dto
	 * @param request                  the request
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/listVW")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = AccountServiceProductListDto.class, httpMethod = CommonConstants.HTTP_METHOD_GET, value = "Retrieves all ACCOUNT_SERVICE_PRODUCT from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve ACCOUNT_SERVICE_PRODUCT successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = AccountServiceProductListDto.class)
	public ResponseEntity<List<AccountView>> listAll() throws BusinessLayerException {
		LOGGER.info("List all NEXUS_VW_ACCOUNT");
		final List<AccountView> response = this.service.getAccountWithProducts();

		if (response == null) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
