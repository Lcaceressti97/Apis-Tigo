
package com.huawei.cbs.dc.wsservice.bmpinterface;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryPAInfoResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryPAInfoResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PAInfoList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="PAID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PAType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BrokenDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CloseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="TotalPromiseAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="PAInvoiceList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PAInvoiceInfo" maxOccurs="unbounded"/>
 *                   &lt;element name="PADetailList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PADetailInfo" maxOccurs="unbounded"/>
 *                   &lt;element name="PAPaymentList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PAPaymentInfo" maxOccurs="unbounded" minOccurs="0"/>
 *                   &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlType(name = "QueryPAInfoResult", propOrder = {
    "paInfoList"
})
public class QueryPAInfoResult {

    @XmlElement(name = "PAInfoList")
    protected List<QueryPAInfoResult.PAInfoList> paInfoList;

    /**
     * Gets the value of the paInfoList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paInfoList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPAInfoList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryPAInfoResult.PAInfoList }
     * 
     * 
     */
    public List<QueryPAInfoResult.PAInfoList> getPAInfoList() {
        if (paInfoList == null) {
            paInfoList = new ArrayList<QueryPAInfoResult.PAInfoList>();
        }
        return this.paInfoList;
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
     *         &lt;element name="PAID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PAType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BrokenDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CloseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="TotalPromiseAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="PAInvoiceList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PAInvoiceInfo" maxOccurs="unbounded"/>
     *         &lt;element name="PADetailList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PADetailInfo" maxOccurs="unbounded"/>
     *         &lt;element name="PAPaymentList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PAPaymentInfo" maxOccurs="unbounded" minOccurs="0"/>
     *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
        "paid",
        "accountCode",
        "paType",
        "createDate",
        "brokenDate",
        "closeDate",
        "totalPromiseAmt",
        "paInvoiceList",
        "paDetailList",
        "paPaymentList",
        "additionalProperty"
    })
    public static class PAInfoList {

        @XmlElement(name = "PAID", required = true)
        protected String paid;
        @XmlElement(name = "AccountCode", required = true)
        protected String accountCode;
        @XmlElement(name = "PAType", required = true)
        protected String paType;
        @XmlElement(name = "CreateDate", required = true)
        protected String createDate;
        @XmlElement(name = "BrokenDate")
        protected String brokenDate;
        @XmlElement(name = "CloseDate")
        protected String closeDate;
        @XmlElement(name = "TotalPromiseAmt")
        protected long totalPromiseAmt;
        @XmlElement(name = "PAInvoiceList", required = true)
        protected List<PAInvoiceInfo> paInvoiceList;
        @XmlElement(name = "PADetailList", required = true)
        protected List<PADetailInfo> paDetailList;
        @XmlElement(name = "PAPaymentList")
        protected List<PAPaymentInfo> paPaymentList;
        @XmlElement(name = "AdditionalProperty")
        protected List<SimpleProperty> additionalProperty;

        /**
         * Gets the value of the paid property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAID() {
            return paid;
        }

        /**
         * Sets the value of the paid property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAID(String value) {
            this.paid = value;
        }

        /**
         * Gets the value of the accountCode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccountCode() {
            return accountCode;
        }

        /**
         * Sets the value of the accountCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccountCode(String value) {
            this.accountCode = value;
        }

        /**
         * Gets the value of the paType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAType() {
            return paType;
        }

        /**
         * Sets the value of the paType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAType(String value) {
            this.paType = value;
        }

        /**
         * Gets the value of the createDate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCreateDate() {
            return createDate;
        }

        /**
         * Sets the value of the createDate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCreateDate(String value) {
            this.createDate = value;
        }

        /**
         * Gets the value of the brokenDate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBrokenDate() {
            return brokenDate;
        }

        /**
         * Sets the value of the brokenDate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBrokenDate(String value) {
            this.brokenDate = value;
        }

        /**
         * Gets the value of the closeDate property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCloseDate() {
            return closeDate;
        }

        /**
         * Sets the value of the closeDate property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCloseDate(String value) {
            this.closeDate = value;
        }

        /**
         * Gets the value of the totalPromiseAmt property.
         * 
         */
        public long getTotalPromiseAmt() {
            return totalPromiseAmt;
        }

        /**
         * Sets the value of the totalPromiseAmt property.
         * 
         */
        public void setTotalPromiseAmt(long value) {
            this.totalPromiseAmt = value;
        }

        /**
         * Gets the value of the paInvoiceList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the paInvoiceList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPAInvoiceList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PAInvoiceInfo }
         * 
         * 
         */
        public List<PAInvoiceInfo> getPAInvoiceList() {
            if (paInvoiceList == null) {
                paInvoiceList = new ArrayList<PAInvoiceInfo>();
            }
            return this.paInvoiceList;
        }

        /**
         * Gets the value of the paDetailList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the paDetailList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPADetailList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PADetailInfo }
         * 
         * 
         */
        public List<PADetailInfo> getPADetailList() {
            if (paDetailList == null) {
                paDetailList = new ArrayList<PADetailInfo>();
            }
            return this.paDetailList;
        }

        /**
         * Gets the value of the paPaymentList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the paPaymentList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPAPaymentList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PAPaymentInfo }
         * 
         * 
         */
        public List<PAPaymentInfo> getPAPaymentList() {
            if (paPaymentList == null) {
                paPaymentList = new ArrayList<PAPaymentInfo>();
            }
            return this.paPaymentList;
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
