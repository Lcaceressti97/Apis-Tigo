package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.nexus.crm.core.model.DetallePresupuesto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * DetallePresupuestoDto.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-28-2019 11:02:35 AM 2019
 */
@ApiModel(value = "DETALLE_PRESUPUESTO_GLOBAL", description = "DETALLE_PRESUPUESTO_GLOBAL MODEL FROM NEXUS DB")
public class DetallePresupuestoDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine code. */
	@ApiModelProperty(value = "The code detail service", dataType = "Int", allowableValues = "number values available")
	private int code;

	/** Attribute that determine message. */
	@ApiModelProperty(value = "The message detail service", dataType = "String", allowableValues = "string values available")
	private String message;

	/** Attribute that determine list. */
	@ApiModelProperty(value = "The DetallePresupuesto list entity of Global Budget", dataType = "String", allowableValues = "string values available")
	private final List<DetallePresupuesto> list;

	/**
	 * Instantiates a new detalle presupuesto dto.
	 */
	public DetallePresupuestoDto() {
		this.list = new ArrayList<>();
	}

	/**
	 * Gets the code.
	 *
	 * @return the code
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Sets the code.
	 *
	 * @param code the new code
	 */
	public void setCode(int code) {
		this.code = code;
	}

	/**
	 * Gets the message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Sets the message.
	 *
	 * @param message the new message
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * Gets the list.
	 *
	 * @return the list
	 */
	public List<DetallePresupuesto> getList() {
		return list;
	}

}
