package hn.com.tigo.nexus.crm.services.soap.siebel.queryservice;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "cuentaCliente")
@XmlAccessorType(XmlAccessType.FIELD)
public class CuentaCliente {
	
	 @XmlElement(name = "errorCode")
	    private int errorCode;

	    @XmlElement(name = "errorMessage")
	    private String errorMessage;

	    @XmlElement(name = "integrationId")
	    private String integrationId;

	    @XmlElement(name = "name")
	    private String name;

	    @XmlElement(name = "location")
	    private String location;

	    @XmlElement(name = "id")
	    private String id;

	    @XmlElement(name = "startRowNum")
	    private int startRowNum;

	    @XmlElement(name = "pageSize")
	    private int pageSize;

	    @XmlElement(name = "totalRowNum")
	    private int totalRowNum;

	    @XmlElement(name = "lastPage")
	    private boolean lastPage;

	    @XmlElement(name="cuentasServicioDetail")
	    protected CuentasServicioDetail cuentasServicioDetail;

		public int getErrorCode() {
			return errorCode;
		}

		public void setErrorCode(int errorCode) {
			this.errorCode = errorCode;
		}

		public String getErrorMessage() {
			return errorMessage;
		}

		public void setErrorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
		}

		public String getIntegrationId() {
			return integrationId;
		}

		public void setIntegrationId(String integrationId) {
			this.integrationId = integrationId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}

		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public int getStartRowNum() {
			return startRowNum;
		}

		public void setStartRowNum(int startRowNum) {
			this.startRowNum = startRowNum;
		}

		public int getPageSize() {
			return pageSize;
		}

		public void setPageSize(int pageSize) {
			this.pageSize = pageSize;
		}

		public int getTotalRowNum() {
			return totalRowNum;
		}

		public void setTotalRowNum(int totalRowNum) {
			this.totalRowNum = totalRowNum;
		}

		public boolean isLastPage() {
			return lastPage;
		}

		public void setLastPage(boolean lastPage) {
			this.lastPage = lastPage;
		}

		public CuentasServicioDetail getCuentasServicioDetail() {
			return cuentasServicioDetail;
		}

		public void setCuentasServicioDetail(CuentasServicioDetail cuentasServicioDetail) {
			this.cuentasServicioDetail = cuentasServicioDetail;
		}

		@Override
		public String toString() {
			return "CuentaCliente [errorCode=" + errorCode + ", errorMessage=" + errorMessage + ", integrationId="
					+ integrationId + ", name=" + name + ", location=" + location + ", id=" + id + ", startRowNum="
					+ startRowNum + ", pageSize=" + pageSize + ", totalRowNum=" + totalRowNum + ", lastPage=" + lastPage
					+ ", cuentasServicioDetail=" + cuentasServicioDetail + "]";
		}


	    
	    
}
