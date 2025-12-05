package hn.com.tigo.nexus.crm.core.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalHist;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * The class PresupuestoGlobalHistDto.
 *
 * @author Rene Orellana : rorellana@hngsystems.com
 * @version 1.0.0
 * @since Nov 9, 2021
 */
@ApiModel(value = "PresupuestoGlobalHistDto", description = "PresupuestoGlobalHistDto MODEL FROM NEXUS DB")
public class PresupuestoGlobalHistDto implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idClient. */
	@ApiModelProperty(value = "The id client", dataType = "String", allowableValues = "string values available")
	private String idClient;

	/** Attribute that determine account. */
	@ApiModelProperty(value = "The account Service", dataType = "String", allowableValues = "string values available")
	private String account;

	/** Attribute that determine user. */
	@ApiModelProperty(value = "The user", dataType = "String", allowableValues = "string values available")
	private String user;

	/** Attribute that determine clientName. */
	@ApiModelProperty(value = "the client", dataType = "String", allowableValues = "string values available")
	private String clientName;

	/** Attribute that determine ctaName. */
	@ApiModelProperty(value = "Account name", dataType = "String", allowableValues = "string values available")
	private String ctaName;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Discount", dataType = "Double", allowableValues = "number values available")
	private double discount;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "Float Discount", dataType = "Double", allowableValues = "number values available")
	private double flodiscount;

	/** Attribute that determine discount. */
	@ApiModelProperty(value = "User Discount", dataType = "Double", allowableValues = "number values available")
	private double useDiscount;

	/** Attribute that determine initialDate. */
	@ApiModelProperty(value = "Initial", dataType = "Date", allowableValues = "dates values available")
	private Date initialDate;

	/** Attribute that determine finalDate. */
	@ApiModelProperty(value = "Final date", dataType = "Date", allowableValues = "dates values available")
	private Date finalDate;

	/** Attribute that determine presupuestoGlobalHist. */
	@ApiModelProperty(value = "The global budget hist list", dataType = "List")
	private List<PresupuestoGlobalHist> presupuestoGlobalHist;

	/**
	 * Instantiates a new presupuesto global hist dto.
	 */
	public PresupuestoGlobalHistDto() {
		// Define only 1 construtor
	}

	/**
	 * Gets the id client.
	 *
	 * @return the idClient
	 */
	public String getIdClient() {
		return idClient;
	}

	/**
	 * Gets the account.
	 *
	 * @return the account
	 */
	public String getAccount() {
		return account;
	}

	/**
	 * Gets the presupuesto global hist.
	 *
	 * @return the presupuestoGlobalHist
	 */
	public List<PresupuestoGlobalHist> getPresupuestoGlobalHist() {
		return presupuestoGlobalHist;
	}

	/**
	 * Sets the id client.
	 *
	 * @param idClient the idClient to set
	 */
	public void setIdClient(String idClient) {
		this.idClient = idClient;
	}

	/**
	 * Sets the account.
	 *
	 * @param account the account to set
	 */
	public void setAccount(String account) {
		this.account = account;
	}

	/**
	 * Sets the presupuesto global hist.
	 *
	 * @param presupuestoGlobalHist the presupuestoGlobalHist to set
	 */
	public void setPresupuestoGlobalHist(List<PresupuestoGlobalHist> presupuestoGlobalHist) {
		this.presupuestoGlobalHist = presupuestoGlobalHist;
	}

	/**
	 * Gets the user.
	 *
	 * @return the user
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the user.
	 *
	 * @param user the user to set
	 */
	public void setUser(String user) {
		this.user = user;
	}

	/**
	 * Gets the client name.
	 *
	 * @return the clientName
	 */
	public String getClientName() {
		return clientName;
	}

	/**
	 * Gets the cta name.
	 *
	 * @return the ctaName
	 */
	public String getCtaName() {
		return ctaName;
	}

	/**
	 * Gets the discount.
	 *
	 * @return the discount
	 */
	public double getDiscount() {
		return discount;
	}

	/**
	 * Gets the initial date.
	 *
	 * @return the initialDate
	 */
	public Date getInitialDate() {
		return initialDate;
	}

	/**
	 * Gets the final date.
	 *
	 * @return the finalDate
	 */
	public Date getFinalDate() {
		return finalDate;
	}

	/**
	 * Sets the client name.
	 *
	 * @param clientName the clientName to set
	 */
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	/**
	 * Sets the cta name.
	 *
	 * @param ctaName the ctaName to set
	 */
	public void setCtaName(String ctaName) {
		this.ctaName = ctaName;
	}

	/**
	 * Sets the discount.
	 *
	 * @param discount the discount to set
	 */
	public void setDiscount(double discount) {
		this.discount = discount;
	}

	/**
	 * Sets the initial date.
	 *
	 * @param initialDate the initialDate to set
	 */
	public void setInitialDate(Date initialDate) {
		this.initialDate = initialDate;
	}

	/**
	 * Sets the final date.
	 *
	 * @param finalDate the finalDate to set
	 */
	public void setFinalDate(Date finalDate) {
		this.finalDate = finalDate;
	}

	/**
	 * Gets the flodiscount.
	 *
	 * @return the flodiscount
	 */
	public double getFlodiscount() {
		return flodiscount;
	}

	/**
	 * Gets the use discount.
	 *
	 * @return the useDiscount
	 */
	public double getUseDiscount() {
		return useDiscount;
	}

	/**
	 * Sets the flodiscount.
	 *
	 * @param flodiscount the flodiscount to set
	 */
	public void setFlodiscount(double flodiscount) {
		this.flodiscount = flodiscount;
	}

	/**
	 * Sets the use discount.
	 *
	 * @param useDiscount the useDiscount to set
	 */
	public void setUseDiscount(double useDiscount) {
		this.useDiscount = useDiscount;
	}

}
