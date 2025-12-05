
package com.huawei.bme.cbsinterface.bbservices;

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
 *         &lt;element name="Charge2BillRequest" type="{http://www.huawei.com/bme/cbsinterface/bbservices}Charge2BillRequest"/>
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
    "charge2BillRequest"
})
@XmlRootElement(name = "Charge2BillRequestMsg")
public class Charge2BillRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "Charge2BillRequest", namespace = "", required = true)
    protected Charge2BillRequest charge2BillRequest;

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
     * Gets the value of the charge2BillRequest property.
     * 
     * @return
     *     possible object is
     *     {@link Charge2BillRequest }
     *     
     */
    public Charge2BillRequest getCharge2BillRequest() {
        return charge2BillRequest;
    }

    /**
     * Sets the value of the charge2BillRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link Charge2BillRequest }
     *     
     */
    public void setCharge2BillRequest(Charge2BillRequest value) {
        this.charge2BillRequest = value;
    }

}
