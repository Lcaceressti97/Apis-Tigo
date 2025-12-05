
package com.huawei.bme.cbsinterface.bbcommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AcctAccessCode complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AcctAccessCode">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;choice>
 *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/choice>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AcctAccessCode", propOrder = {
    "primaryIdentity",
    "accountKey",
    "accountCode"
})
@XmlSeeAlso({
    com.huawei.bme.cbsinterface.bbservices.QueryAggregationAmountRequest.AcctAccessCode.class,
    com.huawei.bme.cbsinterface.bbservices.Charge2BillRequest.AcctAccessCode.class,
    com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequest.AcctAccessCode.class,
    com.huawei.bme.cbsinterface.bbservices.QueryHotBillingStatusRequest.AcctAccessCode.class,
    com.huawei.bme.cbsinterface.bbservices.BillSuppressRequest.AcctAccessCode.class,
    com.huawei.bme.cbsinterface.bbservices.HotBillingRequest.AcctAccessCode.class
})
public class AcctAccessCode {

    @XmlElement(name = "PrimaryIdentity")
    protected String primaryIdentity;
    @XmlElement(name = "AccountKey")
    protected String accountKey;
    @XmlElement(name = "AccountCode")
    protected String accountCode;

    /**
     * Gets the value of the primaryIdentity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    /**
     * Sets the value of the primaryIdentity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaryIdentity(String value) {
        this.primaryIdentity = value;
    }

    /**
     * Gets the value of the accountKey property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountKey() {
        return accountKey;
    }

    /**
     * Sets the value of the accountKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountKey(String value) {
        this.accountKey = value;
    }

    /**
     * Gets the value of the accountCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountCode() {
        return accountCode;
    }

    /**
     * Sets the value of the accountCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountCode(String value) {
        this.accountCode = value;
    }

}
