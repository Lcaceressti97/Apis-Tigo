
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getVoucher_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getVoucher_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IDCompany" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDSystem" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDReference" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getVoucher_Type", propOrder = {
    "idCompany",
    "idSystem",
    "idReference"
})
public class GetVoucherType {

    @XmlElement(name = "IDCompany")
    protected long idCompany;
    @XmlElement(name = "IDSystem")
    protected long idSystem;
    @XmlElement(name = "IDReference")
    protected long idReference;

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

}
