
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.CustAccessCode;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;


/**
 * <p>Java class for ExchangeAcctRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExchangeAcctRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ExchangeObj">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="SubAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SubAccessCode"/>
 *                   &lt;element name="AcctAccessCode">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
 *                           &lt;sequence>
 *                             &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/extension>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="CustAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}CustAccessCode"/>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="ExchangeSrcInfo">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="BalanceInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="FreeUnitInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="ExchangeDestInfo">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="BalanceInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="FreeUnitInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="ExchangeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="HandlingChargeFlag" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExchangeAcctRequest", propOrder = {
    "exchangeObj",
    "exchangeSrcInfo",
    "exchangeDestInfo",
    "exchangeAmt",
    "handlingChargeFlag",
    "additionalProperty"
})
public class ExchangeAcctRequest {

    @XmlElement(name = "ExchangeObj", required = true)
    protected ExchangeAcctRequest.ExchangeObj exchangeObj;
    @XmlElement(name = "ExchangeSrcInfo", required = true)
    protected ExchangeAcctRequest.ExchangeSrcInfo exchangeSrcInfo;
    @XmlElement(name = "ExchangeDestInfo", required = true)
    protected ExchangeAcctRequest.ExchangeDestInfo exchangeDestInfo;
    @XmlElement(name = "ExchangeAmt")
    protected long exchangeAmt;
    @XmlElement(name = "HandlingChargeFlag")
    protected Long handlingChargeFlag;
    @XmlElement(name = "AdditionalProperty")
    protected List<SimpleProperty> additionalProperty;

    /**
     * Gets the value of the exchangeObj property.
     * 
     * @return
     *     possible object is
     *     {@link ExchangeAcctRequest.ExchangeObj }
     *     
     */
    public ExchangeAcctRequest.ExchangeObj getExchangeObj() {
        return exchangeObj;
    }

    /**
     * Sets the value of the exchangeObj property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExchangeAcctRequest.ExchangeObj }
     *     
     */
    public void setExchangeObj(ExchangeAcctRequest.ExchangeObj value) {
        this.exchangeObj = value;
    }

    /**
     * Gets the value of the exchangeSrcInfo property.
     * 
     * @return
     *     possible object is
     *     {@link ExchangeAcctRequest.ExchangeSrcInfo }
     *     
     */
    public ExchangeAcctRequest.ExchangeSrcInfo getExchangeSrcInfo() {
        return exchangeSrcInfo;
    }

    /**
     * Sets the value of the exchangeSrcInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExchangeAcctRequest.ExchangeSrcInfo }
     *     
     */
    public void setExchangeSrcInfo(ExchangeAcctRequest.ExchangeSrcInfo value) {
        this.exchangeSrcInfo = value;
    }

    /**
     * Gets the value of the exchangeDestInfo property.
     * 
     * @return
     *     possible object is
     *     {@link ExchangeAcctRequest.ExchangeDestInfo }
     *     
     */
    public ExchangeAcctRequest.ExchangeDestInfo getExchangeDestInfo() {
        return exchangeDestInfo;
    }

    /**
     * Sets the value of the exchangeDestInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExchangeAcctRequest.ExchangeDestInfo }
     *     
     */
    public void setExchangeDestInfo(ExchangeAcctRequest.ExchangeDestInfo value) {
        this.exchangeDestInfo = value;
    }

    /**
     * Gets the value of the exchangeAmt property.
     * 
     */
    public long getExchangeAmt() {
        return exchangeAmt;
    }

    /**
     * Sets the value of the exchangeAmt property.
     * 
     */
    public void setExchangeAmt(long value) {
        this.exchangeAmt = value;
    }

    /**
     * Gets the value of the handlingChargeFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHandlingChargeFlag() {
        return handlingChargeFlag;
    }

    /**
     * Sets the value of the handlingChargeFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHandlingChargeFlag(Long value) {
        this.handlingChargeFlag = value;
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
     * {@link SimpleProperty }
     * 
     * 
     */
    public List<SimpleProperty> getAdditionalProperty() {
        if (additionalProperty == null) {
            additionalProperty = new ArrayList<SimpleProperty>();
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
     *       &lt;choice>
     *         &lt;element name="BalanceInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="FreeUnitInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/choice>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "balanceInfo",
        "freeUnitInfo"
    })
    public static class ExchangeDestInfo {

        @XmlElement(name = "BalanceInfo")
        protected ExchangeAcctRequest.ExchangeDestInfo.BalanceInfo balanceInfo;
        @XmlElement(name = "FreeUnitInfo")
        protected ExchangeAcctRequest.ExchangeDestInfo.FreeUnitInfo freeUnitInfo;

        /**
         * Gets the value of the balanceInfo property.
         * 
         * @return
         *     possible object is
         *     {@link ExchangeAcctRequest.ExchangeDestInfo.BalanceInfo }
         *     
         */
        public ExchangeAcctRequest.ExchangeDestInfo.BalanceInfo getBalanceInfo() {
            return balanceInfo;
        }

        /**
         * Sets the value of the balanceInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExchangeAcctRequest.ExchangeDestInfo.BalanceInfo }
         *     
         */
        public void setBalanceInfo(ExchangeAcctRequest.ExchangeDestInfo.BalanceInfo value) {
            this.balanceInfo = value;
        }

        /**
         * Gets the value of the freeUnitInfo property.
         * 
         * @return
         *     possible object is
         *     {@link ExchangeAcctRequest.ExchangeDestInfo.FreeUnitInfo }
         *     
         */
        public ExchangeAcctRequest.ExchangeDestInfo.FreeUnitInfo getFreeUnitInfo() {
            return freeUnitInfo;
        }

        /**
         * Sets the value of the freeUnitInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExchangeAcctRequest.ExchangeDestInfo.FreeUnitInfo }
         *     
         */
        public void setFreeUnitInfo(ExchangeAcctRequest.ExchangeDestInfo.FreeUnitInfo value) {
            this.freeUnitInfo = value;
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
         *         &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "balanceID",
            "balanceType"
        })
        public static class BalanceInfo {

            @XmlElement(name = "BalanceID")
            protected Long balanceID;
            @XmlElement(name = "BalanceType", required = true)
            protected String balanceType;

            /**
             * Gets the value of the balanceID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getBalanceID() {
                return balanceID;
            }

            /**
             * Sets the value of the balanceID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setBalanceID(Long value) {
                this.balanceID = value;
            }

            /**
             * Gets the value of the balanceType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceType() {
                return balanceType;
            }

            /**
             * Sets the value of the balanceType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceType(String value) {
                this.balanceType = value;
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
         *         &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "freeUnitType"
        })
        public static class FreeUnitInfo {

            @XmlElement(name = "FreeUnitInstanceID")
            protected Long freeUnitInstanceID;
            @XmlElement(name = "FreeUnitType", required = true)
            protected String freeUnitType;

            /**
             * Gets the value of the freeUnitInstanceID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getFreeUnitInstanceID() {
                return freeUnitInstanceID;
            }

            /**
             * Sets the value of the freeUnitInstanceID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setFreeUnitInstanceID(Long value) {
                this.freeUnitInstanceID = value;
            }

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
     *       &lt;choice>
     *         &lt;element name="SubAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SubAccessCode"/>
     *         &lt;element name="AcctAccessCode">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
     *                 &lt;sequence>
     *                   &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/extension>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="CustAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}CustAccessCode"/>
     *       &lt;/choice>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "subAccessCode",
        "acctAccessCode",
        "custAccessCode"
    })
    public static class ExchangeObj {

        @XmlElement(name = "SubAccessCode")
        protected SubAccessCode subAccessCode;
        @XmlElement(name = "AcctAccessCode")
        protected ExchangeAcctRequest.ExchangeObj.AcctAccessCode acctAccessCode;
        @XmlElement(name = "CustAccessCode")
        protected CustAccessCode custAccessCode;

        /**
         * Gets the value of the subAccessCode property.
         * 
         * @return
         *     possible object is
         *     {@link SubAccessCode }
         *     
         */
        public SubAccessCode getSubAccessCode() {
            return subAccessCode;
        }

        /**
         * Sets the value of the subAccessCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link SubAccessCode }
         *     
         */
        public void setSubAccessCode(SubAccessCode value) {
            this.subAccessCode = value;
        }

        /**
         * Gets the value of the acctAccessCode property.
         * 
         * @return
         *     possible object is
         *     {@link ExchangeAcctRequest.ExchangeObj.AcctAccessCode }
         *     
         */
        public ExchangeAcctRequest.ExchangeObj.AcctAccessCode getAcctAccessCode() {
            return acctAccessCode;
        }

        /**
         * Sets the value of the acctAccessCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExchangeAcctRequest.ExchangeObj.AcctAccessCode }
         *     
         */
        public void setAcctAccessCode(ExchangeAcctRequest.ExchangeObj.AcctAccessCode value) {
            this.acctAccessCode = value;
        }

        /**
         * Gets the value of the custAccessCode property.
         * 
         * @return
         *     possible object is
         *     {@link CustAccessCode }
         *     
         */
        public CustAccessCode getCustAccessCode() {
            return custAccessCode;
        }

        /**
         * Sets the value of the custAccessCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link CustAccessCode }
         *     
         */
        public void setCustAccessCode(CustAccessCode value) {
            this.custAccessCode = value;
        }


        /**
         * <p>Java class for anonymous complex type.
         * 
         * <p>The following schema fragment specifies the expected content contained within this class.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
         *       &lt;sequence>
         *         &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       &lt;/sequence>
         *     &lt;/extension>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "payType"
        })
        public static class AcctAccessCode
            extends com.huawei.cbs.ar.wsservice.arcommon.AcctAccessCode
        {

            @XmlElement(name = "PayType")
            protected String payType;

            /**
             * Gets the value of the payType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayType() {
                return payType;
            }

            /**
             * Sets the value of the payType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayType(String value) {
                this.payType = value;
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
     *       &lt;choice>
     *         &lt;element name="BalanceInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="FreeUnitInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/choice>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "balanceInfo",
        "freeUnitInfo"
    })
    public static class ExchangeSrcInfo {

        @XmlElement(name = "BalanceInfo")
        protected ExchangeAcctRequest.ExchangeSrcInfo.BalanceInfo balanceInfo;
        @XmlElement(name = "FreeUnitInfo")
        protected ExchangeAcctRequest.ExchangeSrcInfo.FreeUnitInfo freeUnitInfo;

        /**
         * Gets the value of the balanceInfo property.
         * 
         * @return
         *     possible object is
         *     {@link ExchangeAcctRequest.ExchangeSrcInfo.BalanceInfo }
         *     
         */
        public ExchangeAcctRequest.ExchangeSrcInfo.BalanceInfo getBalanceInfo() {
            return balanceInfo;
        }

        /**
         * Sets the value of the balanceInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExchangeAcctRequest.ExchangeSrcInfo.BalanceInfo }
         *     
         */
        public void setBalanceInfo(ExchangeAcctRequest.ExchangeSrcInfo.BalanceInfo value) {
            this.balanceInfo = value;
        }

        /**
         * Gets the value of the freeUnitInfo property.
         * 
         * @return
         *     possible object is
         *     {@link ExchangeAcctRequest.ExchangeSrcInfo.FreeUnitInfo }
         *     
         */
        public ExchangeAcctRequest.ExchangeSrcInfo.FreeUnitInfo getFreeUnitInfo() {
            return freeUnitInfo;
        }

        /**
         * Sets the value of the freeUnitInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExchangeAcctRequest.ExchangeSrcInfo.FreeUnitInfo }
         *     
         */
        public void setFreeUnitInfo(ExchangeAcctRequest.ExchangeSrcInfo.FreeUnitInfo value) {
            this.freeUnitInfo = value;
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
         *         &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "balanceID",
            "balanceType"
        })
        public static class BalanceInfo {

            @XmlElement(name = "BalanceID")
            protected Long balanceID;
            @XmlElement(name = "BalanceType", required = true)
            protected String balanceType;

            /**
             * Gets the value of the balanceID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getBalanceID() {
                return balanceID;
            }

            /**
             * Sets the value of the balanceID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setBalanceID(Long value) {
                this.balanceID = value;
            }

            /**
             * Gets the value of the balanceType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceType() {
                return balanceType;
            }

            /**
             * Sets the value of the balanceType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceType(String value) {
                this.balanceType = value;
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
         *         &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "freeUnitType"
        })
        public static class FreeUnitInfo {

            @XmlElement(name = "FreeUnitInstanceID")
            protected Long freeUnitInstanceID;
            @XmlElement(name = "FreeUnitType", required = true)
            protected String freeUnitType;

            /**
             * Gets the value of the freeUnitInstanceID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getFreeUnitInstanceID() {
                return freeUnitInstanceID;
            }

            /**
             * Sets the value of the freeUnitInstanceID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setFreeUnitInstanceID(Long value) {
                this.freeUnitInstanceID = value;
            }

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

        }

    }

}
