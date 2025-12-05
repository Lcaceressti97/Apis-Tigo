
package com.huawei.bme.cbsinterface.arcustomizedservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;


/**
 * <p>Java class for PayUpfrontResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PayUpfrontResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PayUpfrontSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="FeeDetailInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PrintingCorrelatives" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TaxCorrelatives" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PayUpfrontResult", propOrder = {
    "payUpfrontSerialNo",
    "acctKey",
    "dueDate",
    "feeDetailInfo",
    "invoiceNo",
    "printingCorrelatives",
    "taxCorrelatives",
    "additionalProperty"
})
public class PayUpfrontResult {

    @XmlElement(name = "PayUpfrontSerialNo", required = true)
    protected String payUpfrontSerialNo;
    @XmlElement(name = "AcctKey", required = true)
    protected String acctKey;
    @XmlElement(name = "DueDate", required = true)
    protected String dueDate;
    @XmlElement(name = "FeeDetailInfo")
    protected List<PayUpfrontResult.FeeDetailInfo> feeDetailInfo;
    @XmlElement(name = "InvoiceNo", required = true)
    protected String invoiceNo;
    @XmlElement(name = "PrintingCorrelatives", required = true)
    protected String printingCorrelatives;
    @XmlElement(name = "TaxCorrelatives", required = true)
    protected String taxCorrelatives;
    @XmlElement(name = "AdditionalProperty")
    protected List<SimpleProperty> additionalProperty;

    /**
     * Gets the value of the payUpfrontSerialNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPayUpfrontSerialNo() {
        return payUpfrontSerialNo;
    }

    /**
     * Sets the value of the payUpfrontSerialNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPayUpfrontSerialNo(String value) {
        this.payUpfrontSerialNo = value;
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
     * Gets the value of the feeDetailInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the feeDetailInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFeeDetailInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PayUpfrontResult.FeeDetailInfo }
     * 
     * 
     */
    public List<PayUpfrontResult.FeeDetailInfo> getFeeDetailInfo() {
        if (feeDetailInfo == null) {
            feeDetailInfo = new ArrayList<PayUpfrontResult.FeeDetailInfo>();
        }
        return this.feeDetailInfo;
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
     * Gets the value of the printingCorrelatives property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrintingCorrelatives() {
        return printingCorrelatives;
    }

    /**
     * Sets the value of the printingCorrelatives property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrintingCorrelatives(String value) {
        this.printingCorrelatives = value;
    }

    /**
     * Gets the value of the taxCorrelatives property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTaxCorrelatives() {
        return taxCorrelatives;
    }

    /**
     * Sets the value of the taxCorrelatives property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTaxCorrelatives(String value) {
        this.taxCorrelatives = value;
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
     *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "chargeAmount",
        "taxAmount",
        "currencyId"
    })
    public static class FeeDetailInfo {

        @XmlElement(name = "ChargeCode", required = true)
        protected String chargeCode;
        @XmlElement(name = "ChargeAmount")
        protected long chargeAmount;
        @XmlElement(name = "TaxAmount")
        protected long taxAmount;
        @XmlElement(name = "CurrencyId", required = true)
        protected BigInteger currencyId;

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
         * Gets the value of the currencyId property.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getCurrencyId() {
            return currencyId;
        }

        /**
         * Sets the value of the currencyId property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setCurrencyId(BigInteger value) {
            this.currencyId = value;
        }

    }

}
