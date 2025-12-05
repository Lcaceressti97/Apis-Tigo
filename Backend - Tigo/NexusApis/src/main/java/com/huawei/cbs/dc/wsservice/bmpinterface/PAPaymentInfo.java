
package com.huawei.cbs.dc.wsservice.bmpinterface;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PAPaymentInfo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PAPaymentInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="PANo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PaymentDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PaymentAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IsPaymentReversal" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ReversalDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAPaymentInfo", propOrder = {

})
public class PAPaymentInfo {

    @XmlElement(name = "PANo", required = true)
    protected String paNo;
    @XmlElement(name = "PaymentDate", required = true)
    protected String paymentDate;
    @XmlElement(name = "PaymentAmt")
    protected long paymentAmt;
    @XmlElement(name = "IsPaymentReversal", required = true)
    protected String isPaymentReversal;
    @XmlElement(name = "ReversalDate", required = true)
    protected String reversalDate;

    /**
     * Gets the value of the paNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPANo() {
        return paNo;
    }

    /**
     * Sets the value of the paNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPANo(String value) {
        this.paNo = value;
    }

    /**
     * Gets the value of the paymentDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentDate() {
        return paymentDate;
    }

    /**
     * Sets the value of the paymentDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentDate(String value) {
        this.paymentDate = value;
    }

    /**
     * Gets the value of the paymentAmt property.
     * 
     */
    public long getPaymentAmt() {
        return paymentAmt;
    }

    /**
     * Sets the value of the paymentAmt property.
     * 
     */
    public void setPaymentAmt(long value) {
        this.paymentAmt = value;
    }

    /**
     * Gets the value of the isPaymentReversal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIsPaymentReversal() {
        return isPaymentReversal;
    }

    /**
     * Sets the value of the isPaymentReversal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIsPaymentReversal(String value) {
        this.isPaymentReversal = value;
    }

    /**
     * Gets the value of the reversalDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReversalDate() {
        return reversalDate;
    }

    /**
     * Sets the value of the reversalDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReversalDate(String value) {
        this.reversalDate = value;
    }

}
