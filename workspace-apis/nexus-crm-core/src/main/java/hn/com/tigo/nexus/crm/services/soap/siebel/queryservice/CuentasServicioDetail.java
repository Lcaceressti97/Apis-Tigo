package hn.com.tigo.nexus.crm.services.soap.siebel.queryservice;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
public class CuentasServicioDetail {
	
	@XmlElement(name = "cuentaServicio")
    protected List<CuentaServicio> cuentaServicio;

	public List<CuentaServicio> getCuentaServicio() {
		return cuentaServicio;
	}

	public void setCuentaServicio(List<CuentaServicio> cuentaServicio) {
		this.cuentaServicio = cuentaServicio;
	}

	@Override
	public String toString() {
		return "CuentasServicioDetail [cuentaServicio=" + cuentaServicio + "]";
	}
	
	
}
