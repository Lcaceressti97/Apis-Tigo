
package com.huawei.bme.cbsinterface.bbservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bbcommon.AcctAccessCode;
import com.huawei.bme.cbsinterface.bbcommon.SimpleProperty;


/**
 * <p>Java class for TestBillingRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TestBillingRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TestbillingSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctAccessCode" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}AcctAccessCode"/>
 *         &lt;element name="TestBillingType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TestBillingRequest", propOrder = {
    "testbillingSerialNo",
    "acctAccessCode",
    "testBillingType",
    "additionalProperty"
})
public class TestBillingRequest {

    @XmlElement(name = "TestbillingSerialNo", required = true)
    protected String testbillingSerialNo;
    @XmlElement(name = "AcctAccessCode", required = true)
    protected AcctAccessCode acctAccessCode;
    @XmlElement(name = "TestBillingType")
    protected String testBillingType;
    @XmlElement(name = "AdditionalProperty")
    protected List<SimpleProperty> additionalProperty;

    /**
     * Gets the value of the testbillingSerialNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTestbillingSerialNo() {
        return testbillingSerialNo;
    }

    /**
     * Sets the value of the testbillingSerialNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTestbillingSerialNo(String value) {
        this.testbillingSerialNo = value;
    }

    /**
     * Gets the value of the acctAccessCode property.
     * 
     * @return
     *     possible object is
     *     {@link AcctAccessCode }
     *     
     */
    public AcctAccessCode getAcctAccessCode() {
        return acctAccessCode;
    }

    /**
     * Sets the value of the acctAccessCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link AcctAccessCode }
     *     
     */
    public void setAcctAccessCode(AcctAccessCode value) {
        this.acctAccessCode = value;
    }

    /**
     * Gets the value of the testBillingType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTestBillingType() {
        return testBillingType;
    }

    /**
     * Sets the value of the testBillingType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTestBillingType(String value) {
        this.testBillingType = value;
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

}
