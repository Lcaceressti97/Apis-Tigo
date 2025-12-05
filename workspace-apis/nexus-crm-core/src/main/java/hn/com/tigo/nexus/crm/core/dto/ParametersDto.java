package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * ParametersDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-21-2019 03:35:46 PM 2019
 */
@ApiModel(value = "Parameters", description = "Parameters config DTO FROM ACCOUNT_SERVICE_PRODUCT table")
public class ParametersDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idParam. */
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID_PARAM field for table ACCOUNT_SERVICE_PRODUCT", dataType = "Int", allowableValues = "numeric values only")
	@NotNull
	private long idParam;

	/** Attribute that determine name. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Name field for table ACCOUNT_SERVICE_PRODUCT", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String name;

	/** Attribute that determine value. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "VALUE field for table ACCOUNT_SERVICE_PRODUCT", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String value;

	/**
	 * Instantiates a new parameters dto.
	 */
	public ParametersDto() {
		this.idParam = 0l;
		this.name = "";
		this.value = "";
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
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
	}

}
