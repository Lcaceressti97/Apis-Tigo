
package com.huawei.bme.cbsinterface.bcservices;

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
 *         &lt;element name="ChangeSubStatusRequest" type="{http://www.huawei.com/bme/cbsinterface/bcservices}ChangeSubStatusRequest"/>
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
    "changeSubStatusRequest"
})
@XmlRootElement(name = "ChangeSubStatusRequestMsg")
public class ChangeSubStatusRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "ChangeSubStatusRequest", namespace = "", required = true)
    protected ChangeSubStatusRequest changeSubStatusRequest;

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
     * Gets the value of the changeSubStatusRequest property.
     * 
     * @return
     *     possible object is
     *     {@link ChangeSubStatusRequest }
     *     
     */
    public ChangeSubStatusRequest getChangeSubStatusRequest() {
        return changeSubStatusRequest;
    }

    /**
     * Sets the value of the changeSubStatusRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeSubStatusRequest }
     *     
     */
    public void setChangeSubStatusRequest(ChangeSubStatusRequest value) {
        this.changeSubStatusRequest = value;
    }

}
