
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InvoiceDetailInfo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InvoiceDetailInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InvoiceDetailId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="InvoiceId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BalanceAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="LateFeeAmt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="LastUpdateDate" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InvoiceDetailInfo", propOrder = {
    "invoiceDetailId",
    "invoiceId",
    "invoiceNo",
    "transType",
    "custId",
    "acctId",
    "subId",
    "priIdentify",
    "billCycleId",
    "serviceType",
    "dueDate",
    "invoiceAmt",
    "balanceAmt",
    "lateFeeAmt",
    "invoiceDate",
    "lastUpdateDate",
    "regionId",
    "regionCode",
    "beId",
    "beCode"
})
public class InvoiceDetailInfo {

    @XmlElement(name = "InvoiceDetailId", required = true)
    protected String invoiceDetailId;
    @XmlElement(name = "InvoiceId", required = true)
    protected Object invoiceId;
    @XmlElement(name = "InvoiceNo", required = true)
    protected String invoiceNo;
    @XmlElement(name = "TransType", required = true)
    protected String transType;
    @XmlElement(name = "CustId", required = true)
    protected String custId;
    @XmlElement(name = "AcctId", required = true)
    protected String acctId;
    @XmlElement(name = "SubId")
    protected String subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;
    @XmlElement(name = "BillCycleId")
    protected String billCycleId;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "InvoiceAmt", required = true)
    protected String invoiceAmt;
    @XmlElement(name = "BalanceAmt", required = true)
    protected String balanceAmt;
    @XmlElement(name = "LateFeeAmt")
    protected String lateFeeAmt;
    @XmlElement(name = "InvoiceDate", required = true)
    protected Object invoiceDate;
    @XmlElement(name = "LastUpdateDate", required = true)
    protected Object lastUpdateDate;
    @XmlElement(name = "RegionId", required = true)
    protected Object regionId;
    @XmlElement(name = "RegionCode", required = true)
    protected Object regionCode;
    @XmlElement(name = "BeId", required = true)
    protected Object beId;
    @XmlElement(name = "BeCode", required = true)
    protected Object beCode;

    /**
     * Gets the value of the invoiceDetailId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceDetailId() {
        return invoiceDetailId;
    }

    /**
     * Sets the value of the invoiceDetailId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceDetailId(String value) {
        this.invoiceDetailId = value;
    }

    /**
     * Gets the value of the invoiceId property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getInvoiceId() {
        return invoiceId;
    }

    /**
     * Sets the value of the invoiceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setInvoiceId(Object value) {
        this.invoiceId = value;
    }

    /**
     * Gets the value of the invoiceNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceNo() {
        return invoiceNo;
    }

    /**
     * Sets the value of the invoiceNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceNo(String value) {
        this.invoiceNo = value;
    }

    /**
     * Gets the value of the transType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransType() {
        return transType;
    }

    /**
     * Sets the value of the transType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransType(String value) {
        this.transType = value;
    }

    /**
     * Gets the value of the custId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustId() {
        return custId;
    }

    /**
     * Sets the value of the custId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustId(String value) {
        this.custId = value;
    }

    /**
     * Gets the value of the acctId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcctId() {
        return acctId;
    }

    /**
     * Sets the value of the acctId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcctId(String value) {
        this.acctId = value;
    }

    /**
     * Gets the value of the subId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubId() {
        return subId;
    }

    /**
     * Sets the value of the subId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubId(String value) {
        this.subId = value;
    }

    /**
     * Gets the value of the priIdentify property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPriIdentify() {
        return priIdentify;
    }

    /**
     * Sets the value of the priIdentify property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPriIdentify(String value) {
        this.priIdentify = value;
    }

    /**
     * Gets the value of the billCycleId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCycleId() {
        return billCycleId;
    }

    /**
     * Sets the value of the billCycleId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCycleId(String value) {
        this.billCycleId = value;
    }

    /**
     * Gets the value of the serviceType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceType() {
        return serviceType;
    }

    /**
     * Sets the value of the serviceType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceType(String value) {
        this.serviceType = value;
    }

    /**
     * Gets the value of the dueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDueDate() {
        return dueDate;
    }

    /**
     * Sets the value of the dueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDueDate(String value) {
        this.dueDate = value;
    }

    /**
     * Gets the value of the invoiceAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceAmt() {
        return invoiceAmt;
    }

    /**
     * Sets the value of the invoiceAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceAmt(String value) {
        this.invoiceAmt = value;
    }

    /**
     * Gets the value of the balanceAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceAmt() {
        return balanceAmt;
    }

    /**
     * Sets the value of the balanceAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceAmt(String value) {
        this.balanceAmt = value;
    }

    /**
     * Gets the value of the lateFeeAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLateFeeAmt() {
        return lateFeeAmt;
    }

    /**
     * Sets the value of the lateFeeAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLateFeeAmt(String value) {
        this.lateFeeAmt = value;
    }

    /**
     * Gets the value of the invoiceDate property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getInvoiceDate() {
        return invoiceDate;
    }

    /**
     * Sets the value of the invoiceDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setInvoiceDate(Object value) {
        this.invoiceDate = value;
    }

    /**
     * Gets the value of the lastUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getLastUpdateDate() {
        return lastUpdateDate;
    }

    /**
     * Sets the value of the lastUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setLastUpdateDate(Object value) {
        this.lastUpdateDate = value;
    }

    /**
     * Gets the value of the regionId property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getRegionId() {
        return regionId;
    }

    /**
     * Sets the value of the regionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setRegionId(Object value) {
        this.regionId = value;
    }

    /**
     * Gets the value of the regionCode property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getRegionCode() {
        return regionCode;
    }

    /**
     * Sets the value of the regionCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setRegionCode(Object value) {
        this.regionCode = value;
    }

    /**
     * Gets the value of the beId property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getBeId() {
        return beId;
    }

    /**
     * Sets the value of the beId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setBeId(Object value) {
        this.beId = value;
    }

    /**
     * Gets the value of the beCode property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getBeCode() {
        return beCode;
    }

    /**
     * Sets the value of the beCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setBeCode(Object value) {
        this.beCode = value;
    }

}
