
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryTestBillingStatusResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryTestBillingStatusResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="XMLFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FMTFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FMTFileType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="BillCycleInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="InvoiceDetail" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ChargeOwnerType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ChargeOwnerKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="TAXAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="DiscountAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="TotalRowNum" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="BeginRowNum" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="FetchRowNum" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryTestBillingStatusResult", propOrder = {
    "status",
    "xmlFileName",
    "fmtFileName",
    "fmtFileType",
    "invoiceAmount",
    "billCycleInfo",
    "invoiceDetail",
    "totalRowNum",
    "beginRowNum",
    "fetchRowNum"
})
public class QueryTestBillingStatusResult {

    @XmlElement(name = "Status", required = true)
    protected String status;
    @XmlElement(name = "XMLFileName")
    protected String xmlFileName;
    @XmlElement(name = "FMTFileName")
    protected String fmtFileName;
    @XmlElement(name = "FMTFileType")
    protected String fmtFileType;
    @XmlElement(name = "InvoiceAmount")
    protected Long invoiceAmount;
    @XmlElement(name = "BillCycleInfo")
    protected List<QueryTestBillingStatusResult.BillCycleInfo> billCycleInfo;
    @XmlElement(name = "InvoiceDetail")
    protected List<QueryTestBillingStatusResult.InvoiceDetail> invoiceDetail;
    @XmlElement(name = "TotalRowNum")
    protected BigInteger totalRowNum;
    @XmlElement(name = "BeginRowNum")
    protected BigInteger beginRowNum;
    @XmlElement(name = "FetchRowNum")
    protected BigInteger fetchRowNum;

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the xmlFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXMLFileName() {
        return xmlFileName;
    }

    /**
     * Sets the value of the xmlFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXMLFileName(String value) {
        this.xmlFileName = value;
    }

    /**
     * Gets the value of the fmtFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFMTFileName() {
        return fmtFileName;
    }

    /**
     * Sets the value of the fmtFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFMTFileName(String value) {
        this.fmtFileName = value;
    }

    /**
     * Gets the value of the fmtFileType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFMTFileType() {
        return fmtFileType;
    }

    /**
     * Sets the value of the fmtFileType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFMTFileType(String value) {
        this.fmtFileType = value;
    }

    /**
     * Gets the value of the invoiceAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInvoiceAmount() {
        return invoiceAmount;
    }

    /**
     * Sets the value of the invoiceAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInvoiceAmount(Long value) {
        this.invoiceAmount = value;
    }

    /**
     * Gets the value of the billCycleInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the billCycleInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBillCycleInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryTestBillingStatusResult.BillCycleInfo }
     * 
     * 
     */
    public List<QueryTestBillingStatusResult.BillCycleInfo> getBillCycleInfo() {
        if (billCycleInfo == null) {
            billCycleInfo = new ArrayList<QueryTestBillingStatusResult.BillCycleInfo>();
        }
        return this.billCycleInfo;
    }

    /**
     * Gets the value of the invoiceDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the invoiceDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInvoiceDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryTestBillingStatusResult.InvoiceDetail }
     * 
     * 
     */
    public List<QueryTestBillingStatusResult.InvoiceDetail> getInvoiceDetail() {
        if (invoiceDetail == null) {
            invoiceDetail = new ArrayList<QueryTestBillingStatusResult.InvoiceDetail>();
        }
        return this.invoiceDetail;
    }

    /**
     * Gets the value of the totalRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTotalRowNum() {
        return totalRowNum;
    }

    /**
     * Sets the value of the totalRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTotalRowNum(BigInteger value) {
        this.totalRowNum = value;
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
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "billCycleID",
        "billCycleBeginTime",
        "billCycleEndTime"
    })
    public static class BillCycleInfo {

        @XmlElement(name = "BillCycleID", required = true)
        protected String billCycleID;
        @XmlElement(name = "BillCycleBeginTime", required = true)
        protected String billCycleBeginTime;
        @XmlElement(name = "BillCycleEndTime", required = true)
        protected String billCycleEndTime;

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
         * Gets the value of the billCycleBeginTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleBeginTime() {
            return billCycleBeginTime;
        }

        /**
         * Sets the value of the billCycleBeginTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleBeginTime(String value) {
            this.billCycleBeginTime = value;
        }

        /**
         * Gets the value of the billCycleEndTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleEndTime() {
            return billCycleEndTime;
        }

        /**
         * Sets the value of the billCycleEndTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleEndTime(String value) {
            this.billCycleEndTime = value;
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
     *         &lt;element name="ChargeOwnerType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ChargeOwnerKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="TAXAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="DiscountAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "serviceCategory",
        "chargeOwnerType",
        "chargeOwnerKey",
        "chargeCode",
        "chargeAmount",
        "taxAmount",
        "discountAmt",
        "offeringID",
        "startDate",
        "endDate",
        "description",
        "currencyID"
    })
    public static class InvoiceDetail {

        @XmlElement(name = "ServiceCategory", required = true)
        protected String serviceCategory;
        @XmlElement(name = "ChargeOwnerType")
        protected String chargeOwnerType;
        @XmlElement(name = "ChargeOwnerKey")
        protected String chargeOwnerKey;
        @XmlElement(name = "ChargeCode")
        protected String chargeCode;
        @XmlElement(name = "ChargeAmount")
        protected long chargeAmount;
        @XmlElement(name = "TAXAmount")
        protected long taxAmount;
        @XmlElement(name = "DiscountAmt")
        protected Long discountAmt;
        @XmlElement(name = "OfferingID")
        protected String offeringID;
        @XmlElement(name = "StartDate")
        protected String startDate;
        @XmlElement(name = "EndDate")
        protected String endDate;
        @XmlElement(name = "Description")
        protected String description;
        @XmlElement(name = "CurrencyID", required = true)
        protected BigInteger currencyID;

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
         * Gets the value of the chargeOwnerType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getChargeOwnerType() {
            return chargeOwnerType;
        }

        /**
         * Sets the value of the chargeOwnerType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setChargeOwnerType(String value) {
            this.chargeOwnerType = value;
        }

        /**
         * Gets the value of the chargeOwnerKey property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getChargeOwnerKey() {
            return chargeOwnerKey;
        }

        /**
         * Sets the value of the chargeOwnerKey property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setChargeOwnerKey(String value) {
            this.chargeOwnerKey = value;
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
         * Gets the value of the taxAmount property.
         * 
         */
        public long getTAXAmount() {
            return taxAmount;
        }

        /**
         * Sets the value of the taxAmount property.
         * 
         */
        public void setTAXAmount(long value) {
            this.taxAmount = value;
        }

        /**
         * Gets the value of the discountAmt property.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getDiscountAmt() {
            return discountAmt;
        }

        /**
         * Sets the value of the discountAmt property.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setDiscountAmt(Long value) {
            this.discountAmt = value;
        }

        /**
         * Gets the value of the offeringID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOfferingID() {
            return offeringID;
        }

        /**
         * Sets the value of the offeringID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOfferingID(String value) {
            this.offeringID = value;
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

    }

}
