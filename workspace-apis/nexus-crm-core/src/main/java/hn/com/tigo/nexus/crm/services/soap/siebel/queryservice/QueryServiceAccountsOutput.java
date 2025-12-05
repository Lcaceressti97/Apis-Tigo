package hn.com.tigo.nexus.crm.services.soap.siebel.queryservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
public class QueryServiceAccountsOutput {
	
    @XmlElement(name = "cuentaCliente")
    private CuentaCliente cuentaCliente;

	public CuentaCliente getCuentaCliente() {
		return cuentaCliente;
	}

	public void setCuentaCliente(CuentaCliente cuentaCliente) {
		this.cuentaCliente = cuentaCliente;
	}

	@Override
	public String toString() {
		return "QueryServiceAccountsOutput [cuentaCliente=" + cuentaCliente + "]";
	}

    
}
