package hn.com.tigo.nexus.crm.core.controller;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.com.tigo.nexus.common.exceptions.BusinessLayerException;
import hn.com.tigo.nexus.common.response.GeneralResponse;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.common.utils.NexusUtils;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import hn.com.tigo.nexus.crm.core.dto.ExchangeNumberDto;
import hn.com.tigo.nexus.crm.core.model.ExchangeNumberLog;
import hn.com.tigo.nexus.crm.core.service.ExchangeNumberService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * ExchengeNumberController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 06-08-2020 11:06:34 AM 2020
 */
@RestController
@RequestMapping("/exchange/number")
@Api(value = "Exchange Number microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for Exchange Number Service")
public class ExchengeNumberController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ExchengeNumberController.class);

	/** Attribute that determine service. */
	@Autowired
	private ExchangeNumberService service;

	/**
	 * List.
	 *
	 * @param exchangeNumberDto the exchange number dto
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = ExchangeNumberLog.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves a list of EXCHANGE_NUMBER_LOG from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve EXCHANGE_NUMBER_LOG successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ExchangeNumberLog.class)
	public ResponseEntity<?> list(
			@ApiParam(name = "ExchangeNumberDto", required = true, value = "ExchangeNumberDto object") @Valid @RequestBody ExchangeNumberDto exchangeNumberDto)
			throws BusinessLayerException {
		LOGGER.info("List all EXCHANGE_ASSET_LOG");
		List<ExchangeNumberLog> response = null;
		if (exchangeNumberDto.getMsisdnA() != null && exchangeNumberDto.getMsisdnB() != null
				&& exchangeNumberDto.getDateA() != null && exchangeNumberDto.getDateB() != null) {
			response = this.service.getExchangeNumbers(exchangeNumberDto.getMsisdnA(), exchangeNumberDto.getMsisdnB(),
					exchangeNumberDto.getDateA(), exchangeNumberDto.getDateB());
		} else if (exchangeNumberDto.getMsisdnA() != null && exchangeNumberDto.getMsisdnB() != null
				&& exchangeNumberDto.getDateA() == null && exchangeNumberDto.getDateB() == null) {
			response = this.service.getExchangeNumbers(exchangeNumberDto.getMsisdnA(), exchangeNumberDto.getMsisdnB());
		} else if (exchangeNumberDto.getMsisdnA() != null && exchangeNumberDto.getMsisdnB() == null
				&& exchangeNumberDto.getDateA() != null && exchangeNumberDto.getDateB() != null) {
			response = this.service.getExchangeNumbers(exchangeNumberDto.getMsisdnA(), exchangeNumberDto.getDateA(),
					exchangeNumberDto.getDateB());
		} else if (exchangeNumberDto.getMsisdnA() != null && exchangeNumberDto.getMsisdnB() == null
				&& exchangeNumberDto.getDateA() == null && exchangeNumberDto.getDateB() == null) {
			response = this.service.getExchangeNumbers(exchangeNumberDto.getMsisdnA());
		} else {
			return new ResponseEntity<>("El criterio de busqeuda no esta disponible", HttpStatus.BAD_REQUEST);
		}

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New account.
	 *
	 * @param exchangeNumberLog the exchange number log
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Inserts new EXCHANGE_NUMBER_LOG registry to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "EXCHANGE_NUMBER_LOG created successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newAccount(
			@ApiParam(name = "ExchangeNumberLog", required = true, value = "ExchangeNumberLog object") @Valid @RequestBody ExchangeNumberLog exchangeNumberLog)
			throws BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_EXCHANGE_NUMBER_LOG);
		exchangeNumberLog.setExecutionDate(new Date());
		this.service.saveOrUpdate(exchangeNumberLog);
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
