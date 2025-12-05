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
/**
 * @author gary.gonzalez
 *
 */
@Entity
@Table(name = "PLANTILLA_PRODUCTOS")
@ApiModel(value = "PLANTILLA_PRODUCTOS", description = "PLANTILLA_PRODUCTOS MODEL FROM DB")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class PlantillaProductsModel implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "PLANTILLA_PRODUCTOS_SEQ", allocationSize = 1)
	@ApiModelProperty(allowEmptyValue = true, required = false, value = "ID field for table PLANTILLA_PRODUCTOS, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	private long productId;

	/** Attribute that determine NAME. */
	@Column(name = "NAME")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "Name field for table PLANTILLA_PRODUCTOS", dataType = "String", allowableValues = "string values available")
	private String productName;

	/** Attribute that determine DESCRIPTION. */
	@Column(name = "DESCRIPTION")
	@ApiModelProperty(allowEmptyValue = false, required = true, value = "description field for table PLANTILLA_PRODUCTOS", dataType = "String", allowableValues = "string values available")
	private String productDescription;

	/**
	 * Instantiates a new PlantillaProductsModel.
	 */
	public PlantillaProductsModel() {
		// Define only 1 constructor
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

}
