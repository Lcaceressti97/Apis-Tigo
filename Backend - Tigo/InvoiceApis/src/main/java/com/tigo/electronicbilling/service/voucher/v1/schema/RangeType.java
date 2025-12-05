
package com.tigo.electronicbilling.service.voucher.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Range_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Range_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Start" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Stop" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="DeinumberPrefix" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DeinumberStart" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DeinumberStop" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Range_Type", propOrder = {
    "start",
    "stop",
    "deinumberPrefix",
    "deinumberStart",
    "deinumberStop"
})
public class RangeType {

    @XmlElement(name = "Start")
    protected long start;
    @XmlElement(name = "Stop")
    protected long stop;
    @XmlElement(name = "DeinumberPrefix")
    protected String deinumberPrefix;
    @XmlElement(name = "DeinumberStart")
    protected String deinumberStart;
    @XmlElement(name = "DeinumberStop")
    protected String deinumberStop;

    /**
     * Gets the value of the start property.
     * 
     */
    public long getStart() {
        return start;
    }

    /**
     * Sets the value of the start property.
     * 
     */
    public void setStart(long value) {
        this.start = value;
    }

    /**
     * Gets the value of the stop property.
     * 
     */
    public long getStop() {
        return stop;
    }

    /**
     * Sets the value of the stop property.
     * 
     */
    public void setStop(long value) {
        this.stop = value;
    }

    /**
     * Gets the value of the deinumberPrefix property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeinumberPrefix() {
        return deinumberPrefix;
    }

    /**
     * Sets the value of the deinumberPrefix property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeinumberPrefix(String value) {
        this.deinumberPrefix = value;
    }

    /**
     * Gets the value of the deinumberStart property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeinumberStart() {
        return deinumberStart;
    }

    /**
     * Sets the value of the deinumberStart property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeinumberStart(String value) {
        this.deinumberStart = value;
    }

    /**
     * Gets the value of the deinumberStop property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeinumberStop() {
        return deinumberStop;
    }

    /**
     * Sets the value of the deinumberStop property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeinumberStop(String value) {
        this.deinumberStop = value;
    }

}
