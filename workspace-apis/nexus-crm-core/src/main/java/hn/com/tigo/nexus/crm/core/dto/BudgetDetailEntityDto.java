package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import hn.com.tigo.nexus.crm.core.constants.CrmCoreConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * BudgetDetailEntityDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-11-2019 02:55:59 PM 2019
 */
@ApiModel(value = "DETALLE_PRESUPUESTO_GLOBAL", description = "DETALLE_PRESUPUESTO_GLOBAL DTO FROM NEXUS DB")
public class BudgetDetailEntityDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table DETALLE_PRESUPUESTO_GLOBAL, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	private long id;

	/** Attribute that determine transaction. */
	@ApiModelProperty(value = "Transaction field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String transaction;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String idclient;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account name field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String ctaService;

	/** Attribute that determine asset. */
	@ApiModelProperty(value = "Asset field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String asset;

	/** Attribute that determine channel. */
	@ApiModelProperty(value = "Channel field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String channel;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "Double", allowableValues = "strings values only")
	@NotNull
	private double discount;

	/** Attribute that determine action. */
	@ApiModelProperty(value = "Action field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Pattern(regexp = "^(Prefactura|Emision|Devolucion|Anulacion)$", message = CrmCoreConstants.ACTION_MESSAGE_VALIDATION)
	private String action;

	/** Attribute that determine budgetType. */
	@ApiModelProperty(value = "Budget type field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "Char", allowableValues = "char values only")
	@Pattern(regexp = "^(U|F)$", message = CrmCoreConstants.BUDGET_MESSAGE_VALIDATION)
	private String budgetType;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "User to register logs, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String user;

	/** Attribute that determine operation. */
	@ApiModelProperty(value = "Operation type SUMA or RESTA, required", dataType = "String", allowableValues = "strings values only")
	@Pattern(regexp = "^(SUMA|RESTA)$", message = CrmCoreConstants.OPERATION_MESSAGE_VALIDATION)
	private String operation;

	/**
	 * Instantiates a new budget detail entity dto.
	 */
	public BudgetDetailEntityDto() {
		this.transaction = "";
		this.idclient = "";
		this.ctaService = "";
		this.asset = "";
		this.channel = "";
		this.discount = 0;
		this.user = "";
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * Gets the transaction.
	 *
	 * @return the transaction
	 */
	public String getTransaction() {
		return transaction;
	}

	/**
	 * Sets the transaction.
	 *
	 * @param transaction the new transaction
	 */
	public void setTransaction(String transaction) {
		this.transaction = transaction;
	}

	/**
	 * Gets the idclient.
	 *
	 * @return the idclient
	 */
	public String getIdclient() {
		return idclient;
	}

	/**
	 * Sets the idclient.
	 *
	 * @param idclient the new idclient
	 */
	public void setIdclient(String idclient) {
		this.idclient = idclient;
	}

	/**
	 * Gets the cta service.
	 *
	 * @return the cta service
	 */
	public String getCtaService() {
		return ctaService;
	}

	/**
	 * Sets the cta service.
	 *
	 * @param ctaService the new cta service
	 */
	public void setCtaService(String ctaService) {
		this.ctaService = ctaService;
	}

	/**
	 * Gets the asset.
	 *
	 * @return the asset
	 */
	public String getAsset() {
		return asset;
	}

	/**
	 * Sets the asset.
	 *
	 * @param asset the new asset
	 */
	public void setAsset(String asset) {
		this.asset = asset;
	}

	/**
	 * Gets the channel.
	 *
	 * @return the channel
	 */
	public String getChannel() {
		return channel;
	}

	/**
	 * Sets the channel.
	 *
	 * @param channel the new channel
	 */
	public void setChannel(String channel) {
		this.channel = channel;
	}

	/**
	 * Gets the discount.
	 *
	 * @return the discount
	 */
	public double getDiscount() {
		return discount;
	}

	/**
	 * Sets the discount.
	 *
	 * @param discount the new discount
	 */
	public void setDiscount(double discount) {
		this.discount = discount;
	}

	/**
	 * Gets the action.
	 *
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * Sets the action.
	 *
	 * @param action the new action
	 */
	public void setAction(String action) {
		this.action = action;
	}

	/**
	 * Gets the budget type.
	 *
	 * @return the budget type
	 */
	public String getBudgetType() {
		return budgetType;
	}

	/**
	 * Sets the budget type.
	 *
	 * @param budgetType the new budget type
	 */
	public void setBudgetType(String budgetType) {
		this.budgetType = budgetType;
	}

	/**
	 * Gets the user.
	 *
	 * @return the user
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the user.
	 *
	 * @param user the new user
	 */
	public void setUser(String user) {
		this.user = user;
	}

	/**
	 * Gets the operation.
	 *
	 * @return the operation
	 */
	public String getOperation() {
		return operation;
	}

	/**
	 * Sets the operation.
	 *
	 * @param operation the new operation
	 */
	public void setOperation(String operation) {
		this.operation = operation;
	}

}
