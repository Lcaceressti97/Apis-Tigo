
package com.huawei.cbs.dc.wsservice.bmpinterface;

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
 *         &lt;element name="CollectionHoldResult" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}CollectionHoldResult" minOccurs="0"/>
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
    "collectionHoldResult"
})
@XmlRootElement(name = "CollectionHoldResultMsg")
public class CollectionHoldResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "CollectionHoldResult", namespace = "")
    protected CollectionHoldResult collectionHoldResult;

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
     * Gets the value of the collectionHoldResult property.
     * 
     * @return
     *     possible object is
     *     {@link CollectionHoldResult }
     *     
     */
    public CollectionHoldResult getCollectionHoldResult() {
        return collectionHoldResult;
    }

    /**
     * Sets the value of the collectionHoldResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CollectionHoldResult }
     *     
     */
    public void setCollectionHoldResult(CollectionHoldResult value) {
        this.collectionHoldResult = value;
    }

}
