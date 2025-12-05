package hn.tigo.com.ecofactura.dto;

public class LogEcofacturaNewDTO extends DTO {

	private String billingAccount;

	private String typeNotification;

	private String loginName;

	private String name;

	private String clientAccount;

	private String mediaTypeNew;

	private String email;

	private String contact;

	private String billAcctFather;

	private String groupType;

	public void setBillingAccount(String billingAccount) {
		this.billingAccount = billingAccount;
	}

	public String getBillingAccount() {
		return this.billingAccount;
	}

	public String getTypeNotification() {
		return typeNotification;
	}

	public void setTypeNotification(String typeNotification) {
		this.typeNotification = typeNotification;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getLoginName() {
		return this.loginName;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setClientAccount(String clientAccount) {
		this.clientAccount = clientAccount;
	}

	public String getClientAccount() {
		return this.clientAccount;
	}

	public void setMediaTypeNew(String mediaTypeNew) {
		this.mediaTypeNew = mediaTypeNew;
	}

	public String getMediaTypeNew() {
		return this.mediaTypeNew;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmail() {
		return this.email;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getContact() {
		return this.contact;
	}

	public void setBillAcctFather(String billAcctFather) {
		this.billAcctFather = billAcctFather;
	}

	public String getBillAcctFather() {
		return this.billAcctFather;
	}

	public void setGroupType(String groupType) {
		this.groupType = groupType;
	}

	public String getGroupType() {
		return this.groupType;
	}
}
