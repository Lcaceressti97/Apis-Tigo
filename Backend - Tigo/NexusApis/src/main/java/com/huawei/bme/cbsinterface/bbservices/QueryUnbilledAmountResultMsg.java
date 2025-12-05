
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
 *         &lt;element name="QueryUnbilledAmountResult" type="{http://www.huawei.com/bme/cbsinterface/bbservices}QueryUnbilledAmountResult"/>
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
    "queryUnbilledAmountResult"
})
@XmlRootElement(name = "QueryUnbilledAmountResultMsg")
public class QueryUnbilledAmountResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "QueryUnbilledAmountResult", namespace = "", required = true)
    protected QueryUnbilledAmountResult queryUnbilledAmountResult;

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
     * Gets the value of the queryUnbilledAmountResult property.
     * 
     * @return
     *     possible object is
     *     {@link QueryUnbilledAmountResult }
     *     
     */
    public QueryUnbilledAmountResult getQueryUnbilledAmountResult() {
        return queryUnbilledAmountResult;
    }

    /**
     * Sets the value of the queryUnbilledAmountResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryUnbilledAmountResult }
     *     
     */
    public void setQueryUnbilledAmountResult(QueryUnbilledAmountResult value) {
        this.queryUnbilledAmountResult = value;
    }

}
