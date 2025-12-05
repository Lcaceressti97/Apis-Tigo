
package hn.com.tigo.processemail.dto;

/**
 *
 * @author Maria Fernanda
 */
public class ReportCycleDetailDTO extends DTO{
        private String primaryIdentity;
        private String name;
        private String billMedium;
        private String email;
        private String selected;
        private String statusEmail;
        private String errorEmail;
        private String cycle;
        private String fileNameDta;
        private String ruta;
        private String company;
        private String info;
        
		public String getCycle() {
			return cycle;
		}
		public void setCycle(String cycle) {
			this.cycle = cycle;
		}
		public String getPrimaryIdentity() {
			return primaryIdentity;
		}
		public void setPrimaryIdentity(String primaryIdentity) {
			this.primaryIdentity = primaryIdentity;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getBillMedium() {
			return billMedium;
		}
		public void setBillMedium(String billMedium) {
			this.billMedium = billMedium;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getSelected() {
			return selected;
		}
		public void setSelected(String selected) {
			this.selected = selected;
		}
		public String getStatusEmail() {
			return statusEmail;
		}
		public void setStatusEmail(String statusEmail) {
			this.statusEmail = statusEmail;
		}
		public String getErrorEmail() {
			return errorEmail;
		}
		public void setErrorEmail(String errorEmail) {
			this.errorEmail = errorEmail;
		}
		public final String getFileNameDta() {
			return fileNameDta;
		}
		public final void setFileNameDta(String fileNameDta) {
			this.fileNameDta = fileNameDta;
		}
		public final String getRuta() {
			return ruta;
		}
		public final void setRuta(String ruta) {
			this.ruta = ruta;
		}
		public final String getCompany() {
			return company;
		}
		public final void setCompany(String company) {
			this.company = company;
		}
		public final String getInfo() {
			return info;
		}
		public final void setInfo(String info) {
			this.info = info;
		}
}
