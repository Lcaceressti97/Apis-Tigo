package hn.com.tigo.nexus.crm.core.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import hn.com.tigo.nexus.common.utils.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * The class PresupuestoGlobalHist.
 *
 * @author Rene Orellana : rorellana@hngsystems.com
 * @version 1.0.0
 * @since Nov 8, 2021
 */
@Entity
@ApiModel(value = "PRESUPUESTO_GLOBAL_HIST", description = "PRESUPUESTO_GLOBAL_HIST MODEL FROM NEXUS DB")
@Table(name = "PRESUPUESTO_GLOBAL_HIST")
@JsonIgnoreProperties({ CommonConstants.HIBERNATE_LAZY_INITIALIZER, CommonConstants.HANDLER })
public class PresupuestoGlobalHist implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@ApiModelProperty(value = "ID field for table PRESUPUESTO_GLOBAL_HIST, auto generation enable, not required", dataType = "Int", allowableValues = "numeric values only")
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = CommonConstants.SEQUENCE)
	@SequenceGenerator(name = CommonConstants.SEQUENCE, sequenceName = "NEXUS_PRES_GLOBAL_HIST_SEQ", allocationSize = 1)
	private long id;

	/** Attribute that determine idclient. */
	@ApiModelProperty(value = "Id client field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "IDCLIENTE")
	@NotNull
	private String idcliente;

	/** Attribute that determine ctaService. */
	@ApiModelProperty(value = "Account Service field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CUENTA_SERVICIO")
	@NotNull
	private String cuentaServicio;

	/** Attribute that determine clientName. */
	@ApiModelProperty(value = "Client name field for table PRESUPUESTO_GLOBAL_HIST", dataType = "String", allowableValues = "string values available")
	@Column(name = "NOMBRE_CLIENTE")
	@NotNull
	private String nombreCliente;

	/** Attribute that determine ctaName. */
	@ApiModelProperty(value = "Account name field for table PRESUPUESTO_GLOBAL_HIST", dataType = "String", allowableValues = "string values available")
	@Column(name = "NOMBRE_CUENTA_SERVICIO")
	@NotNull
	private String nombreCuentaServicio;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO")
	private double descuento;

	/** Attribute that determine useDiscount. */
	@ApiModelProperty(value = "Use discount field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO_UTILIZADO")
	private double descuentoUtilizado;

	/** Attribute that determine floatDiscount. */
	@ApiModelProperty(value = "Float discount field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Double", allowableValues = "number values available")
	@Column(name = "DESCUENTO_FLOTANTE")
	private double descuentoFlotante;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Initial date field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_INICIAL")
	private Date vigenciaInicial;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Final date field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "VIGENCIA_FINAL")
	private Date vigenciaFinal;

	/** Attribute that determine newLines. */
	@ApiModelProperty(value = "New lines field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Char", allowableValues = "char values available")
	@Column(name = "LINEAS_NUEVAS")
	private String lineasNuevas;

	/** Attribute that determine transaction. */
	@Column(name = "TRANSACCION")
	@ApiModelProperty(value = "Transaction field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	private String transaccion;

	/** Attribute that determine asset. */
	@ApiModelProperty(value = "Asset field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "EQUIPO")
	private String equipo;

	/** Attribute that determine channel. */
	@ApiModelProperty(value = "Channel field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "CANAL")
	private String canal;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "Double", allowableValues = "strings values only")
	@Column(name = "DESCUENTO_DETALLE")
	private double descuentoDetalle;

	/** Attribute that determine action. */
	@ApiModelProperty(value = "Action field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "String", allowableValues = "strings values only")
	@Column(name = "ACCION")
	@Pattern(regexp = "^(Prefactura|Emision|Devolucion|Anulacion)$", message = "Invalid value, example: Prefactura or Emision or Devolucion or Anulacion")
	private String accion;

	/** Attribute that determine budgetType. */
	@ApiModelProperty(value = "Budget type field for table PRESUPUESTO_GLOBAL_HIST, required", dataType = "Char", allowableValues = "char values only")
	@Column(name = "TIPO_PRESUPUESTO")
	@Pattern(regexp = "^(U|F)$", message = "Invalid value, example: U or F")
	private String tipoPresupuesto;

	/** Attribute that determine date. */
	@ApiModelProperty(value = "Registry date field for table PRESUPUESTO_GLOBAL_HIST", dataType = "Date", allowableValues = "dates values available")
	@Column(name = "FECHA_DETALLE")
	private Date fechaDetalle;

	/**
	 * Instantiates a new.
	 */
	public PresupuestoGlobalHist() {
		this.idcliente = "";
		this.cuentaServicio = "";
		this.nombreCliente = "";
		this.nombreCuentaServicio = "";
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	@JsonProperty("ID")
	public long getID() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param value the new id
	 */
	@JsonProperty("ID")
	public void setID(long value) {
		this.id = value;
	}

	/**
	 * Gets the idcliente.
	 *
	 * @return the idcliente
	 */
	@JsonProperty("IDCLIENTE")
	public String getIdcliente() {
		return idcliente;
	}

	/**
	 * Sets the idcliente.
	 *
	 * @param value the new idcliente
	 */
	@JsonProperty("IDCLIENTE")
	public void setIdcliente(String value) {
		this.idcliente = value;
	}

	/**
	 * Gets the cuenta servicio.
	 *
	 * @return the cuenta servicio
	 */
	@JsonProperty("CUENTA_SERVICIO")
	public String getCuentaServicio() {
		return cuentaServicio;
	}

	/**
	 * Sets the cuenta servicio.
	 *
	 * @param value the new cuenta servicio
	 */
	@JsonProperty("CUENTA_SERVICIO")
	public void setCuentaServicio(String value) {
		this.cuentaServicio = value;
	}

	/**
	 * Gets the nombre cliente.
	 *
	 * @return the nombre cliente
	 */
	@JsonProperty("NOMBRE_CLIENTE")
	public String getNombreCliente() {
		return nombreCliente;
	}

	/**
	 * Sets the nombre cliente.
	 *
	 * @param value the new nombre cliente
	 */
	@JsonProperty("NOMBRE_CLIENTE")
	public void setNombreCliente(String value) {
		this.nombreCliente = value;
	}

	/**
	 * Gets the nombre cuenta servicio.
	 *
	 * @return the nombre cuenta servicio
	 */
	@JsonProperty("NOMBRE_CUENTA_SERVICIO")
	public String getNombreCuentaServicio() {
		return nombreCuentaServicio;
	}

	/**
	 * Sets the nombre cuenta servicio.
	 *
	 * @param value the new nombre cuenta servicio
	 */
	@JsonProperty("NOMBRE_CUENTA_SERVICIO")
	public void setNombreCuentaServicio(String value) {
		this.nombreCuentaServicio = value;
	}

	/**
	 * Gets the descuento.
	 *
	 * @return the descuento
	 */
	@JsonProperty("DESCUENTO")
	public double getDescuento() {
		return descuento;
	}

	/**
	 * Sets the descuento.
	 *
	 * @param value the new descuento
	 */
	@JsonProperty("DESCUENTO")
	public void setDescuento(double value) {
		this.descuento = value;
	}

	/**
	 * Gets the descuento utilizado.
	 *
	 * @return the descuento utilizado
	 */
	@JsonProperty("DESCUENTO_UTILIZADO")
	public double getDescuentoUtilizado() {
		return descuentoUtilizado;
	}

	/**
	 * Sets the descuento utilizado.
	 *
	 * @param value the new descuento utilizado
	 */
	@JsonProperty("DESCUENTO_UTILIZADO")
	public void setDescuentoUtilizado(double value) {
		this.descuentoUtilizado = value;
	}

	/**
	 * Gets the descuento flotante.
	 *
	 * @return the descuento flotante
	 */
	@JsonProperty("DESCUENTO_FLOTANTE")
	public double getDescuentoFlotante() {
		return descuentoFlotante;
	}

	/**
	 * Sets the descuento flotante.
	 *
	 * @param value the new descuento flotante
	 */
	@JsonProperty("DESCUENTO_FLOTANTE")
	public void setDescuentoFlotante(double value) {
		this.descuentoFlotante = value;
	}

	/**
	 * Gets the vigencia inicial.
	 *
	 * @return the vigencia inicial
	 */
	@JsonProperty("VIGENCIA_INICIAL")
	public Date getVigenciaInicial() {
		return vigenciaInicial;
	}

	/**
	 * Sets the vigencia inicial.
	 *
	 * @param value the new vigencia inicial
	 */
	@JsonProperty("VIGENCIA_INICIAL")
	public void setVigenciaInicial(Date value) {
		this.vigenciaInicial = value;
	}

	/**
	 * Gets the vigencia final.
	 *
	 * @return the vigencia final
	 */
	@JsonProperty("VIGENCIA_FINAL")
	public Date getVigenciaFinal() {
		return vigenciaFinal;
	}

	/**
	 * Sets the vigencia final.
	 *
	 * @param value the new vigencia final
	 */
	@JsonProperty("VIGENCIA_FINAL")
	public void setVigenciaFinal(Date value) {
		this.vigenciaFinal = value;
	}

	/**
	 * Gets the lineas nuevas.
	 *
	 * @return the lineas nuevas
	 */
	@JsonProperty("LINEAS_NUEVAS")
	public String getLineasNuevas() {
		return lineasNuevas;
	}

	/**
	 * Sets the lineas nuevas.
	 *
	 * @param value the new lineas nuevas
	 */
	@JsonProperty("LINEAS_NUEVAS")
	public void setLineasNuevas(String value) {
		this.lineasNuevas = value;
	}

	/**
	 * Gets the transaccion.
	 *
	 * @return the transaccion
	 */
	@JsonProperty("TRANSACCION")
	public String getTransaccion() {
		return transaccion;
	}

	/**
	 * Sets the transaccion.
	 *
	 * @param value the new transaccion
	 */
	@JsonProperty("TRANSACCION")
	public void setTransaccion(String value) {
		this.transaccion = value;
	}

	/**
	 * Gets the equipo.
	 *
	 * @return the equipo
	 */
	@JsonProperty("EQUIPO")
	public String getEquipo() {
		return equipo;
	}

	/**
	 * Sets the equipo.
	 *
	 * @param value the new equipo
	 */
	@JsonProperty("EQUIPO")
	public void setEquipo(String value) {
		this.equipo = value;
	}

	/**
	 * Gets the canal.
	 *
	 * @return the canal
	 */
	@JsonProperty("CANAL")
	public String getCanal() {
		return canal;
	}

	/**
	 * Sets the canal.
	 *
	 * @param value the new canal
	 */
	@JsonProperty("CANAL")
	public void setCanal(String value) {
		this.canal = value;
	}

	/**
	 * Gets the descuento detalle.
	 *
	 * @return the descuento detalle
	 */
	@JsonProperty("DESCUENTO_DETALLE")
	public double getDescuentoDetalle() {
		return descuentoDetalle;
	}

	/**
	 * Sets the descuento detalle.
	 *
	 * @param value the new descuento detalle
	 */
	@JsonProperty("DESCUENTO_DETALLE")
	public void setDescuentoDetalle(double value) {
		this.descuentoDetalle = value;
	}

	/**
	 * Gets the accion.
	 *
	 * @return the accion
	 */
	@JsonProperty("ACCION")
	public String getAccion() {
		return accion;
	}

	/**
	 * Sets the accion.
	 *
	 * @param value the new accion
	 */
	@JsonProperty("ACCION")
	public void setAccion(String value) {
		this.accion = value;
	}

	/**
	 * Gets the tipo presupuesto.
	 *
	 * @return the tipo presupuesto
	 */
	@JsonProperty("TIPO_PRESUPUESTO")
	public String getTipoPresupuesto() {
		return tipoPresupuesto;
	}

	/**
	 * Sets the tipo presupuesto.
	 *
	 * @param value the new tipo presupuesto
	 */
	@JsonProperty("TIPO_PRESUPUESTO")
	public void setTipoPresupuesto(String value) {
		this.tipoPresupuesto = value;
	}

	/**
	 * Gets the fecha detalle.
	 *
	 * @return the fecha detalle
	 */
	@JsonProperty("FECHA_DETALLE")
	public Date getFechaDetalle() {
		return fechaDetalle;
	}

	/**
	 * Sets the fecha detalle.
	 *
	 * @param value the new fecha detalle
	 */
	@JsonProperty("FECHA_DETALLE")
	public void setFechaDetalle(Date value) {
		this.fechaDetalle = value;
	}
}
