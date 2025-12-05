package hn.com.tigo.tool.annotations.module;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
/**
 * ParametersModel.
 * class that defines the ParametersModel model to manipulate the entity to the database
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 11-20-2019 10:16:06 AM 2019
 */
public class ParametersDTO extends DTO {

	@ApiModelProperty(value = "Attribute that determine idApplication", dataType = "Number", allowableValues = "Number values available", example = "1")
	/** Attribute that determine id. */
	private long idApplication;

	@ApiModelProperty(value = "Attribute that determine name", dataType = "String", allowableValues = "String values available", example = "name")
	/** Attribute that determine name. */
	private String name;

	@ApiModelProperty(value = "Attribute that determine value", dataType = "String", allowableValues = "String values available", example = "value")
	/** Attribute that determine value. */
	private String value;

	@ApiModelProperty(value = "Attribute that determine description", dataType = "String", allowableValues = "String values available", example = "any description")
	/** Attribute that determine description. */
	private String description;

	@ApiModelProperty(value = "Attribute that determine createdDate", dataType = "Date", allowableValues = "Date values available", example = "10/10/10")
	/** Attribute that determine createdDate. */
	private Date createdDate;

	/**
	 * Instantiates a new parameters model.
	 */
	public ParametersDTO() {
	}

	/**
	 * @return the idApplication
	 */
	public final long getIdApplication() {
		return idApplication;
	}

	/**
	 * @param idApplication the idApplication to set
	 */
	public final void setIdApplication(long idApplication) {
		this.idApplication = idApplication;
	}

	/**
	 * @return the name
	 */
	public final String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public final void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the value
	 */
	public final String getValue() {
		return value;
	}

	/**
	 * @param value the value to set
	 */
	public final void setValue(String value) {
		this.value = value;
	}

	/**
	 * @return the description
	 */
	public final String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public final void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the createdDate
	 */
	public final Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public final void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
}
