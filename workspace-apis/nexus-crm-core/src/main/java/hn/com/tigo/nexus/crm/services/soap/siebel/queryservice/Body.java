package hn.com.tigo.nexus.crm.services.soap.siebel.queryservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class Body {
	 @XmlElement(name = "ConsultaCuentasServicioResponse", namespace = "http://siebel.com/CustomUI")
	    private QueryServiceAccountsOutput queryServiceAccountsOutput;

	public QueryServiceAccountsOutput getQueryServiceAccountsOutput() {
		return queryServiceAccountsOutput;
	}

	public void setQueryServiceAccountsOutput(QueryServiceAccountsOutput queryServiceAccountsOutput) {
		this.queryServiceAccountsOutput = queryServiceAccountsOutput;
	}

	@Override
	public String toString() {
		return "Body [queryServiceAccountsOutput=" + queryServiceAccountsOutput + "]";
	}

	 
}
