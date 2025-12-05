package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * AccountServiceViewDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 10:52:20 AM 2019
 */
@ApiModel(value = "NEXUS_VW_ACCOUNT_SERVICE", description = "NEXUS_VW_ACCOUNT_SERVICE MODEL FROM NEXUS DB")
public class AccountServiceViewDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idProduct. */
	@ApiModelProperty(value = "ID_PRODUCT field for table NEXUS_VW_ACCOUNT_SERVICE, required", dataType = "Int", allowableValues = "number values available")
	private long idProduct;

	/** Attribute that determine productName. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "PRODUCT_NAME field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String productName;

	/** Attribute that determine productDescription. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Description field for table NEXUS_VW_ACCOUNT_SERVICE", dataType = "String", allowableValues = "string values available")
	private String productDescription;

	/** Attribute that determine parametersList. */
	private final List<ParametersProductList> parametersList;

	/**
	 * Instantiates a new account service view dto.
	 */
	public AccountServiceViewDto() {
		this.parametersList = new ArrayList<>();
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
	 * Gets the parameters list.
	 *
	 * @return the parameters list
	 */
	public List<ParametersProductList> getParametersList() {
		return parametersList;
	}

}
