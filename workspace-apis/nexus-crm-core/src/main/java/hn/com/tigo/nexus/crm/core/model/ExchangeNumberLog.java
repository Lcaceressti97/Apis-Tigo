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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ExchangeNumberLog.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 06-08-2020 10:37:47 AM 2020
 */
@Entity
@ApiModel(value = "EXCHANGE_NUMBER_LOG", description = "EXCHANGE_NUMBER_LOG MODEL FROM NEXUS DB")
@Table(name = "EXCHANGE_NUMBER_LOG")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class ExchangeNumberLog implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idLog. */
	@ApiModelProperty(value = "ID field for table EXCHANGE_NUMBER_LOG, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID_LOG")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "EXCHANGE_NUMBER_LOG_SEQ", allocationSize = 1)
	private long idLog;

	/** Attribute that determine transactionId. */
	@ApiModelProperty(value = "TRANSACTION_ID field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "TRANSACTION_ID")
	@NotNull
	private String transactionId;

	/** Attribute that determine msisdnA. */
	@ApiModelProperty(value = "MSISDN_A field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "MSISDN_A")
	@NotNull
	private String msisdnA;

	/** Attribute that determine clientA. */
	@ApiModelProperty(value = "CLIENT_A field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "CLIENT_A")
	@NotNull
	private String clientA;

	/** Attribute that determine cfA. */
	@ApiModelProperty(value = "CF_A field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "CF_A")
	private String cfA;

	/** Attribute that determine msisdnB. */
	@ApiModelProperty(value = "MSISDN_B field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "MSISDN_B")
	@NotNull
	private String msisdnB;

	/** Attribute that determine clientB. */
	@ApiModelProperty(value = "CLIENT_b field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "CLIENT_B")
	@NotNull
	private String clientB;

	/** Attribute that determine cfB. */
	@ApiModelProperty(value = "CF_B field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "CF_B")
	@NotNull
	private String cfB;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "USER_EXCHANGE field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "USER_EXCHANGE")
	@NotNull
	private String user;

	/** Attribute that determine executionDate. */
	@ApiModelProperty(value = "EXECUTION_DATE field for table EXCHANGE_NUMBER_LOG, required", dataType = "Date", allowableValues = "date values only")
	@Column(name = "EXECUTION_DATE")
	private Date executionDate;

	/** Attribute that determine result. */
	@ApiModelProperty(value = "RESUT field for table EXCHANGE_NUMBER_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "RESUT")
	@NotNull
	private String result;

	/**
	 * Instantiates a new exchange number log.
	 */
	public ExchangeNumberLog() {
		this.result = "";
		this.user = "";
		this.cfB = "";
		this.clientB = "";
		this.msisdnB = "";
		this.clientA = "";
		this.msisdnA = "";
		this.transactionId = "";
	}

	/**
	 * Gets the id log.
	 *
	 * @return the id log
	 */
	public long getIdLog() {
		return idLog;
	}

	/**
	 * Sets the id log.
	 *
	 * @param idLog the new id log
	 */
	public void setIdLog(long idLog) {
		this.idLog = idLog;
	}

	/**
	 * Gets the transaction id.
	 *
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return transactionId;
	}

	/**
	 * Sets the transaction id.
	 *
	 * @param transactionId the new transaction id
	 */
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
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
	 * Gets the client A.
	 *
	 * @return the client A
	 */
	public String getClientA() {
		return clientA;
	}

	/**
	 * Sets the client A.
	 *
	 * @param clientA the new client A
	 */
	public void setClientA(String clientA) {
		this.clientA = clientA;
	}

	/**
	 * Gets the cf A.
	 *
	 * @return the cf A
	 */
	public String getCfA() {
		return cfA;
	}

	/**
	 * Sets the cf A.
	 *
	 * @param cfA the new cf A
	 */
	public void setCfA(String cfA) {
		this.cfA = cfA;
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
	 * Gets the client B.
	 *
	 * @return the client B
	 */
	public String getClientB() {
		return clientB;
	}

	/**
	 * Sets the client B.
	 *
	 * @param clientB the new client B
	 */
	public void setClientB(String clientB) {
		this.clientB = clientB;
	}

	/**
	 * Gets the cf B.
	 *
	 * @return the cf B
	 */
	public String getCfB() {
		return cfB;
	}

	/**
	 * Sets the cf B.
	 *
	 * @param cfB the new cf B
	 */
	public void setCfB(String cfB) {
		this.cfB = cfB;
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
	 * Gets the execution date.
	 *
	 * @return the execution date
	 */
	public Date getExecutionDate() {
		return executionDate;
	}

	/**
	 * Sets the execution date.
	 *
	 * @param executionDate the new execution date
	 */
	public void setExecutionDate(Date executionDate) {
		this.executionDate = executionDate;
	}

	/**
	 * Gets the result.
	 *
	 * @return the result
	 */
	public String getResult() {
		return result;
	}

	/**
	 * Sets the result.
	 *
	 * @param result the new result
	 */
	public void setResult(String result) {
		this.result = result;
	}

}
