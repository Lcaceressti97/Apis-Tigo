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
 * ContratoMarco.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 10:07:16 AM 2019
 */
@Entity
@ApiModel(value = "CONTRATOMARCO", description = "CONTRATOMARCO MODEL FROM NEXUS DB")
@Table(name = "CONTRATOMARCO")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class ContratoMarco implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table CONTRATOMARCO, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only", example = "{\"code\":1}")
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "CONTRATOMARCO_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine idClient. */
	@ApiModelProperty(value = "ID CLIENT of CONTRATOMARCO", dataType = "String", allowableValues = "string values available")
	@Column(name = "IDCLIENTE")
	@NotNull
	private String idClient;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Initial date of CONTRATOMARCO", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHAINICIOCONTRATO")
	@NotNull
	private Date initialDate;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Final Date of CONTRATOMARCO", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHAFINCONTRATO")
	@NotNull
	private Date finalDate;

	/** Attribute that determine months. */
	@ApiModelProperty(value = "Months of CONTRATOMARCO", dataType = "Int", allowableValues = "number values available")
	@Column(name = "MESESPERMANENCIA")
	@NotNull
	private int months;

	/** Attribute that determine obs. */
	@ApiModelProperty(value = "Observations of CONTRATOMARCO", dataType = "String", allowableValues = "string values available")
	@Column(name = "OBSERVACIONES")
	@NotNull
	private String obs;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "USER of CONTRATOMARCO", dataType = "String", allowableValues = "string values available")
	@Column(name = "USUARIO")
	@NotNull
	private String user;

	/** Attribute that determine date. */
	@ApiModelProperty(value = "Register Date of CONTRATOMARCO", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHAREGISTRO")
	private Date date;

	/**
	 * Instantiates a new contrato marco.
	 */
	public ContratoMarco() {
		this.user = "";
		this.obs = "";
		this.months = 0;
		this.finalDate = new Date();
		this.initialDate = new Date();
		this.idClient = "";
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
	 * Gets the id client.
	 *
	 * @return the id client
	 */
	public String getIdClient() {
		return idClient;
	}

	/**
	 * Sets the id client.
	 *
	 * @param idClient the new id client
	 */
	public void setIdClient(String idClient) {
		this.idClient = idClient;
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
	 * Gets the months.
	 *
	 * @return the months
	 */
	public int getMonths() {
		return months;
	}

	/**
	 * Sets the months.
	 *
	 * @param months the new months
	 */
	public void setMonths(int months) {
		this.months = months;
	}

	/**
	 * Gets the obs.
	 *
	 * @return the obs
	 */
	public String getObs() {
		return obs;
	}

	/**
	 * Sets the obs.
	 *
	 * @param obs the new obs
	 */
	public void setObs(String obs) {
		this.obs = obs;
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

}
