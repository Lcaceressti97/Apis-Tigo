
package com.huawei.bme.cbsinterface.bbservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryHotBillingStatusRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryHotBillingStatusRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="hotbillingSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctAccessCode">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;extension base="{http://www.huawei.com/bme/cbsinterface/bbcommon}AcctAccessCode">
 *               &lt;/extension>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryHotBillingStatusRequest", propOrder = {
    "hotbillingSerialNo",
    "acctAccessCode"
})
public class QueryHotBillingStatusRequest {

    @XmlElement(required = true)
    protected String hotbillingSerialNo;
    @XmlElement(name = "AcctAccessCode", required = true)
    protected QueryHotBillingStatusRequest.AcctAccessCode acctAccessCode;

    /**
     * Gets the value of the hotbillingSerialNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHotbillingSerialNo() {
        return hotbillingSerialNo;
    }

    /**
     * Sets the value of the hotbillingSerialNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHotbillingSerialNo(String value) {
        this.hotbillingSerialNo = value;
    }

    /**
     * Gets the value of the acctAccessCode property.
     * 
     * @return
     *     possible object is
     *     {@link QueryHotBillingStatusRequest.AcctAccessCode }
     *     
     */
    public QueryHotBillingStatusRequest.AcctAccessCode getAcctAccessCode() {
        return acctAccessCode;
    }

    /**
     * Sets the value of the acctAccessCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryHotBillingStatusRequest.AcctAccessCode }
     *     
     */
    public void setAcctAccessCode(QueryHotBillingStatusRequest.AcctAccessCode value) {
        this.acctAccessCode = value;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;extension base="{http://www.huawei.com/bme/cbsinterface/bbcommon}AcctAccessCode">
     *     &lt;/extension>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class AcctAccessCode
        extends com.huawei.bme.cbsinterface.bbcommon.AcctAccessCode
    {


    }

}
