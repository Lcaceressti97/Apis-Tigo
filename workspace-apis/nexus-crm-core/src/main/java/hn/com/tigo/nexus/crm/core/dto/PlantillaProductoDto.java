package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * PlantillaProductoDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-14-2019 03:36:49 PM 2019
 */
@ApiModel(value = "PLANTILLA_PRODUCTOS", description = "PLANTILLA_PRODUCTOS MODEL FROM DB")
public class PlantillaProductoDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine productId. */
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID field for table PLANTILLA_PRODUCTOS, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	private long productId;

	/** Attribute that determine NAME. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Name field for table PLANTILLA_PRODUCTOS", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String productName;

	/** Attribute that determine DESCRIPTION. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "description field for table PLANTILLA_PRODUCTOS", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String productDescription;

	/** Attribute that determine user. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "User that trigger the transaction", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String user;

	/**
	 * Instantiates a new plantilla producto dto.
	 */
	public PlantillaProductoDto() {
		this.productName = "";
		this.productDescription = "";
		this.user = "";
	}

	/**
	 * Gets the product id.
	 *
	 * @return the product id
	 */
	public long getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 *
	 * @param productId the new product id
	 */
	public void setProductId(long productId) {
		this.productId = productId;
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
