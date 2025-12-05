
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
 *         &lt;element name="BillSuppressRequest" type="{http://www.huawei.com/bme/cbsinterface/bbservices}BillSuppressRequest"/>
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
    "billSuppressRequest"
})
@XmlRootElement(name = "BillSuppressRequestMsg")
public class BillSuppressRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "BillSuppressRequest", namespace = "", required = true)
    protected BillSuppressRequest billSuppressRequest;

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
     * Gets the value of the billSuppressRequest property.
     * 
     * @return
     *     possible object is
     *     {@link BillSuppressRequest }
     *     
     */
    public BillSuppressRequest getBillSuppressRequest() {
        return billSuppressRequest;
    }

    /**
     * Sets the value of the billSuppressRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BillSuppressRequest }
     *     
     */
    public void setBillSuppressRequest(BillSuppressRequest value) {
        this.billSuppressRequest = value;
    }

}
