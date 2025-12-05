
package com.huawei.bme.cbsinterface.arservices;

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
 *         &lt;element name="BalanceShiftResult" type="{http://www.huawei.com/bme/cbsinterface/arservices}BalanceShiftResult"/>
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
    "balanceShiftResult"
})
@XmlRootElement(name = "BalanceShiftResultMsg")
public class BalanceShiftResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "BalanceShiftResult", namespace = "", required = true)
    protected BalanceShiftResult balanceShiftResult;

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
     * Gets the value of the balanceShiftResult property.
     * 
     * @return
     *     possible object is
     *     {@link BalanceShiftResult }
     *     
     */
    public BalanceShiftResult getBalanceShiftResult() {
        return balanceShiftResult;
    }

    /**
     * Sets the value of the balanceShiftResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceShiftResult }
     *     
     */
    public void setBalanceShiftResult(BalanceShiftResult value) {
        this.balanceShiftResult = value;
    }

}
