package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;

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
 * PlantillaProductosModel.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see
 * @since 09-30-2019
 */
@Entity
@Table(name = "PARAMETROS_PLANTILLA")
@ApiModel(value = "PARAMETROS_PLANTILLA", description = "PARAMETROS_PLANTILLA MODEL FROM DB")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class ParametrosPlantillaModel implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "PARAMETROS_PLANTILLA_SEQ", allocationSize = 1)
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID field for table PARAMETROS_PLANTILLA", dataType = "Int", allowableValues = "numeric values only")
	private long id;

	/** Attribute that determine paramProductId. */
	@Column(name = "ID_PRODUCT")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "id product field for table PARAMETROS_PLANTILLA", dataType = "Int", allowableValues = "number values available")
	private long paramProductId;

	/** Attribute that determine name param. */
	@Column(name = "NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "name field for table PARAMETROS_PLANTILLA", dataType = "String", allowableValues = "string values available")
	private String paramName;

	/** Attribute that determine Type. */
	@Column(name = "TYPE")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "type field for table PARAMETROS_PLANTILLA", dataType = "Int", allowableValues = "number values available")
	private long paramType;

	/** Attribute that determine Type Values. */
	@Column(name = "TYPE_VALUES")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "type value field for table PARAMETROS_PLANTILLA", dataType = "String", allowableValues = "string values available")
	private String paramTypeValues;

	/**
	 * Instantiates a new ParametrosPlantillaModel.
	 */
	public ParametrosPlantillaModel() {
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

}
