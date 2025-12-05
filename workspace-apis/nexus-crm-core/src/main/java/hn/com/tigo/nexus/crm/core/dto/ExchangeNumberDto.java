package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ExchangeNumberDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 06-08-2020 10:59:43 AM 2020
 */
@ApiModel(value = "Exchange Number DTO", description = "Exchange Number DTO to get a filter list FROM Exchange_Number_Log")
public class ExchangeNumberDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine code. */
	@ApiModelProperty(value = "MSISDN_A field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@NotNull
	private String msisdnA;

	/** Attribute that determine msisdnB. */
	@ApiModelProperty(value = "MSISDN_B field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	private String msisdnB;

	/** Attribute that determine dateA. */
	@ApiModelProperty(value = "EXECUTION_DATE field for table EXCHANGE_NUMBER_LOG, required", dataType = "Date", allowableValues = "date values only")
	private Date dateA;

	/** Attribute that determine dateB. */
	@ApiModelProperty(value = "EXECUTION_DATE field for table EXCHANGE_NUMBER_LOG, required", dataType = "Date", allowableValues = "date values only")
	private Date dateB;

	/**
	 * Instantiates a new exchange number dto.
	 */
	public ExchangeNumberDto() {
		this.msisdnA = "";
	}

	/**
	 * Gets the msisdn A.
	 *
	 * @return the msisdn A
	 */
	public String getMsisdnA() {
		return msisdnA;
	}

	/**
	 * Sets the msisdn A.
	 *
	 * @param msisdnA the new msisdn A
	 */
	public void setMsisdnA(String msisdnA) {
		this.msisdnA = msisdnA;
	}

	/**
	 * Gets the msisdn B.
	 *
	 * @return the msisdn B
	 */
	public String getMsisdnB() {
		return msisdnB;
	}

	/**
	 * Sets the msisdn B.
	 *
	 * @param msisdnB the new msisdn B
	 */
	public void setMsisdnB(String msisdnB) {
		this.msisdnB = msisdnB;
	}

	/**
	 * Gets the date A.
	 *
	 * @return the date A
	 */
	public Date getDateA() {
		return dateA;
	}

	/**
	 * Sets the date A.
	 *
	 * @param dateA the new date A
	 */
	public void setDateA(Date dateA) {
		this.dateA = dateA;
	}

	/**
	 * Gets the date B.
	 *
	 * @return the date B
	 */
	public Date getDateB() {
		return dateB;
	}

	/**
	 * Sets the date B.
	 *
	 * @param dateB the new date B
	 */
	public void setDateB(Date dateB) {
		this.dateB = dateB;
	}

}
