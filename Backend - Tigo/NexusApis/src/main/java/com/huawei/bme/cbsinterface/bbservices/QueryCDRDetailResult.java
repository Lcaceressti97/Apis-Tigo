
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryCDRDetailResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryCDRDetailResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CDRInfo" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="CdrSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="VolumeInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="FreeUnitId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="OwnerType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="OwnerID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="ChargeDetail" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ChargeCodeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="PayAcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="PayObjClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="PayObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="PayObjID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             &lt;element name="Tax" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "QueryCDRDetailResult", propOrder = {
    "cdrInfo"
})
public class QueryCDRDetailResult {

    @XmlElement(name = "CDRInfo")
    protected QueryCDRDetailResult.CDRInfo cdrInfo;

    /**
     * Gets the value of the cdrInfo property.
     * 
     * @return
     *     possible object is
     *     {@link QueryCDRDetailResult.CDRInfo }
     *     
     */
    public QueryCDRDetailResult.CDRInfo getCDRInfo() {
        return cdrInfo;
    }

    /**
     * Sets the value of the cdrInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryCDRDetailResult.CDRInfo }
     *     
     */
    public void setCDRInfo(QueryCDRDetailResult.CDRInfo value) {
        this.cdrInfo = value;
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
     *         &lt;element name="CdrSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="VolumeInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="FreeUnitId" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="OwnerType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="OwnerID" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
     *         &lt;element name="ChargeDetail" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ChargeCodeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="PayAcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="PayObjClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="PayObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="PayObjID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   &lt;element name="Tax" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
     *         &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "cdrSeq",
        "volumeInfo",
        "chargeDetail",
        "additionalProperty"
    })
    public static class CDRInfo {

        @XmlElement(name = "CdrSeq", required = true)
        protected String cdrSeq;
        @XmlElement(name = "VolumeInfo")
        protected QueryCDRDetailResult.CDRInfo.VolumeInfo volumeInfo;
        @XmlElement(name = "ChargeDetail")
        protected List<QueryCDRDetailResult.CDRInfo.ChargeDetail> chargeDetail;
        @XmlElement(name = "AdditionalProperty")
        protected List<QueryCDRDetailResult.CDRInfo.AdditionalProperty> additionalProperty;

        /**
         * Gets the value of the cdrSeq property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCdrSeq() {
            return cdrSeq;
        }

        /**
         * Sets the value of the cdrSeq property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCdrSeq(String value) {
            this.cdrSeq = value;
        }

        /**
         * Gets the value of the volumeInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCDRDetailResult.CDRInfo.VolumeInfo }
         *     
         */
        public QueryCDRDetailResult.CDRInfo.VolumeInfo getVolumeInfo() {
            return volumeInfo;
        }

        /**
         * Sets the value of the volumeInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCDRDetailResult.CDRInfo.VolumeInfo }
         *     
         */
        public void setVolumeInfo(QueryCDRDetailResult.CDRInfo.VolumeInfo value) {
            this.volumeInfo = value;
        }

        /**
         * Gets the value of the chargeDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the chargeDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChargeDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryCDRDetailResult.CDRInfo.ChargeDetail }
         * 
         * 
         */
        public List<QueryCDRDetailResult.CDRInfo.ChargeDetail> getChargeDetail() {
            if (chargeDetail == null) {
                chargeDetail = new ArrayList<QueryCDRDetailResult.CDRInfo.ChargeDetail>();
            }
            return this.chargeDetail;
        }

        /**
         * Gets the value of the additionalProperty property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the additionalProperty property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAdditionalProperty().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryCDRDetailResult.CDRInfo.AdditionalProperty }
         * 
         * 
         */
        public List<QueryCDRDetailResult.CDRInfo.AdditionalProperty> getAdditionalProperty() {
            if (additionalProperty == null) {
                additionalProperty = new ArrayList<QueryCDRDetailResult.CDRInfo.AdditionalProperty>();
            }
            return this.additionalProperty;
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
         *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "code",
            "value"
        })
        public static class AdditionalProperty {

            @XmlElement(name = "Code", required = true)
            protected String code;
            @XmlElement(name = "Value", required = true)
            protected String value;

            /**
             * Gets the value of the code property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCode() {
                return code;
            }

            /**
             * Sets the value of the code property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCode(String value) {
                this.code = value;
            }

            /**
             * Gets the value of the value property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getValue() {
                return value;
            }

            /**
             * Sets the value of the value property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setValue(String value) {
                this.value = value;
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
         *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ChargeCodeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="PayAcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="PayObjClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="PayObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="PayObjID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         &lt;element name="Tax" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "chargeCode",
            "chargeCodeName",
            "chargeAmount",
            "payAcctKey",
            "payObjClass",
            "payObjType",
            "balanceTypeName",
            "payObjID",
            "offeringID",
            "planID",
            "currencyID",
            "tax"
        })
        public static class ChargeDetail {

            @XmlElement(name = "ChargeCode", required = true)
            protected String chargeCode;
            @XmlElement(name = "ChargeCodeName", required = true)
            protected String chargeCodeName;
            @XmlElement(name = "ChargeAmount")
            protected long chargeAmount;
            @XmlElement(name = "PayAcctKey", required = true)
            protected String payAcctKey;
            @XmlElement(name = "PayObjClass", required = true)
            protected String payObjClass;
            @XmlElement(name = "PayObjType", required = true)
            protected String payObjType;
            @XmlElement(name = "BalanceTypeName")
            protected String balanceTypeName;
            @XmlElement(name = "PayObjID")
            protected long payObjID;
            @XmlElement(name = "OfferingID")
            protected BigInteger offeringID;
            @XmlElement(name = "PlanID")
            protected Long planID;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;
            @XmlElement(name = "Tax")
            protected List<QueryCDRDetailResult.CDRInfo.ChargeDetail.Tax> tax;

            /**
             * Gets the value of the chargeCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getChargeCode() {
                return chargeCode;
            }

            /**
             * Sets the value of the chargeCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setChargeCode(String value) {
                this.chargeCode = value;
            }

            /**
             * Gets the value of the chargeCodeName property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getChargeCodeName() {
                return chargeCodeName;
            }

            /**
             * Sets the value of the chargeCodeName property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setChargeCodeName(String value) {
                this.chargeCodeName = value;
            }

            /**
             * Gets the value of the chargeAmount property.
             * 
             */
            public long getChargeAmount() {
                return chargeAmount;
            }

            /**
             * Sets the value of the chargeAmount property.
             * 
             */
            public void setChargeAmount(long value) {
                this.chargeAmount = value;
            }

            /**
             * Gets the value of the payAcctKey property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayAcctKey() {
                return payAcctKey;
            }

            /**
             * Sets the value of the payAcctKey property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayAcctKey(String value) {
                this.payAcctKey = value;
            }

            /**
             * Gets the value of the payObjClass property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayObjClass() {
                return payObjClass;
            }

            /**
             * Sets the value of the payObjClass property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayObjClass(String value) {
                this.payObjClass = value;
            }

            /**
             * Gets the value of the payObjType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayObjType() {
                return payObjType;
            }

            /**
             * Sets the value of the payObjType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayObjType(String value) {
                this.payObjType = value;
            }

            /**
             * Gets the value of the balanceTypeName property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceTypeName() {
                return balanceTypeName;
            }

            /**
             * Sets the value of the balanceTypeName property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceTypeName(String value) {
                this.balanceTypeName = value;
            }

            /**
             * Gets the value of the payObjID property.
             * 
             */
            public long getPayObjID() {
                return payObjID;
            }

            /**
             * Sets the value of the payObjID property.
             * 
             */
            public void setPayObjID(long value) {
                this.payObjID = value;
            }

            /**
             * Gets the value of the offeringID property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getOfferingID() {
                return offeringID;
            }

            /**
             * Sets the value of the offeringID property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setOfferingID(BigInteger value) {
                this.offeringID = value;
            }

            /**
             * Gets the value of the planID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getPlanID() {
                return planID;
            }

            /**
             * Sets the value of the planID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setPlanID(Long value) {
                this.planID = value;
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
             * Gets the value of the tax property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the tax property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTax().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRDetailResult.CDRInfo.ChargeDetail.Tax }
             * 
             * 
             */
            public List<QueryCDRDetailResult.CDRInfo.ChargeDetail.Tax> getTax() {
                if (tax == null) {
                    tax = new ArrayList<QueryCDRDetailResult.CDRInfo.ChargeDetail.Tax>();
                }
                return this.tax;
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
             *         &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
                "taxCode",
                "taxAmt"
            })
            public static class Tax {

                @XmlElement(name = "TaxCode", required = true)
                protected String taxCode;
                @XmlElement(name = "TaxAmt")
                protected long taxAmt;

                /**
                 * Gets the value of the taxCode property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTaxCode() {
                    return taxCode;
                }

                /**
                 * Sets the value of the taxCode property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTaxCode(String value) {
                    this.taxCode = value;
                }

                /**
                 * Gets the value of the taxAmt property.
                 * 
                 */
                public long getTaxAmt() {
                    return taxAmt;
                }

                /**
                 * Sets the value of the taxAmt property.
                 * 
                 */
                public void setTaxAmt(long value) {
                    this.taxAmt = value;
                }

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
         *         &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="FreeUnitId" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="OwnerType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="OwnerID" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "freeUnitList"
        })
        public static class VolumeInfo {

            @XmlElement(name = "FreeUnitList")
            protected List<QueryCDRDetailResult.CDRInfo.VolumeInfo.FreeUnitList> freeUnitList;

            /**
             * Gets the value of the freeUnitList property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the freeUnitList property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getFreeUnitList().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRDetailResult.CDRInfo.VolumeInfo.FreeUnitList }
             * 
             * 
             */
            public List<QueryCDRDetailResult.CDRInfo.VolumeInfo.FreeUnitList> getFreeUnitList() {
                if (freeUnitList == null) {
                    freeUnitList = new ArrayList<QueryCDRDetailResult.CDRInfo.VolumeInfo.FreeUnitList>();
                }
                return this.freeUnitList;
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
             *         &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="FreeUnitId" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="OwnerType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="OwnerID" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
                "amount",
                "freeUnitId",
                "ownerType",
                "ownerID"
            })
            public static class FreeUnitList {

                @XmlElement(name = "FreeUnitType", required = true)
                protected String freeUnitType;
                @XmlElement(name = "FreeUnitTypeName")
                protected String freeUnitTypeName;
                @XmlElement(name = "Amount")
                protected long amount;
                @XmlElement(name = "FreeUnitId")
                protected long freeUnitId;
                @XmlElement(name = "OwnerType", required = true)
                protected String ownerType;
                @XmlElement(name = "OwnerID")
                protected long ownerID;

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
                 * Gets the value of the amount property.
                 * 
                 */
                public long getAmount() {
                    return amount;
                }

                /**
                 * Sets the value of the amount property.
                 * 
                 */
                public void setAmount(long value) {
                    this.amount = value;
                }

                /**
                 * Gets the value of the freeUnitId property.
                 * 
                 */
                public long getFreeUnitId() {
                    return freeUnitId;
                }

                /**
                 * Sets the value of the freeUnitId property.
                 * 
                 */
                public void setFreeUnitId(long value) {
                    this.freeUnitId = value;
                }

                /**
                 * Gets the value of the ownerType property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getOwnerType() {
                    return ownerType;
                }

                /**
                 * Sets the value of the ownerType property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setOwnerType(String value) {
                    this.ownerType = value;
                }

                /**
                 * Gets the value of the ownerID property.
                 * 
                 */
                public long getOwnerID() {
                    return ownerID;
                }

                /**
                 * Sets the value of the ownerID property.
                 * 
                 */
                public void setOwnerID(long value) {
                    this.ownerID = value;
                }

            }

        }

    }

}
