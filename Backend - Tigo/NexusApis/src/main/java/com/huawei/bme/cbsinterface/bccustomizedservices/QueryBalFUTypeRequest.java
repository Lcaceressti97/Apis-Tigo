
package com.huawei.bme.cbsinterface.bccustomizedservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryBalFUTypeRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryBalFUTypeRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BalanceFreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BalanceFreeUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryBalFUTypeRequest", propOrder = {
    "balanceFreeUnitType",
    "balanceFreeUnitName"
})
public class QueryBalFUTypeRequest {

    @XmlElement(name = "BalanceFreeUnitType")
    protected String balanceFreeUnitType;
    @XmlElement(name = "BalanceFreeUnitName")
    protected String balanceFreeUnitName;

    /**
     * Gets the value of the balanceFreeUnitType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceFreeUnitType() {
        return balanceFreeUnitType;
    }

    /**
     * Sets the value of the balanceFreeUnitType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceFreeUnitType(String value) {
        this.balanceFreeUnitType = value;
    }

    /**
     * Gets the value of the balanceFreeUnitName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceFreeUnitName() {
        return balanceFreeUnitName;
    }

    /**
     * Sets the value of the balanceFreeUnitName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceFreeUnitName(String value) {
        this.balanceFreeUnitName = value;
    }

}
