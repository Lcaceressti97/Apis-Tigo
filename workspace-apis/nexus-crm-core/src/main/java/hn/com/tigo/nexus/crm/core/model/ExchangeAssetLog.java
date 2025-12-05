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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ExchangeAssetLog.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 03-31-2020 01:25:12 PM 2020
 */
@Entity
@ApiModel(value = "EXCHANGE_ASSET_LOG", description = "EXCHANGE_ASSET_LOG MODEL FROM NEXUS DB")
@Table(name = "EXCHANGE_ASSET_LOG")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class ExchangeAssetLog implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idLog. */
	@ApiModelProperty(value = "ID field for table EXCHANGE_ASSET_LOG, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID_LOG")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "EXCHANGE_ASSET_LOG_SEQ", allocationSize = 1)
	private long idLog;

	/** Attribute that determine msisdnA. */
	@ApiModelProperty(value = "MSISDN_A field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "MSISDN_A")
	private String msisdnA;

	/** Attribute that determine articleA. */
	@ApiModelProperty(value = "ARTICLE_A field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "ARTICLE_A")
	private String articleA;

	/** Attribute that determine serieA. */
	@ApiModelProperty(value = "SERIE_A field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "SERIE_A")
	private String serieA;

	/** Attribute that determine msisdnB. */
	@ApiModelProperty(value = "MSISDN_B field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "MSISDN_B")
	private String msisdnB;

	/** Attribute that determine articleB. */
	@ApiModelProperty(value = "ARTICLE_B field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "ARTICLE_B")
	private String articleB;

	/** Attribute that determine serieB. */
	@ApiModelProperty(value = "SERIE_B field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "SERIE_B")
	private String serieB;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "USER_EXCHANGE field for table EXCHANGE_ASSET_LOG, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "USER_EXCHANGE")
	private String user;

	/** Attribute that determine executionDate. */
	@ApiModelProperty(value = "EXECUTION_DATE field for table EXCHANGE_ASSET_LOG, required", dataType = "Date", allowableValues = "date values only")
	@Column(name = "EXECUTION_DATE")
	private Date executionDate;

	/**
	 * Instantiates a new exchange asset log.
	 */
	public ExchangeAssetLog() {
		// Define only 1 constructor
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
	 * Gets the article A.
	 *
	 * @return the article A
	 */
	public String getArticleA() {
		return articleA;
	}

	/**
	 * Sets the article A.
	 *
	 * @param articleA the new article A
	 */
	public void setArticleA(String articleA) {
		this.articleA = articleA;
	}

	/**
	 * Gets the serie A.
	 *
	 * @return the serie A
	 */
	public String getSerieA() {
		return serieA;
	}

	/**
	 * Sets the serie A.
	 *
	 * @param serieA the new serie A
	 */
	public void setSerieA(String serieA) {
		this.serieA = serieA;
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
	 * Gets the article B.
	 *
	 * @return the article B
	 */
	public String getArticleB() {
		return articleB;
	}

	/**
	 * Sets the article B.
	 *
	 * @param articleB the new article B
	 */
	public void setArticleB(String articleB) {
		this.articleB = articleB;
	}

	/**
	 * Gets the serie B.
	 *
	 * @return the serie B
	 */
	public String getSerieB() {
		return serieB;
	}

	/**
	 * Sets the serie B.
	 *
	 * @param serieB the new serie B
	 */
	public void setSerieB(String serieB) {
		this.serieB = serieB;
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

}
