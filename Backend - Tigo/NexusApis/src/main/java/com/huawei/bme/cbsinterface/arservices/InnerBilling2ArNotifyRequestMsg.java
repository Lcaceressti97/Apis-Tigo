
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
 *         &lt;element name="InnerBilling2ArNotifyRequest" type="{http://www.huawei.com/bme/cbsinterface/arservices}InnerBilling2ArNotifyRequest"/>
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
    "innerBilling2ArNotifyRequest"
})
@XmlRootElement(name = "InnerBilling2ArNotifyRequestMsg")
public class InnerBilling2ArNotifyRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "InnerBilling2ArNotifyRequest", namespace = "", required = true)
    protected InnerBilling2ArNotifyRequest innerBilling2ArNotifyRequest;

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
     * Gets the value of the innerBilling2ArNotifyRequest property.
     * 
     * @return
     *     possible object is
     *     {@link InnerBilling2ArNotifyRequest }
     *     
     */
    public InnerBilling2ArNotifyRequest getInnerBilling2ArNotifyRequest() {
        return innerBilling2ArNotifyRequest;
    }

    /**
     * Sets the value of the innerBilling2ArNotifyRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link InnerBilling2ArNotifyRequest }
     *     
     */
    public void setInnerBilling2ArNotifyRequest(InnerBilling2ArNotifyRequest value) {
        this.innerBilling2ArNotifyRequest = value;
    }

}
