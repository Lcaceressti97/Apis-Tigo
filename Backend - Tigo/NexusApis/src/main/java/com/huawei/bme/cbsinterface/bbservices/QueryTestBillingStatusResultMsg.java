
package com.huawei.bme.cbsinterface.bbservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.cbscommon.ResultHeader;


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
 *         &lt;element name="ResultHeader" type="{http://www.huawei.com/bme/cbsinterface/cbscommon}ResultHeader"/>
 *         &lt;element name="QueryTestBillingStatusResult" type="{http://www.huawei.com/bme/cbsinterface/bbservices}QueryTestBillingStatusResult"/>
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
    "resultHeader",
    "queryTestBillingStatusResult"
})
@XmlRootElement(name = "QueryTestBillingStatusResultMsg")
public class QueryTestBillingStatusResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "QueryTestBillingStatusResult", namespace = "", required = true)
    protected QueryTestBillingStatusResult queryTestBillingStatusResult;

    /**
     * Gets the value of the resultHeader property.
     * 
     * @return
     *     possible object is
     *     {@link ResultHeader }
     *     
     */
    public ResultHeader getResultHeader() {
        return resultHeader;
    }

    /**
     * Sets the value of the resultHeader property.
     * 
     * @param value
     *     allowed object is
     *     {@link ResultHeader }
     *     
     */
    public void setResultHeader(ResultHeader value) {
        this.resultHeader = value;
    }

    /**
     * Gets the value of the queryTestBillingStatusResult property.
     * 
     * @return
     *     possible object is
     *     {@link QueryTestBillingStatusResult }
     *     
     */
    public QueryTestBillingStatusResult getQueryTestBillingStatusResult() {
        return queryTestBillingStatusResult;
    }

    /**
     * Sets the value of the queryTestBillingStatusResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryTestBillingStatusResult }
     *     
     */
    public void setQueryTestBillingStatusResult(QueryTestBillingStatusResult value) {
        this.queryTestBillingStatusResult = value;
    }

}
