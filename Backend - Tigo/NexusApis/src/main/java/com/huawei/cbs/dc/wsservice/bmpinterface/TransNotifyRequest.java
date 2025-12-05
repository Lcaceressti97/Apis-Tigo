
package com.huawei.cbs.dc.wsservice.bmpinterface;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TransNotifyRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TransNotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AdvAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="DepositAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="OriginalTransId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ReversalReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParentInvoiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="InvoiceDetailInfoList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="InvoiceDetailInfo" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="InvoiceDetailId" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             &lt;element name="InvoiceId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BLAcctId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="ApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="AdvApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="ReversalAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="InvoiceAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="OpenAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="DisputeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="LateFeeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="PendingAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="WriteOffAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="ChargeCodeType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="ChargeCodeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="OfferingId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="LastUpdateSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="ParentInvoiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="ChargeCodeGroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="MRAAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="LastUpdateSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransNotifyRequest", propOrder = {
    "transId",
    "custId",
    "acctId",
    "subId",
    "priIdentify",
    "transType",
    "transDate",
    "transAmt",
    "advAmt",
    "depositAmt",
    "originalTransId",
    "reversalReason",
    "parentInvoiceId",
    "invoiceDetailInfoList",
    "regionId",
    "regionCode",
    "beId",
    "beCode",
    "mraAmt",
    "lastUpdateSeq"
})
public class TransNotifyRequest {

    @XmlElement(name = "TransId")
    protected long transId;
    @XmlElement(name = "CustId")
    protected long custId;
    @XmlElement(name = "AcctId")
    protected long acctId;
    @XmlElement(name = "SubId")
    protected Long subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;
    @XmlElement(name = "TransType", required = true)
    protected String transType;
    @XmlElement(name = "TransDate", required = true)
    protected String transDate;
    @XmlElement(name = "TransAmt")
    protected long transAmt;
    @XmlElement(name = "AdvAmt")
    protected Long advAmt;
    @XmlElement(name = "DepositAmt")
    protected Long depositAmt;
    @XmlElement(name = "OriginalTransId")
    protected Long originalTransId;
    @XmlElement(name = "ReversalReason")
    protected String reversalReason;
    @XmlElement(name = "ParentInvoiceId")
    protected Long parentInvoiceId;
    @XmlElement(name = "InvoiceDetailInfoList")
    protected TransNotifyRequest.InvoiceDetailInfoList invoiceDetailInfoList;
    @XmlElement(name = "RegionId")
    protected long regionId;
    @XmlElement(name = "RegionCode", required = true)
    protected String regionCode;
    @XmlElement(name = "BeId")
    protected long beId;
    @XmlElement(name = "BeCode", required = true)
    protected String beCode;
    @XmlElement(name = "MRAAmt")
    protected Long mraAmt;
    @XmlElement(name = "LastUpdateSeq")
    protected String lastUpdateSeq;

    /**
     * Gets the value of the transId property.
     * 
     */
    public long getTransId() {
        return transId;
    }

    /**
     * Sets the value of the transId property.
     * 
     */
    public void setTransId(long value) {
        this.transId = value;
    }

    /**
     * Gets the value of the custId property.
     * 
     */
    public long getCustId() {
        return custId;
    }

    /**
     * Sets the value of the custId property.
     * 
     */
    public void setCustId(long value) {
        this.custId = value;
    }

    /**
     * Gets the value of the acctId property.
     * 
     */
    public long getAcctId() {
        return acctId;
    }

    /**
     * Sets the value of the acctId property.
     * 
     */
    public void setAcctId(long value) {
        this.acctId = value;
    }

