
package com.huawei.bme.cbsinterface.bccustomizedservices;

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
 *         &lt;element name="QueryOfferingInfoRequest" type="{http://www.huawei.com/bme/cbsinterface/bccustomizedservices}QueryOfferingInfoRequest"/>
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
    "queryOfferingInfoRequest"
})
@XmlRootElement(name = "QueryOfferingInfoRequestMsg")
public class QueryOfferingInfoRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "QueryOfferingInfoRequest", namespace = "", required = true)
    protected QueryOfferingInfoRequest queryOfferingInfoRequest;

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
     * Gets the value of the queryOfferingInfoRequest property.
     * 
     * @return
     *     possible object is
     *     {@link QueryOfferingInfoRequest }
     *     
     */
    public QueryOfferingInfoRequest getQueryOfferingInfoRequest() {
        return queryOfferingInfoRequest;
    }

    /**
     * Sets the value of the queryOfferingInfoRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryOfferingInfoRequest }
     *     
     */
    public void setQueryOfferingInfoRequest(QueryOfferingInfoRequest value) {
        this.queryOfferingInfoRequest = value;
    }

}
