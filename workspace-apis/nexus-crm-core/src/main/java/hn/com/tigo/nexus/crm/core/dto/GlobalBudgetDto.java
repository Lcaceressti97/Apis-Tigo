package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * GlobalBudgetDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 03:35:30 PM 2019
 */
@ApiModel(value = "PRESUPUESTO_GLOBAL", description = "PRESUPUESTO_GLOBAL MODEL FROM NEXUS DB")
public class GlobalBudgetDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine code. */
	@ApiModelProperty(value = "The code detail service", dataType = "Int", allowableValues = "number values available")
	private int code;

	/** Attribute that determine message. */
	@ApiModelProperty(value = "The message detail service", dataType = "String", allowableValues = "string values available")
	private String message;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "The current balance of Global Budget", dataType = "Double", allowableValues = "number values available")
	private double balance;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Initial date field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_INICIAL")
	@NotNull
	private Date initialDate;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Final date field for table PRESUPUESTO_GLOBAL", dataType = "String", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_FINAL")
	@NotNull
	private Date finalDate;

	/** Attribute that determine newLines. */
	@ApiModelProperty(value = "New lines field for table PRESUPUESTO_GLOBAL", dataType = "Char", allowableValues = "char values available")
	@Column(name = "LINEAS_NUEVAS")
	@NotNull
	private String newLines;

	/**
	 * Instantiates a new global budget dto.
	 */
	public GlobalBudgetDto() {
		this.initialDate = new Date();
		this.finalDate = new Date();
		this.newLines = "";
	}

	/**
	 * Gets the balance.
	 *
	 * @return the balance
	 */
	public double getBalance() {
		return balance;
	}

	/**
	 * Sets the balance.
	 *
	 * @param balance the new balance
	 */
	public void setBalance(double balance) {
		this.balance = balance;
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
	 * Gets the code.
	 *
	 * @return the code
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Sets the code.
	 *
	 * @param code the new code
	 */
	public void setCode(int code) {
		this.code = code;
	}

	/**
	 * Gets the message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Sets the message.
	 *
	 * @param message the new message
	 */
	public void setMessage(String message) {
		this.message = message;
	}

}
