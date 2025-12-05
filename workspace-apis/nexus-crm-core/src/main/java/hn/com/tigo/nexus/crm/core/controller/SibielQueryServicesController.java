package hn.com.tigo.nexus.crm.core.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.com.tigo.nexus.common.exceptions.BusinessLayerException;
import hn.com.tigo.nexus.common.utils.CommonConstants;
import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import hn.com.tigo.nexus.crm.core.dto.ErrorDto;
import hn.com.tigo.nexus.crm.core.model.AccountServiceProduct;
import hn.com.tigo.nexus.crm.core.provider.SibielQueryServices;
import hn.com.tigo.nexus.crm.services.soap.siebel.queryservice.CuentaServicio;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * SibielQueryServicesController.
 *
 * @author Baas
 * @version 1.0.0
 * @see
 * @since 05-06-2024 11:00:03 AM 2024
 */
@RestController
@RequestMapping("/sibiel")
@Api(value = "Sibiel Service microservice", produces = MediaType.APPLICATION_JSON_VALUE, description = "API for Sibiel Service")
public class SibielQueryServicesController {
	
	// Props
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(SibielQueryServicesController.class);
	
	/** Attribute that determine service. */
	@Autowired
	private SibielQueryServices service;

	
	// Endpoint
	/**
	 * List byproduct.
	 *
	 * @param id the id
	 * @return the response entity
	 * @throws BusinessLayerException the business layer exception
	 */
	@GetMapping("/query/service/accounts/customer/{customer}")
	@ApiOperation(produces = MediaType.APPLICATION_JSON_VALUE, httpMethod = CommonConstants.HTTP_METHOD_GET, protocols = CrmCoreConstants.URL, response = AccountServiceProduct.class, value = "Returns all the Account-Product relation by Product", notes = CommonConstants.VALID_JSON)
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Relation Account-Service listed successful"),
			@ApiResponse(code = 302, message = CommonConstants.FOUND),
			@ApiResponse(code = 400, message = CommonConstants.BAD_REQUEST),
			@ApiResponse(code = 404, message = CommonConstants.NOT_FOUND),
			@ApiResponse(code = 500, message = CommonConstants.INTERNAL_SERVER_ERROR) })
	@ApiResponse(code = 200, message = CommonConstants.OK, response = Object.class)
	public ResponseEntity<Object> getAccountsServiceByAccountCustomer(
			@ApiParam(name = "customer", required = true, value = "CUSTOMER") @PathVariable String customer)
			 {
		LOGGER.info("Relation Account-Customer");
		
		List<CuentaServicio> response = null;
		try {
			response = this.service.testSibielQueryService(customer);
		} catch (Exception e) {
			ErrorDto error = new ErrorDto();
			error.setStatus("ERROR");
			error.setDescription(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(error);
		}
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
}
