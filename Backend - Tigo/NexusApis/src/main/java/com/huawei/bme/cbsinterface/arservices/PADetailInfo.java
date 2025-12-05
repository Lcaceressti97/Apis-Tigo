
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PADetailInfo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PADetailInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PADetailID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PADetailInfo", propOrder = {
    "paDetailID",
    "agreedPaidDate",
    "agreedPaidAmt",
    "paymentMethod",
    "currencyId",
    "invoiceNo",
    "remark"
})
public class PADetailInfo {

    @XmlElement(name = "PADetailID", required = true)
    protected String paDetailID;
    @XmlElement(name = "AgreedPaidDate", required = true)
    protected String agreedPaidDate;
    @XmlElement(name = "AgreedPaidAmt", required = true)
    protected String agreedPaidAmt;
    @XmlElement(name = "PaymentMethod")
    protected String paymentMethod;
    @XmlElement(name = "CurrencyId")
    protected String currencyId;
    @XmlElement(name = "InvoiceNo")
    protected String invoiceNo;
    @XmlElement(name = "Remark")
    protected String remark;

    /**
     * Gets the value of the paDetailID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPADetailID() {
        return paDetailID;
    }

    /**
     * Sets the value of the paDetailID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPADetailID(String value) {
        this.paDetailID = value;
    }

    /**
     * Gets the value of the agreedPaidDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidDate() {
        return agreedPaidDate;
    }

    /**
     * Sets the value of the agreedPaidDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidDate(String value) {
        this.agreedPaidDate = value;
    }

    /**
     * Gets the value of the agreedPaidAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidAmt() {
        return agreedPaidAmt;
    }

    /**
     * Sets the value of the agreedPaidAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidAmt(String value) {
        this.agreedPaidAmt = value;
    }

    /**
     * Gets the value of the paymentMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Sets the value of the paymentMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentMethod(String value) {
        this.paymentMethod = value;
    }

    /**
     * Gets the value of the currencyId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrencyId() {
        return currencyId;
    }

    /**
     * Sets the value of the currencyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrencyId(String value) {
        this.currencyId = value;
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
     * Gets the value of the remark property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the value of the remark property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

}
