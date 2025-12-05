
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Voucher complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Voucher">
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
@XmlType(name = "Voucher", propOrder = {
    "original",
    "external"
})
public class Voucher {

    @XmlElement(name = "Original")
    protected VoucherSYSType original;
    @XmlElement(name = "External")
    protected Voucher.External external;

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
     *     {@link Voucher.External }
     *     
     */
    public Voucher.External getExternal() {
        return external;
    }

    /**
     * Sets the value of the external property.
     * 
     * @param value
     *     allowed object is
     *     {@link Voucher.External }
     *     
     */
    public void setExternal(Voucher.External value) {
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
