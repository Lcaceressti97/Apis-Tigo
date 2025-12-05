
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for updVoucher_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="updVoucher_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IDCompany" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDSystem" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDVoucher" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDReference" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Period" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         &lt;element name="Voucher">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Original" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherSYS_Type" minOccurs="0"/>
 *                   &lt;element name="External" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Pre" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}External_Type" minOccurs="0"/>
 *                             &lt;element name="Post" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherReference_Type" minOccurs="0"/>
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
 *         &lt;element name="Reference" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Pre" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}External_Type" minOccurs="0"/>
 *                   &lt;element name="Post" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherReference_Type" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="TaxPayer" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}TaxPayer_Type" minOccurs="0"/>
 *         &lt;element name="ReferenceSystem" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Fields_Type" minOccurs="0"/>
 *         &lt;element name="Items" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Items_Type" minOccurs="0"/>
 *         &lt;element name="Amounts" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Amounts_Type"/>
 *         &lt;element name="User" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Terminal" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TestOnly" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "updVoucher_Type", propOrder = {
    "idCompany",
    "idSystem",
    "idVoucher",
    "idReference",
    "period",
    "voucher",
    "reference",
    "taxPayer",
    "referenceSystem",
    "items",
    "amounts",
    "user",
    "terminal",
    "testOnly"
})
public class UpdVoucherType {

    @XmlElement(name = "IDCompany")
    protected long idCompany;
    @XmlElement(name = "IDSystem")
    protected long idSystem;
    @XmlElement(name = "IDVoucher")
    protected long idVoucher;
    @XmlElement(name = "IDReference")
    protected long idReference;
    @XmlElement(name = "Period", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar period;
    @XmlElement(name = "Voucher", required = true)
    protected UpdVoucherType.Voucher voucher;
    @XmlElement(name = "Reference")
    protected UpdVoucherType.Reference reference;
    @XmlElement(name = "TaxPayer")
    protected TaxPayerType taxPayer;
    @XmlElement(name = "ReferenceSystem")
    protected FieldsType referenceSystem;
    @XmlElement(name = "Items")
    protected ItemsType items;
    @XmlElement(name = "Amounts", required = true)
    protected AmountsType amounts;
    @XmlElement(name = "User", required = true)
    protected String user;
    @XmlElement(name = "Terminal", required = true)
    protected String terminal;
    @XmlElement(name = "TestOnly")
    protected Boolean testOnly;

    /**
     * Gets the value of the idCompany property.
     * 
     */
    public long getIDCompany() {
        return idCompany;
    }

    /**
     * Sets the value of the idCompany property.
     * 
     */
    public void setIDCompany(long value) {
        this.idCompany = value;
    }

    /**
     * Gets the value of the idSystem property.
     * 
     */
    public long getIDSystem() {
        return idSystem;
    }

    /**
     * Sets the value of the idSystem property.
     * 
     */
    public void setIDSystem(long value) {
        this.idSystem = value;
    }

    /**
     * Gets the value of the idVoucher property.
     * 
     */
    public long getIDVoucher() {
        return idVoucher;
    }

    /**
     * Sets the value of the idVoucher property.
     * 
     */
    public void setIDVoucher(long value) {
        this.idVoucher = value;
    }

    /**
     * Gets the value of the idReference property.
     * 
     */
    public long getIDReference() {
        return idReference;
    }

    /**
     * Sets the value of the idReference property.
     * 
     */
    public void setIDReference(long value) {
        this.idReference = value;
    }

    /**
     * Gets the value of the period property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPeriod() {
        return period;
    }

    /**
     * Sets the value of the period property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPeriod(XMLGregorianCalendar value) {
        this.period = value;
    }

    /**
     * Gets the value of the voucher property.
     * 
     * @return
     *     possible object is
     *     {@link UpdVoucherType.Voucher }
     *     
     */
    public UpdVoucherType.Voucher getVoucher() {
        return voucher;
    }

    /**
     * Sets the value of the voucher property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdVoucherType.Voucher }
     *     
     */
    public void setVoucher(UpdVoucherType.Voucher value) {
        this.voucher = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link UpdVoucherType.Reference }
     *     
     */
    public UpdVoucherType.Reference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdVoucherType.Reference }
     *     
     */
    public void setReference(UpdVoucherType.Reference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the taxPayer property.
     * 
     * @return
     *     possible object is
     *     {@link TaxPayerType }
     *     
     */
    public TaxPayerType getTaxPayer() {
        return taxPayer;
    }

    /**
     * Sets the value of the taxPayer property.
     * 
     * @param value
     *     allowed object is
     *     {@link TaxPayerType }
     *     
     */
    public void setTaxPayer(TaxPayerType value) {
        this.taxPayer = value;
    }

    /**
     * Gets the value of the referenceSystem property.
     * 
     * @return
     *     possible object is
     *     {@link FieldsType }
     *     
     */
    public FieldsType getReferenceSystem() {
        return referenceSystem;
    }

    /**
     * Sets the value of the referenceSystem property.
     * 
     * @param value
     *     allowed object is
     *     {@link FieldsType }
     *     
     */
    public void setReferenceSystem(FieldsType value) {
        this.referenceSystem = value;
    }

    /**
     * Gets the value of the items property.
     * 
     * @return
     *     possible object is
     *     {@link ItemsType }
     *     
     */
    public ItemsType getItems() {
        return items;
    }

    /**
     * Sets the value of the items property.
     * 
     * @param value
     *     allowed object is
     *     {@link ItemsType }
     *     
     */
    public void setItems(ItemsType value) {
        this.items = value;
    }

    /**
     * Gets the value of the amounts property.
     * 
     * @return
     *     possible object is
     *     {@link AmountsType }
     *     
     */
    public AmountsType getAmounts() {
        return amounts;
    }

    /**
     * Sets the value of the amounts property.
     * 
     * @param value
     *     allowed object is
     *     {@link AmountsType }
     *     
     */
    public void setAmounts(AmountsType value) {
        this.amounts = value;
    }

    /**
     * Gets the value of the user property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Sets the value of the user property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Gets the value of the terminal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTerminal() {
        return terminal;
    }

    /**
     * Sets the value of the terminal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTerminal(String value) {
        this.terminal = value;
    }

    /**
     * Gets the value of the testOnly property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isTestOnly() {
        return testOnly;
    }

    /**
     * Sets the value of the testOnly property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setTestOnly(Boolean value) {
        this.testOnly = value;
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
     *         &lt;element name="Pre" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}External_Type" minOccurs="0"/>
     *         &lt;element name="Post" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherReference_Type" minOccurs="0"/>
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
        "pre",
        "post"
    })
    public static class Reference {

        @XmlElement(name = "Pre")
        protected ExternalType pre;
        @XmlElement(name = "Post")
        protected VoucherReferenceType post;

        /**
         * Gets the value of the pre property.
         * 
         * @return
         *     possible object is
         *     {@link ExternalType }
         *     
         */
        public ExternalType getPre() {
            return pre;
        }

        /**
         * Sets the value of the pre property.
         * 
         * @param value
         *     allowed object is
         *     {@link ExternalType }
         *     
         */
        public void setPre(ExternalType value) {
            this.pre = value;
        }

        /**
         * Gets the value of the post property.
         * 
         * @return
         *     possible object is
         *     {@link VoucherReferenceType }
         *     
         */
        public VoucherReferenceType getPost() {
            return post;
        }

        /**
         * Sets the value of the post property.
         * 
         * @param value
         *     allowed object is
         *     {@link VoucherReferenceType }
         *     
         */
        public void setPost(VoucherReferenceType value) {
            this.post = value;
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
     *         &lt;element name="Original" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherSYS_Type" minOccurs="0"/>
     *         &lt;element name="External" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Pre" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}External_Type" minOccurs="0"/>
     *                   &lt;element name="Post" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherReference_Type" minOccurs="0"/>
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
        "original",
        "external"
    })
    public static class Voucher {

