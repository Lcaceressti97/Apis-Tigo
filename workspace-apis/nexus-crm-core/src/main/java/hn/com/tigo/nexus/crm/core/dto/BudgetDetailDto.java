package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * BudgetDetailDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-11-2019 02:03:39 PM 2019
 */
@ApiModel(value = "DETALLE_PRESUPUESTO_GLOBAL", description = "DETALLE_PRESUPUESTO_GLOBAL DTO FROM NEXUS DB")
public class BudgetDetailDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String idclient;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account name field for table DETALLE_PRESUPUESTO_GLOBAL, required", dataType = "String", allowableValues = "strings values only")
	@NotNull
	private String ctaService;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Registry date field for table DETALLE_PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	private Date initialDate;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Registry date field for table DETALLE_PRESUPUESTO_GLOBAL", dataType = "Date", allowableValues = "dates values available")
	private Date finalDate;

	/**
	 * Instantiates a new budget detail dto.
	 */
	public BudgetDetailDto() {
		this.idclient = "";
		this.ctaService = "";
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

}