    /**
     * Gets the value of the subId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSubId() {
        return subId;
    }

    /**
     * Sets the value of the subId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSubId(Long value) {
        this.subId = value;
    }

    /**
     * Gets the value of the priIdentify property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPriIdentify() {
        return priIdentify;
    }

    /**
     * Sets the value of the priIdentify property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPriIdentify(String value) {
        this.priIdentify = value;
    }

    /**
     * Gets the value of the transType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransType() {
        return transType;
    }

    /**
     * Sets the value of the transType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransType(String value) {
        this.transType = value;
    }

    /**
     * Gets the value of the transDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransDate() {
        return transDate;
    }

    /**
     * Sets the value of the transDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransDate(String value) {
        this.transDate = value;
    }

    /**
     * Gets the value of the transAmt property.
     * 
     */
    public long getTransAmt() {
        return transAmt;
    }

    /**
     * Sets the value of the transAmt property.
     * 
     */
    public void setTransAmt(long value) {
        this.transAmt = value;
    }

    /**
     * Gets the value of the advAmt property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAdvAmt() {
        return advAmt;
    }

    /**
     * Sets the value of the advAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAdvAmt(Long value) {
        this.advAmt = value;
    }

    /**
     * Gets the value of the depositAmt property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDepositAmt() {
        return depositAmt;
    }

    /**
     * Sets the value of the depositAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDepositAmt(Long value) {
        this.depositAmt = value;
    }

    /**
     * Gets the value of the originalTransId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getOriginalTransId() {
        return originalTransId;
    }

    /**
     * Sets the value of the originalTransId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setOriginalTransId(Long value) {
        this.originalTransId = value;
    }

    /**
     * Gets the value of the reversalReason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReversalReason() {
        return reversalReason;
    }

    /**
     * Sets the value of the reversalReason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReversalReason(String value) {
        this.reversalReason = value;
    }

    /**
     * Gets the value of the parentInvoiceId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getParentInvoiceId() {
        return parentInvoiceId;
    }

    /**
     * Sets the value of the parentInvoiceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setParentInvoiceId(Long value) {
        this.parentInvoiceId = value;
    }

    /**
     * Gets the value of the invoiceDetailInfoList property.
     * 
     * @return
     *     possible object is
     *     {@link TransNotifyRequest.InvoiceDetailInfoList }
     *     
     */
    public TransNotifyRequest.InvoiceDetailInfoList getInvoiceDetailInfoList() {
        return invoiceDetailInfoList;
    }

    /**
     * Sets the value of the invoiceDetailInfoList property.
     * 
     * @param value
     *     allowed object is
     *     {@link TransNotifyRequest.InvoiceDetailInfoList }
     *     
     */
    public void setInvoiceDetailInfoList(TransNotifyRequest.InvoiceDetailInfoList value) {
        this.invoiceDetailInfoList = value;
    }

    /**
     * Gets the value of the regionId property.
     * 
     */
    public long getRegionId() {
        return regionId;
    }

    /**
     * Sets the value of the regionId property.
     * 
     */
    public void setRegionId(long value) {
        this.regionId = value;
    }

    /**
     * Gets the value of the regionCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegionCode() {
        return regionCode;
    }

    /**
     * Sets the value of the regionCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegionCode(String value) {
        this.regionCode = value;
    }

    /**
     * Gets the value of the beId property.
     * 
     */
    public long getBeId() {
        return beId;
    }

    /**
     * Sets the value of the beId property.
     * 
     */
    public void setBeId(long value) {
        this.beId = value;
    }

