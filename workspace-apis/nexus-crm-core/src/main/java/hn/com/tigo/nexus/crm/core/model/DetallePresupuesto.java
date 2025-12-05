package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * DetallePresupuesto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 10:50:22 AM 2019
 */
@Entity
@ApiModel(value = "DETALLE_PRESUPUESTO_GLOBAL", description = "DETALLE_PRESUPUESTO_GLOBAL MODEL FROM NEXUS DB")
@Table(name = "DETALLE_PRESUPUESTO_GLOBAL")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class DetallePresupuesto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table DETALLE_PRESUPUESTO_GLOBAL, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "DETALLE_PRESUPUESTO_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine transaction. */
	@Column(name = "TRANSACCION")
	@ApiModelProperty(value = "Transaction field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String transaction;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "IDCLIENTE")
	@NotNull
	private String idclient;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account name field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CUENTA_SERVICIO")
	@NotNull
	private String ctaService;

	/** Attribute that determine asset. */
	@ApiModelProperty(value = "Asset field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "EQUIPO")
	@NotNull
	private String asset;

	/** Attribute that determine channel. */
	@ApiModelProperty(value = "Channel field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CANAL")
	@NotNull
	private String channel;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "Double", allowableValues = "strings values only")
	@Column(name = "DESCUENTO")
	@NotNull
	private double discount;

	/** Attribute that determine action. */
	@ApiModelProperty(value = "Action field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "ACCION")
	@Pattern(regexp = "^(Prefactura|Emision|Devolucion|Anulacion)$", message = "Invalid value, example: Prefactura or Emision or Devolucion or Anulacion")
	private String action;

	/** Attribute that determine budgetType. */
	@ApiModelProperty(value = "Budget type field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "Char", allowableValues = "char values only")
	@Column(name = "TIPO_PRESUPUESTO")
	@Pattern(regexp = "^(U|F)$", message = "Invalid value, example: U or F")
	private String budgetType;

	/** Attribute that determine date. */
	@ApiModelProperty(value = "Registry date field for table DETALLE_PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHA")
	private Date date;

	/**
	 * Instantiates a new detalle presupuesto.
	 */
	public DetallePresupuesto() {
		this.discount = 0;
		this.channel = "";
		this.asset = "";
		this.ctaService = "";
		this.idclient = "";
		this.transaction = "";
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
	 * Gets the date.
	 *
	 * @return the date
	 */
	public Date getDate() {
		return date;
	}

	/**
	 * Sets the date.
	 *
	 * @param date the new date
	 */
	public void setDate(Date date) {
		this.date = date;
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

}
