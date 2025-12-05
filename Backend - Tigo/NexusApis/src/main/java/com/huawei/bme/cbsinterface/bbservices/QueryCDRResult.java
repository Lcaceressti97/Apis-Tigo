
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryCDRResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryCDRResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TotalCDRNum" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="BeginRowNum" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="FetchRowNum" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="CDRSummary" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SeriveType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ServiceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="FlowType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="RoamFlag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="VolumeInfo" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
 *                   &lt;element name="TotalChargeInfo" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
 *                             &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
 *         &lt;element name="CDRInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="CdrSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SeriveType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ServiceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SubKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="OtherNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="OriginalCalledParty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="FlowType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ChargingPartyNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="RoamFlag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CallingCellID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CalledCellID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="AreaInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="CallingHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CallingRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             &lt;element name="CalledRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="RefundIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="SpecialNumberIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ServiceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="SpCpID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CategoryID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ContentID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="VolumeInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
 *                   &lt;element name="TotalChargeInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
 *                             &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
@XmlType(name = "QueryCDRResult", propOrder = {
    "totalCDRNum",
    "beginRowNum",
    "fetchRowNum",
    "cdrSummary",
    "cdrInfo"
})
public class QueryCDRResult {

    @XmlElement(name = "TotalCDRNum", required = true)
    protected BigInteger totalCDRNum;
    @XmlElement(name = "BeginRowNum", required = true)
    protected BigInteger beginRowNum;
    @XmlElement(name = "FetchRowNum", required = true)
    protected BigInteger fetchRowNum;
    @XmlElement(name = "CDRSummary")
    protected List<QueryCDRResult.CDRSummary> cdrSummary;
    @XmlElement(name = "CDRInfo")
    protected List<QueryCDRResult.CDRInfo> cdrInfo;

    /**
     * Gets the value of the totalCDRNum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTotalCDRNum() {
        return totalCDRNum;
    }

    /**
     * Sets the value of the totalCDRNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTotalCDRNum(BigInteger value) {
        this.totalCDRNum = value;
    }

    /**
     * Gets the value of the beginRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getBeginRowNum() {
        return beginRowNum;
    }

    /**
     * Sets the value of the beginRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setBeginRowNum(BigInteger value) {
        this.beginRowNum = value;
    }

    /**
     * Gets the value of the fetchRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getFetchRowNum() {
        return fetchRowNum;
    }

    /**
     * Sets the value of the fetchRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setFetchRowNum(BigInteger value) {
        this.fetchRowNum = value;
    }

    /**
     * Gets the value of the cdrSummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cdrSummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCDRSummary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryCDRResult.CDRSummary }
     * 
     * 
     */
    public List<QueryCDRResult.CDRSummary> getCDRSummary() {
        if (cdrSummary == null) {
            cdrSummary = new ArrayList<QueryCDRResult.CDRSummary>();
        }
        return this.cdrSummary;
    }