        @XmlElement(name = "Original")
        protected VoucherSYSType original;
        @XmlElement(name = "External")
        protected UpdVoucherType.Voucher.External external;

        /**
         * Gets the value of the original property.
         * 
         * @return
         *     possible object is
         *     {@link VoucherSYSType }
         *     
         */
        public VoucherSYSType getOriginal() {
            return original;
        }

        /**
         * Sets the value of the original property.
         * 
         * @param value
         *     allowed object is
         *     {@link VoucherSYSType }
         *     
         */
        public void setOriginal(VoucherSYSType value) {
            this.original = value;
        }

        /**
         * Gets the value of the external property.
         * 
         * @return
         *     possible object is
         *     {@link UpdVoucherType.Voucher.External }
         *     
         */
        public UpdVoucherType.Voucher.External getExternal() {
            return external;
        }

        /**
         * Sets the value of the external property.
         * 
         * @param value
         *     allowed object is
         *     {@link UpdVoucherType.Voucher.External }
         *     
         */
        public void setExternal(UpdVoucherType.Voucher.External value) {
            this.external = value;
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
         *         &lt;element name="Pre" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}External_Type" minOccurs="0"/>
         *         &lt;element name="Post" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherReference_Type" minOccurs="0"/>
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
            "pre",
            "post"
        })
        public static class External {

            @XmlElement(name = "Pre")
            protected ExternalType pre;
            @XmlElement(name = "Post")
            protected VoucherReferenceType post;

            /**
             * Gets the value of the pre property.
             * 
             * @return
             *     possible object is
             *     {@link ExternalType }
             *     
             */
            public ExternalType getPre() {
                return pre;
            }

            /**
             * Sets the value of the pre property.
             * 
             * @param value
             *     allowed object is
             *     {@link ExternalType }
             *     
             */
            public void setPre(ExternalType value) {
                this.pre = value;
            }

            /**
             * Gets the value of the post property.
             * 
             * @return
             *     possible object is
             *     {@link VoucherReferenceType }
             *     
             */
            public VoucherReferenceType getPost() {
                return post;
            }

            /**
             * Sets the value of the post property.
             * 
             * @param value
             *     allowed object is
             *     {@link VoucherReferenceType }
             *     
             */
            public void setPost(VoucherReferenceType value) {
                this.post = value;
            }

        }

    }

}
