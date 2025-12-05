
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryDepositBalanceResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryDepositBalanceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DepositBalanceList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CreditID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="DepositType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="DepositOrigin" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "QueryDepositBalanceResult", propOrder = {
    "depositBalanceList"
})
public class QueryDepositBalanceResult {

    @XmlElement(name = "DepositBalanceList")
    protected List<QueryDepositBalanceResult.DepositBalanceList> depositBalanceList;

    /**
     * Gets the value of the depositBalanceList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the depositBalanceList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDepositBalanceList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryDepositBalanceResult.DepositBalanceList }
     * 
     * 
     */
    public List<QueryDepositBalanceResult.DepositBalanceList> getDepositBalanceList() {
        if (depositBalanceList == null) {
            depositBalanceList = new ArrayList<QueryDepositBalanceResult.DepositBalanceList>();
        }
        return this.depositBalanceList;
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
     *         &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CreditID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="DepositType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="DepositOrigin" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "acctKey",
        "creditID",
        "depositType",
        "amount",
        "initialAmount",
        "currencyID",
        "depositOrigin"
    })
    public static class DepositBalanceList {

        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "CreditID", required = true)
        protected String creditID;
        @XmlElement(name = "DepositType", required = true)
        protected String depositType;
        @XmlElement(name = "Amount")
        protected long amount;
        @XmlElement(name = "InitialAmount")
        protected long initialAmount;
        @XmlElement(name = "CurrencyID", required = true)
        protected BigInteger currencyID;
        @XmlElement(name = "DepositOrigin")
        protected List<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin> depositOrigin;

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
         * Gets the value of the creditID property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCreditID() {
            return creditID;
        }

        /**
         * Sets the value of the creditID property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCreditID(String value) {
            this.creditID = value;
        }

        /**
         * Gets the value of the depositType property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDepositType() {
            return depositType;
        }

        /**
         * Sets the value of the depositType property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDepositType(String value) {
            this.depositType = value;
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
         * Gets the value of the initialAmount property.
         * 
         */
        public long getInitialAmount() {
            return initialAmount;
        }

        /**
         * Sets the value of the initialAmount property.
         * 
         */
        public void setInitialAmount(long value) {
            this.initialAmount = value;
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
         * Gets the value of the depositOrigin property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the depositOrigin property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDepositOrigin().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryDepositBalanceResult.DepositBalanceList.DepositOrigin }
         * 
         * 
         */
        public List<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin> getDepositOrigin() {
            if (depositOrigin == null) {
                depositOrigin = new ArrayList<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin>();
            }
            return this.depositOrigin;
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
         *         &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "transID",
            "paymentMethod",
            "payChannelID",
            "amount",
            "operID",
            "deptID",
            "entryDate"
        })
        public static class DepositOrigin {

            @XmlElement(name = "TransID", required = true)
            protected String transID;
            @XmlElement(name = "PaymentMethod")
            protected String paymentMethod;
            @XmlElement(name = "PayChannelID")
            protected String payChannelID;
            @XmlElement(name = "Amount")
            protected long amount;
            @XmlElement(name = "OperID")
            protected Long operID;
            @XmlElement(name = "DeptID")
            protected Long deptID;
            @XmlElement(name = "EntryDate", required = true)
            protected String entryDate;

            /**
             * Gets the value of the transID property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTransID() {
                return transID;
            }

            /**
             * Sets the value of the transID property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTransID(String value) {
                this.transID = value;
            }

            /**
             * Gets the value of the paymentMethod property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPaymentMethod() {
                return paymentMethod;
            }

            /**
             * Sets the value of the paymentMethod property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPaymentMethod(String value) {
                this.paymentMethod = value;
            }

            /**
             * Gets the value of the payChannelID property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayChannelID() {
                return payChannelID;
            }

            /**
             * Sets the value of the payChannelID property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayChannelID(String value) {
                this.payChannelID = value;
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
             * Gets the value of the operID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getOperID() {
                return operID;
            }

            /**
             * Sets the value of the operID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setOperID(Long value) {
                this.operID = value;
            }

            /**
             * Gets the value of the deptID property.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getDeptID() {
                return deptID;
            }

            /**
             * Sets the value of the deptID property.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setDeptID(Long value) {
                this.deptID = value;
            }

            /**
             * Gets the value of the entryDate property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEntryDate() {
                return entryDate;
            }

            /**
             * Sets the value of the entryDate property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEntryDate(String value) {
                this.entryDate = value;
            }

        }

    }

}
