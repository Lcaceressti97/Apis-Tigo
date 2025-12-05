
package com.huawei.bme.cbsinterface.bccustomizedservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SyncExchangeRateRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SyncExchangeRateRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AddExchangeRate" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="S_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="D_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="CURRENCY_RATE" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                   &lt;element name="EFF_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                   &lt;element name="EXP_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                   &lt;element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DelExchangeRate" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="ModExchangeRate" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="New_S_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="New_D_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="New_CURRENCY_RATE" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                   &lt;element name="New_EFF_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                   &lt;element name="New_EXP_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                   &lt;element name="New_DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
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
@XmlType(name = "SyncExchangeRateRequest", propOrder = {
    "addExchangeRate",
    "delExchangeRate",
    "modExchangeRate"
})
public class SyncExchangeRateRequest {

    @XmlElement(name = "AddExchangeRate")
    protected List<SyncExchangeRateRequest.AddExchangeRate> addExchangeRate;
    @XmlElement(name = "DelExchangeRate")
    protected List<SyncExchangeRateRequest.DelExchangeRate> delExchangeRate;
    @XmlElement(name = "ModExchangeRate")
    protected List<SyncExchangeRateRequest.ModExchangeRate> modExchangeRate;

    /**
     * Gets the value of the addExchangeRate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the addExchangeRate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAddExchangeRate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SyncExchangeRateRequest.AddExchangeRate }
     * 
     * 
     */
    public List<SyncExchangeRateRequest.AddExchangeRate> getAddExchangeRate() {
        if (addExchangeRate == null) {
            addExchangeRate = new ArrayList<SyncExchangeRateRequest.AddExchangeRate>();
        }
        return this.addExchangeRate;
    }

    /**
     * Gets the value of the delExchangeRate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the delExchangeRate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDelExchangeRate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SyncExchangeRateRequest.DelExchangeRate }
     * 
     * 
     */
    public List<SyncExchangeRateRequest.DelExchangeRate> getDelExchangeRate() {
        if (delExchangeRate == null) {
            delExchangeRate = new ArrayList<SyncExchangeRateRequest.DelExchangeRate>();
        }
        return this.delExchangeRate;
    }

