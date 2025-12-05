
package com.huawei.bme.cbsinterface.bccustomizedservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryBalFUTypeResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryBalFUTypeResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BalFUTypeInfoList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BalanceFreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BalanceFreeUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryBalFUTypeResult", propOrder = {
    "balFUTypeInfoList"
})
public class QueryBalFUTypeResult {

    @XmlElement(name = "BalFUTypeInfoList")
    protected List<QueryBalFUTypeResult.BalFUTypeInfoList> balFUTypeInfoList;

    /**
     * Gets the value of the balFUTypeInfoList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the balFUTypeInfoList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBalFUTypeInfoList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryBalFUTypeResult.BalFUTypeInfoList }
     * 
     * 
     */
    public List<QueryBalFUTypeResult.BalFUTypeInfoList> getBalFUTypeInfoList() {
        if (balFUTypeInfoList == null) {
            balFUTypeInfoList = new ArrayList<QueryBalFUTypeResult.BalFUTypeInfoList>();
        }
        return this.balFUTypeInfoList;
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
     *         &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BalanceFreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BalanceFreeUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "type",
        "balanceFreeUnitType",
        "balanceFreeUnitName",
        "measureUnit",
        "measureUnitName",
        "currencyID"
    })
    public static class BalFUTypeInfoList {

        @XmlElement(name = "Type", required = true)
        protected String type;
        @XmlElement(name = "BalanceFreeUnitType", required = true)
        protected String balanceFreeUnitType;
        @XmlElement(name = "BalanceFreeUnitName", required = true)
        protected String balanceFreeUnitName;
        @XmlElement(name = "MeasureUnit")
        protected BigInteger measureUnit;
        @XmlElement(name = "MeasureUnitName")
        protected String measureUnitName;
        @XmlElement(name = "CurrencyID")
        protected String currencyID;

        /**
         * Gets the value of the type property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getType() {
            return type;
        }

        /**
         * Sets the value of the type property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setType(String value) {
            this.type = value;
        }

        /**
         * Gets the value of the balanceFreeUnitType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBalanceFreeUnitType() {
            return balanceFreeUnitType;
        }

        /**
         * Sets the value of the balanceFreeUnitType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBalanceFreeUnitType(String value) {
            this.balanceFreeUnitType = value;
        }

        /**
         * Gets the value of the balanceFreeUnitName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBalanceFreeUnitName() {
            return balanceFreeUnitName;
        }

        /**
         * Sets the value of the balanceFreeUnitName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBalanceFreeUnitName(String value) {
            this.balanceFreeUnitName = value;
        }

        /**
         * Gets the value of the measureUnit property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getMeasureUnit() {
            return measureUnit;
        }

        /**
         * Sets the value of the measureUnit property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setMeasureUnit(BigInteger value) {
            this.measureUnit = value;
        }

        /**
         * Gets the value of the measureUnitName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMeasureUnitName() {
            return measureUnitName;
        }

        /**
         * Sets the value of the measureUnitName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMeasureUnitName(String value) {
            this.measureUnitName = value;
        }

        /**
         * Gets the value of the currencyID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCurrencyID() {
            return currencyID;
        }

        /**
         * Sets the value of the currencyID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCurrencyID(String value) {
            this.currencyID = value;
        }

    }

}
