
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
 *         &lt;element name="SynDTUserGroupRequest" type="{http://www.huawei.com/bme/cbsinterface/bcservices}SynDTUserGroupRequest"/>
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
    "synDTUserGroupRequest"
})
@XmlRootElement(name = "SynDTUserGroupRequestMsg")
public class SynDTUserGroupRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "SynDTUserGroupRequest", namespace = "", required = true)
    protected SynDTUserGroupRequest synDTUserGroupRequest;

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
     * Gets the value of the synDTUserGroupRequest property.
     * 
     * @return
     *     possible object is
     *     {@link SynDTUserGroupRequest }
     *     
     */
    public SynDTUserGroupRequest getSynDTUserGroupRequest() {
        return synDTUserGroupRequest;
    }

    /**
     * Sets the value of the synDTUserGroupRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link SynDTUserGroupRequest }
     *     
     */
    public void setSynDTUserGroupRequest(SynDTUserGroupRequest value) {
        this.synDTUserGroupRequest = value;
    }

}
