package hn.com.tigo.nexus.crm.services.soap.siebel.queryservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
public class CuentaServicio {
    @XmlElement(name = "nombre")
    private String nombre;

    @XmlElement(name = "nombreComercial")
    private String nombreComercial;

    @XmlElement(name = "estado")
    private String estado;

    @XmlElement(name = "tipoCuenta")
    private String tipoCuenta;

    @XmlElement(name = "claseCuenta")
    private String claseCuenta;

    @XmlElement(name = "integrationId")
    private String integrationId;

    @XmlElement(name = "location")
    private String location;

    @XmlElement(name = "IdCuentaServicio")
    private String IdCuentaServicio;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombreComercial() {
		return nombreComercial;
	}

	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getClaseCuenta() {
		return claseCuenta;
	}

	public void setClaseCuenta(String claseCuenta) {
		this.claseCuenta = claseCuenta;
	}

	public String getIntegrationId() {
		return integrationId;
	}

	public void setIntegrationId(String integrationId) {
		this.integrationId = integrationId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getIdCuentaServicio() {
		return IdCuentaServicio;
	}

	public void setIdCuentaServicio(String idCuentaServicio) {
		IdCuentaServicio = idCuentaServicio;
	}

	@Override
	public String toString() {
		return "CuentaServicio [nombre=" + nombre + ", nombreComercial=" + nombreComercial + ", estado=" + estado
				+ ", tipoCuenta=" + tipoCuenta + ", claseCuenta=" + claseCuenta + ", integrationId=" + integrationId
				+ ", location=" + location + ", IdCuentaServicio=" + IdCuentaServicio + "]";
	}
    
    
}