    /**
     * Gets the value of the modExchangeRate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the modExchangeRate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getModExchangeRate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SyncExchangeRateRequest.ModExchangeRate }
     * 
     * 
     */
    public List<SyncExchangeRateRequest.ModExchangeRate> getModExchangeRate() {
        if (modExchangeRate == null) {
            modExchangeRate = new ArrayList<SyncExchangeRateRequest.ModExchangeRate>();
        }
        return this.modExchangeRate;
    }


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
     *         &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="S_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="D_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="CURRENCY_RATE" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *         &lt;element name="EFF_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *         &lt;element name="EXP_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *         &lt;element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "exchangerateid",
        "scurrencyid",
        "dcurrencyid",
        "currencyrate",
        "effdate",
        "expdate",
        "description"
    })
    public static class AddExchangeRate {

        @XmlElement(name = "EXCHANGE_RATE_ID")
        protected long exchangerateid;
        @XmlElement(name = "S_CURRENCY_ID", required = true)
        protected BigInteger scurrencyid;
        @XmlElement(name = "D_CURRENCY_ID", required = true)
        protected BigInteger dcurrencyid;
        @XmlElement(name = "CURRENCY_RATE")
        protected double currencyrate;
        @XmlElement(name = "EFF_DATE", required = true)
        protected String effdate;
        @XmlElement(name = "EXP_DATE", required = true)
        protected String expdate;
        @XmlElement(name = "DESCRIPTION", required = true)
        protected String description;

        /**
         * Gets the value of the exchangerateid property.
         * 
         */
        public long getEXCHANGERATEID() {
            return exchangerateid;
        }

        /**
         * Sets the value of the exchangerateid property.
         * 
         */
        public void setEXCHANGERATEID(long value) {
            this.exchangerateid = value;
        }

        /**
         * Gets the value of the scurrencyid property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSCURRENCYID() {
            return scurrencyid;
        }

        /**
         * Sets the value of the scurrencyid property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSCURRENCYID(BigInteger value) {
            this.scurrencyid = value;
        }

        /**
         * Gets the value of the dcurrencyid property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getDCURRENCYID() {
            return dcurrencyid;
        }

        /**
         * Sets the value of the dcurrencyid property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setDCURRENCYID(BigInteger value) {
            this.dcurrencyid = value;
        }

        /**
         * Gets the value of the currencyrate property.
         * 
         */
        public double getCURRENCYRATE() {
            return currencyrate;
        }

        /**
         * Sets the value of the currencyrate property.
         * 
         */
        public void setCURRENCYRATE(double value) {
            this.currencyrate = value;
        }

        /**
         * Gets the value of the effdate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEFFDATE() {
            return effdate;
        }

        /**
         * Sets the value of the effdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEFFDATE(String value) {
            this.effdate = value;
        }

        /**
         * Gets the value of the expdate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPDATE() {
            return expdate;
        }

        /**
         * Sets the value of the expdate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPDATE(String value) {
            this.expdate = value;
        }

        /**
         * Gets the value of the description property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Sets the value of the description property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
        }

    }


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
     *         &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
        "exchangerateid"
    })
    public static class DelExchangeRate {

        @XmlElement(name = "EXCHANGE_RATE_ID")
        protected long exchangerateid;

        /**
         * Gets the value of the exchangerateid property.
         * 
         */
        public long getEXCHANGERATEID() {
            return exchangerateid;
        }

        /**
         * Sets the value of the exchangerateid property.
         * 
         */
        public void setEXCHANGERATEID(long value) {
            this.exchangerateid = value;
        }

    }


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
     *         &lt;element name="EXCHANGE_RATE_ID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="New_S_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="New_D_CURRENCY_ID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="New_CURRENCY_RATE" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *         &lt;element name="New_EFF_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *         &lt;element name="New_EXP_DATE" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *         &lt;element name="New_DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "exchangerateid",
        "newSCURRENCYID",
        "newDCURRENCYID",
        "newCURRENCYRATE",
        "newEFFDATE",
        "newEXPDATE",
        "newDESCRIPTION"
    })
    public static class ModExchangeRate {

        @XmlElement(name = "EXCHANGE_RATE_ID")
        protected long exchangerateid;
        @XmlElement(name = "New_S_CURRENCY_ID", required = true)
        protected BigInteger newSCURRENCYID;
        @XmlElement(name = "New_D_CURRENCY_ID", required = true)
        protected BigInteger newDCURRENCYID;
        @XmlElement(name = "New_CURRENCY_RATE")
        protected double newCURRENCYRATE;
        @XmlElement(name = "New_EFF_DATE", required = true)
        protected String newEFFDATE;
        @XmlElement(name = "New_EXP_DATE", required = true)
        protected String newEXPDATE;
        @XmlElement(name = "New_DESCRIPTION", required = true)
        protected String newDESCRIPTION;

        /**
         * Gets the value of the exchangerateid property.
         * 
         */
        public long getEXCHANGERATEID() {
            return exchangerateid;
        }

        /**
         * Sets the value of the exchangerateid property.
         * 
         */
        public void setEXCHANGERATEID(long value) {
            this.exchangerateid = value;
        }

        /**
         * Gets the value of the newSCURRENCYID property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getNewSCURRENCYID() {
            return newSCURRENCYID;
        }

        /**
         * Sets the value of the newSCURRENCYID property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setNewSCURRENCYID(BigInteger value) {
            this.newSCURRENCYID = value;
        }

        /**
         * Gets the value of the newDCURRENCYID property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getNewDCURRENCYID() {
            return newDCURRENCYID;
        }

        /**
         * Sets the value of the newDCURRENCYID property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setNewDCURRENCYID(BigInteger value) {
            this.newDCURRENCYID = value;
        }

        /**
         * Gets the value of the newCURRENCYRATE property.
         * 
         */
        public double getNewCURRENCYRATE() {
            return newCURRENCYRATE;
        }

        /**
         * Sets the value of the newCURRENCYRATE property.
         * 
         */
        public void setNewCURRENCYRATE(double value) {
            this.newCURRENCYRATE = value;
        }

        /**
         * Gets the value of the newEFFDATE property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNewEFFDATE() {
            return newEFFDATE;
        }

        /**
         * Sets the value of the newEFFDATE property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNewEFFDATE(String value) {
            this.newEFFDATE = value;
        }

        /**
         * Gets the value of the newEXPDATE property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNewEXPDATE() {
            return newEXPDATE;
        }

        /**
         * Sets the value of the newEXPDATE property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNewEXPDATE(String value) {
            this.newEXPDATE = value;
        }

        /**
         * Gets the value of the newDESCRIPTION property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNewDESCRIPTION() {
            return newDESCRIPTION;
        }

        /**
         * Sets the value of the newDESCRIPTION property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNewDESCRIPTION(String value) {
            this.newDESCRIPTION = value;
        }

    }

}
