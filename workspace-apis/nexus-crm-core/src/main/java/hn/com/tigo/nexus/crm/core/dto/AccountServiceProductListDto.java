package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * AccountServiceProductListDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-21-2019 03:50:06 PM 2019
 */
@ApiModel(value = "AccountServiceProductListDto", description = "Account Service Product List Dto FROM NEXUS DB")
public class AccountServiceProductListDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idAccount. */
	@ApiModelProperty(value = "ID_ACCOUNT field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "String", allowableValues = "string values only")
	@NotNull
	private String idAccount;

	/** Attribute that determine idProduct. */
	@ApiModelProperty(value = "ID_PRODUCT field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "Int", allowableValues = "number values available")
	@NotNull
	private long idProduct;

	/** Attribute that determine idParam. */
	@ApiModelProperty(value = "Parameters List from table table ACCOUNT_SERVICE_PRODUCT, required", dataType = "Int", allowableValues = "number values available")
	private final List<ParametersDto> parameters;

	/**
	 * Instantiates a new account service product list dto.
	 */
	public AccountServiceProductListDto() {
		this.idAccount = "";
		this.idProduct = 0l;
		this.parameters = new ArrayList<>();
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
	 * Gets the parameters.
	 *
	 * @return the parameters
	 */
	public List<ParametersDto> getParameters() {
		return parameters;
	}

}
