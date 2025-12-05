package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ParametersProductList.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 10:47:57 AM 2019
 */
@ApiModel(value = "ParametersProductList", description = "ParametersProductList from AccountServiceProductDto")
public class ParametersProductList implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine paramId. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "ID Parameter field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramId;

	/** Attribute that determine paramName. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter name field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramName;

	/** Attribute that determine paramType. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter type field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramType;

	/** Attribute that determine paramValues. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Parameter value field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String paramValues;

	/**
	 * Instantiates a new parameters product list.
	 */
	public ParametersProductList() {
		// Define only 1 constructor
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

}
