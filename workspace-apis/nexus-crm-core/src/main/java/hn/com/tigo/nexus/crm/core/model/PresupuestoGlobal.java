package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * PresupuestoGlobal.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 10:20:44 AM 2019
 */
@Entity
@ApiModel(value = "PRESUPUESTO_GLOBAL", description = "PRESUPUESTO_GLOBAL MODEL FROM NEXUS DB")
@Table(name = "PRESUPUESTO_GLOBAL")
@IdClass(PresupuestoCompositeKey.class)
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class PresupuestoGlobal implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Id
	@Column(name = "IDCLIENTE")
	@NotNull
	private String idcliente;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account Service field for table PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CUENTA_SERVICIO")
	@Id
	@NotNull
	private String cuentaServicio;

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
	@NotNull
	private String newLines;

	@ApiModelProperty(value = "typeSubsidy field for table PRESUPUESTO_GLOBAL", dataType = "int", allowableValues = "int values available")
	@Column(name = "TIPO_SUBSIDIO")
	// @NotNull
	private Long typeSubsidy;

	@ApiModelProperty(value = "Comment field for table PRESUPUESTO_GLOBAL", dataType = "Char", allowableValues = "char values available")
	@Column(name = "COMENTARIO")
	// @NotNull
	private String comment;

	/**
	 * Instantiates a new presupuesto global.
	 */
	public PresupuestoGlobal() {
		this.newLines = "";
		this.finalDate = new Date();
		this.initialDate = new Date();
		this.discount = 0;
		this.ctaName = "";
		this.clientName = "";
		this.cuentaServicio = "";
		this.idcliente = "";
		this.comment = "";
		this.typeSubsidy = 0L;
	}

	/**
	 * Gets the idcliente.
	 *
	 * @return the idcliente
	 */
	public String getIdcliente() {
		return idcliente;
	}

	/**
	 * Sets the idcliente.
	 *
	 * @param idcliente the new idcliente
	 */
	public void setIdcliente(String idcliente) {
		this.idcliente = idcliente;
	}

	/**
	 * Gets the cuenta servicio.
	 *
	 * @return the cuenta servicio
	 */
	public String getCuentaServicio() {
		return cuentaServicio;
	}

	/**
	 * Sets the cuenta servicio.
	 *
	 * @param cuentaServicio the new cuenta servicio
	 */
	public void setCuentaServicio(String cuentaServicio) {
		this.cuentaServicio = cuentaServicio;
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
