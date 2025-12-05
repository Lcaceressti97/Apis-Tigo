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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.nexus.common.events.LogEvent;
import hn.com.tigo.nexus.common.exceptions.BusinessLayerException;
import hn.com.tigo.nexus.common.response.GeneralResponse;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.common.utils.GrantsEnum;
import hn.com.tigo.nexus.common.utils.NexusUtils;
import hn.com.tigo.nexus.crm.core.constants.BudgetTypeEnum;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import hn.com.tigo.nexus.crm.core.constants.OperationTypeEnum;
import hn.com.tigo.nexus.crm.core.dto.BudgetDetailDto;
import hn.com.tigo.nexus.crm.core.dto.BudgetDetailEntityDto;
import hn.com.tigo.nexus.crm.core.dto.DetallePresupuestoDto;
import hn.com.tigo.nexus.crm.core.dto.GlobalBudgetDto;
import hn.com.tigo.nexus.crm.core.dto.PresupuestoGlobalHistDto;
import hn.com.tigo.nexus.crm.core.messaging.MessageSender;
import hn.com.tigo.nexus.crm.core.model.DetallePresupuesto;
import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobal;
import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalHist;
import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalLog;
import hn.com.tigo.nexus.crm.core.service.BudgetDetailService;
import hn.com.tigo.nexus.crm.core.service.BudgetLogService;
import hn.com.tigo.nexus.crm.core.service.GlobalBudgetService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * GlobalBudgetController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 04:22:26 PM 2019
 */
