package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;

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
 * AccountServiceProduct.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 09:48:38 AM 2019
 */
@Entity
@ApiModel(value = "ACCOUNT_SERVICE_PRODUCT", description = "ACCOUNT_SERVICE_PRODUCT MODEL FROM NEXUS DB")
@Table(name = "ACCOUNT_SERVICE_PRODUCT")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class AccountServiceProduct implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table ACCOUNT_SERVICE_PRODUCT, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "ACCOUNT_SERVICE_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine idAccount. */
	@ApiModelProperty(value = "ID_ACCOUNT field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "ID_ACCOUNT")
	@NotNull
	private String idAccount;

	/** Attribute that determine idProduct. */
	@ApiModelProperty(value = "ID_PRODUCT field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "Int", allowableValues = "number values available")
	@Column(name = "ID_PRODUCT")
	@NotNull
	private long idProduct;

	/** Attribute that determine idParam. */
	@ApiModelProperty(value = "ID_PARAM field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "Int", allowableValues = "number values available")
	@Column(name = "ID_PARAM")
	@NotNull
	private long idParam;

	/** Attribute that determine value. */
	@ApiModelProperty(value = "VALUE field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "String", allowableValues = "string values only")
	@Column(name = "VALUE")
	private String value;

	/**
	 * Instantiates a new account service product.
	 */
	public AccountServiceProduct() {
		this.idAccount = "";
		this.idProduct = 0l;
		this.idParam = 0l;
	}

	/**
	 * Gets the id account.
	 *
	 * @return the id account
	 */
	public String getIdAccount() {
		return idAccount;
	}

	/**
	 * Sets the id account.
	 *
	 * @param idAccount the new id account
	 */
	public void setIdAccount(String idAccount) {
		this.idAccount = idAccount;
	}

	/**
	 * Gets the id product.
	 *
	 * @return the id product
	 */
	public long getIdProduct() {
		return idProduct;
	}

	/**
	 * Sets the id product.
	 *
	 * @param idProduct the new id product
	 */
	public void setIdProduct(long idProduct) {
		this.idProduct = idProduct;
	}

	/**
	 * Gets the id param.
	 *
	 * @return the id param
	 */
	public long getIdParam() {
		return idParam;
	}

	/**
	 * Sets the id param.
	 *
	 * @param idParam the new id param
	 */
	public void setIdParam(long idParam) {
		this.idParam = idParam;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Sets the value.
	 *
	 * @param value the new value
	 */
	public void setValue(String value) {
		this.value = value;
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
