
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for WriteOffRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="WriteOffRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "WriteOffRequest", propOrder = {
    "custId",
    "acctId",
    "subId",
    "priIdentify"
})
public class WriteOffRequest {

    @XmlElement(name = "CustId")
    protected long custId;
    @XmlElement(name = "AcctId")
    protected long acctId;
    @XmlElement(name = "SubId")
    protected Long subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;

    /**
     * Gets the value of the custId property.
     * 
     */
    public long getCustId() {
        return custId;
    }

    /**
     * Sets the value of the custId property.
     * 
     */
    public void setCustId(long value) {
        this.custId = value;
    }

    /**
     * Gets the value of the acctId property.
     * 
     */
    public long getAcctId() {
        return acctId;
    }

    /**
     * Sets the value of the acctId property.
     * 
     */
    public void setAcctId(long value) {
        this.acctId = value;
    }

    /**
     * Gets the value of the subId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSubId() {
        return subId;
    }

    /**
     * Sets the value of the subId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSubId(Long value) {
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

}
