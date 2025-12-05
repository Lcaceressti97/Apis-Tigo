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
 * AccountServiceView.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 10:35:56 AM 2019
 */
@Entity
@ApiModel(value = "NEXUS_VW_ACCOUNT_SERVICE", description = "NEXUS_VW_ACCOUNT_SERVICE MODEL FROM NEXUS DB")
@Table(name = "NEXUS_VW_ACCOUNT_SERVICE")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class AccountServiceView implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table NEXUS_VW_ACCOUNT_SERVICE, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	private long id;

	/** Attribute that determine idProduct. */
	@ApiModelProperty(value = "ID_PRODUCT field for table NEXUS_VW_ACCOUNT_SERVICE, required", dataType = "Int", allowableValues = "number values available")
	@Column(name = "ID_PRODUCT")
	private long idProduct;

	/** Attribute that determine productName. */
	@Column(name = "PRODUCT_NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "PRODUCT_NAME field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String productName;

	/** Attribute that determine productDescription. */
	@Column(name = "DESCRIPTION")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Description field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String productDescription;

	/** Attribute that determine paramId. */
	@Column(name = "ID_PARAM")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "ID Parameter field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramId;

	/** Attribute that determine paramName. */
	@Column(name = "PARAM_NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter name field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramName;

	/** Attribute that determine paramType. */
	@Column(name = "PARAM_TYPE")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter type field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramType;

	/** Attribute that determine paramValues. */
	@Column(name = "PARAM_VALUES")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter value field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramValues;

	/**
	 * Instantiates a new account service view.
	 */
	public AccountServiceView() {
		// Define only 1 constructor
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
	 * Gets the param type.
	 *
	 * @return the param type
	 */
	public String getParamType() {
		return paramType;
	}

	/**
	 * Sets the param type.
	 *
	 * @param paramType the new param type
	 */
	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

	/**
	 * Gets the param values.
	 *
	 * @return the param values
	 */
	public String getParamValues() {
		return paramValues;
	}

	/**
	 * Sets the param values.
	 *
	 * @param paramValues the new param values
	 */
	public void setParamValues(String paramValues) {
		this.paramValues = paramValues;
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
