
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Billing2ArNotifyRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Billing2ArNotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BrGrpId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BillCommandSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="FlowId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutTrxDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DeptId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OperId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutInvoiceFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Billing2ArNotifyRequest", propOrder = {
    "billCycleId",
    "brGrpId",
    "billCommandSeq",
    "flowId",
    "startDate",
    "endDate",
    "acctId",
    "cutTrxDate",
    "deptId",
    "operId",
    "beId",
    "cutInvoiceFileName"
})
public class Billing2ArNotifyRequest {

    @XmlElement(name = "BillCycleId", required = true)
    protected String billCycleId;
    @XmlElement(name = "BrGrpId", required = true)
    protected String brGrpId;
    @XmlElement(name = "BillCommandSeq", required = true)
    protected String billCommandSeq;
    @XmlElement(name = "FlowId", required = true)
    protected String flowId;
    @XmlElement(name = "StartDate")
    protected String startDate;
    @XmlElement(name = "EndDate")
    protected String endDate;
    @XmlElement(name = "AcctId")
    protected String acctId;
    @XmlElement(name = "CutTrxDate")
    protected String cutTrxDate;
    @XmlElement(name = "DeptId")
    protected String deptId;
    @XmlElement(name = "OperId")
    protected String operId;
    @XmlElement(name = "BeId")
    protected String beId;
    @XmlElement(name = "CutInvoiceFileName")
    protected String cutInvoiceFileName;

    /**
     * Gets the value of the billCycleId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCycleId() {
        return billCycleId;
    }

    /**
     * Sets the value of the billCycleId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCycleId(String value) {
        this.billCycleId = value;
    }

    /**
     * Gets the value of the brGrpId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBrGrpId() {
        return brGrpId;
    }

    /**
     * Sets the value of the brGrpId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBrGrpId(String value) {
        this.brGrpId = value;
    }

    /**
     * Gets the value of the billCommandSeq property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCommandSeq() {
        return billCommandSeq;
    }

    /**
     * Sets the value of the billCommandSeq property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCommandSeq(String value) {
        this.billCommandSeq = value;
    }

    /**
     * Gets the value of the flowId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFlowId() {
        return flowId;
    }

    /**
     * Sets the value of the flowId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFlowId(String value) {
        this.flowId = value;
    }

    /**
     * Gets the value of the startDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Sets the value of the startDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartDate(String value) {
        this.startDate = value;
    }

    /**
     * Gets the value of the endDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Sets the value of the endDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndDate(String value) {
        this.endDate = value;
    }

    /**
     * Gets the value of the acctId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcctId() {
        return acctId;
    }

    /**
     * Sets the value of the acctId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcctId(String value) {
        this.acctId = value;
    }

    /**
     * Gets the value of the cutTrxDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCutTrxDate() {
        return cutTrxDate;
    }

    /**
     * Sets the value of the cutTrxDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCutTrxDate(String value) {
        this.cutTrxDate = value;
    }

    /**
     * Gets the value of the deptId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeptId() {
        return deptId;
    }

    /**
     * Sets the value of the deptId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeptId(String value) {
        this.deptId = value;
    }

    /**
     * Gets the value of the operId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperId() {
        return operId;
    }

    /**
     * Sets the value of the operId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperId(String value) {
        this.operId = value;
    }

    /**
     * Gets the value of the beId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeId() {
        return beId;
    }

    /**
     * Sets the value of the beId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeId(String value) {
        this.beId = value;
    }

    /**
     * Gets the value of the cutInvoiceFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCutInvoiceFileName() {
        return cutInvoiceFileName;
    }

    /**
     * Sets the value of the cutInvoiceFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCutInvoiceFileName(String value) {
        this.cutInvoiceFileName = value;
    }

}
