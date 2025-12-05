package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ParametrosPlantillaDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-14-2019 04:11:42 PM 2019
 */
@ApiModel(value = "PARAMETROS_PLANTILLA", description = "PARAMETROS_PLANTILLA MODEL FROM DB")
public class ParametrosPlantillaDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID field for table PARAMETROS_PLANTILLA", dataType = "Int", allowableValues = "numeric values only")
	private long id;

	/** Attribute that determine paramProductId. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "id product field for table PARAMETROS_PLANTILLA", dataType = "Int", allowableValues = "numeric values available")
	@NotNull
	private long paramProductId;

	/** Attribute that determine name param. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "name field for table PARAMETROS_PLANTILLA", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String paramName;

	/** Attribute that determine Type. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "type field for table PARAMETROS_PLANTILLA", dataType = "String", allowableValues = "string values available")
	@NotNull
	private long paramType;

	/** Attribute that determine Type Values. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "type value field for table PARAMETROS_PLANTILLA", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String paramTypeValues;

	/** Attribute that determine user. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "User that trigger the transaction", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String user;

	/**
	 * Instantiates a new parametros plantilla dto.
	 */
	public ParametrosPlantillaDto() {
		this.paramProductId = 0l;
		this.paramName = "";
		this.paramType = 0l;
		this.paramTypeValues = "";
		this.user = "";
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
	 * Gets the param product id.
	 *
	 * @return the param product id
	 */
	public long getParamProductId() {
		return paramProductId;
	}

	/**
	 * Sets the param product id.
	 *
	 * @param paramProductId the new param product id
	 */
	public void setParamProductId(long paramProductId) {
		this.paramProductId = paramProductId;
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
	public long getParamType() {
		return paramType;
	}

	/**
	 * Sets the param type.
	 *
	 * @param paramType the new param type
	 */
	public void setParamType(long paramType) {
		this.paramType = paramType;
	}

	/**
	 * Gets the param type values.
	 *
	 * @return the param type values
	 */
	public String getParamTypeValues() {
		return paramTypeValues;
	}

	/**
	 * Sets the param type values.
	 *
	 * @param paramTypeValues the new param type values
	 */
	public void setParamTypeValues(String paramTypeValues) {
		this.paramTypeValues = paramTypeValues;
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

}
