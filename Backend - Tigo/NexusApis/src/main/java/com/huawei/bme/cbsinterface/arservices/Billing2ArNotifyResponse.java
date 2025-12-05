
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Billing2ArNotifyResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Billing2ArNotifyResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TrxInvocieFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Billing2ArNotifyResponse", propOrder = {
    "trxInvocieFileName"
})
public class Billing2ArNotifyResponse {

    @XmlElement(name = "TrxInvocieFileName")
    protected String trxInvocieFileName;

    /**
     * Gets the value of the trxInvocieFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxInvocieFileName() {
        return trxInvocieFileName;
    }

    /**
     * Sets the value of the trxInvocieFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxInvocieFileName(String value) {
        this.trxInvocieFileName = value;
    }

}
