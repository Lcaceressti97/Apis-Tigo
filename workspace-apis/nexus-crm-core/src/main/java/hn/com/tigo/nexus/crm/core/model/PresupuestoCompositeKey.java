package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;

import javax.persistence.Id;

/**
 * PresupuestoCompositeKey.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 11-13-2019 02:47:34 PM 2019
 */
public class PresupuestoCompositeKey implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idcliente. */
	@Id
	private String idcliente;

	/** Attribute that determine cuentaServicio. */
	@Id
	private String cuentaServicio;

}
