/**
 * 
 */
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
 * @author Rene Orelana <mailto:rorellana@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 2019-12-11
 */
@Entity
@ApiModel(value = "BLACK_LIST_MANAGEMENT", description = "BLACK_LIST_MANAGEMENT MODEL FROM NEXUS DB")
@Table(name = "BLACK_LIST_MANAGEMENT")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class BlackListManagement implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID field for table ACCOUNT_SERVICE_PRODUCT, auto generation enable, not required", dataType = "Long", allowableValues = "numeric values only")
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "BLACK_LIST_MANAGEMENT_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine account_services. */
	@ApiModelProperty(value = "ACCOUNT_SERVICES field for table BLACK_LIST_MANAGEMENT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "ACCOUNT_SERVICES")
	private String account_services;

	/** Attribute that determine msisdn. */
	@ApiModelProperty(value = "MSISDN field for table BLACK_LIST_MANAGEMENT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "MSISDN")
	private String msisdn;

	/** Attribute that determine serie. */
	@ApiModelProperty(value = "SERIE field for table BLACK_LIST_MANAGEMENT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "SERIE")
	private String serie;

	/** Attribute that determine account_billing. */
	@ApiModelProperty(value = "ACCOUNT_BILLING field for table BLACK_LIST_MANAGEMENT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "ACCOUNT_BILLING")
	private String account_billing;

	/** Attribute that determine entry_code. */
	@ApiModelProperty(value = "ENTRY_CODE field for table BLACK_LIST_MANAGEMENT, required", dataType = "Int", allowableValues = "string values only")
	@Column(name = "ENTRY_CODE")
	private long entry_code;

	/** Attribute that determine reason_code. */
	@ApiModelProperty(value = "REASON_CODE field for table BLACK_LIST_MANAGEMENT, required", dataType = "Int", allowableValues = "string values only")
	@Column(name = "REASON_CODE")
	private long reason_code;

	/** Attribute that determine username. */
	@ApiModelProperty(value = "USERNAME field for table BLACK_LIST_MANAGEMENT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "USERNAME")
	private String username;

	/** Attribute that determine created. */
	@ApiModelProperty(value = "CREATED field for table BLACK_LIST_MANAGEMENT, required", dataType = "Date", allowableValues = "string values only")
	@Column(name = "CREATED")
	private Date created;

	/** Attribute that determine status. */
	@ApiModelProperty(value = "STATUS field for table BLACK_LIST_MANAGEMENT, required", dataType = "Int", allowableValues = "string values only")
	@Column(name = "STATUS")
	private long status;

	/**
	 * Instantiates a new BlackListManagement.
	 */
	public BlackListManagement() {
		// Define only 1 constructor
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the account_services
	 */
	public String getAccount_services() {
		return account_services;
	}

	/**
	 * @param account_services the account_services to set
	 */
	public void setAccount_services(String account_services) {
		this.account_services = account_services;
	}

	/**
	 * @return the msisdn
	 */
	public String getMsisdn() {
		return msisdn;
	}

	/**
	 * @param msisdn the msisdn to set
	 */
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}

	/**
	 * @return the serie
	 */
	public String getSerie() {
		return serie;
	}

	/**
	 * @param serie the serie to set
	 */
	public void setSerie(String serie) {
		this.serie = serie;
	}

	/**
	 * @return the account_billing
	 */
	public String getAccount_billing() {
		return account_billing;
	}

	/**
	 * @param account_billing the account_billing to set
	 */
	public void setAccount_billing(String account_billing) {
		this.account_billing = account_billing;
	}

	/**
	 * @return the entry_code
	 */
	public long getEntry_code() {
		return entry_code;
	}

	/**
	 * @param entry_code the entry_code to set
	 */
	public void setEntry_code(long entry_code) {
		this.entry_code = entry_code;
	}

	/**
	 * @return the reason_code
	 */
	public long getReason_code() {
		return reason_code;
	}

	/**
	 * @param reason_code the reason_code to set
	 */
	public void setReason_code(long reason_code) {
		this.reason_code = reason_code;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param username the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return the created
	 */
	public Date getCreated() {
		return created;
	}

	/**
	 * @param created the created to set
	 */
	public void setCreated(Date created) {
		this.created = created;
	}

	/**
	 * @return the status
	 */
	public long getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(long status) {
		this.status = status;
	}

}
