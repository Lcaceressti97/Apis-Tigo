
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for VoucherResponse_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="VoucherResponse_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Internal" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherACK_PostType" minOccurs="0"/>
 *         &lt;element name="External" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}VoucherACK_Type" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherResponse_Type", propOrder = {
    "internal",
    "external"
})
@XmlRootElement(name = "VoucherResponse")
public class VoucherResponseType {

    @XmlElement(name = "Internal")
    protected VoucherACKPostType internal;
    @XmlElement(name = "External")
    protected VoucherACKType external;

    /**
     * Gets the value of the internal property.
     * 
     * @return
     *     possible object is
     *     {@link VoucherACKPostType }
     *     
     */
    public VoucherACKPostType getInternal() {
        return internal;
    }

    /**
     * Sets the value of the internal property.
     * 
     * @param value
     *     allowed object is
     *     {@link VoucherACKPostType }
     *     
     */
    public void setInternal(VoucherACKPostType value) {
        this.internal = value;
    }

    /**
     * Gets the value of the external property.
     * 
     * @return
     *     possible object is
     *     {@link VoucherACKType }
     *     
     */
    public VoucherACKType getExternal() {
        return external;
    }

    /**
     * Sets the value of the external property.
     * 
     * @param value
     *     allowed object is
     *     {@link VoucherACKType }
     *     
     */
    public void setExternal(VoucherACKType value) {
        this.external = value;
    }

}
