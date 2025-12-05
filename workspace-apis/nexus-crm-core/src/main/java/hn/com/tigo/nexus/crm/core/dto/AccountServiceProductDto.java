package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * AccountServiceProductDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 09:56:31 AM 2019
 */
@ApiModel(value = "ACCOUNT_SERVICE_PRODUCT", description = "ACCOUNT_SERVICE_PRODUCT MODEL FROM NEXUS DB")
public class AccountServiceProductDto implements Serializable {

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
	@ApiModelProperty(value = "ID_PARAM field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "Int", allowableValues = "number values available")
	private long idParam;

	/** Attribute that determine value. */
	@ApiModelProperty(value = "VALUE field for table ACCOUNT_SERVICE_PRODUCT, required", dataType = "String", allowableValues = "string values only")
	private String value;

	/** Attribute that determine user. */
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "User that trigger the transaction", dataType = "String", allowableValues = "string values available")
	@NotNull
	private String user;

	/**
	 * Instantiates a new account service product dto.
	 */
	public AccountServiceProductDto() {
		this.idAccount = "";
		this.idProduct = 0l;
		this.user = "";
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

}
