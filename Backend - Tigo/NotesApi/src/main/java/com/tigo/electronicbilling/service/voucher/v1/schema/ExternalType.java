
package com.tigo.electronicbilling.service.voucher.v1.schema;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for External_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="External_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DocumentType" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="VoucherDate" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         &lt;element name="VoucherReference" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Fields_Type"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "External_Type", propOrder = {
    "documentType",
    "voucherDate",
    "voucherReference"
})
public class ExternalType {

    @XmlElement(name = "DocumentType", required = true)
    protected BigInteger documentType;
    @XmlElement(name = "VoucherDate", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar voucherDate;
    @XmlElement(name = "VoucherReference", required = true)
    protected FieldsType voucherReference;

    /**
     * Gets the value of the documentType property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getDocumentType() {
        return documentType;
    }

    /**
     * Sets the value of the documentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setDocumentType(BigInteger value) {
        this.documentType = value;
    }

    /**
     * Gets the value of the voucherDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVoucherDate() {
        return voucherDate;
    }

    /**
     * Sets the value of the voucherDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVoucherDate(XMLGregorianCalendar value) {
        this.voucherDate = value;
    }

    /**
     * Gets the value of the voucherReference property.
     * 
     * @return
     *     possible object is
     *     {@link FieldsType }
     *     
     */
    public FieldsType getVoucherReference() {
        return voucherReference;
    }

    /**
     * Sets the value of the voucherReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link FieldsType }
     *     
     */
    public void setVoucherReference(FieldsType value) {
        this.voucherReference = value;
    }

}
