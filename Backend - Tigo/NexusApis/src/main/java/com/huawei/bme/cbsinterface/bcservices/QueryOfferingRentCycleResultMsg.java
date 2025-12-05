
package com.huawei.bme.cbsinterface.bcservices;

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
 *         &lt;element name="QueryOfferingRentCycleResult" type="{http://www.huawei.com/bme/cbsinterface/bcservices}QueryOfferingRentCycleResult" minOccurs="0"/>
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
    "queryOfferingRentCycleResult"
})
@XmlRootElement(name = "QueryOfferingRentCycleResultMsg")
public class QueryOfferingRentCycleResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "QueryOfferingRentCycleResult", namespace = "")
    protected QueryOfferingRentCycleResult queryOfferingRentCycleResult;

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
     * Gets the value of the queryOfferingRentCycleResult property.
     * 
     * @return
     *     possible object is
     *     {@link QueryOfferingRentCycleResult }
     *     
     */
    public QueryOfferingRentCycleResult getQueryOfferingRentCycleResult() {
        return queryOfferingRentCycleResult;
    }

    /**
     * Sets the value of the queryOfferingRentCycleResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryOfferingRentCycleResult }
     *     
     */
    public void setQueryOfferingRentCycleResult(QueryOfferingRentCycleResult value) {
        this.queryOfferingRentCycleResult = value;
    }

}
