
package com.huawei.cbs.dc.wsservice.bmpinterface;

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
 *         &lt;element name="InvoiceNotifyRequest" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}InvoiceNotifyRequest"/>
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
    "invoiceNotifyRequest"
})
@XmlRootElement(name = "InvoiceNotifyRequestMsg")
public class InvoiceNotifyRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "InvoiceNotifyRequest", namespace = "", required = true)
    protected InvoiceNotifyRequest invoiceNotifyRequest;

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
     * Gets the value of the invoiceNotifyRequest property.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceNotifyRequest }
     *     
     */
    public InvoiceNotifyRequest getInvoiceNotifyRequest() {
        return invoiceNotifyRequest;
    }

    /**
     * Sets the value of the invoiceNotifyRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceNotifyRequest }
     *     
     */
    public void setInvoiceNotifyRequest(InvoiceNotifyRequest value) {
        this.invoiceNotifyRequest = value;
    }

}
