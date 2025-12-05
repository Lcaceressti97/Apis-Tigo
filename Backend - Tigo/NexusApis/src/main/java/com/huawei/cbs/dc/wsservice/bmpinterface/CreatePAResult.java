
package com.huawei.cbs.dc.wsservice.bmpinterface;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CreatePAResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CreatePAResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PAId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreatePAResult", propOrder = {
    "paId"
})
public class CreatePAResult {

    @XmlElement(name = "PAId", required = true)
    protected String paId;

    /**
     * Gets the value of the paId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAId() {
        return paId;
    }

    /**
     * Sets the value of the paId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAId(String value) {
        this.paId = value;
    }

}
