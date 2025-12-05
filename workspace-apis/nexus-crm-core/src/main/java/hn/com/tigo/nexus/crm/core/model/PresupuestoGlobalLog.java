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
 * PresupuestoGlobalLog.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 11:52:50 AM 2019
 */
@Entity
@ApiModel(value = "PRESUPUESTO_GLOBAL_LOG", description = "PRESUPUESTO_GLOBAL_LOG MODEL FROM NEXUS DB")
@Table(name = "PRESUPUESTO_GLOBAL_LOG")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class PresupuestoGlobalLog implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table PRESUPUESTO_GLOBAL_LOG, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "PRESUPUESTO_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "IDCLIENTE")
	@NotNull
	private String idclient;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account Service field for table PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CUENTA_SERVICIO")
	@NotNull
	private String ctaService;

	/** Attribute that determine clientName. */
	@ApiModelProperty(value = "Client name field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "string values available")
	@Column(name = "NOMBRE_CLIENTE")
	@NotNull
	private String clientName;

	/** Attribute that determine ctaName. */
	@ApiModelProperty(value = "Account name field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "string values available")
	@Column(name = "NOMBRE_CUENTA_SERVICIO")
	@NotNull
	private String ctaName;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount field for table PRESUPUESTO_GLOBAL", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO")
	@NotNull
	private double discount;

	/** Attribute that determine useDiscount. */
	@ApiModelProperty(value = "Use discount field for table PRESUPUESTO_GLOBAL", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO_UTILIZADO")
	private double useDiscount;

	/** Attribute that determine floatDiscount. */
	@ApiModelProperty(value = "Float discount field for table PRESUPUESTO_GLOBAL", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO_FLOTANTE")
	private double floatDiscount;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Initial date field for table PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_INICIAL")
	@NotNull
	private Date initialDate;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Final date field for table PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_FINAL")
	@NotNull
	private Date finalDate;

	/** Attribute that determine newLines. */
	@ApiModelProperty(value = "New lines field for table PRESUPUESTO_GLOBAL", dataType = "Char", allowableValues = "char values available")
	@Column(name = "LINEAS_NUEVAS")
	@Pattern(regexp = "^(S|N)$", message = "Invalid value, example: S or N")
	private String newLines;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "User name field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "string values available")
	@Column(name = "USUARIO")
	@NotNull
	private String user;

	/** Attribute that determine date. */
	@ApiModelProperty(value = "Registry date field for table PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHA")
	private Date date;

	/** Attribute that determine action. */
	@ApiModelProperty(value = "Action field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "string values available")
	@Column(name = "ACCION")
	private String action;

	@ApiModelProperty(value = "typeSubsidy field for table PRESUPUESTO_GLOBAL", dataType = "int", allowableValues = "int values available")
	@Column(name = "TIPO_SUBSIDIO")
	// @NotNull
	private Long typeSubsidy;

	@ApiModelProperty(value = "Comment field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "char values available")
	@Column(name = "COMENTARIO")
	// @NotNull
	private String comment;

	/**
	 * Instantiates a new presupuesto global log.
	 */
	public PresupuestoGlobalLog() {
		this.user = "";
		this.finalDate = new Date();
		this.initialDate = new Date();
		this.discount = 0;
		this.ctaName = "";
		this.clientName = "";
		this.ctaService = "";
		this.idclient = "";
		this.comment = "";
		this.typeSubsidy = 0L;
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
	 * Gets the client name.
	 *
	 * @return the client name
	 */
	public String getClientName() {
		return clientName;
	}

	/**
	 * Sets the client name.
	 *
	 * @param clientName the new client name
	 */
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	/**
	 * Gets the cta name.
	 *
	 * @return the cta name
	 */
	public String getCtaName() {
		return ctaName;
	}

	/**
	 * Sets the cta name.
	 *
	 * @param ctaName the new cta name
	 */
	public void setCtaName(String ctaName) {
		this.ctaName = ctaName;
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
	 * Gets the use discount.
	 *
	 * @return the use discount
	 */
	public double getUseDiscount() {
		return useDiscount;
	}

	/**
	 * Sets the use discount.
	 *
	 * @param useDiscount the new use discount
	 */
	public void setUseDiscount(double useDiscount) {
		this.useDiscount = useDiscount;
	}

	/**
	 * Gets the float discount.
	 *
	 * @return the float discount
	 */
	public double getFloatDiscount() {
		return floatDiscount;
	}

	/**
	 * Sets the float discount.
	 *
	 * @param floatDiscount the new float discount
	 */
	public void setFloatDiscount(double floatDiscount) {
		this.floatDiscount = floatDiscount;
	}

	/**
	 * Gets the initial date.
	 *
	 * @return the initial date
	 */
	public Date getInitialDate() {
		return initialDate;
	}

	/**
	 * Sets the initial date.
	 *
	 * @param initialDate the new initial date
	 */
	public void setInitialDate(Date initialDate) {
		this.initialDate = initialDate;
	}

	/**
	 * Gets the final date.
	 *
	 * @return the final date
	 */
	public Date getFinalDate() {
		return finalDate;
	}

	/**
	 * Sets the final date.
	 *
	 * @param finalDate the new final date
	 */
	public void setFinalDate(Date finalDate) {
		this.finalDate = finalDate;
	}

	/**
	 * Gets the new lines.
	 *
	 * @return the new lines
	 */
	public String getNewLines() {
		return newLines;
	}

	/**
	 * Sets the new lines.
	 *
	 * @param newLines the new new lines
	 */
	public void setNewLines(String newLines) {
		this.newLines = newLines;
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

	public Long getTypeSubsidy() {
		return typeSubsidy;
	}

	public void setTypeSubsidy(Long typeSubsidy) {
		this.typeSubsidy = typeSubsidy;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

}