    /**
     * Gets the value of the cdrInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cdrInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCDRInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryCDRResult.CDRInfo }
     * 
     * 
     */
    public List<QueryCDRResult.CDRInfo> getCDRInfo() {
        if (cdrInfo == null) {
            cdrInfo = new ArrayList<QueryCDRResult.CDRInfo>();
        }
        return this.cdrInfo;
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
     *         &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SeriveType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ServiceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SubKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="OtherNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="OriginalCalledParty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="FlowType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ChargingPartyNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="RoamFlag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CallingCellID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CalledCellID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="AreaInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="CallingHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CallingRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   &lt;element name="CalledRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="RefundIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="SpecialNumberIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ServiceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="SpCpID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CategoryID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ContentID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="VolumeInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
     *         &lt;element name="TotalChargeInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
     *                   &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "serviceCategory",
        "seriveType",
        "serviceTypeName",
        "subKey",
        "primaryIdentity",
        "accountKey",
        "otherNumber",
        "originalCalledParty",
        "flowType",
        "chargingPartyNumber",
        "roamFlag",
        "callingCellID",
        "calledCellID",
        "areaInfo",
        "refundIndicator",
        "specialNumberIndicator",
        "url",
        "serviceID",
        "spCpID",
        "categoryID",
        "contentID",
        "startTime",
        "endTime",
        "billCycleID",
        "volumeInfo",
        "totalChargeInfo",
        "chargeDetail",
        "additionalProperty"
    })
    public static class CDRInfo {

        @XmlElement(name = "CdrSeq", required = true)
        protected String cdrSeq;
        @XmlElement(name = "ServiceCategory", required = true)
        protected String serviceCategory;
        @XmlElement(name = "SeriveType", required = true)
        protected String seriveType;
        @XmlElement(name = "ServiceTypeName", required = true)
        protected String serviceTypeName;
        @XmlElement(name = "SubKey", required = true)
        protected String subKey;
        @XmlElement(name = "PrimaryIdentity", required = true)
        protected String primaryIdentity;
        @XmlElement(name = "AccountKey", required = true)
        protected String accountKey;
        @XmlElement(name = "OtherNumber")
        protected String otherNumber;
        @XmlElement(name = "OriginalCalledParty")
        protected String originalCalledParty;
        @XmlElement(name = "FlowType")
        protected String flowType;
        @XmlElement(name = "ChargingPartyNumber")
        protected String chargingPartyNumber;
        @XmlElement(name = "RoamFlag")
        protected String roamFlag;
        @XmlElement(name = "CallingCellID")
        protected String callingCellID;
        @XmlElement(name = "CalledCellID")
        protected String calledCellID;
        @XmlElement(name = "AreaInfo")
        protected QueryCDRResult.CDRInfo.AreaInfo areaInfo;
        @XmlElement(name = "RefundIndicator")
        protected String refundIndicator;
        @XmlElement(name = "SpecialNumberIndicator")
        protected String specialNumberIndicator;
        @XmlElement(name = "URL")
        protected String url;
        @XmlElement(name = "ServiceID")
        protected String serviceID;
        @XmlElement(name = "SpCpID")
        protected String spCpID;
        @XmlElement(name = "CategoryID")
        protected String categoryID;
        @XmlElement(name = "ContentID")
        protected String contentID;
        @XmlElement(name = "StartTime", required = true)
        protected String startTime;
        @XmlElement(name = "EndTime")
        protected String endTime;
        @XmlElement(name = "BillCycleID", required = true)
        protected String billCycleID;
        @XmlElement(name = "VolumeInfo")
        protected QueryCDRResult.CDRInfo.VolumeInfo volumeInfo;
        @XmlElement(name = "TotalChargeInfo")
        protected QueryCDRResult.CDRInfo.TotalChargeInfo totalChargeInfo;
        @XmlElement(name = "ChargeDetail")
        protected List<QueryCDRResult.CDRInfo.ChargeDetail> chargeDetail;
        @XmlElement(name = "AdditionalProperty")
        protected List<QueryCDRResult.CDRInfo.AdditionalProperty> additionalProperty;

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
         * Gets the value of the serviceCategory property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServiceCategory() {
            return serviceCategory;
        }

        /**
         * Sets the value of the serviceCategory property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServiceCategory(String value) {
            this.serviceCategory = value;
        }

        /**
         * Gets the value of the seriveType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSeriveType() {
            return seriveType;
        }

        /**
         * Sets the value of the seriveType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSeriveType(String value) {
            this.seriveType = value;
        }

        /**
         * Gets the value of the serviceTypeName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServiceTypeName() {
            return serviceTypeName;
        }

        /**
         * Sets the value of the serviceTypeName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServiceTypeName(String value) {
            this.serviceTypeName = value;
        }

        /**
         * Gets the value of the subKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSubKey() {
            return subKey;
        }

        /**
         * Sets the value of the subKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSubKey(String value) {
            this.subKey = value;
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
         * Gets the value of the accountKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccountKey() {
            return accountKey;
        }

        /**
         * Sets the value of the accountKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccountKey(String value) {
            this.accountKey = value;
        }

        /**
         * Gets the value of the otherNumber property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOtherNumber() {
            return otherNumber;
        }

        /**
         * Sets the value of the otherNumber property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOtherNumber(String value) {
            this.otherNumber = value;
        }

        /**
         * Gets the value of the originalCalledParty property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOriginalCalledParty() {
            return originalCalledParty;
        }

        /**
         * Sets the value of the originalCalledParty property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOriginalCalledParty(String value) {
            this.originalCalledParty = value;
        }

        /**
         * Gets the value of the flowType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFlowType() {
            return flowType;
        }

        /**
         * Sets the value of the flowType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFlowType(String value) {
            this.flowType = value;
        }

        /**
         * Gets the value of the chargingPartyNumber property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getChargingPartyNumber() {
            return chargingPartyNumber;
        }

        /**
         * Sets the value of the chargingPartyNumber property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setChargingPartyNumber(String value) {
            this.chargingPartyNumber = value;
        }

        /**
         * Gets the value of the roamFlag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRoamFlag() {
            return roamFlag;
        }

        /**
         * Sets the value of the roamFlag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRoamFlag(String value) {
            this.roamFlag = value;
        }

        /**
         * Gets the value of the callingCellID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCallingCellID() {
            return callingCellID;
        }

        /**
         * Sets the value of the callingCellID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCallingCellID(String value) {
            this.callingCellID = value;
        }

        /**
         * Gets the value of the calledCellID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCalledCellID() {
            return calledCellID;
        }

        /**
         * Sets the value of the calledCellID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCalledCellID(String value) {
            this.calledCellID = value;
        }

        /**
         * Gets the value of the areaInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCDRResult.CDRInfo.AreaInfo }
         *     
         */
        public QueryCDRResult.CDRInfo.AreaInfo getAreaInfo() {
            return areaInfo;
        }

        /**
         * Sets the value of the areaInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCDRResult.CDRInfo.AreaInfo }
         *     
         */
        public void setAreaInfo(QueryCDRResult.CDRInfo.AreaInfo value) {
            this.areaInfo = value;
        }

        /**
         * Gets the value of the refundIndicator property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRefundIndicator() {
            return refundIndicator;
        }

        /**
         * Sets the value of the refundIndicator property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRefundIndicator(String value) {
            this.refundIndicator = value;
        }

        /**
         * Gets the value of the specialNumberIndicator property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSpecialNumberIndicator() {
            return specialNumberIndicator;
        }

        /**
         * Sets the value of the specialNumberIndicator property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSpecialNumberIndicator(String value) {
            this.specialNumberIndicator = value;
        }

        /**
         * Gets the value of the url property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getURL() {
            return url;
        }

        /**
         * Sets the value of the url property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setURL(String value) {
            this.url = value;
        }

        /**
         * Gets the value of the serviceID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServiceID() {
            return serviceID;
        }

        /**
         * Sets the value of the serviceID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServiceID(String value) {
            this.serviceID = value;
        }

        /**
         * Gets the value of the spCpID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSpCpID() {
            return spCpID;
        }

        /**
         * Sets the value of the spCpID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSpCpID(String value) {
            this.spCpID = value;
        }

        /**
         * Gets the value of the categoryID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCategoryID() {
            return categoryID;
        }

        /**
         * Sets the value of the categoryID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCategoryID(String value) {
            this.categoryID = value;
        }

        /**
         * Gets the value of the contentID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getContentID() {
            return contentID;
        }

        /**
         * Sets the value of the contentID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setContentID(String value) {
            this.contentID = value;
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
         * Gets the value of the volumeInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCDRResult.CDRInfo.VolumeInfo }
         *     
         */
        public QueryCDRResult.CDRInfo.VolumeInfo getVolumeInfo() {
            return volumeInfo;
        }

        /**
         * Sets the value of the volumeInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCDRResult.CDRInfo.VolumeInfo }
         *     
         */
        public void setVolumeInfo(QueryCDRResult.CDRInfo.VolumeInfo value) {
            this.volumeInfo = value;
        }

        /**
         * Gets the value of the totalChargeInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCDRResult.CDRInfo.TotalChargeInfo }
         *     
         */
        public QueryCDRResult.CDRInfo.TotalChargeInfo getTotalChargeInfo() {
            return totalChargeInfo;
        }

        /**
         * Sets the value of the totalChargeInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCDRResult.CDRInfo.TotalChargeInfo }
         *     
         */
        public void setTotalChargeInfo(QueryCDRResult.CDRInfo.TotalChargeInfo value) {
            this.totalChargeInfo = value;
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
         * {@link QueryCDRResult.CDRInfo.ChargeDetail }
         * 
         * 
         */
        public List<QueryCDRResult.CDRInfo.ChargeDetail> getChargeDetail() {
            if (chargeDetail == null) {
                chargeDetail = new ArrayList<QueryCDRResult.CDRInfo.ChargeDetail>();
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
         * {@link QueryCDRResult.CDRInfo.AdditionalProperty }
         * 
         * 
         */
        public List<QueryCDRResult.CDRInfo.AdditionalProperty> getAdditionalProperty() {
            if (additionalProperty == null) {
                additionalProperty = new ArrayList<QueryCDRResult.CDRInfo.AdditionalProperty>();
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
         *         &lt;element name="CallingHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CallingRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledHomeCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledHomeAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledHomeOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledHomeNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledRoamCountryCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledRoamAreaNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledRoamOperatorNumber" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         &lt;element name="CalledRoamNetWorkCode" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
            "callingHomeCountryCode",
            "callingHomeAreaNumber",
            "callingHomeOperatorNumber",
            "callingHomeNetWorkCode",
            "callingRoamCountryCode",
            "callingRoamAreaNumber",
            "callingRoamOperatorNumber",
            "callingRoamNetWorkCode",
            "calledHomeCountryCode",
            "calledHomeAreaNumber",
            "calledHomeOperatorNumber",
            "calledHomeNetWorkCode",
            "calledRoamCountryCode",
            "calledRoamAreaNumber",
            "calledRoamOperatorNumber",
            "calledRoamNetWorkCode"
        })
        public static class AreaInfo {

            @XmlElement(name = "CallingHomeCountryCode")
            protected BigInteger callingHomeCountryCode;
            @XmlElement(name = "CallingHomeAreaNumber")
            protected BigInteger callingHomeAreaNumber;
            @XmlElement(name = "CallingHomeOperatorNumber")
            protected BigInteger callingHomeOperatorNumber;
            @XmlElement(name = "CallingHomeNetWorkCode")
            protected BigInteger callingHomeNetWorkCode;
            @XmlElement(name = "CallingRoamCountryCode")
            protected BigInteger callingRoamCountryCode;
            @XmlElement(name = "CallingRoamAreaNumber")
            protected BigInteger callingRoamAreaNumber;
            @XmlElement(name = "CallingRoamOperatorNumber")
            protected BigInteger callingRoamOperatorNumber;
            @XmlElement(name = "CallingRoamNetWorkCode")
            protected BigInteger callingRoamNetWorkCode;
            @XmlElement(name = "CalledHomeCountryCode")
            protected BigInteger calledHomeCountryCode;
            @XmlElement(name = "CalledHomeAreaNumber")
            protected BigInteger calledHomeAreaNumber;
            @XmlElement(name = "CalledHomeOperatorNumber")
            protected BigInteger calledHomeOperatorNumber;
            @XmlElement(name = "CalledHomeNetWorkCode")
            protected BigInteger calledHomeNetWorkCode;
            @XmlElement(name = "CalledRoamCountryCode")
            protected BigInteger calledRoamCountryCode;
            @XmlElement(name = "CalledRoamAreaNumber")
            protected BigInteger calledRoamAreaNumber;
            @XmlElement(name = "CalledRoamOperatorNumber")
            protected BigInteger calledRoamOperatorNumber;
            @XmlElement(name = "CalledRoamNetWorkCode")
            protected BigInteger calledRoamNetWorkCode;

            /**
             * Gets the value of the callingHomeCountryCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingHomeCountryCode() {
                return callingHomeCountryCode;
            }

            /**
             * Sets the value of the callingHomeCountryCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingHomeCountryCode(BigInteger value) {
                this.callingHomeCountryCode = value;
            }

            /**
             * Gets the value of the callingHomeAreaNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingHomeAreaNumber() {
                return callingHomeAreaNumber;
            }

            /**
             * Sets the value of the callingHomeAreaNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingHomeAreaNumber(BigInteger value) {
                this.callingHomeAreaNumber = value;
            }

            /**
             * Gets the value of the callingHomeOperatorNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingHomeOperatorNumber() {
                return callingHomeOperatorNumber;
            }

            /**
             * Sets the value of the callingHomeOperatorNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingHomeOperatorNumber(BigInteger value) {
                this.callingHomeOperatorNumber = value;
            }

            /**
             * Gets the value of the callingHomeNetWorkCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingHomeNetWorkCode() {
                return callingHomeNetWorkCode;
            }

            /**
             * Sets the value of the callingHomeNetWorkCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingHomeNetWorkCode(BigInteger value) {
                this.callingHomeNetWorkCode = value;
            }

            /**
             * Gets the value of the callingRoamCountryCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingRoamCountryCode() {
                return callingRoamCountryCode;
            }

            /**
             * Sets the value of the callingRoamCountryCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingRoamCountryCode(BigInteger value) {
                this.callingRoamCountryCode = value;
            }

            /**
             * Gets the value of the callingRoamAreaNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingRoamAreaNumber() {
                return callingRoamAreaNumber;
            }

            /**
             * Sets the value of the callingRoamAreaNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingRoamAreaNumber(BigInteger value) {
                this.callingRoamAreaNumber = value;
            }

            /**
             * Gets the value of the callingRoamOperatorNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingRoamOperatorNumber() {
                return callingRoamOperatorNumber;
            }

            /**
             * Sets the value of the callingRoamOperatorNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingRoamOperatorNumber(BigInteger value) {
                this.callingRoamOperatorNumber = value;
            }

            /**
             * Gets the value of the callingRoamNetWorkCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCallingRoamNetWorkCode() {
                return callingRoamNetWorkCode;
            }

            /**
             * Sets the value of the callingRoamNetWorkCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCallingRoamNetWorkCode(BigInteger value) {
                this.callingRoamNetWorkCode = value;
            }

            /**
             * Gets the value of the calledHomeCountryCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledHomeCountryCode() {
                return calledHomeCountryCode;
            }

            /**
             * Sets the value of the calledHomeCountryCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledHomeCountryCode(BigInteger value) {
                this.calledHomeCountryCode = value;
            }

            /**
             * Gets the value of the calledHomeAreaNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledHomeAreaNumber() {
                return calledHomeAreaNumber;
            }

            /**
             * Sets the value of the calledHomeAreaNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledHomeAreaNumber(BigInteger value) {
                this.calledHomeAreaNumber = value;
            }

            /**
             * Gets the value of the calledHomeOperatorNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledHomeOperatorNumber() {
                return calledHomeOperatorNumber;
            }

            /**
             * Sets the value of the calledHomeOperatorNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledHomeOperatorNumber(BigInteger value) {
                this.calledHomeOperatorNumber = value;
            }

            /**
             * Gets the value of the calledHomeNetWorkCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledHomeNetWorkCode() {
                return calledHomeNetWorkCode;
            }

            /**
             * Sets the value of the calledHomeNetWorkCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledHomeNetWorkCode(BigInteger value) {
                this.calledHomeNetWorkCode = value;
            }

            /**
             * Gets the value of the calledRoamCountryCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledRoamCountryCode() {
                return calledRoamCountryCode;
            }

            /**
             * Sets the value of the calledRoamCountryCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledRoamCountryCode(BigInteger value) {
                this.calledRoamCountryCode = value;
            }

            /**
             * Gets the value of the calledRoamAreaNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledRoamAreaNumber() {
                return calledRoamAreaNumber;
            }

            /**
             * Sets the value of the calledRoamAreaNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledRoamAreaNumber(BigInteger value) {
                this.calledRoamAreaNumber = value;
            }

            /**
             * Gets the value of the calledRoamOperatorNumber property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledRoamOperatorNumber() {
                return calledRoamOperatorNumber;
            }

            /**
             * Sets the value of the calledRoamOperatorNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledRoamOperatorNumber(BigInteger value) {
                this.calledRoamOperatorNumber = value;
            }

            /**
             * Gets the value of the calledRoamNetWorkCode property.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCalledRoamNetWorkCode() {
                return calledRoamNetWorkCode;
            }

            /**
             * Sets the value of the calledRoamNetWorkCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCalledRoamNetWorkCode(BigInteger value) {
                this.calledRoamNetWorkCode = value;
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
            @XmlElement(name = "PayObjID")
            protected long payObjID;
            @XmlElement(name = "OfferingID")
            protected BigInteger offeringID;
            @XmlElement(name = "PlanID")
            protected Long planID;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;
            @XmlElement(name = "Tax")
            protected List<QueryCDRResult.CDRInfo.ChargeDetail.Tax> tax;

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
             * {@link QueryCDRResult.CDRInfo.ChargeDetail.Tax }
             * 
             * 
             */
            public List<QueryCDRResult.CDRInfo.ChargeDetail.Tax> getTax() {
                if (tax == null) {
                    tax = new ArrayList<QueryCDRResult.CDRInfo.ChargeDetail.Tax>();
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
         *         &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
         *         &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "actualChargeAmt",
            "actualTax",
            "freeChargeAmt",
            "freeTax",
            "currencyID"
        })
        public static class TotalChargeInfo {

            @XmlElement(name = "ActualChargeAmt")
            protected long actualChargeAmt;
            @XmlElement(name = "ActualTax")
            protected List<QueryCDRResult.CDRInfo.TotalChargeInfo.ActualTax> actualTax;
            @XmlElement(name = "FreeChargeAmt")
            protected long freeChargeAmt;
            @XmlElement(name = "FreeTax")
            protected List<QueryCDRResult.CDRInfo.TotalChargeInfo.FreeTax> freeTax;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;

            /**
             * Gets the value of the actualChargeAmt property.
             * 
             */
            public long getActualChargeAmt() {
                return actualChargeAmt;
            }

            /**
             * Sets the value of the actualChargeAmt property.
             * 
             */
            public void setActualChargeAmt(long value) {
                this.actualChargeAmt = value;
            }

            /**
             * Gets the value of the actualTax property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the actualTax property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getActualTax().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRResult.CDRInfo.TotalChargeInfo.ActualTax }
             * 
             * 
             */
            public List<QueryCDRResult.CDRInfo.TotalChargeInfo.ActualTax> getActualTax() {
                if (actualTax == null) {
                    actualTax = new ArrayList<QueryCDRResult.CDRInfo.TotalChargeInfo.ActualTax>();
                }
                return this.actualTax;
            }

            /**
             * Gets the value of the freeChargeAmt property.
             * 
             */
            public long getFreeChargeAmt() {
                return freeChargeAmt;
            }

            /**
             * Sets the value of the freeChargeAmt property.
             * 
             */
            public void setFreeChargeAmt(long value) {
                this.freeChargeAmt = value;
            }

            /**
             * Gets the value of the freeTax property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the freeTax property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getFreeTax().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRResult.CDRInfo.TotalChargeInfo.FreeTax }
             * 
             * 
             */
            public List<QueryCDRResult.CDRInfo.TotalChargeInfo.FreeTax> getFreeTax() {
                if (freeTax == null) {
                    freeTax = new ArrayList<QueryCDRResult.CDRInfo.TotalChargeInfo.FreeTax>();
                }
                return this.freeTax;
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
            public static class ActualTax {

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
            public static class FreeTax {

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
         *         &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "actualVolume",
            "ratingVolume",
            "freeVolume",
            "measureUnit",
            "freeUnitList"
        })
        public static class VolumeInfo {

            @XmlElement(name = "ActualVolume")
            protected long actualVolume;
            @XmlElement(name = "RatingVolume")
            protected long ratingVolume;
            @XmlElement(name = "FreeVolume")
            protected long freeVolume;
            @XmlElement(name = "MeasureUnit", required = true)
            protected BigInteger measureUnit;
            @XmlElement(name = "FreeUnitList")
            protected List<QueryCDRResult.CDRInfo.VolumeInfo.FreeUnitList> freeUnitList;

            /**
             * Gets the value of the actualVolume property.
             * 
             */
            public long getActualVolume() {
                return actualVolume;
            }

            /**
             * Sets the value of the actualVolume property.
             * 
             */
            public void setActualVolume(long value) {
                this.actualVolume = value;
            }

            /**
             * Gets the value of the ratingVolume property.
             * 
             */
            public long getRatingVolume() {
                return ratingVolume;
            }

            /**
             * Sets the value of the ratingVolume property.
             * 
             */
            public void setRatingVolume(long value) {
                this.ratingVolume = value;
            }

            /**
             * Gets the value of the freeVolume property.
             * 
             */
            public long getFreeVolume() {
                return freeVolume;
            }

            /**
             * Sets the value of the freeVolume property.
             * 
             */
            public void setFreeVolume(long value) {
                this.freeVolume = value;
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
             * {@link QueryCDRResult.CDRInfo.VolumeInfo.FreeUnitList }
             * 
             * 
             */
            public List<QueryCDRResult.CDRInfo.VolumeInfo.FreeUnitList> getFreeUnitList() {
                if (freeUnitList == null) {
                    freeUnitList = new ArrayList<QueryCDRResult.CDRInfo.VolumeInfo.FreeUnitList>();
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
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
                "amount"
            })
            public static class FreeUnitList {

                @XmlElement(name = "FreeUnitType", required = true)
                protected String freeUnitType;
                @XmlElement(name = "Amount")
                protected long amount;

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
     *         &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SeriveType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ServiceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="FlowType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="RoamFlag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="VolumeInfo" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
     *         &lt;element name="TotalChargeInfo" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
     *                   &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "serviceCategory",
        "seriveType",
        "serviceTypeName",
        "flowType",
        "roamFlag",
        "billCycleID",
        "volumeInfo",
        "totalChargeInfo",
        "additionalProperty"
    })
    public static class CDRSummary {

        @XmlElement(name = "ServiceCategory", required = true)
        protected String serviceCategory;
        @XmlElement(name = "SeriveType", required = true)
        protected String seriveType;
        @XmlElement(name = "ServiceTypeName", required = true)
        protected String serviceTypeName;
        @XmlElement(name = "FlowType")
        protected String flowType;
        @XmlElement(name = "RoamFlag")
        protected String roamFlag;
        @XmlElement(name = "BillCycleID", required = true)
        protected String billCycleID;
        @XmlElement(name = "VolumeInfo")
        protected List<QueryCDRResult.CDRSummary.VolumeInfo> volumeInfo;
        @XmlElement(name = "TotalChargeInfo")
        protected List<QueryCDRResult.CDRSummary.TotalChargeInfo> totalChargeInfo;
        @XmlElement(name = "AdditionalProperty")
        protected List<QueryCDRResult.CDRSummary.AdditionalProperty> additionalProperty;

        /**
         * Gets the value of the serviceCategory property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServiceCategory() {
            return serviceCategory;
        }

        /**
         * Sets the value of the serviceCategory property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServiceCategory(String value) {
            this.serviceCategory = value;
        }

        /**
         * Gets the value of the seriveType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSeriveType() {
            return seriveType;
        }

        /**
         * Sets the value of the seriveType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSeriveType(String value) {
            this.seriveType = value;
        }

        /**
         * Gets the value of the serviceTypeName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServiceTypeName() {
            return serviceTypeName;
        }

        /**
         * Sets the value of the serviceTypeName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServiceTypeName(String value) {
            this.serviceTypeName = value;
        }

        /**
         * Gets the value of the flowType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFlowType() {
            return flowType;
        }

        /**
         * Sets the value of the flowType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFlowType(String value) {
            this.flowType = value;
        }

        /**
         * Gets the value of the roamFlag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRoamFlag() {
            return roamFlag;
        }

        /**
         * Sets the value of the roamFlag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRoamFlag(String value) {
            this.roamFlag = value;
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
         * Gets the value of the volumeInfo property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the volumeInfo property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getVolumeInfo().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryCDRResult.CDRSummary.VolumeInfo }
         * 
         * 
         */
        public List<QueryCDRResult.CDRSummary.VolumeInfo> getVolumeInfo() {
            if (volumeInfo == null) {
                volumeInfo = new ArrayList<QueryCDRResult.CDRSummary.VolumeInfo>();
            }
            return this.volumeInfo;
        }

        /**
         * Gets the value of the totalChargeInfo property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the totalChargeInfo property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTotalChargeInfo().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryCDRResult.CDRSummary.TotalChargeInfo }
         * 
         * 
         */
        public List<QueryCDRResult.CDRSummary.TotalChargeInfo> getTotalChargeInfo() {
            if (totalChargeInfo == null) {
                totalChargeInfo = new ArrayList<QueryCDRResult.CDRSummary.TotalChargeInfo>();
            }
            return this.totalChargeInfo;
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
         * {@link QueryCDRResult.CDRSummary.AdditionalProperty }
         * 
         * 
         */
        public List<QueryCDRResult.CDRSummary.AdditionalProperty> getAdditionalProperty() {
            if (additionalProperty == null) {
                additionalProperty = new ArrayList<QueryCDRResult.CDRSummary.AdditionalProperty>();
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
         *         &lt;element name="ActualChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="ActualTax" maxOccurs="unbounded" minOccurs="0">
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
         *         &lt;element name="FreeChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="FreeTax" maxOccurs="unbounded" minOccurs="0">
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
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "actualChargeAmt",
            "actualTax",
            "freeChargeAmt",
            "freeTax",
            "currencyID"
        })
        public static class TotalChargeInfo {

            @XmlElement(name = "ActualChargeAmt")
            protected long actualChargeAmt;
            @XmlElement(name = "ActualTax")
            protected List<QueryCDRResult.CDRSummary.TotalChargeInfo.ActualTax> actualTax;
            @XmlElement(name = "FreeChargeAmt")
            protected long freeChargeAmt;
            @XmlElement(name = "FreeTax")
            protected List<QueryCDRResult.CDRSummary.TotalChargeInfo.FreeTax> freeTax;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;

            /**
             * Gets the value of the actualChargeAmt property.
             * 
             */
            public long getActualChargeAmt() {
                return actualChargeAmt;
            }

            /**
             * Sets the value of the actualChargeAmt property.
             * 
             */
            public void setActualChargeAmt(long value) {
                this.actualChargeAmt = value;
            }

            /**
             * Gets the value of the actualTax property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the actualTax property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getActualTax().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRResult.CDRSummary.TotalChargeInfo.ActualTax }
             * 
             * 
             */
            public List<QueryCDRResult.CDRSummary.TotalChargeInfo.ActualTax> getActualTax() {
                if (actualTax == null) {
                    actualTax = new ArrayList<QueryCDRResult.CDRSummary.TotalChargeInfo.ActualTax>();
                }
                return this.actualTax;
            }

            /**
             * Gets the value of the freeChargeAmt property.
             * 
             */
            public long getFreeChargeAmt() {
                return freeChargeAmt;
            }

            /**
             * Sets the value of the freeChargeAmt property.
             * 
             */
            public void setFreeChargeAmt(long value) {
                this.freeChargeAmt = value;
            }

            /**
             * Gets the value of the freeTax property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the freeTax property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getFreeTax().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCDRResult.CDRSummary.TotalChargeInfo.FreeTax }
             * 
             * 
             */
            public List<QueryCDRResult.CDRSummary.TotalChargeInfo.FreeTax> getFreeTax() {
                if (freeTax == null) {
                    freeTax = new ArrayList<QueryCDRResult.CDRSummary.TotalChargeInfo.FreeTax>();
                }
                return this.freeTax;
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
            public static class ActualTax {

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
            public static class FreeTax {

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
         *         &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         &lt;element name="FreeUnitList" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "actualVolume",
            "ratingVolume",
            "freeVolume",
            "measureUnit",
            "freeUnitList"
        })
        public static class VolumeInfo {

            @XmlElement(name = "ActualVolume")
            protected long actualVolume;
            @XmlElement(name = "RatingVolume")
            protected long ratingVolume;
            @XmlElement(name = "FreeVolume")
            protected long freeVolume;
            @XmlElement(name = "MeasureUnit", required = true)
            protected BigInteger measureUnit;
            @XmlElement(name = "FreeUnitList")
            protected List<QueryCDRResult.CDRSummary.VolumeInfo.FreeUnitList> freeUnitList;

            /**
             * Gets the value of the actualVolume property.
             * 
             */
            public long getActualVolume() {
                return actualVolume;
            }

            /**
             * Sets the value of the actualVolume property.
             * 
             */
            public void setActualVolume(long value) {
                this.actualVolume = value;
            }

            /**
             * Gets the value of the ratingVolume property.
             * 
             */
            public long getRatingVolume() {
                return ratingVolume;
            }

            /**
             * Sets the value of the ratingVolume property.
             * 
             */
            public void setRatingVolume(long value) {
                this.ratingVolume = value;
            }

            /**
             * Gets the value of the freeVolume property.
             * 
             */
            public long getFreeVolume() {
                return freeVolume;
            }

            /**
             * Sets the value of the freeVolume property.
             * 
             */
            public void setFreeVolume(long value) {
                this.freeVolume = value;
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
             * {@link QueryCDRResult.CDRSummary.VolumeInfo.FreeUnitList }
             * 
             * 
             */
            public List<QueryCDRResult.CDRSummary.VolumeInfo.FreeUnitList> getFreeUnitList() {
                if (freeUnitList == null) {
                    freeUnitList = new ArrayList<QueryCDRResult.CDRSummary.VolumeInfo.FreeUnitList>();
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
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
                "amount"
            })
            public static class FreeUnitList {

                @XmlElement(name = "FreeUnitType", required = true)
                protected String freeUnitType;
                @XmlElement(name = "Amount")
                protected long amount;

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

            }

        }

    }

}
