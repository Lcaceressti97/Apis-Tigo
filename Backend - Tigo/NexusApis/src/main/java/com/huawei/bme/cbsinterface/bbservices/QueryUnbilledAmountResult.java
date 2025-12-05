
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bbcommon.SimpleProperty;


/**
 * <p>Java class for QueryUnbilledAmountResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryUnbilledAmountResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="UnbilledAmountList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BillChargeID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ObjKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="UnbilledInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;choice>
 *                             &lt;element name="RecurringCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="NRecurringCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="UsageCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Adjustment">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="BillMediumCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="MinCommitmentCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Discount">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Tax">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="CustomizedCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/choice>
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
@XmlType(name = "QueryUnbilledAmountResult", propOrder = {
    "unbilledAmountList"
})
public class QueryUnbilledAmountResult {

    @XmlElement(name = "UnbilledAmountList")
    protected List<QueryUnbilledAmountResult.UnbilledAmountList> unbilledAmountList;

    /**
     * Gets the value of the unbilledAmountList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the unbilledAmountList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUnbilledAmountList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryUnbilledAmountResult.UnbilledAmountList }
     * 
     * 
     */
    public List<QueryUnbilledAmountResult.UnbilledAmountList> getUnbilledAmountList() {
        if (unbilledAmountList == null) {
            unbilledAmountList = new ArrayList<QueryUnbilledAmountResult.UnbilledAmountList>();
        }
        return this.unbilledAmountList;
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
     *         &lt;element name="BillChargeID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ObjKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="UnbilledInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;choice>
     *                   &lt;element name="RecurringCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="NRecurringCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="UsageCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Adjustment">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="BillMediumCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="MinCommitmentCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Discount">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Tax">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="CustomizedCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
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
        "billChargeID",
        "billCycleID",
        "custKey",
        "acctKey",
        "objType",
        "objKey",
        "primaryIdentity",
        "category",
        "unbilledInfo"
    })
    public static class UnbilledAmountList {

        @XmlElement(name = "BillChargeID")
        protected long billChargeID;
        @XmlElement(name = "BillCycleID", required = true)
        protected String billCycleID;
        @XmlElement(name = "CustKey", required = true)
        protected String custKey;
        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "ObjType", required = true)
        protected String objType;
        @XmlElement(name = "ObjKey", required = true)
        protected String objKey;
        @XmlElement(name = "PrimaryIdentity")
        protected String primaryIdentity;
        @XmlElement(name = "Category", required = true)
        protected String category;
        @XmlElement(name = "UnbilledInfo", required = true)
        protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo unbilledInfo;

        /**
         * Gets the value of the billChargeID property.
         * 
         */
        public long getBillChargeID() {
            return billChargeID;
        }

        /**
         * Sets the value of the billChargeID property.
         * 
         */
        public void setBillChargeID(long value) {
            this.billChargeID = value;
        }

        /**
         * Gets the value of the billCycleID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleID() {
            return billCycleID;
        }

        /**
         * Sets the value of the billCycleID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleID(String value) {
            this.billCycleID = value;
        }

        /**
         * Gets the value of the custKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCustKey() {
            return custKey;
        }

        /**
         * Sets the value of the custKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCustKey(String value) {
            this.custKey = value;
        }

        /**
         * Gets the value of the acctKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAcctKey() {
            return acctKey;
        }

        /**
         * Sets the value of the acctKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAcctKey(String value) {
            this.acctKey = value;
        }

        /**
         * Gets the value of the objType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getObjType() {
            return objType;
        }

        /**
         * Sets the value of the objType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setObjType(String value) {
            this.objType = value;
        }

        /**
         * Gets the value of the objKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getObjKey() {
            return objKey;
        }

        /**
         * Sets the value of the objKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setObjKey(String value) {
            this.objKey = value;
        }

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
         * Gets the value of the category property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCategory() {
            return category;
        }

        /**
         * Sets the value of the category property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCategory(String value) {
            this.category = value;
        }

        /**
         * Gets the value of the unbilledInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo }
         *     
         */
        public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo getUnbilledInfo() {
            return unbilledInfo;
        }

        /**
         * Sets the value of the unbilledInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo }
         *     
         */
        public void setUnbilledInfo(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo value) {
            this.unbilledInfo = value;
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
         *         &lt;element name="RecurringCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="NRecurringCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="UsageCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Adjustment">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="BillMediumCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="MinCommitmentCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Discount">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Tax">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="CustomizedCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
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
            "recurringCharge",
            "nRecurringCharge",
            "usageCharge",
            "adjustment",
            "billMediumCharge",
            "minCommitmentCharge",
            "discount",
            "tax",
            "customizedCharge"
        })
        public static class UnbilledInfo {

            @XmlElement(name = "RecurringCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.RecurringCharge recurringCharge;
            @XmlElement(name = "NRecurringCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.NRecurringCharge nRecurringCharge;
            @XmlElement(name = "UsageCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.UsageCharge usageCharge;
            @XmlElement(name = "Adjustment")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Adjustment adjustment;
            @XmlElement(name = "BillMediumCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.BillMediumCharge billMediumCharge;
            @XmlElement(name = "MinCommitmentCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.MinCommitmentCharge minCommitmentCharge;
            @XmlElement(name = "Discount")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Discount discount;
            @XmlElement(name = "Tax")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Tax tax;
            @XmlElement(name = "CustomizedCharge")
            protected QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.CustomizedCharge customizedCharge;

            /**
             * Gets the value of the recurringCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.RecurringCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.RecurringCharge getRecurringCharge() {
                return recurringCharge;
            }

            /**
             * Sets the value of the recurringCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.RecurringCharge }
             *     
             */
            public void setRecurringCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.RecurringCharge value) {
                this.recurringCharge = value;
            }

            /**
             * Gets the value of the nRecurringCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.NRecurringCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.NRecurringCharge getNRecurringCharge() {
                return nRecurringCharge;
            }

            /**
             * Sets the value of the nRecurringCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.NRecurringCharge }
             *     
             */
            public void setNRecurringCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.NRecurringCharge value) {
                this.nRecurringCharge = value;
            }

            /**
             * Gets the value of the usageCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.UsageCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.UsageCharge getUsageCharge() {
                return usageCharge;
            }

            /**
             * Sets the value of the usageCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.UsageCharge }
             *     
             */
            public void setUsageCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.UsageCharge value) {
                this.usageCharge = value;
            }

            /**
             * Gets the value of the adjustment property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Adjustment }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Adjustment getAdjustment() {
                return adjustment;
            }

            /**
             * Sets the value of the adjustment property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Adjustment }
             *     
             */
            public void setAdjustment(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Adjustment value) {
                this.adjustment = value;
            }

            /**
             * Gets the value of the billMediumCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.BillMediumCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.BillMediumCharge getBillMediumCharge() {
                return billMediumCharge;
            }

            /**
             * Sets the value of the billMediumCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.BillMediumCharge }
             *     
             */
            public void setBillMediumCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.BillMediumCharge value) {
                this.billMediumCharge = value;
            }

            /**
             * Gets the value of the minCommitmentCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.MinCommitmentCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.MinCommitmentCharge getMinCommitmentCharge() {
                return minCommitmentCharge;
            }

            /**
             * Sets the value of the minCommitmentCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.MinCommitmentCharge }
             *     
             */
            public void setMinCommitmentCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.MinCommitmentCharge value) {
                this.minCommitmentCharge = value;
            }

            /**
             * Gets the value of the discount property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Discount }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Discount getDiscount() {
                return discount;
            }

            /**
             * Sets the value of the discount property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Discount }
             *     
             */
            public void setDiscount(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Discount value) {
                this.discount = value;
            }

            /**
             * Gets the value of the tax property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Tax }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Tax getTax() {
                return tax;
            }

            /**
             * Sets the value of the tax property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Tax }
             *     
             */
            public void setTax(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.Tax value) {
                this.tax = value;
            }

            /**
             * Gets the value of the customizedCharge property.
             * 
             * @return
             *     possible object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.CustomizedCharge }
             *     
             */
            public QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.CustomizedCharge getCustomizedCharge() {
                return customizedCharge;
            }

            /**
             * Sets the value of the customizedCharge property.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.CustomizedCharge }
             *     
             */
            public void setCustomizedCharge(QueryUnbilledAmountResult.UnbilledAmountList.UnbilledInfo.CustomizedCharge value) {
                this.customizedCharge = value;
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
             *         &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "adjustAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Adjustment {

                @XmlElement(name = "AdjustAmount")
                protected long adjustAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Gets the value of the adjustAmount property.
                 * 
                 */
                public long getAdjustAmount() {
                    return adjustAmount;
                }

                /**
                 * Sets the value of the adjustAmount property.
                 * 
                 */
                public void setAdjustAmount(long value) {
                    this.adjustAmount = value;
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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "offeringID",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class BillMediumCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Gets the value of the subCategory property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Sets the value of the subCategory property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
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
             *         &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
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
                "propList"
            })
            public static class CustomizedCharge {

                @XmlElement(name = "PropList", required = true)
                protected List<SimpleProperty> propList;

                /**
                 * Gets the value of the propList property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the propList property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getPropList().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getPropList() {
                    if (propList == null) {
                        propList = new ArrayList<SimpleProperty>();
                    }
                    return this.propList;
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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Discount {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class MinCommitmentCharge {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "chargeCode",
                "chargeTime",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class NRecurringCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "ChargeCode")
                protected String chargeCode;
                @XmlElement(name = "ChargeTime", required = true)
                protected String chargeTime;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Gets the value of the subCategory property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Sets the value of the subCategory property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
                }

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
                 * Gets the value of the chargeTime property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getChargeTime() {
                    return chargeTime;
                }

                /**
                 * Sets the value of the chargeTime property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setChargeTime(String value) {
                    this.chargeTime = value;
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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class RecurringCharge {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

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
             *         &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "taxAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Tax {

                @XmlElement(name = "TaxCode", required = true)
                protected String taxCode;
                @XmlElement(name = "TaxAmount")
                protected long taxAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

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
                 * Gets the value of the taxAmount property.
                 * 
                 */
                public long getTaxAmount() {
                    return taxAmount;
                }

                /**
                 * Sets the value of the taxAmount property.
                 * 
                 */
                public void setTaxAmount(long value) {
                    this.taxAmount = value;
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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "chargeCode",
                "chargeAmount",
                "currencyID",
                "actualVolume",
                "ratingDiscVolume",
                "freeVolume",
                "ratingVolume",
                "measureUnit",
                "additionalProperty"
            })
            public static class UsageCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "ChargeCode")
                protected String chargeCode;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "ActualVolume")
                protected Long actualVolume;
                @XmlElement(name = "RatingDiscVolume")
                protected Long ratingDiscVolume;
                @XmlElement(name = "FreeVolume")
                protected Long freeVolume;
                @XmlElement(name = "RatingVolume")
                protected Long ratingVolume;
                @XmlElement(name = "MeasureUnit")
                protected BigInteger measureUnit;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Gets the value of the subCategory property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Sets the value of the subCategory property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
                }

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
                 * Gets the value of the actualVolume property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getActualVolume() {
                    return actualVolume;
                }

                /**
                 * Sets the value of the actualVolume property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setActualVolume(Long value) {
                    this.actualVolume = value;
                }

                /**
                 * Gets the value of the ratingDiscVolume property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getRatingDiscVolume() {
                    return ratingDiscVolume;
                }

                /**
                 * Sets the value of the ratingDiscVolume property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setRatingDiscVolume(Long value) {
                    this.ratingDiscVolume = value;
                }

                /**
                 * Gets the value of the freeVolume property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getFreeVolume() {
                    return freeVolume;
                }

                /**
                 * Sets the value of the freeVolume property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setFreeVolume(Long value) {
                    this.freeVolume = value;
                }

                /**
                 * Gets the value of the ratingVolume property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getRatingVolume() {
                    return ratingVolume;
                }

                /**
                 * Sets the value of the ratingVolume property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setRatingVolume(Long value) {
                    this.ratingVolume = value;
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

            }

        }

    }

}
