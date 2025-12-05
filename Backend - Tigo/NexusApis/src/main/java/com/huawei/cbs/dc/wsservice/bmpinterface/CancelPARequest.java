
package com.huawei.cbs.dc.wsservice.bmpinterface;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CancelPARequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CancelPARequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AcctAccessCode" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}AcctAccessCode"/>
 *         &lt;element name="PAId" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface/common}string19"/>
 *         &lt;element name="CancelDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CancelReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CancelPARequest", propOrder = {
    "acctAccessCode",
    "paId",
    "cancelDate",
    "cancelReason"
})
public class CancelPARequest {

    @XmlElement(name = "AcctAccessCode", required = true)
    protected AcctAccessCode acctAccessCode;
    @XmlElement(name = "PAId", required = true)
    protected String paId;
    @XmlElement(name = "CancelDate", required = true)
    protected String cancelDate;
    @XmlElement(name = "CancelReason")
    protected String cancelReason;

    /**
     * Gets the value of the acctAccessCode property.
     * 
     * @return
     *     possible object is
     *     {@link AcctAccessCode }
     *     
     */
    public AcctAccessCode getAcctAccessCode() {
        return acctAccessCode;
    }

    /**
     * Sets the value of the acctAccessCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link AcctAccessCode }
     *     
     */
    public void setAcctAccessCode(AcctAccessCode value) {
        this.acctAccessCode = value;
    }

    /**
     * Gets the value of the paId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAId() {
        return paId;
    }

    /**
     * Sets the value of the paId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAId(String value) {
        this.paId = value;
    }

    /**
     * Gets the value of the cancelDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCancelDate() {
        return cancelDate;
    }

    /**
     * Sets the value of the cancelDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCancelDate(String value) {
        this.cancelDate = value;
    }

    /**
     * Gets the value of the cancelReason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCancelReason() {
        return cancelReason;
    }

    /**
     * Sets the value of the cancelReason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCancelReason(String value) {
        this.cancelReason = value;
    }

}
