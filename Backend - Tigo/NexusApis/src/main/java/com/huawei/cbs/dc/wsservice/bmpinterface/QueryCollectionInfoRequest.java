
package com.huawei.cbs.dc.wsservice.bmpinterface;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryCollectionInfoRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryCollectionInfoRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountID" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface/common}string19"/>
 *         &lt;element name="ExecuteTimeFrom" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ExecuteTimeTo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryCollectionInfoRequest", propOrder = {
    "msisdn",
    "accountID",
    "executeTimeFrom",
    "executeTimeTo"
})
public class QueryCollectionInfoRequest {

    @XmlElement(name = "Msisdn")
    protected String msisdn;
    @XmlElement(name = "AccountID", required = true)
    protected String accountID;
    @XmlElement(name = "ExecuteTimeFrom", required = true)
    protected String executeTimeFrom;
    @XmlElement(name = "ExecuteTimeTo", required = true)
    protected String executeTimeTo;

    /**
     * Gets the value of the msisdn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsisdn() {
        return msisdn;
    }

    /**
     * Sets the value of the msisdn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsisdn(String value) {
        this.msisdn = value;
    }

    /**
     * Gets the value of the accountID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountID() {
        return accountID;
    }

    /**
     * Sets the value of the accountID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountID(String value) {
        this.accountID = value;
    }

    /**
     * Gets the value of the executeTimeFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExecuteTimeFrom() {
        return executeTimeFrom;
    }

    /**
     * Sets the value of the executeTimeFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExecuteTimeFrom(String value) {
        this.executeTimeFrom = value;
    }

    /**
     * Gets the value of the executeTimeTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExecuteTimeTo() {
        return executeTimeTo;
    }

    /**
     * Sets the value of the executeTimeTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExecuteTimeTo(String value) {
        this.executeTimeTo = value;
    }

}
