package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * AccountView.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-30-2019 10:12:54 AM 2019
 */
@Entity
@ApiModel(value = "NEXUS_VW_ACCOUNT", description = "NEXUS_VW_ACCOUNT MODEL FROM NEXUS DB")
@Table(name = "NEXUS_VW_ACCOUNT")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class AccountView implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field from table NEXUS_VW_ACCOUNT, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	private long id;

	/** Attribute that determine idAccount. */
	@ApiModelProperty(value = "ID_ACCOUNT field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "String values only")
	@Column(name = "ID_ACCOUNT")
	private String idAccount;

	/** Attribute that determine idProduct. */
	@ApiModelProperty(value = "ID_PRODUCT field from table NEXUS_VW_ACCOUNT", dataType = "Int", allowableValues = "numeric values only")
	@Column(name = "ID_PRODUCT")
	private long idProduct;

	/** Attribute that determine productName. */
	@Column(name = "PRODUCT_NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "PRODUCT_NAME field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "string values available")
	private String productName;

	/** Attribute that determine productDescription. */
	@Column(name = "DESCRIPTION")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Description field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "string values available")
	private String productDescription;

	/** Attribute that determine paramId. */
	@Column(name = "ID_PARAM")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "ID_PARAM Parameter field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "number values available")
	private String paramId;

	/** Attribute that determine paramName. */
	@Column(name = "PARAM_NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter name field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "string values available")
	private String paramName;

	/** Attribute that determine paramValue. */
	@Column(name = "PARAM_VALUE")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter value field from table NEXUS_VW_ACCOUNT", dataType = "String", allowableValues = "string values available")
	private String paramValue;

	/**
	 * Instantiates a new account view.
	 */
	public AccountView() {
		// Define only 1 constructor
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
	 * Gets the product name.
	 *
	 * @return the product name
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Sets the product name.
	 *
	 * @param productName the new product name
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * Gets the product description.
	 *
	 * @return the product description
	 */
	public String getProductDescription() {
		return productDescription;
	}

	/**
	 * Sets the product description.
	 *
	 * @param productDescription the new product description
	 */
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	/**
	 * Gets the param id.
	 *
	 * @return the param id
	 */
	public String getParamId() {
		return paramId;
	}

	/**
	 * Sets the param id.
	 *
	 * @param paramId the new param id
	 */
	public void setParamId(String paramId) {
		this.paramId = paramId;
	}

	/**
	 * Gets the param name.
	 *
	 * @return the param name
	 */
	public String getParamName() {
		return paramName;
	}

	/**
	 * Sets the param name.
	 *
	 * @param paramName the new param name
	 */
	public void setParamName(String paramName) {
		this.paramName = paramName;
	}

	/**
	 * Gets the param value.
	 *
	 * @return the param value
	 */
	public String getParamValue() {
		return paramValue;
	}

	/**
	 * Sets the param value.
	 *
	 * @param paramValue the new param value
	 */
	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

}
