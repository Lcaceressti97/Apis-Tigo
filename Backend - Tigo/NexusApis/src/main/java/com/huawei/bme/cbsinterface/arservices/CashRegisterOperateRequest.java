
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;


/**
 * <p>Java class for CashRegisterOperateRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CashRegisterOperateRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="DirectorOperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="OperType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CashRegisterOperateRequest", propOrder = {
    "operID",
    "directorOperID",
    "operType",
    "currencyID",
    "amount",
    "additionalProperty"
})
public class CashRegisterOperateRequest {

    @XmlElement(name = "OperID")
    protected long operID;
    @XmlElement(name = "DirectorOperID")
    protected long directorOperID;
    @XmlElement(name = "OperType", required = true)
    protected String operType;
    @XmlElement(name = "CurrencyID")
    protected BigInteger currencyID;
    @XmlElement(name = "Amount")
    protected Long amount;
    @XmlElement(name = "AdditionalProperty")
    protected SimpleProperty additionalProperty;

    /**
     * Gets the value of the operID property.
     * 
     */
    public long getOperID() {
        return operID;
    }

    /**
     * Sets the value of the operID property.
     * 
     */
    public void setOperID(long value) {
        this.operID = value;
    }

    /**
     * Gets the value of the directorOperID property.
     * 
     */
    public long getDirectorOperID() {
        return directorOperID;
    }

    /**
     * Sets the value of the directorOperID property.
     * 
     */
    public void setDirectorOperID(long value) {
        this.directorOperID = value;
    }

    /**
     * Gets the value of the operType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperType() {
        return operType;
    }

    /**
     * Sets the value of the operType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperType(String value) {
        this.operType = value;
    }

    /**
     * Gets the value of the currencyID property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCurrencyID() {
        return currencyID;
    }

    /**
     * Sets the value of the currencyID property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCurrencyID(BigInteger value) {
        this.currencyID = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAmount() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAmount(Long value) {
        this.amount = value;
    }

    /**
     * Gets the value of the additionalProperty property.
     * 
     * @return
     *     possible object is
     *     {@link SimpleProperty }
     *     
     */
    public SimpleProperty getAdditionalProperty() {
        return additionalProperty;
    }

    /**
     * Sets the value of the additionalProperty property.
     * 
     * @param value
     *     allowed object is
     *     {@link SimpleProperty }
     *     
     */
    public void setAdditionalProperty(SimpleProperty value) {
        this.additionalProperty = value;
    }

}
