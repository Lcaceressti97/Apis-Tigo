
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryCashRegisterResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryCashRegisterResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CashRegisterInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CashInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                   &lt;element name="TransactionInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                                 &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                   &lt;element name="Status">
 *                     &lt;simpleType>
 *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                         &lt;length value="1"/>
 *                       &lt;/restriction>
 *                     &lt;/simpleType>
 *                   &lt;/element>
 *                   &lt;element name="OpenTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CloseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryCashRegisterResult", propOrder = {
    "cashRegisterInfo"
})
public class QueryCashRegisterResult {

    @XmlElement(name = "CashRegisterInfo")
    protected List<QueryCashRegisterResult.CashRegisterInfo> cashRegisterInfo;

    /**
     * Gets the value of the cashRegisterInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cashRegisterInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCashRegisterInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryCashRegisterResult.CashRegisterInfo }
     * 
     * 
     */
    public List<QueryCashRegisterResult.CashRegisterInfo> getCashRegisterInfo() {
        if (cashRegisterInfo == null) {
            cashRegisterInfo = new ArrayList<QueryCashRegisterResult.CashRegisterInfo>();
        }
        return this.cashRegisterInfo;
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
     *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CashInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         &lt;element name="TransactionInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                                       &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         &lt;element name="Status">
     *           &lt;simpleType>
     *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *               &lt;length value="1"/>
     *             &lt;/restriction>
     *           &lt;/simpleType>
     *         &lt;/element>
     *         &lt;element name="OpenTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CloseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "operID",
        "currencyID",
        "cashInfo",
        "transactionInfo",
        "status",
        "openTime",
        "closeTime"
    })
    public static class CashRegisterInfo {

        @XmlElement(name = "OperID")
        protected long operID;
        @XmlElement(name = "CurrencyID")
        protected long currencyID;
        @XmlElement(name = "CashInfo")
        protected QueryCashRegisterResult.CashRegisterInfo.CashInfo cashInfo;
        @XmlElement(name = "TransactionInfo")
        protected QueryCashRegisterResult.CashRegisterInfo.TransactionInfo transactionInfo;
        @XmlElement(name = "Status", required = true)
        protected String status;
        @XmlElement(name = "OpenTime", required = true)
        protected String openTime;
        @XmlElement(name = "CloseTime")
        protected String closeTime;

        /**
         * Gets the value of the operID property.
         * 
         */
        public long getOperID() {
            return operID;
        }

        /**
         * Sets the value of the operID property.
         * 
         */
        public void setOperID(long value) {
            this.operID = value;
        }

        /**
         * Gets the value of the currencyID property.
         * 
         */
        public long getCurrencyID() {
            return currencyID;
        }

        /**
         * Sets the value of the currencyID property.
         * 
         */
        public void setCurrencyID(long value) {
            this.currencyID = value;
        }

        /**
         * Gets the value of the cashInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo }
         *     
         */
        public QueryCashRegisterResult.CashRegisterInfo.CashInfo getCashInfo() {
            return cashInfo;
        }

        /**
         * Sets the value of the cashInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo }
         *     
         */
        public void setCashInfo(QueryCashRegisterResult.CashRegisterInfo.CashInfo value) {
            this.cashInfo = value;
        }

        /**
         * Gets the value of the transactionInfo property.
         * 
         * @return
         *     possible object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo }
         *     
         */
        public QueryCashRegisterResult.CashRegisterInfo.TransactionInfo getTransactionInfo() {
            return transactionInfo;
        }

        /**
         * Sets the value of the transactionInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo }
         *     
         */
        public void setTransactionInfo(QueryCashRegisterResult.CashRegisterInfo.TransactionInfo value) {
            this.transactionInfo = value;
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
         * Gets the value of the openTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOpenTime() {
            return openTime;
        }

        /**
         * Sets the value of the openTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOpenTime(String value) {
            this.openTime = value;
        }

        /**
         * Gets the value of the closeTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCloseTime() {
            return closeTime;
        }

        /**
         * Sets the value of the closeTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCloseTime(String value) {
            this.closeTime = value;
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
         *         &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "totalCashAmount",
            "initAmount",
            "adjustAmount",
            "transfetoSafeAmount",
            "cashTransactonAmout",
            "transdetail"
        })
        public static class CashInfo {

            @XmlElement(name = "TotalCashAmount")
            protected long totalCashAmount;
            @XmlElement(name = "InitAmount")
            protected long initAmount;
            @XmlElement(name = "AdjustAmount")
            protected long adjustAmount;
            @XmlElement(name = "TransfetoSafeAmount")
            protected long transfetoSafeAmount;
            @XmlElement(name = "CashTransactonAmout")
            protected long cashTransactonAmout;
            @XmlElement(name = "Transdetail")
            protected List<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail> transdetail;

            /**
             * Gets the value of the totalCashAmount property.
             * 
             */
            public long getTotalCashAmount() {
                return totalCashAmount;
            }

            /**
             * Sets the value of the totalCashAmount property.
             * 
             */
            public void setTotalCashAmount(long value) {
                this.totalCashAmount = value;
            }

            /**
             * Gets the value of the initAmount property.
             * 
             */
            public long getInitAmount() {
                return initAmount;
            }

            /**
             * Sets the value of the initAmount property.
             * 
             */
            public void setInitAmount(long value) {
                this.initAmount = value;
            }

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
             * Gets the value of the transfetoSafeAmount property.
             * 
             */
            public long getTransfetoSafeAmount() {
                return transfetoSafeAmount;
            }

            /**
             * Sets the value of the transfetoSafeAmount property.
             * 
             */
            public void setTransfetoSafeAmount(long value) {
                this.transfetoSafeAmount = value;
            }

            /**
             * Gets the value of the cashTransactonAmout property.
             * 
             */
            public long getCashTransactonAmout() {
                return cashTransactonAmout;
            }

            /**
             * Sets the value of the cashTransactonAmout property.
             * 
             */
            public void setCashTransactonAmout(long value) {
                this.cashTransactonAmout = value;
            }

            /**
             * Gets the value of the transdetail property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the transdetail property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTransdetail().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail }
             * 
             * 
             */
            public List<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail> getTransdetail() {
                if (transdetail == null) {
                    transdetail = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail>();
                }
                return this.transdetail;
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
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "amount",
                "transactionTime"
            })
            public static class Transdetail {

                @XmlElement(name = "Amount")
                protected long amount;
                @XmlElement(name = "TransactionTime", required = true)
                protected String transactionTime;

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
                 * Gets the value of the transactionTime property.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTransactionTime() {
                    return transactionTime;
                }

                /**
                 * Sets the value of the transactionTime property.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTransactionTime(String value) {
                    this.transactionTime = value;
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
         *         &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                             &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "totalTransactionAmount",
            "transactionList"
        })
        public static class TransactionInfo {

            @XmlElement(name = "TotalTransactionAmount")
            protected long totalTransactionAmount;
            @XmlElement(name = "TransactionList")
            protected List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList> transactionList;

            /**
             * Gets the value of the totalTransactionAmount property.
             * 
             */
            public long getTotalTransactionAmount() {
                return totalTransactionAmount;
            }

            /**
             * Sets the value of the totalTransactionAmount property.
             * 
             */
            public void setTotalTransactionAmount(long value) {
                this.totalTransactionAmount = value;
            }

            /**
             * Gets the value of the transactionList property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the transactionList property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTransactionList().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList }
             * 
             * 
             */
            public List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList> getTransactionList() {
                if (transactionList == null) {
                    transactionList = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList>();
                }
                return this.transactionList;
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
             *         &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *                   &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "transactionAmount",
                "paymentMethodID",
                "transdetail"
            })
            public static class TransactionList {

                @XmlElement(name = "TransactionAmount")
                protected long transactionAmount;
                @XmlElement(name = "PaymentMethodID")
                protected long paymentMethodID;
                @XmlElement(name = "Transdetail")
                protected List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail> transdetail;

                /**
                 * Gets the value of the transactionAmount property.
                 * 
                 */
                public long getTransactionAmount() {
                    return transactionAmount;
                }

                /**
                 * Sets the value of the transactionAmount property.
                 * 
                 */
                public void setTransactionAmount(long value) {
                    this.transactionAmount = value;
                }

                /**
                 * Gets the value of the paymentMethodID property.
                 * 
                 */
                public long getPaymentMethodID() {
                    return paymentMethodID;
                }

                /**
                 * Sets the value of the paymentMethodID property.
                 * 
                 */
                public void setPaymentMethodID(long value) {
                    this.paymentMethodID = value;
                }

                /**
                 * Gets the value of the transdetail property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the transdetail property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getTransdetail().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail }
                 * 
                 * 
                 */
                public List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail> getTransdetail() {
                    if (transdetail == null) {
                        transdetail = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail>();
                    }
                    return this.transdetail;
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
                 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
                 *         &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                    "amount",
                    "transactionTime"
                })
                public static class Transdetail {

                    @XmlElement(name = "Amount")
                    protected long amount;
                    @XmlElement(name = "TransactionTime", required = true)
                    protected String transactionTime;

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
                     * Gets the value of the transactionTime property.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getTransactionTime() {
                        return transactionTime;
                    }

                    /**
                     * Sets the value of the transactionTime property.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setTransactionTime(String value) {
                        this.transactionTime = value;
                    }

                }

            }

        }

    }

}