@RestController
@RequestMapping("/budget")
@Api(value = "Global Budget microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "Global Budget API")
public class GlobalBudgetController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(GlobalBudgetController.class);

	/** Attribute that determine globalBudgetService. */
	@Autowired
	private GlobalBudgetService globalBudgetService;

	/** Attribute that determine budgetLogService. */
	@Autowired
	private BudgetLogService budgetLogService;

	/** Attribute that determine budgetDetailService. */
	@Autowired
	private BudgetDetailService budgetDetailService;

	/** Attribute that determine messageSender. */
	@Autowired
	private MessageSender messageSender;

	/**
	 * Gets the budget by id client.
	 *
	 * @param id the id
	 * @return the budget by id client
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CommonConstants.SHOW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = PresupuestoGlobal.class, value = "Returns Global Budget data from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget by client id listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = PresupuestoGlobal.class)
	public ResponseEntity<List<PresupuestoGlobal>> getBudgetByIdClient(
			@ApiParam(name = "id", required = true, value = "The client ID") @PathVariable String id)
			throws BusinessLayerException {
		final List<PresupuestoGlobal> response = this.globalBudgetService.getBudgetByIdClient(id);
		LOGGER.info("Shows the Global Budget list with Client ID: {}", id);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the budget detail.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget detail
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/logs/{idclient}/{account}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = PresupuestoGlobalLog.class, value = "Returns Global Budget Logs data from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget logs listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = PresupuestoGlobalLog.class)
	public ResponseEntity<List<PresupuestoGlobalLog>> getBudgetDetail(
			@ApiParam(name = "idclient", required = true, value = "The client ID") @PathVariable String idclient,
			@ApiParam(name = "account", required = true, value = "The account ID") @PathVariable String account)
			throws BusinessLayerException {
		final List<PresupuestoGlobalLog> response = this.budgetLogService.getBudgetDetail(idclient, account);
		LOGGER.info("Shows the Global Budget list logs");
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the budget balance.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget balance
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/balance/{idclient}/{account}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = GlobalBudgetDto.class, value = "Returns the current Balance from Global Budget", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Current balance listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GlobalBudgetDto.class)
	public ResponseEntity<GlobalBudgetDto> getBudgetBalance(
			@ApiParam(name = "idclient", required = true, value = "The client ID") @PathVariable String idclient,
			@ApiParam(name = "account", required = true, value = "The account ID") @PathVariable String account)
			throws BusinessLayerException {
		final PresupuestoGlobal entity = this.globalBudgetService.validateBudget(idclient, account);
		LOGGER.info("Shows the current balance from Global Budget");

		if (entity == null) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}

		Date finalDate = entity.getFinalDate();
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 23);
		cal.set(Calendar.MINUTE, 59);
		cal.set(Calendar.SECOND, 59);
		finalDate = cal.getTime();
		final GlobalBudgetDto response = new GlobalBudgetDto();
		if (!this.validity(finalDate)) {
			response.setBalance(0);
		} else {
			double balance = entity.getDiscount() - entity.getFloatDiscount() - entity.getUseDiscount();
			if (balance < 0) {
				balance = 0;
			}
			response.setBalance(balance);
		}
		response.setCode(200);
		response.setMessage(CommonConstants.OPERATION_SUCCESSFUL);
		response.setFinalDate(finalDate);
		response.setInitialDate(entity.getInitialDate());
		response.setNewLines(entity.getNewLines());

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// toDO

	/**
	 * New global budget.
	 *
	 * @param presupuestoGlobalLog the presupuesto global log
	 * @param request              the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = GeneralResponse.class, value = "Insert a new global budget to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget inserted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newGlobalBudget(
			@ApiParam(name = "PresupuestoGlobalLog", required = true, value = "PresupuestoGlobalLog object") @Valid @RequestBody PresupuestoGlobalLog presupuestoGlobalLog,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_BUDGET);
		String description = HttpStatus.FOUND.getReasonPhrase();
		try {

			// Se crea el nuevo registro
			final PresupuestoGlobal exist = this.globalBudgetService.validateBudget(presupuestoGlobalLog.getIdclient(),
					presupuestoGlobalLog.getCtaService());

			/**
			 * Valida si existe o no la cuenta Si existe dispara la excepción sino procede
			 * con el proceso de creación
			 * 
			 */
			if (exist != null) {
				throw new BusinessLayerException(description);
			}

			// Se almacena en nuevo log
			final Date date = Calendar.getInstance().getTime();
			presupuestoGlobalLog.setDate(date);
			presupuestoGlobalLog.setAction(GrantsEnum.CR.getMessage());
			this.buildBudget(presupuestoGlobalLog);
			this.budgetLogService.saveOrUpdate(presupuestoGlobalLog);
			description = CrmCoreConstants.ADD_BUDGET;

		} finally {
			final LogEvent event = NexusUtils.buildLog(description, presupuestoGlobalLog.getUser(),
					CrmCoreConstants.RESOURCE_BUDGET, null, request.getRemoteAddr(), GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Edits the global budget.
	 *
	 * @param presupuestoGlobalLog the presupuesto global log
	 * @param request              the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CommonConstants.EDIT)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = GeneralResponse.class, value = "Updates a global budget to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget updated successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> editGlobalBudget(
			@ApiParam(name = "PresupuestoGlobalLog", required = true, value = "PresupuestoGlobalLog object") @Valid @RequestBody PresupuestoGlobalLog presupuestoGlobalLog,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.EDIT_BUDGET);
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		try {
			final PresupuestoGlobal exist = this.globalBudgetService.validateBudget(presupuestoGlobalLog.getIdclient(),
					presupuestoGlobalLog.getCtaService());
			if (exist == null) {
				throw new BusinessLayerException(description);
			}
			final Date date = Calendar.getInstance().getTime();
			presupuestoGlobalLog.setDate(date);
			presupuestoGlobalLog.setAction(GrantsEnum.UP.getMessage());
			this.buildBudget(presupuestoGlobalLog);
			this.budgetLogService.saveOrUpdate(presupuestoGlobalLog);
			description = CrmCoreConstants.EDIT_BUDGET;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, presupuestoGlobalLog.getUser(),
					CrmCoreConstants.RESOURCE_BUDGET, null, request.getRemoteAddr(), GrantsEnum.UP.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the budget detail assets.
	 *
	 * @param budgetDetailDto the budget detail dto
	 * @param request         the request
	 * @return the budget detail assets
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CrmCoreConstants.ASSETS + CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = DetallePresupuesto.class, value = "List of global budget assets to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget Assets listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = DetallePresupuesto.class)
	public ResponseEntity<List<DetallePresupuesto>> getBudgetDetailAssets(
			@ApiParam(name = "BudgetDetailDto", required = true, value = "BudgetDetailDto object") @Valid @RequestBody BudgetDetailDto budgetDetailDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ASSETS_LIST);
		final List<DetallePresupuesto> response = this.budgetDetailService.getBudgetDetailAssets(
				budgetDetailDto.getIdclient(), budgetDetailDto.getCtaService(), budgetDetailDto.getInitialDate(),
				budgetDetailDto.getFinalDate());
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the budget detail assets.
	 *
	 * @param budgetDetailDto the budget detail dto
	 * @param request         the request
	 * @return the budget detail assets
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@GetMapping(CrmCoreConstants.ASSETS + "/all")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_GET, response = DetallePresupuesto.class, value = "List of global budget assets to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget Assets listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = DetallePresupuesto.class)
	public ResponseEntity<List<DetallePresupuesto>> getAllBudgetDetailAssets(
			@ApiParam(name = "idClient", required = true, value = "the idClient") @RequestParam String idClient,
			@ApiParam(name = "account", required = true, value = "the account") @RequestParam String account)
			throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ASSETS_LIST);
		final List<DetallePresupuesto> response = this.budgetDetailService.getBudgetDetailAssets(idClient, account);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the historical detail assets.
	 *
	 * @param budgetDetailDto the budget detail dto
	 * @param request         the request
	 * @return the budget detail assets
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@GetMapping("/hist/all")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_GET, response = PresupuestoGlobalHist.class, value = "List of historical budgetto NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget Historical listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = DetallePresupuesto.class)
	public ResponseEntity<List<PresupuestoGlobalHist>> getHistBudget(
			@ApiParam(name = "idClient", required = true, value = "the idClient") @RequestParam String idClient)
			throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.HIST_LIST);
		final List<PresupuestoGlobalHist> response = this.globalBudgetService.getGlobalHistory(idClient);
		if (response == null || response.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Gets the budget detail assets by transaction.
	 *
	 * @param transaction the transaction
	 * @return the budget detail assets by transaction
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping(CrmCoreConstants.ASSETS + "/{transaction}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = DetallePresupuestoDto.class, value = "Returns Global Budget Assets data from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget Assets by Transaction listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = DetallePresupuestoDto.class)
	public ResponseEntity<DetallePresupuestoDto> getBudgetDetailAssetsByTransaction(
			@ApiParam(name = "transaction", required = true, value = "The transaction ID") @PathVariable String transaction)
			throws BusinessLayerException {
		final List<DetallePresupuesto> entity = this.budgetDetailService
				.getBudgetDetailAssetsByTransaction(transaction);
		LOGGER.info("Shows the Global Budget list assets by Transaction");
		if (entity == null || entity.isEmpty()) {
			throw new BusinessLayerException(HttpStatus.NOT_FOUND.getReasonPhrase());
		}
		final DetallePresupuestoDto response = new DetallePresupuestoDto();
		response.setCode(200);
		response.setMessage(CommonConstants.OPERATION_SUCCESSFUL);
		response.getList().addAll(entity);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New global budget asset.
	 *
	 * @param budgetDetailEntityDto the budget detail entity dto
	 * @param request               the request
	 * @return the response entity
	 * @throws JsonProcessingException the json processing exception
	 * @throws UnknownHostException    the unknown host exception
	 * @throws BusinessLayerException  the business layer exception
	 */
	@PostMapping(CrmCoreConstants.ASSETS + CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = GeneralResponse.class, value = "Insert a new global budget asset to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget Asset inserted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 409, message = CommonConstants.CONFLICT),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newGlobalBudgetAsset(
			@ApiParam(name = "BudgetDetailEntityDto", required = true, value = "BudgetDetailEntityDto object") @Valid @RequestBody BudgetDetailEntityDto budgetDetailEntityDto,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_BUDGET_ASSET);
		String description = CrmCoreConstants.VALIDATE_AMOUNT_BUDGET;
		try {
			final PresupuestoGlobal exist = this.globalBudgetService.validateBudget(budgetDetailEntityDto.getIdclient(),
					budgetDetailEntityDto.getCtaService());
			if (exist == null) {
				description = HttpStatus.NOT_FOUND.getReasonPhrase();
				throw new BusinessLayerException(description);
			}

			if (!this.validity(exist.getFinalDate())) {
				description = CrmCoreConstants.VALIDITY_DATE_BUDGET;
				throw new BusinessLayerException(description);
			}
			double globalDiscount = exist.getDiscount();
			this.validateDiscount(budgetDetailEntityDto.getDiscount(), globalDiscount);

			final String balance = this.editBudget(exist, budgetDetailEntityDto);
			if (balance != null) {
				description = balance;
				throw new BusinessLayerException(description);
			}
			this.buildBudgetDetail(budgetDetailEntityDto, 0);
			description = CrmCoreConstants.ADD_BUDGET_ASSET;
		} finally {
			final LogEvent event = NexusUtils.buildLog(description, budgetDetailEntityDto.getUser(),
					CrmCoreConstants.RESOURCE_BUDGET, null, request.getRemoteAddr(), GrantsEnum.CR.getMessage());
			this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
		}
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Delete Global budget and insert in Historical table
	 * 
	 * @param presupuestoHist
	 * @param request
	 * @return
	 * @throws JsonProcessingException
	 * @throws UnknownHostException
	 * @throws BusinessLayerException
	 */
	@PostMapping(CrmCoreConstants.ASSETS + CommonConstants.DELETE)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, httpMethod = CommonConstants.HTTP_METHOD_POST, response = GeneralResponse.class, value = "Deleted global budget asset to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Global Budget deleted successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 409, message = CommonConstants.CONFLICT),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> deleteBudget(
			@ApiParam(name = "presupuestoHist", required = true, value = "The presupuestoHist") @Valid @RequestBody PresupuestoGlobalHistDto presupuestoHist,
			HttpServletRequest request) throws JsonProcessingException, UnknownHostException, BusinessLayerException {
		String description = HttpStatus.NOT_FOUND.getReasonPhrase();
		PresupuestoGlobal presupuest = this.globalBudgetService.validateBudget(presupuestoHist.getIdClient(),
				presupuestoHist.getAccount());
		if (presupuest != null) {
			try {
				PresupuestoGlobalLog presupuestoGlobalLog = new PresupuestoGlobalLog();
				final Date date = Calendar.getInstance().getTime();
				presupuestoGlobalLog.setDate(date);
				presupuestoGlobalLog.setAction(GrantsEnum.DE.getMessage());
				presupuestoGlobalLog.setIdclient(presupuestoHist.getIdClient());
				presupuestoGlobalLog.setCtaService(presupuestoHist.getAccount());
				presupuestoGlobalLog.setUser(presupuestoHist.getUser());
				presupuestoGlobalLog.setCtaName(presupuestoHist.getCtaName());
				presupuestoGlobalLog.setClientName(presupuestoHist.getClientName());
				presupuestoGlobalLog.setDiscount(presupuestoHist.getDiscount());
				presupuestoGlobalLog.setInitialDate(presupuestoHist.getInitialDate());
				presupuestoGlobalLog.setFinalDate(presupuestoHist.getFinalDate());
				this.budgetLogService.saveOrUpdate(presupuestoGlobalLog);

				PresupuestoGlobalHist globalHist = new PresupuestoGlobalHist();
				globalHist.setIdcliente(presupuestoHist.getIdClient());
				globalHist.setCuentaServicio(presupuestoHist.getAccount());
				globalHist.setNombreCuentaServicio(presupuestoHist.getCtaName());
				globalHist.setNombreCliente(presupuestoHist.getClientName());
				globalHist.setDescuento(presupuestoHist.getDiscount());
				globalHist.setDescuentoFlotante(presupuestoHist.getFlodiscount());
				globalHist.setDescuentoUtilizado(presupuestoHist.getUseDiscount());
				globalHist.setVigenciaInicial(presupuestoHist.getInitialDate());
				globalHist.setVigenciaFinal(presupuestoHist.getFinalDate());
				this.globalBudgetService.insertHistory(globalHist);

				if (!presupuestoHist.getPresupuestoGlobalHist().isEmpty()) {
					this.globalBudgetService.insertAllHistory(presupuestoHist.getPresupuestoGlobalHist());
					this.budgetDetailService.delete(presupuestoHist.getIdClient(), presupuestoHist.getAccount());
				}
				this.globalBudgetService.deleteGlobalBudget(presupuestoHist.getIdClient(),
						presupuestoHist.getAccount());
				description = CrmCoreConstants.ADD_HIST;
			} finally {
				final LogEvent event = NexusUtils.buildLog(description, presupuestoHist.getUser(),
						CrmCoreConstants.RESOURCE_BUDGET, null, request.getRemoteAddr(), GrantsEnum.CR.getMessage());
				this.messageSender.sendMessage(CommonConstants.EXCHANGE, CommonConstants.ROUTING_KEY, event);
			}
		} else {
			throw new BusinessLayerException(description);
		}

		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * Builds the budget detail.
	 *
	 * @param budgetDetailEntityDto the budget detail entity dto
	 * @param id                    the id
	 * @return the detalle presupuesto
	 */
	private void buildBudgetDetail(final BudgetDetailEntityDto budgetDetailEntityDto, final long id) {
		final DetallePresupuesto entity = new DetallePresupuesto();
		if (id > 0) {
			entity.setId(id);
		}
		entity.setAction(budgetDetailEntityDto.getAction());
		entity.setAsset(budgetDetailEntityDto.getAsset());
		entity.setBudgetType(budgetDetailEntityDto.getBudgetType());
		entity.setChannel(budgetDetailEntityDto.getChannel());
		entity.setCtaService(budgetDetailEntityDto.getCtaService());
		final Date date = Calendar.getInstance().getTime();
		entity.setDate(date);
		entity.setDiscount(budgetDetailEntityDto.getDiscount());
		entity.setIdclient(budgetDetailEntityDto.getIdclient());
		entity.setTransaction(budgetDetailEntityDto.getTransaction());
		this.budgetDetailService.saveOrUpdate(entity);
	}

	/**
	 * Builds the budget. Método que guarda o actualiza en la tabla
	 * PRESUPUESTO_GLOBAL
	 *
	 * @param presupuestoGlobalLog the presupuesto global log
	 */
	private void buildBudget(final PresupuestoGlobalLog presupuestoGlobalLog) {
		final PresupuestoGlobal presupuestoGlobal = new PresupuestoGlobal();
		presupuestoGlobal.setClientName(presupuestoGlobalLog.getClientName());
		presupuestoGlobal.setCtaName(presupuestoGlobalLog.getCtaName());
		presupuestoGlobal.setCuentaServicio(presupuestoGlobalLog.getCtaService());
		presupuestoGlobal.setDiscount(presupuestoGlobalLog.getDiscount());
		presupuestoGlobal.setFinalDate(presupuestoGlobalLog.getFinalDate());
		presupuestoGlobal.setInitialDate(presupuestoGlobalLog.getInitialDate());
		presupuestoGlobal.setFloatDiscount(presupuestoGlobalLog.getFloatDiscount());
		presupuestoGlobal.setIdcliente(presupuestoGlobalLog.getIdclient());
		presupuestoGlobal.setNewLines(presupuestoGlobalLog.getNewLines());
		presupuestoGlobal.setUseDiscount(presupuestoGlobalLog.getUseDiscount());

		// Agregando los nuevos dos campos
		presupuestoGlobal.setTypeSubsidy(presupuestoGlobalLog.getTypeSubsidy());
		presupuestoGlobal.setComment(presupuestoGlobalLog.getComment());

		this.globalBudgetService.saveOrUpdate(presupuestoGlobal);
	}

	/**
	 * Edits the budget.
	 *
	 * @param entity                the entity
	 * @param budgetDetailEntityDto the budget detail entity dto
	 * @return true, if successful
	 * @throws BusinessLayerException the business layer exception
	 */
	private String editBudget(final PresupuestoGlobal entity, final BudgetDetailEntityDto budgetDetailEntityDto) {
		String flag = null;
		double discount = budgetDetailEntityDto.getDiscount();
		if (budgetDetailEntityDto.getBudgetType().equals(BudgetTypeEnum.U.name())
				&& budgetDetailEntityDto.getOperation().equals(OperationTypeEnum.SUMA.name())) {
			final double useDiscount = discount + entity.getUseDiscount();
			final double floatDiscount = entity.getFloatDiscount() - discount;
			entity.setUseDiscount(useDiscount);
			if (floatDiscount < 0) {
				entity.setFloatDiscount(0);
				flag = CrmCoreConstants.AMOUNT_BUDGET_UNDER_VALUE + CrmCoreConstants.BALANCE_F;
			} else {
				entity.setFloatDiscount(floatDiscount);
			}
		} else if (budgetDetailEntityDto.getBudgetType().equals(BudgetTypeEnum.U.name())
				&& budgetDetailEntityDto.getOperation().equals(OperationTypeEnum.RESTA.name())) {
			final double useDiscount = entity.getUseDiscount() - discount;

			if (useDiscount < 0) {
				entity.setUseDiscount(0);
				flag = CrmCoreConstants.AMOUNT_BUDGET_UNDER_VALUE + CrmCoreConstants.BALANCE_U;
			} else {
				entity.setUseDiscount(useDiscount);
			}
		} else if (budgetDetailEntityDto.getBudgetType().equals(BudgetTypeEnum.F.name())
				&& budgetDetailEntityDto.getOperation().equals(OperationTypeEnum.SUMA.name())) {
			final double floatDiscount = discount + entity.getFloatDiscount();
			entity.setFloatDiscount(floatDiscount);
		} else if (budgetDetailEntityDto.getBudgetType().equals(BudgetTypeEnum.F.name())
				&& budgetDetailEntityDto.getOperation().equals(OperationTypeEnum.RESTA.name())) {
			final double floatDiscount = entity.getFloatDiscount() - discount;

			if (floatDiscount < 0) {
				entity.setFloatDiscount(0);
				flag = CrmCoreConstants.AMOUNT_BUDGET_UNDER_VALUE + CrmCoreConstants.BALANCE_F;
			} else {
				entity.setFloatDiscount(floatDiscount);
			}
		}

		if (flag == null) {
			this.globalBudgetService.saveOrUpdate(entity);
		}

		return flag;
	}

	/**
	 * Validate discount.
	 *
	 * @param value          the value
	 * @param globalDiscount the global discount
	 * @throws BusinessLayerException the business layer exception
	 */
	private void validateDiscount(final double value, final double globalDiscount) throws BusinessLayerException {
		if (value > globalDiscount) {
			throw new BusinessLayerException(CrmCoreConstants.VALIDATE_AMOUNT_BUDGET);
		}
	}

	/**
	 * Validity.
	 *
	 * @param date the date
	 * @return true, if successful
	 */
	private boolean validity(final Date date) {
		if (date.before(Calendar.getInstance().getTime())) {
			return false;
		}
		return true;
	}

}
