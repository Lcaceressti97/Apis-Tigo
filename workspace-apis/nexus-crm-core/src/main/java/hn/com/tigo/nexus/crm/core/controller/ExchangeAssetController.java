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
import hn.com.tigo.nexus.crm.core.model.ExchangeAssetLog;
import hn.com.tigo.nexus.crm.core.service.ExchangeAssetService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * ExchangeAssetController.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 03-31-2020 01:44:58 PM 2020
 */
@RestController
@RequestMapping("/exchange/asset")
@Api(value = "Exchange Asset microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for Exchange Asset Service")
public class ExchangeAssetController {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(ExchangeAssetController.class);

	/** Attribute that determine service. */
	@Autowired
	private ExchangeAssetService service;

	/**
	 * List.
	 *
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.LIST)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = ExchangeAssetLog.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Retrieves all EXCHANGE_ASSET_LOG from NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Retrieve EXCHANGE_ASSET_LOG successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = ExchangeAssetLog.class)
	public ResponseEntity<List<ExchangeAssetLog>> list() throws BusinessLayerException {
		LOGGER.info("List all EXCHANGE_ASSET_LOG");
		final List<ExchangeAssetLog> response = this.service.listAll();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	/**
	 * New account.
	 *
	 * @param exchangeAssetLog the exchange asset log
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@PostMapping(CommonConstants.NEW)
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, protocols = CrmCoreConstants.URL, response = GeneralResponse.class, httpMethod = CommonConstants.HTTP_METHOD_POST, value = "Inserts new EXCHANGE_ASSET_LOG registry to NEXUS System", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "EXCHANGE_ASSET_LOG created successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = GeneralResponse.class)
	public ResponseEntity<GeneralResponse> newAccount(
			@ApiParam(name = "EXCHANGE_ASSET_LOG", required = true, value = "EXCHANGE_ASSET_LOG object") @Valid @RequestBody ExchangeAssetLog exchangeAssetLog)
			throws BusinessLayerException {
		LOGGER.info(CrmCoreConstants.ADD_EXCHANGE_ASSET_LOG);
		exchangeAssetLog.setExecutionDate(new Date());
		this.service.saveOrUpdate(exchangeAssetLog);
		final GeneralResponse response = NexusUtils.buildGeneralResponse(200, CommonConstants.OPERATION_SUCCESSFUL);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
