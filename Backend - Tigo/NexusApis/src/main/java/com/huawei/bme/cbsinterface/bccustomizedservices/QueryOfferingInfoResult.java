
package com.huawei.bme.cbsinterface.bccustomizedservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryOfferingInfoResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryOfferingInfoResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TariffInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Event" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Ratio_value" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                   &lt;element name="Ratio_measure" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="Unit_value" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="Unit_measure" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
@XmlType(name = "QueryOfferingInfoResult", propOrder = {
    "name",
    "description",
    "tariffInfo"
})
public class QueryOfferingInfoResult {

    @XmlElement(name = "Name", required = true)
    protected String name;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "TariffInfo")
    protected List<QueryOfferingInfoResult.TariffInfo> tariffInfo;

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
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
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the tariffInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the tariffInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTariffInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryOfferingInfoResult.TariffInfo }
     * 
     * 
     */
    public List<QueryOfferingInfoResult.TariffInfo> getTariffInfo() {
        if (tariffInfo == null) {
            tariffInfo = new ArrayList<QueryOfferingInfoResult.TariffInfo>();
        }
        return this.tariffInfo;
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
     *         &lt;element name="Event" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Ratio_value" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *         &lt;element name="Ratio_measure" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="Unit_value" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="Unit_measure" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "event",
        "startDate",
        "endDate",
        "ratioValue",
        "ratioMeasure",
        "unitValue",
        "unitMeasure"
    })
    public static class TariffInfo {

        @XmlElement(name = "Event", required = true)
        protected String event;
        @XmlElement(name = "StartDate", required = true)
        protected String startDate;
        @XmlElement(name = "EndDate", required = true)
        protected String endDate;
        @XmlElement(name = "Ratio_value")
        protected float ratioValue;
        @XmlElement(name = "Ratio_measure", required = true)
        protected BigInteger ratioMeasure;
        @XmlElement(name = "Unit_value", required = true)
        protected BigInteger unitValue;
        @XmlElement(name = "Unit_measure", required = true)
        protected BigInteger unitMeasure;

        /**
         * Gets the value of the event property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEvent() {
            return event;
        }

        /**
         * Sets the value of the event property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEvent(String value) {
            this.event = value;
        }

        /**
         * Gets the value of the startDate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getStartDate() {
            return startDate;
        }

        /**
         * Sets the value of the startDate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setStartDate(String value) {
            this.startDate = value;
        }

        /**
         * Gets the value of the endDate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEndDate() {
            return endDate;
        }

        /**
         * Sets the value of the endDate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEndDate(String value) {
            this.endDate = value;
        }

        /**
         * Gets the value of the ratioValue property.
         * 
         */
        public float getRatioValue() {
            return ratioValue;
        }

        /**
         * Sets the value of the ratioValue property.
         * 
         */
        public void setRatioValue(float value) {
            this.ratioValue = value;
        }

        /**
         * Gets the value of the ratioMeasure property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getRatioMeasure() {
            return ratioMeasure;
        }

        /**
         * Sets the value of the ratioMeasure property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setRatioMeasure(BigInteger value) {
            this.ratioMeasure = value;
        }

        /**
         * Gets the value of the unitValue property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getUnitValue() {
            return unitValue;
        }

        /**
         * Sets the value of the unitValue property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setUnitValue(BigInteger value) {
            this.unitValue = value;
        }

        /**
         * Gets the value of the unitMeasure property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getUnitMeasure() {
            return unitMeasure;
        }

        /**
         * Sets the value of the unitMeasure property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setUnitMeasure(BigInteger value) {
            this.unitMeasure = value;
        }

    }

}
