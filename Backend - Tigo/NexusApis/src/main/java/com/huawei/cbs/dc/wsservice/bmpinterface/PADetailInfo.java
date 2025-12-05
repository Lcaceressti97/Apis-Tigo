
package com.huawei.cbs.dc.wsservice.bmpinterface;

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
 *         &lt;element name="AgreedPaidDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidAmt" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface/common}string19" minOccurs="0"/>
 *         &lt;element name="CurrencyId" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface/common}string19" minOccurs="0"/>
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
    "agreedPaidDate",
    "agreedPaidAmt",
    "currencyId",
    "remark"
})
public class PADetailInfo {

    @XmlElement(name = "AgreedPaidDate", required = true)
    protected String agreedPaidDate;
    @XmlElement(name = "AgreedPaidAmt")
    protected String agreedPaidAmt;
    @XmlElement(name = "CurrencyId")
    protected String currencyId;
    @XmlElement(name = "Remark")
    protected String remark;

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
