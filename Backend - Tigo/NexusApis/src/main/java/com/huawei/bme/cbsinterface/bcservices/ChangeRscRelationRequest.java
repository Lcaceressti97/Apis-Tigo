
package com.huawei.bme.cbsinterface.bcservices;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;


/**
 * <p>Java class for ChangeRscRelationRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ChangeRscRelationRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SubAccessCode">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;extension base="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode">
 *               &lt;/extension>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="RscRelation">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AddRelation" type="{http://www.huawei.com/bme/cbsinterface/bccommon}RscRelation" minOccurs="0"/>
 *                   &lt;element name="DelRelation" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="RelationDestIdentify">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;choice>
 *                                       &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
 *                                     &lt;/choice>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
 *                             &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="StartTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
 *                             &lt;element name="EndTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="ModRelation" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="RelationDestIdentify">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;choice>
 *                                       &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
 *                                     &lt;/choice>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="OldRelation" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
 *                                       &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="NewRelation">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
 *                                       &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ShareLimit" minOccurs="0">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="LimitCycleType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="LimitValue" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                                 &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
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
@XmlType(name = "ChangeRscRelationRequest", propOrder = {
    "subAccessCode",
    "rscRelation"
})
public class ChangeRscRelationRequest {

    @XmlElement(name = "SubAccessCode", required = true)
    protected ChangeRscRelationRequest.SubAccessCode subAccessCode;
    @XmlElement(name = "RscRelation", required = true)
    protected ChangeRscRelationRequest.RscRelation rscRelation;

    /**
     * Gets the value of the subAccessCode property.
     * 
     * @return
     *     possible object is
     *     {@link ChangeRscRelationRequest.SubAccessCode }
     *     
     */
    public ChangeRscRelationRequest.SubAccessCode getSubAccessCode() {
        return subAccessCode;
    }

    /**
     * Sets the value of the subAccessCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeRscRelationRequest.SubAccessCode }
     *     
     */
    public void setSubAccessCode(ChangeRscRelationRequest.SubAccessCode value) {
        this.subAccessCode = value;
    }

    /**
     * Gets the value of the rscRelation property.
     * 
     * @return
     *     possible object is
     *     {@link ChangeRscRelationRequest.RscRelation }
     *     
     */
    public ChangeRscRelationRequest.RscRelation getRscRelation() {
        return rscRelation;
    }

    /**
     * Sets the value of the rscRelation property.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeRscRelationRequest.RscRelation }
     *     
     */
    public void setRscRelation(ChangeRscRelationRequest.RscRelation value) {
        this.rscRelation = value;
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
     *         &lt;element name="AddRelation" type="{http://www.huawei.com/bme/cbsinterface/bccommon}RscRelation" minOccurs="0"/>
     *         &lt;element name="DelRelation" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="RelationDestIdentify">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;choice>
     *                             &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
     *                           &lt;/choice>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
     *                   &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="StartTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
     *                   &lt;element name="EndTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="ModRelation" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="RelationDestIdentify">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;choice>
     *                             &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
     *                           &lt;/choice>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="OldRelation" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
     *                             &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="NewRelation">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
     *                             &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ShareLimit" minOccurs="0">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="LimitCycleType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="LimitValue" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                                       &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
        "addRelation",
        "delRelation",
        "modRelation"
    })
    public static class RscRelation {

        @XmlElement(name = "AddRelation")
        protected com.huawei.bme.cbsinterface.bccommon.RscRelation addRelation;
        @XmlElement(name = "DelRelation")
        protected ChangeRscRelationRequest.RscRelation.DelRelation delRelation;
        @XmlElement(name = "ModRelation")
        protected ChangeRscRelationRequest.RscRelation.ModRelation modRelation;

        /**
         * Gets the value of the addRelation property.
         * 
         * @return
         *     possible object is
         *     {@link com.huawei.bme.cbsinterface.bccommon.RscRelation }
         *     
         */
        public com.huawei.bme.cbsinterface.bccommon.RscRelation getAddRelation() {
            return addRelation;
        }

        /**
         * Sets the value of the addRelation property.
         * 
         * @param value
         *     allowed object is
         *     {@link com.huawei.bme.cbsinterface.bccommon.RscRelation }
         *     
         */
        public void setAddRelation(com.huawei.bme.cbsinterface.bccommon.RscRelation value) {
            this.addRelation = value;
        }

        /**
         * Gets the value of the delRelation property.
         * 
         * @return
         *     possible object is
         *     {@link ChangeRscRelationRequest.RscRelation.DelRelation }
         *     
         */
        public ChangeRscRelationRequest.RscRelation.DelRelation getDelRelation() {
            return delRelation;
        }

        /**
         * Sets the value of the delRelation property.
         * 
         * @param value
         *     allowed object is
         *     {@link ChangeRscRelationRequest.RscRelation.DelRelation }
         *     
         */
        public void setDelRelation(ChangeRscRelationRequest.RscRelation.DelRelation value) {
            this.delRelation = value;
        }

        /**
         * Gets the value of the modRelation property.
         * 
         * @return
         *     possible object is
         *     {@link ChangeRscRelationRequest.RscRelation.ModRelation }
         *     
         */
        public ChangeRscRelationRequest.RscRelation.ModRelation getModRelation() {
            return modRelation;
        }

        /**
         * Sets the value of the modRelation property.
         * 
         * @param value
         *     allowed object is
         *     {@link ChangeRscRelationRequest.RscRelation.ModRelation }
         *     
         */
        public void setModRelation(ChangeRscRelationRequest.RscRelation.ModRelation value) {
            this.modRelation = value;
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
         *         &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="RelationDestIdentify">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;choice>
         *                   &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
         *                 &lt;/choice>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
         *         &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="StartTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
         *         &lt;element name="EndTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime" minOccurs="0"/>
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
            "relationObjType",
            "relationDestIdentify",
            "offeringKey",
            "shareRule",
            "startTime",
            "endTime"
        })
        public static class DelRelation {

            @XmlElement(name = "RelationObjType", required = true)
            protected String relationObjType;
            @XmlElement(name = "RelationDestIdentify", required = true)
            protected ChangeRscRelationRequest.RscRelation.DelRelation.RelationDestIdentify relationDestIdentify;
            @XmlElement(name = "OfferingKey")
            protected OfferingKey offeringKey;
            @XmlElement(name = "ShareRule")
            protected String shareRule;
            @XmlElement(name = "StartTime")
            protected String startTime;
            @XmlElement(name = "EndTime")
            protected String endTime;

            /**
             * Gets the value of the relationObjType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRelationObjType() {
                return relationObjType;
            }

            /**
             * Sets the value of the relationObjType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRelationObjType(String value) {
                this.relationObjType = value;
            }

            /**
             * Gets the value of the relationDestIdentify property.
             * 
             * @return
             *     possible object is
             *     {@link ChangeRscRelationRequest.RscRelation.DelRelation.RelationDestIdentify }
             *     
             */
            public ChangeRscRelationRequest.RscRelation.DelRelation.RelationDestIdentify getRelationDestIdentify() {
                return relationDestIdentify;
            }

            /**
             * Sets the value of the relationDestIdentify property.
             * 
             * @param value
             *     allowed object is
             *     {@link ChangeRscRelationRequest.RscRelation.DelRelation.RelationDestIdentify }
             *     
             */
            public void setRelationDestIdentify(ChangeRscRelationRequest.RscRelation.DelRelation.RelationDestIdentify value) {
                this.relationDestIdentify = value;
            }

            /**
             * Gets the value of the offeringKey property.
             * 
             * @return
             *     possible object is
             *     {@link OfferingKey }
             *     
             */
            public OfferingKey getOfferingKey() {
                return offeringKey;
            }

            /**
             * Sets the value of the offeringKey property.
             * 
             * @param value
             *     allowed object is
             *     {@link OfferingKey }
             *     
             */
            public void setOfferingKey(OfferingKey value) {
                this.offeringKey = value;
            }

            /**
             * Gets the value of the shareRule property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getShareRule() {
                return shareRule;
            }

            /**
             * Sets the value of the shareRule property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setShareRule(String value) {
                this.shareRule = value;
            }

            /**
             * Gets the value of the startTime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getStartTime() {
                return startTime;
            }

            /**
             * Sets the value of the startTime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setStartTime(String value) {
                this.startTime = value;
            }

            /**
             * Gets the value of the endTime property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEndTime() {
                return endTime;
            }

            /**
             * Sets the value of the endTime property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEndTime(String value) {
                this.endTime = value;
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
             *         &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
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
                "subIdentify"
            })
            public static class RelationDestIdentify {

                @XmlElement(name = "SubIdentify")
                protected com.huawei.bme.cbsinterface.bccommon.SubAccessCode subIdentify;

                /**
                 * Gets the value of the subIdentify property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link com.huawei.bme.cbsinterface.bccommon.SubAccessCode }
                 *     
                 */
                public com.huawei.bme.cbsinterface.bccommon.SubAccessCode getSubIdentify() {
                    return subIdentify;
                }

                /**
                 * Sets the value of the subIdentify property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link com.huawei.bme.cbsinterface.bccommon.SubAccessCode }
                 *     
                 */
                public void setSubIdentify(com.huawei.bme.cbsinterface.bccommon.SubAccessCode value) {
                    this.subIdentify = value;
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
         *         &lt;element name="RelationObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="RelationDestIdentify">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;choice>
         *                   &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
         *                 &lt;/choice>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="OldRelation" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
         *                   &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="NewRelation">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
         *                   &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ShareLimit" minOccurs="0">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="LimitCycleType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="LimitValue" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
        @XmlType(name = "", propOrder = {
            "relationObjType",
            "relationDestIdentify",
            "oldRelation",
            "newRelation"
        })
        public static class ModRelation {

            @XmlElement(name = "RelationObjType", required = true)
            protected String relationObjType;
            @XmlElement(name = "RelationDestIdentify", required = true)
            protected ChangeRscRelationRequest.RscRelation.ModRelation.RelationDestIdentify relationDestIdentify;
            @XmlElement(name = "OldRelation")
            protected ChangeRscRelationRequest.RscRelation.ModRelation.OldRelation oldRelation;
            @XmlElement(name = "NewRelation", required = true)
            protected ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation newRelation;

            /**
             * Gets the value of the relationObjType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRelationObjType() {
                return relationObjType;
            }

            /**
             * Sets the value of the relationObjType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRelationObjType(String value) {
                this.relationObjType = value;
            }

            /**
             * Gets the value of the relationDestIdentify property.
             * 
             * @return
             *     possible object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.RelationDestIdentify }
             *     
             */
            public ChangeRscRelationRequest.RscRelation.ModRelation.RelationDestIdentify getRelationDestIdentify() {
                return relationDestIdentify;
            }

            /**
             * Sets the value of the relationDestIdentify property.
             * 
             * @param value
             *     allowed object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.RelationDestIdentify }
             *     
             */
            public void setRelationDestIdentify(ChangeRscRelationRequest.RscRelation.ModRelation.RelationDestIdentify value) {
                this.relationDestIdentify = value;
            }

            /**
             * Gets the value of the oldRelation property.
             * 
             * @return
             *     possible object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.OldRelation }
             *     
             */
            public ChangeRscRelationRequest.RscRelation.ModRelation.OldRelation getOldRelation() {
                return oldRelation;
            }

            /**
             * Sets the value of the oldRelation property.
             * 
             * @param value
             *     allowed object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.OldRelation }
             *     
             */
            public void setOldRelation(ChangeRscRelationRequest.RscRelation.ModRelation.OldRelation value) {
                this.oldRelation = value;
            }

            /**
             * Gets the value of the newRelation property.
             * 
             * @return
             *     possible object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation }
             *     
             */
            public ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation getNewRelation() {
                return newRelation;
            }

            /**
             * Sets the value of the newRelation property.
             * 
             * @param value
             *     allowed object is
             *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation }
             *     
             */
            public void setNewRelation(ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation value) {
                this.newRelation = value;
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
             *         &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
             *         &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ShareLimit" minOccurs="0">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="LimitCycleType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="LimitValue" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
                "offeringKey",
                "shareRule",
                "shareLimit"
            })
            public static class NewRelation {

                @XmlElement(name = "OfferingKey")
                protected OfferingKey offeringKey;
                @XmlElement(name = "ShareRule")
                protected String shareRule;
                @XmlElement(name = "ShareLimit")
                protected ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation.ShareLimit shareLimit;

                /**
                 * Gets the value of the offeringKey property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link OfferingKey }
                 *     
                 */
                public OfferingKey getOfferingKey() {
                    return offeringKey;
                }

                /**
                 * Sets the value of the offeringKey property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link OfferingKey }
                 *     
                 */
                public void setOfferingKey(OfferingKey value) {
                    this.offeringKey = value;
                }

                /**
                 * Gets the value of the shareRule property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getShareRule() {
                    return shareRule;
                }

                /**
                 * Sets the value of the shareRule property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setShareRule(String value) {
                    this.shareRule = value;
                }

                /**
                 * Gets the value of the shareLimit property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation.ShareLimit }
                 *     
                 */
                public ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation.ShareLimit getShareLimit() {
                    return shareLimit;
                }

                /**
                 * Sets the value of the shareLimit property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation.ShareLimit }
                 *     
                 */
                public void setShareLimit(ChangeRscRelationRequest.RscRelation.ModRelation.NewRelation.ShareLimit value) {
                    this.shareLimit = value;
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
                 *         &lt;element name="LimitCycleType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="LimitValue" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
                 *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
                    "limitCycleType",
                    "limitValue",
                    "measureUnit"
                })
                public static class ShareLimit {

                    @XmlElement(name = "LimitCycleType")
                    protected String limitCycleType;
                    @XmlElement(name = "LimitValue")
                    protected Long limitValue;
                    @XmlElement(name = "MeasureUnit")
                    protected BigInteger measureUnit;

                    /**
                     * Gets the value of the limitCycleType property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getLimitCycleType() {
                        return limitCycleType;
                    }

                    /**
                     * Sets the value of the limitCycleType property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setLimitCycleType(String value) {
                        this.limitCycleType = value;
                    }

                    /**
                     * Gets the value of the limitValue property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link Long }
                     *     
                     */
                    public Long getLimitValue() {
                        return limitValue;
                    }

                    /**
                     * Sets the value of the limitValue property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Long }
                     *     
                     */
                    public void setLimitValue(Long value) {
                        this.limitValue = value;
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
             *         &lt;element name="OfferingKey" type="{http://www.huawei.com/bme/cbsinterface/bccommon}OfferingKey" minOccurs="0"/>
             *         &lt;element name="ShareRule" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "offeringKey",
                "shareRule"
            })
            public static class OldRelation {

                @XmlElement(name = "OfferingKey")
                protected OfferingKey offeringKey;
                @XmlElement(name = "ShareRule")
                protected String shareRule;

                /**
                 * Gets the value of the offeringKey property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link OfferingKey }
                 *     
                 */
                public OfferingKey getOfferingKey() {
                    return offeringKey;
                }

                /**
                 * Sets the value of the offeringKey property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link OfferingKey }
                 *     
                 */
                public void setOfferingKey(OfferingKey value) {
                    this.offeringKey = value;
                }

                /**
                 * Gets the value of the shareRule property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getShareRule() {
                    return shareRule;
                }

                /**
                 * Sets the value of the shareRule property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setShareRule(String value) {
                    this.shareRule = value;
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
             *         &lt;element name="SubIdentify" type="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode"/>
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
                "subIdentify"
            })
            public static class RelationDestIdentify {

                @XmlElement(name = "SubIdentify")
                protected com.huawei.bme.cbsinterface.bccommon.SubAccessCode subIdentify;

                /**
                 * Gets the value of the subIdentify property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link com.huawei.bme.cbsinterface.bccommon.SubAccessCode }
                 *     
                 */
                public com.huawei.bme.cbsinterface.bccommon.SubAccessCode getSubIdentify() {
                    return subIdentify;
                }

                /**
                 * Sets the value of the subIdentify property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link com.huawei.bme.cbsinterface.bccommon.SubAccessCode }
                 *     
                 */
                public void setSubIdentify(com.huawei.bme.cbsinterface.bccommon.SubAccessCode value) {
                    this.subIdentify = value;
                }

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
     *     &lt;extension base="{http://www.huawei.com/bme/cbsinterface/bccommon}SubAccessCode">
     *     &lt;/extension>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class SubAccessCode
        extends com.huawei.bme.cbsinterface.bccommon.SubAccessCode
    {


    }

}
