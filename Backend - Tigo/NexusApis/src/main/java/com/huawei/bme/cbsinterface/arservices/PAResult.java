
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PAResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PAResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PADetailID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAResult", propOrder = {
    "paDetailID",
    "agreedPaidDate",
    "agreedPaidAmt"
})
public class PAResult {

    @XmlElement(name = "PADetailID", required = true)
    protected String paDetailID;
    @XmlElement(name = "AgreedPaidDate", required = true)
    protected String agreedPaidDate;
    @XmlElement(name = "AgreedPaidAmt", required = true)
    protected String agreedPaidAmt;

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

}
