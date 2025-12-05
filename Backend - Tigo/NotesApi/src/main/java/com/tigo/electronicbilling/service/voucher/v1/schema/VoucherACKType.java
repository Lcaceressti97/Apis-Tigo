
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for VoucherACK_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="VoucherACK_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IDVoucher" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDReference" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDTransaction" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Test" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherACK_Type", propOrder = {
    "idVoucher",
    "idReference",
    "idTransaction",
    "test"
})
@XmlSeeAlso({
    VoucherACKPreType.class
})
public class VoucherACKType {

    @XmlElement(name = "IDVoucher")
    protected long idVoucher;
    @XmlElement(name = "IDReference")
    protected long idReference;
    @XmlElement(name = "IDTransaction")
    protected long idTransaction;
    @XmlElement(name = "Test")
    protected Boolean test;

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
     * Gets the value of the idTransaction property.
     * 
     */
    public long getIDTransaction() {
        return idTransaction;
    }

    /**
     * Sets the value of the idTransaction property.
     * 
     */
    public void setIDTransaction(long value) {
        this.idTransaction = value;
    }

    /**
     * Gets the value of the test property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isTest() {
        return test;
    }

    /**
     * Sets the value of the test property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setTest(Boolean value) {
        this.test = value;
    }

}
