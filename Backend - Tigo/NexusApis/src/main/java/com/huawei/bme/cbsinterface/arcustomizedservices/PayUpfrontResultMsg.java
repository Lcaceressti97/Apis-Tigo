
package com.huawei.bme.cbsinterface.arcustomizedservices;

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
 *         &lt;element name="PayUpfrontResult" type="{http://www.huawei.com/bme/cbsinterface/arcustomizedservices}PayUpfrontResult"/>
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
    "payUpfrontResult"
})
@XmlRootElement(name = "PayUpfrontResultMsg")
public class PayUpfrontResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "PayUpfrontResult", namespace = "", required = true)
    protected PayUpfrontResult payUpfrontResult;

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
     * Gets the value of the payUpfrontResult property.
     * 
     * @return
     *     possible object is
     *     {@link PayUpfrontResult }
     *     
     */
    public PayUpfrontResult getPayUpfrontResult() {
        return payUpfrontResult;
    }

    /**
     * Sets the value of the payUpfrontResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PayUpfrontResult }
     *     
     */
    public void setPayUpfrontResult(PayUpfrontResult value) {
        this.payUpfrontResult = value;
    }

}
