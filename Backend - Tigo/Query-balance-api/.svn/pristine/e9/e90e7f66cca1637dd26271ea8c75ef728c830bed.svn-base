package hn.com.tigo.balance.api.controller;

import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.newrelic.api.agent.Trace;

import hn.com.tigo.balance.api.modelresponse.ResponseApi;
import hn.com.tigo.balance.api.util.GeneralResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Info;
import io.swagger.annotations.SwaggerDefinition;

@SwaggerDefinition(info = @Info(description = " ## Query Balance project \n\n ### Release : 1.0.0 \n\n  "
		+ "Api responsable de gestionar la consulta de saldo \n\n ", title = "QueryBalance", version = "1.0.0"))
@Api(value = "", tags = "QueryBalance")

@Path("")
public class QueryBalanceController {
	
	@Trace(metricName = "/Query-balance-api/v1/primaryId/{param}", dispatcher = true)
	@GET
	@Path("/v1/primaryId/{primaryId}")
	@Produces(MediaType.APPLICATION_JSON)
	@ApiOperation(produces = "application/json;charset=UTF-8", value = "Api responsable de gestionar la consulta de saldo", tags = "QueryBalance")
	@ApiResponses(value = { 	
			@ApiResponse(code = 200, response = ResponseApi.class, message = "Success Response"),
			@ApiResponse(code = 400, response = GeneralResponse.class, message = "Error Response"),
			@ApiResponse(code = 401, response = GeneralResponse.class, message = "Error Response"),
			@ApiResponse(code = 500, response = GeneralResponse.class, message = "Error Response")})

	public Response queryBalanceController(@ApiParam(value = "Actualizar parámetros, ejemplo: reload=true", required = false, name = "reload") @HeaderParam("reload") String reload,
			@ApiParam(value="Primary Identity", required=true) @PathParam("primaryId")String primaryId) throws Exception {

		QueryBalanceProcess process = new QueryBalanceProcess();
		return process.queryBalanceProcess(reload, primaryId);
	}
}
