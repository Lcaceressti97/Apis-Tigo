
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
 *         &lt;element name="QueryCDRDetailResult" type="{http://www.huawei.com/bme/cbsinterface/bbservices}QueryCDRDetailResult"/>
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
    "queryCDRDetailResult"
})
@XmlRootElement(name = "QueryCDRDetailResultMsg")
public class QueryCDRDetailResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "QueryCDRDetailResult", namespace = "", required = true)
    protected QueryCDRDetailResult queryCDRDetailResult;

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
     * Gets the value of the queryCDRDetailResult property.
     * 
     * @return
     *     possible object is
     *     {@link QueryCDRDetailResult }
     *     
     */
    public QueryCDRDetailResult getQueryCDRDetailResult() {
        return queryCDRDetailResult;
    }

    /**
     * Sets the value of the queryCDRDetailResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryCDRDetailResult }
     *     
     */
    public void setQueryCDRDetailResult(QueryCDRDetailResult value) {
        this.queryCDRDetailResult = value;
    }

}
