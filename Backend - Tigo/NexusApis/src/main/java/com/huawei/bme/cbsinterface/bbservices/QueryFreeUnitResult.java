
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryFreeUnitResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryFreeUnitResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FreeUnitItem" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TotalInitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="TotalUnusedAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="FreeUnitItemDetail" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="FreeUnitOrigin" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;choice>
 *                                         &lt;element name="OfferingKey">
 *                                           &lt;complexType>
 *                                             &lt;complexContent>
 *                                               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                 &lt;sequence>
 *                                                   &lt;choice>
 *                                                     &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                                     &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                   &lt;/choice>
 *                                                   &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                   &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;/sequence>
 *                                               &lt;/restriction>
 *                                             &lt;/complexContent>
 *                                           &lt;/complexType>
 *                                         &lt;/element>
 *                                         &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;/choice>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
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
@XmlType(name = "QueryFreeUnitResult", propOrder = {
    "freeUnitItem"
})
public class QueryFreeUnitResult {

    @XmlElement(name = "FreeUnitItem")
    protected List<QueryFreeUnitResult.FreeUnitItem> freeUnitItem;

    /**
     * Gets the value of the freeUnitItem property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the freeUnitItem property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFreeUnitItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryFreeUnitResult.FreeUnitItem }
     * 
     * 
     */
    public List<QueryFreeUnitResult.FreeUnitItem> getFreeUnitItem() {
        if (freeUnitItem == null) {
            freeUnitItem = new ArrayList<QueryFreeUnitResult.FreeUnitItem>();
        }
        return this.freeUnitItem;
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
     *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TotalInitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="TotalUnusedAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="FreeUnitItemDetail" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="FreeUnitOrigin" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;choice>
     *                               &lt;element name="OfferingKey">
     *                                 &lt;complexType>
     *                                   &lt;complexContent>
     *                                     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                       &lt;sequence>
     *                                         &lt;choice>
     *                                           &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                                           &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                         &lt;/choice>
     *                                         &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                         &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;/sequence>
     *                                     &lt;/restriction>
     *                                   &lt;/complexContent>
     *                                 &lt;/complexType>
     *                               &lt;/element>
     *                               &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;/choice>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "freeUnitType",
        "freeUnitTypeName",
        "measureUnit",
        "measureUnitName",
        "totalInitialAmount",
        "totalUnusedAmount",
        "freeUnitItemDetail"
    })
    public static class FreeUnitItem {

        @XmlElement(name = "FreeUnitType", required = true)
        protected String freeUnitType;
        @XmlElement(name = "FreeUnitTypeName", required = true)
        protected String freeUnitTypeName;
        @XmlElement(name = "MeasureUnit", required = true)
        protected String measureUnit;
        @XmlElement(name = "MeasureUnitName", required = true)
        protected String measureUnitName;
        @XmlElement(name = "TotalInitialAmount")
        protected long totalInitialAmount;
        @XmlElement(name = "TotalUnusedAmount")
        protected long totalUnusedAmount;
        @XmlElement(name = "FreeUnitItemDetail", required = true)
        protected List<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail> freeUnitItemDetail;

        /**
         * Gets the value of the freeUnitType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFreeUnitType() {
            return freeUnitType;
        }

        /**
         * Sets the value of the freeUnitType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFreeUnitType(String value) {
            this.freeUnitType = value;
        }

        /**
         * Gets the value of the freeUnitTypeName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFreeUnitTypeName() {
            return freeUnitTypeName;
        }

        /**
         * Sets the value of the freeUnitTypeName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFreeUnitTypeName(String value) {
            this.freeUnitTypeName = value;
        }

        /**
         * Gets the value of the measureUnit property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMeasureUnit() {
            return measureUnit;
        }

        /**
         * Sets the value of the measureUnit property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMeasureUnit(String value) {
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
         * Gets the value of the totalInitialAmount property.
         * 
         */
        public long getTotalInitialAmount() {
            return totalInitialAmount;
        }

        /**
         * Sets the value of the totalInitialAmount property.
         * 
         */
        public void setTotalInitialAmount(long value) {
            this.totalInitialAmount = value;
        }

        /**
         * Gets the value of the totalUnusedAmount property.
         * 
         */
        public long getTotalUnusedAmount() {
            return totalUnusedAmount;
        }

        /**
         * Sets the value of the totalUnusedAmount property.
         * 
         */
        public void setTotalUnusedAmount(long value) {
            this.totalUnusedAmount = value;
        }

        /**
         * Gets the value of the freeUnitItemDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the freeUnitItemDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFreeUnitItemDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail }
         * 
         * 
         */
        public List<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail> getFreeUnitItemDetail() {
            if (freeUnitItemDetail == null) {
                freeUnitItemDetail = new ArrayList<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail>();
            }
            return this.freeUnitItemDetail;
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
         *         &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="FreeUnitOrigin" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;choice>
         *                     &lt;element name="OfferingKey">
         *                       &lt;complexType>
         *                         &lt;complexContent>
         *                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                             &lt;sequence>
         *                               &lt;choice>
         *                                 &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                                 &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                               &lt;/choice>
         *                               &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                               &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;/sequence>
         *                           &lt;/restriction>
         *                         &lt;/complexContent>
         *                       &lt;/complexType>
         *                     &lt;/element>
         *                     &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;/choice>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
            "freeUnitInstanceID",
            "initialAmount",
            "currentAmount",
            "effectiveTime",
            "expireTime",
            "freeUnitOrigin",
            "rollOverFlag",
            "lastRollOveredTime",
            "reservationAmount"
        })
        public static class FreeUnitItemDetail {

            @XmlElement(name = "FreeUnitInstanceID")
            protected long freeUnitInstanceID;
            @XmlElement(name = "InitialAmount")
            protected long initialAmount;
            @XmlElement(name = "CurrentAmount")
            protected long currentAmount;
            @XmlElement(name = "EffectiveTime", required = true)
            protected String effectiveTime;
            @XmlElement(name = "ExpireTime", required = true)
            protected String expireTime;
            @XmlElement(name = "FreeUnitOrigin")
            protected QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin freeUnitOrigin;
            @XmlElement(name = "RollOverFlag", required = true)
            protected String rollOverFlag;
            @XmlElement(name = "LastRollOveredTime")
            protected String lastRollOveredTime;
            @XmlElement(name = "ReservationAmount")
            protected Long reservationAmount;

            /**
             * Gets the value of the freeUnitInstanceID property.
             * 
             */
            public long getFreeUnitInstanceID() {
                return freeUnitInstanceID;
            }

            /**
             * Sets the value of the freeUnitInstanceID property.
             * 
             */
            public void setFreeUnitInstanceID(long value) {
                this.freeUnitInstanceID = value;
            }

            /**
             * Gets the value of the initialAmount property.
             * 
             */
            public long getInitialAmount() {
                return initialAmount;
            }

            /**
             * Sets the value of the initialAmount property.
             * 
             */
            public void setInitialAmount(long value) {
                this.initialAmount = value;
            }

            /**
             * Gets the value of the currentAmount property.
             * 
             */
            public long getCurrentAmount() {
                return currentAmount;
            }

            /**
             * Sets the value of the currentAmount property.
             * 
             */
            public void setCurrentAmount(long value) {
                this.currentAmount = value;
            }

            /**
             * Gets the value of the effectiveTime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEffectiveTime() {
                return effectiveTime;
            }

            /**
             * Sets the value of the effectiveTime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEffectiveTime(String value) {
                this.effectiveTime = value;
            }

            /**
             * Gets the value of the expireTime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getExpireTime() {
                return expireTime;
            }

            /**
             * Sets the value of the expireTime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setExpireTime(String value) {
                this.expireTime = value;
            }

            /**
             * Gets the value of the freeUnitOrigin property.
             * 
             * @return
             *     possible object is
             *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin }
             *     
             */
            public QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin getFreeUnitOrigin() {
                return freeUnitOrigin;
            }

            /**
             * Sets the value of the freeUnitOrigin property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin }
             *     
             */
            public void setFreeUnitOrigin(QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin value) {
                this.freeUnitOrigin = value;
            }

            /**
             * Gets the value of the rollOverFlag property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRollOverFlag() {
                return rollOverFlag;
            }

            /**
             * Sets the value of the rollOverFlag property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRollOverFlag(String value) {
                this.rollOverFlag = value;
            }

            /**
             * Gets the value of the lastRollOveredTime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLastRollOveredTime() {
                return lastRollOveredTime;
            }

            /**
             * Sets the value of the lastRollOveredTime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLastRollOveredTime(String value) {
                this.lastRollOveredTime = value;
            }

            /**
             * Gets the value of the reservationAmount property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getReservationAmount() {
                return reservationAmount;
            }

            /**
             * Sets the value of the reservationAmount property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setReservationAmount(Long value) {
                this.reservationAmount = value;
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
             *         &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;choice>
             *           &lt;element name="OfferingKey">
             *             &lt;complexType>
             *               &lt;complexContent>
             *                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                   &lt;sequence>
             *                     &lt;choice>
             *                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *                       &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                     &lt;/choice>
             *                     &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                     &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;/sequence>
             *                 &lt;/restriction>
             *               &lt;/complexContent>
             *             &lt;/complexType>
             *           &lt;/element>
             *           &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;/choice>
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
                "originType",
                "offeringKey",
                "planID"
            })
            public static class FreeUnitOrigin {

                @XmlElement(name = "OriginType", required = true)
                protected String originType;
                @XmlElement(name = "OfferingKey")
                protected QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey offeringKey;
                @XmlElementRef(name = "PlanID", namespace = "http://www.huawei.com/bme/cbsinterface/bbservices", type = JAXBElement.class, required = false)
                protected JAXBElement<Long> planID;

                /**
                 * Gets the value of the originType property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getOriginType() {
                    return originType;
                }

                /**
                 * Sets the value of the originType property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setOriginType(String value) {
                    this.originType = value;
                }

                /**
                 * Gets the value of the offeringKey property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey }
                 *     
                 */
                public QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey getOfferingKey() {
                    return offeringKey;
                }

                /**
                 * Sets the value of the offeringKey property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey }
                 *     
                 */
                public void setOfferingKey(QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey value) {
                    this.offeringKey = value;
                }

                /**
                 * Gets the value of the planID property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link JAXBElement }{@code <}{@link Long }{@code >}
                 *     
                 */
                public JAXBElement<Long> getPlanID() {
                    return planID;
                }

                /**
                 * Sets the value of the planID property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link JAXBElement }{@code <}{@link Long }{@code >}
                 *     
                 */
                public void setPlanID(JAXBElement<Long> value) {
                    this.planID = value;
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
                 *         &lt;choice>
                 *           &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
                 *           &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *         &lt;/choice>
                 *         &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                    "offeringID",
                    "offeringCode",
                    "offeringName",
                    "purchaseSeq"
                })
                public static class OfferingKey {

                    @XmlElementRef(name = "OfferingID", namespace = "http://www.huawei.com/bme/cbsinterface/bbservices", type = JAXBElement.class, required = false)
                    protected JAXBElement<BigInteger> offeringID;
                    @XmlElement(name = "OfferingCode")
                    protected String offeringCode;
                    @XmlElement(name = "OfferingName")
                    protected String offeringName;
                    @XmlElement(name = "PurchaseSeq")
                    protected String purchaseSeq;

                    /**
                     * Gets the value of the offeringID property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link JAXBElement }{@code <}{@link BigInteger }{@code >}
                     *     
                     */
                    public JAXBElement<BigInteger> getOfferingID() {
                        return offeringID;
                    }

                    /**
                     * Sets the value of the offeringID property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link JAXBElement }{@code <}{@link BigInteger }{@code >}
                     *     
                     */
                    public void setOfferingID(JAXBElement<BigInteger> value) {
                        this.offeringID = value;
                    }

                    /**
                     * Gets the value of the offeringCode property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getOfferingCode() {
                        return offeringCode;
                    }

                    /**
                     * Sets the value of the offeringCode property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setOfferingCode(String value) {
                        this.offeringCode = value;
                    }

                    /**
                     * Gets the value of the offeringName property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getOfferingName() {
                        return offeringName;
                    }

                    /**
                     * Sets the value of the offeringName property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setOfferingName(String value) {
                        this.offeringName = value;
                    }

                    /**
                     * Gets the value of the purchaseSeq property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getPurchaseSeq() {
                        return purchaseSeq;
                    }

                    /**
                     * Sets the value of the purchaseSeq property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setPurchaseSeq(String value) {
                        this.purchaseSeq = value;
                    }

                }

            }

        }

    }

}