    /**
     * Gets the value of the beCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeCode() {
        return beCode;
    }

    /**
     * Sets the value of the beCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeCode(String value) {
        this.beCode = value;
    }

    /**
     * Gets the value of the mraAmt property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMRAAmt() {
        return mraAmt;
    }

    /**
     * Sets the value of the mraAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMRAAmt(Long value) {
        this.mraAmt = value;
    }

    /**
     * Gets the value of the lastUpdateSeq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastUpdateSeq() {
        return lastUpdateSeq;
    }

    /**
     * Sets the value of the lastUpdateSeq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastUpdateSeq(String value) {
        this.lastUpdateSeq = value;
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
     *         &lt;element name="InvoiceDetailInfo" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="InvoiceDetailId" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   &lt;element name="InvoiceId" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BLAcctId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="ApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="AdvApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="ReversalAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="InvoiceAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="OpenAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="DisputeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="LateFeeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="PendingAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="WriteOffAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="ChargeCodeType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="ChargeCodeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="OfferingId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="LastUpdateSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="ParentInvoiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="ChargeCodeGroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "invoiceDetailInfo"
    })
    public static class InvoiceDetailInfoList {

        @XmlElement(name = "InvoiceDetailInfo", required = true)
        protected List<TransNotifyRequest.InvoiceDetailInfoList.InvoiceDetailInfo> invoiceDetailInfo;

        /**
         * Gets the value of the invoiceDetailInfo property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the invoiceDetailInfo property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInvoiceDetailInfo().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TransNotifyRequest.InvoiceDetailInfoList.InvoiceDetailInfo }
         * 
         * 
         */
        public List<TransNotifyRequest.InvoiceDetailInfoList.InvoiceDetailInfo> getInvoiceDetailInfo() {
            if (invoiceDetailInfo == null) {
                invoiceDetailInfo = new ArrayList<TransNotifyRequest.InvoiceDetailInfoList.InvoiceDetailInfo>();
            }
            return this.invoiceDetailInfo;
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
         *         &lt;element name="InvoiceDetailId" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         &lt;element name="InvoiceId" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BLAcctId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="ApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="AdvApplyAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="ReversalAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="InvoiceAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="OpenAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="DisputeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="LateFeeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="PendingAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="WriteOffAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="ChargeCodeType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="ChargeCodeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="OfferingId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="LastUpdateSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="TaxAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="ParentInvoiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="ChargeCodeGroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "invoiceDetailId",
            "invoiceId",
            "invoiceNo",
            "transType",
            "currencyId",
            "dueDate",
            "invoiceDate",
            "blAcctId",
            "applyAmt",
            "advApplyAmt",
            "reversalAmt",
            "invoiceAmt",
            "openAmt",
            "disputeAmt",
            "lateFeeAmt",
            "pendingAmt",
            "writeOffAmt",
            "chargeCodeType",
            "chargeCodeId",
            "serviceType",
            "offeringId",
            "lastUpdateSeq",
            "regionId",
            "regionCode",
            "beId",
            "beCode",
            "billCycleId",
            "taxAmt",
            "parentInvoiceId",
            "chargeCodeGroup"
        })
        public static class InvoiceDetailInfo {

            @XmlElement(name = "InvoiceDetailId")
            protected BigDecimal invoiceDetailId;
            @XmlElement(name = "InvoiceId")
            protected long invoiceId;
            @XmlElement(name = "InvoiceNo", required = true)
            protected String invoiceNo;
            @XmlElement(name = "TransType", required = true)
            protected String transType;
            @XmlElement(name = "CurrencyId")
            protected long currencyId;
            @XmlElement(name = "DueDate", required = true)
            protected String dueDate;
            @XmlElement(name = "InvoiceDate", required = true)
            protected String invoiceDate;
            @XmlElement(name = "BLAcctId")
            protected Long blAcctId;
            @XmlElement(name = "ApplyAmt")
            protected long applyAmt;
            @XmlElement(name = "AdvApplyAmt")
            protected long advApplyAmt;
            @XmlElement(name = "ReversalAmt")
            protected Long reversalAmt;
            @XmlElement(name = "InvoiceAmt")
            protected long invoiceAmt;
            @XmlElement(name = "OpenAmt")
            protected long openAmt;
            @XmlElement(name = "DisputeAmt")
            protected Long disputeAmt;
            @XmlElement(name = "LateFeeAmt")
            protected Long lateFeeAmt;
            @XmlElement(name = "PendingAmt")
            protected Long pendingAmt;
            @XmlElement(name = "WriteOffAmt")
            protected Long writeOffAmt;
            @XmlElement(name = "ChargeCodeType")
            protected String chargeCodeType;
            @XmlElement(name = "ChargeCodeId")
            protected Long chargeCodeId;
            @XmlElement(name = "ServiceType")
            protected String serviceType;
            @XmlElement(name = "OfferingId")
            protected String offeringId;
            @XmlElement(name = "LastUpdateSeq", required = true)
            protected String lastUpdateSeq;
            @XmlElement(name = "RegionId")
            protected long regionId;
            @XmlElement(name = "RegionCode", required = true)
            protected String regionCode;
            @XmlElement(name = "BeId")
            protected long beId;
            @XmlElement(name = "BeCode", required = true)
            protected String beCode;
            @XmlElement(name = "BillCycleId")
            protected String billCycleId;
            @XmlElement(name = "TaxAmt")
            protected Long taxAmt;
            @XmlElement(name = "ParentInvoiceId")
            protected Long parentInvoiceId;
            @XmlElement(name = "ChargeCodeGroup")
            protected String chargeCodeGroup;

            /**
             * Gets the value of the invoiceDetailId property.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getInvoiceDetailId() {
                return invoiceDetailId;
            }

            /**
             * Sets the value of the invoiceDetailId property.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setInvoiceDetailId(BigDecimal value) {
                this.invoiceDetailId = value;
            }

            /**
             * Gets the value of the invoiceId property.
             * 
             */
            public long getInvoiceId() {
                return invoiceId;
            }

            /**
             * Sets the value of the invoiceId property.
             * 
             */
            public void setInvoiceId(long value) {
                this.invoiceId = value;
            }

            /**
             * Gets the value of the invoiceNo property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getInvoiceNo() {
                return invoiceNo;
            }

            /**
             * Sets the value of the invoiceNo property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setInvoiceNo(String value) {
                this.invoiceNo = value;
            }

            /**
             * Gets the value of the transType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTransType() {
                return transType;
            }

            /**
             * Sets the value of the transType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTransType(String value) {
                this.transType = value;
            }

            /**
             * Gets the value of the currencyId property.
             * 
             */
            public long getCurrencyId() {
                return currencyId;
            }

            /**
             * Sets the value of the currencyId property.
             * 
             */
            public void setCurrencyId(long value) {
                this.currencyId = value;
            }

            /**
             * Gets the value of the dueDate property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDueDate() {
                return dueDate;
            }

            /**
             * Sets the value of the dueDate property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDueDate(String value) {
                this.dueDate = value;
            }

            /**
             * Gets the value of the invoiceDate property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getInvoiceDate() {
                return invoiceDate;
            }

            /**
             * Sets the value of the invoiceDate property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setInvoiceDate(String value) {
                this.invoiceDate = value;
            }

            /**
             * Gets the value of the blAcctId property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getBLAcctId() {
                return blAcctId;
            }

            /**
             * Sets the value of the blAcctId property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setBLAcctId(Long value) {
                this.blAcctId = value;
            }

            /**
             * Gets the value of the applyAmt property.
             * 
             */
            public long getApplyAmt() {
                return applyAmt;
            }

            /**
             * Sets the value of the applyAmt property.
             * 
             */
            public void setApplyAmt(long value) {
                this.applyAmt = value;
            }

            /**
             * Gets the value of the advApplyAmt property.
             * 
             */
            public long getAdvApplyAmt() {
                return advApplyAmt;
            }

            /**
             * Sets the value of the advApplyAmt property.
             * 
             */
            public void setAdvApplyAmt(long value) {
                this.advApplyAmt = value;
            }

            /**
             * Gets the value of the reversalAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getReversalAmt() {
                return reversalAmt;
            }

            /**
             * Sets the value of the reversalAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setReversalAmt(Long value) {
                this.reversalAmt = value;
            }

            /**
             * Gets the value of the invoiceAmt property.
             * 
             */
            public long getInvoiceAmt() {
                return invoiceAmt;
            }

            /**
             * Sets the value of the invoiceAmt property.
             * 
             */
            public void setInvoiceAmt(long value) {
                this.invoiceAmt = value;
            }

            /**
             * Gets the value of the openAmt property.
             * 
             */
            public long getOpenAmt() {
                return openAmt;
            }

            /**
             * Sets the value of the openAmt property.
             * 
             */
            public void setOpenAmt(long value) {
                this.openAmt = value;
            }

            /**
             * Gets the value of the disputeAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getDisputeAmt() {
                return disputeAmt;
            }

            /**
             * Sets the value of the disputeAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setDisputeAmt(Long value) {
                this.disputeAmt = value;
            }

            /**
             * Gets the value of the lateFeeAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getLateFeeAmt() {
                return lateFeeAmt;
            }

            /**
             * Sets the value of the lateFeeAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setLateFeeAmt(Long value) {
                this.lateFeeAmt = value;
            }

            /**
             * Gets the value of the pendingAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getPendingAmt() {
                return pendingAmt;
            }

            /**
             * Sets the value of the pendingAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setPendingAmt(Long value) {
                this.pendingAmt = value;
            }

            /**
             * Gets the value of the writeOffAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getWriteOffAmt() {
                return writeOffAmt;
            }

            /**
             * Sets the value of the writeOffAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setWriteOffAmt(Long value) {
                this.writeOffAmt = value;
            }

            /**
             * Gets the value of the chargeCodeType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getChargeCodeType() {
                return chargeCodeType;
            }

            /**
             * Sets the value of the chargeCodeType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setChargeCodeType(String value) {
                this.chargeCodeType = value;
            }

            /**
             * Gets the value of the chargeCodeId property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getChargeCodeId() {
                return chargeCodeId;
            }

            /**
             * Sets the value of the chargeCodeId property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setChargeCodeId(Long value) {
                this.chargeCodeId = value;
            }

            /**
             * Gets the value of the serviceType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getServiceType() {
                return serviceType;
            }

            /**
             * Sets the value of the serviceType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setServiceType(String value) {
                this.serviceType = value;
            }

            /**
             * Gets the value of the offeringId property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOfferingId() {
                return offeringId;
            }

            /**
             * Sets the value of the offeringId property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOfferingId(String value) {
                this.offeringId = value;
            }

            /**
             * Gets the value of the lastUpdateSeq property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLastUpdateSeq() {
                return lastUpdateSeq;
            }

            /**
             * Sets the value of the lastUpdateSeq property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLastUpdateSeq(String value) {
                this.lastUpdateSeq = value;
            }

            /**
             * Gets the value of the regionId property.
             * 
             */
            public long getRegionId() {
                return regionId;
            }

            /**
             * Sets the value of the regionId property.
             * 
             */
            public void setRegionId(long value) {
                this.regionId = value;
            }

            /**
             * Gets the value of the regionCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRegionCode() {
                return regionCode;
            }

            /**
             * Sets the value of the regionCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRegionCode(String value) {
                this.regionCode = value;
            }

            /**
             * Gets the value of the beId property.
             * 
             */
            public long getBeId() {
                return beId;
            }

            /**
             * Sets the value of the beId property.
             * 
             */
            public void setBeId(long value) {
                this.beId = value;
            }

            /**
             * Gets the value of the beCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBeCode() {
                return beCode;
            }

            /**
             * Sets the value of the beCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBeCode(String value) {
                this.beCode = value;
            }

            /**
             * Gets the value of the billCycleId property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBillCycleId() {
                return billCycleId;
            }

            /**
             * Sets the value of the billCycleId property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBillCycleId(String value) {
                this.billCycleId = value;
            }

            /**
             * Gets the value of the taxAmt property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getTaxAmt() {
                return taxAmt;
            }

            /**
             * Sets the value of the taxAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setTaxAmt(Long value) {
                this.taxAmt = value;
            }

            /**
             * Gets the value of the parentInvoiceId property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getParentInvoiceId() {
                return parentInvoiceId;
            }

            /**
             * Sets the value of the parentInvoiceId property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setParentInvoiceId(Long value) {
                this.parentInvoiceId = value;
            }

            /**
             * Gets the value of the chargeCodeGroup property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getChargeCodeGroup() {
                return chargeCodeGroup;
            }

            /**
             * Sets the value of the chargeCodeGroup property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setChargeCodeGroup(String value) {
                this.chargeCodeGroup = value;
            }

        }

    }

}
