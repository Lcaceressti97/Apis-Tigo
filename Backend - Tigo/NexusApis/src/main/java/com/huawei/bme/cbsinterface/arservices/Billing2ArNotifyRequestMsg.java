
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RequestHeader" type="{http://www.huawei.com/bme/cbsinterface/cbscommon}RequestHeader"/>
 *         &lt;element name="Billing2ArNotifyRequest" type="{http://www.huawei.com/bme/cbsinterface/arservices}Billing2ArNotifyRequest"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "requestHeader",
    "billing2ArNotifyRequest"
})
@XmlRootElement(name = "Billing2ArNotifyRequestMsg")
public class Billing2ArNotifyRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "Billing2ArNotifyRequest", namespace = "", required = true)
    protected Billing2ArNotifyRequest billing2ArNotifyRequest;

    /**
     * Gets the value of the requestHeader property.
     * 
     * @return
     *     possible object is
     *     {@link RequestHeader }
     *     
     */
    public RequestHeader getRequestHeader() {
        return requestHeader;
    }

    /**
     * Sets the value of the requestHeader property.
     * 
     * @param value
     *     allowed object is
     *     {@link RequestHeader }
     *     
     */
    public void setRequestHeader(RequestHeader value) {
        this.requestHeader = value;
    }

    /**
     * Gets the value of the billing2ArNotifyRequest property.
     * 
     * @return
     *     possible object is
     *     {@link Billing2ArNotifyRequest }
     *     
     */
    public Billing2ArNotifyRequest getBilling2ArNotifyRequest() {
        return billing2ArNotifyRequest;
    }

    /**
     * Sets the value of the billing2ArNotifyRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link Billing2ArNotifyRequest }
     *     
     */
    public void setBilling2ArNotifyRequest(Billing2ArNotifyRequest value) {
        this.billing2ArNotifyRequest = value;
    }

}
