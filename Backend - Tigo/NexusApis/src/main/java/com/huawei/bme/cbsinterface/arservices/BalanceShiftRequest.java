
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BalanceShiftRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BalanceShiftRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransferorAcct">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="TransfereeAcct">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "BalanceShiftRequest", propOrder = {
    "transferorAcct",
    "transfereeAcct"
})
public class BalanceShiftRequest {

    @XmlElement(name = "TransferorAcct", required = true)
    protected BalanceShiftRequest.TransferorAcct transferorAcct;
    @XmlElement(name = "TransfereeAcct", required = true)
    protected BalanceShiftRequest.TransfereeAcct transfereeAcct;

    /**
     * Gets the value of the transferorAcct property.
     * 
     * @return
     *     possible object is
     *     {@link BalanceShiftRequest.TransferorAcct }
     *     
     */
    public BalanceShiftRequest.TransferorAcct getTransferorAcct() {
        return transferorAcct;
    }

    /**
     * Sets the value of the transferorAcct property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceShiftRequest.TransferorAcct }
     *     
     */
    public void setTransferorAcct(BalanceShiftRequest.TransferorAcct value) {
        this.transferorAcct = value;
    }

    /**
     * Gets the value of the transfereeAcct property.
     * 
     * @return
     *     possible object is
     *     {@link BalanceShiftRequest.TransfereeAcct }
     *     
     */
    public BalanceShiftRequest.TransfereeAcct getTransfereeAcct() {
        return transfereeAcct;
    }

    /**
     * Sets the value of the transfereeAcct property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceShiftRequest.TransfereeAcct }
     *     
     */
    public void setTransfereeAcct(BalanceShiftRequest.TransfereeAcct value) {
        this.transfereeAcct = value;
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
     *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "accountCode"
    })
    public static class TransfereeAcct {

        @XmlElement(name = "AccountCode")
        protected String accountCode;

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
     *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "accountCode"
    })
    public static class TransferorAcct {

        @XmlElement(name = "AccountCode")
        protected String accountCode;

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

    }

}
