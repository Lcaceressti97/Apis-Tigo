
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryInvoiceEnhancedRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryInvoiceEnhancedRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="QueryObj">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="CustAccessCode">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;choice>
 *                             &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/choice>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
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
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="InvoiceHeaderFilter" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;choice>
 *                     &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="TimePeriod">
 *                       &lt;complexType>
 *                         &lt;complexContent>
 *                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                             &lt;sequence>
 *                               &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                               &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;/sequence>
 *                           &lt;/restriction>
 *                         &lt;/complexContent>
 *                       &lt;/complexType>
 *                     &lt;/element>
 *                   &lt;/choice>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="RetrieveDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TotalRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BeginRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="FetchRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryInvoiceEnhancedRequest", propOrder = {
    "queryObj",
    "invoiceHeaderFilter",
    "retrieveDetail",
    "totalRowNum",
    "beginRowNum",
    "fetchRowNum"
})
public class QueryInvoiceEnhancedRequest {

    @XmlElement(name = "QueryObj", required = true)
    protected QueryInvoiceEnhancedRequest.QueryObj queryObj;
    @XmlElement(name = "InvoiceHeaderFilter")
    protected QueryInvoiceEnhancedRequest.InvoiceHeaderFilter invoiceHeaderFilter;
    @XmlElement(name = "RetrieveDetail")
    protected String retrieveDetail;
    @XmlElement(name = "TotalRowNum", required = true)
    protected String totalRowNum;
    @XmlElement(name = "BeginRowNum", required = true)
    protected String beginRowNum;
    @XmlElement(name = "FetchRowNum", required = true)
    protected String fetchRowNum;

    /**
     * Gets the value of the queryObj property.
     * 
     * @return
     *     possible object is
     *     {@link QueryInvoiceEnhancedRequest.QueryObj }
     *     
     */
    public QueryInvoiceEnhancedRequest.QueryObj getQueryObj() {
        return queryObj;
    }

    /**
     * Sets the value of the queryObj property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryInvoiceEnhancedRequest.QueryObj }
     *     
     */
    public void setQueryObj(QueryInvoiceEnhancedRequest.QueryObj value) {
        this.queryObj = value;
    }

    /**
     * Gets the value of the invoiceHeaderFilter property.
     * 
     * @return
     *     possible object is
     *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter }
     *     
     */
    public QueryInvoiceEnhancedRequest.InvoiceHeaderFilter getInvoiceHeaderFilter() {
        return invoiceHeaderFilter;
    }

    /**
     * Sets the value of the invoiceHeaderFilter property.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter }
     *     
     */
    public void setInvoiceHeaderFilter(QueryInvoiceEnhancedRequest.InvoiceHeaderFilter value) {
        this.invoiceHeaderFilter = value;
    }

    /**
     * Gets the value of the retrieveDetail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRetrieveDetail() {
        return retrieveDetail;
    }

    /**
     * Sets the value of the retrieveDetail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRetrieveDetail(String value) {
        this.retrieveDetail = value;
    }

    /**
     * Gets the value of the totalRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTotalRowNum() {
        return totalRowNum;
    }

    /**
     * Sets the value of the totalRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTotalRowNum(String value) {
        this.totalRowNum = value;
    }

    /**
     * Gets the value of the beginRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeginRowNum() {
        return beginRowNum;
    }

    /**
     * Sets the value of the beginRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeginRowNum(String value) {
        this.beginRowNum = value;
    }

    /**
     * Gets the value of the fetchRowNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFetchRowNum() {
        return fetchRowNum;
    }

    /**
     * Sets the value of the fetchRowNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFetchRowNum(String value) {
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
     *         &lt;choice>
     *           &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="TimePeriod">
     *             &lt;complexType>
     *               &lt;complexContent>
     *                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                   &lt;sequence>
     *                     &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                     &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;/sequence>
     *                 &lt;/restriction>
     *               &lt;/complexContent>
     *             &lt;/complexType>
     *           &lt;/element>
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
        "invoiceNo",
        "status",
        "billCycleID",
        "timePeriod"
    })
    public static class InvoiceHeaderFilter {

        @XmlElement(name = "InvoiceNo")
        protected String invoiceNo;
        @XmlElement(name = "Status")
        protected String status;
        @XmlElement(name = "BillCycleID")
        protected String billCycleID;
        @XmlElement(name = "TimePeriod")
        protected QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod timePeriod;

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
         * Gets the value of the timePeriod property.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod }
         *     
         */
        public QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod getTimePeriod() {
            return timePeriod;
        }

        /**
         * Sets the value of the timePeriod property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod }
         *     
         */
        public void setTimePeriod(QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod value) {
            this.timePeriod = value;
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
         *         &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "startTime",
            "endTime"
        })
        public static class TimePeriod {

            @XmlElement(name = "StartTime", required = true)
            protected String startTime;
            @XmlElement(name = "EndTime", required = true)
            protected String endTime;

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
     *         &lt;element name="CustAccessCode">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;choice>
     *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/choice>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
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
        "custAccessCode",
        "acctAccessCode"
    })
    public static class QueryObj {

        @XmlElement(name = "CustAccessCode")
        protected QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode custAccessCode;
        @XmlElement(name = "AcctAccessCode")
        protected QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode acctAccessCode;

        /**
         * Gets the value of the custAccessCode property.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode }
         *     
         */
        public QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode getCustAccessCode() {
            return custAccessCode;
        }

        /**
         * Sets the value of the custAccessCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode }
         *     
         */
        public void setCustAccessCode(QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode value) {
            this.custAccessCode = value;
        }

        /**
         * Gets the value of the acctAccessCode property.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode }
         *     
         */
        public QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode getAcctAccessCode() {
            return acctAccessCode;
        }

        /**
         * Sets the value of the acctAccessCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode }
         *     
         */
        public void setAcctAccessCode(QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode value) {
            this.acctAccessCode = value;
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
         *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "primaryIdentity",
            "customerKey",
            "customerCode"
        })
        public static class CustAccessCode {

            @XmlElement(name = "PrimaryIdentity")
            protected String primaryIdentity;
            @XmlElement(name = "CustomerKey")
            protected String customerKey;
            @XmlElement(name = "CustomerCode")
            protected String customerCode;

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
             * Gets the value of the customerKey property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomerKey() {
                return customerKey;
            }

            /**
             * Sets the value of the customerKey property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomerKey(String value) {
                this.customerKey = value;
            }

            /**
             * Gets the value of the customerCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomerCode() {
                return customerCode;
            }

            /**
             * Sets the value of the customerCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomerCode(String value) {
                this.customerCode = value;
            }

        }

    }

}
