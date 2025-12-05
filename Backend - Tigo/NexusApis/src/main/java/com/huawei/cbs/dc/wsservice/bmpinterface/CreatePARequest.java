
package com.huawei.cbs.dc.wsservice.bmpinterface;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CreatePARequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CreatePARequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AcctAccessCode" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}AcctAccessCode"/>
 *         &lt;element name="PAExternalID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PAType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PARequestDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TotalPAAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="PADetailInfo" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}PADetailInfo" maxOccurs="unbounded"/>
 *         &lt;element name="PAInvoiceInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="PAReminderFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreatePARequest", propOrder = {
    "acctAccessCode",
    "paExternalID",
    "paType",
    "paRequestDate",
    "totalPAAmount",
    "paDetailInfo",
    "paInvoiceInfo",
    "paReminderFlag"
})
public class CreatePARequest {

    @XmlElement(name = "AcctAccessCode", required = true)
    protected AcctAccessCode acctAccessCode;
    @XmlElement(name = "PAExternalID")
    protected String paExternalID;
    @XmlElement(name = "PAType", required = true)
    protected String paType;
    @XmlElement(name = "PARequestDate", required = true)
    protected String paRequestDate;
    @XmlElement(name = "TotalPAAmount")
    protected Long totalPAAmount;
    @XmlElement(name = "PADetailInfo", required = true)
    protected List<PADetailInfo> paDetailInfo;
    @XmlElement(name = "PAInvoiceInfo")
    protected List<CreatePARequest.PAInvoiceInfo> paInvoiceInfo;
    @XmlElement(name = "PAReminderFlag", required = true)
    protected String paReminderFlag;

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
     * Gets the value of the paExternalID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAExternalID() {
        return paExternalID;
    }

    /**
     * Sets the value of the paExternalID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAExternalID(String value) {
        this.paExternalID = value;
    }

    /**
     * Gets the value of the paType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAType() {
        return paType;
    }

    /**
     * Sets the value of the paType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAType(String value) {
        this.paType = value;
    }

    /**
     * Gets the value of the paRequestDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARequestDate() {
        return paRequestDate;
    }

    /**
     * Sets the value of the paRequestDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARequestDate(String value) {
        this.paRequestDate = value;
    }

    /**
     * Gets the value of the totalPAAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTotalPAAmount() {
        return totalPAAmount;
    }

    /**
     * Sets the value of the totalPAAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTotalPAAmount(Long value) {
        this.totalPAAmount = value;
    }

    /**
     * Gets the value of the paDetailInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paDetailInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPADetailInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PADetailInfo }
     * 
     * 
     */
    public List<PADetailInfo> getPADetailInfo() {
        if (paDetailInfo == null) {
            paDetailInfo = new ArrayList<PADetailInfo>();
        }
        return this.paDetailInfo;
    }

    /**
     * Gets the value of the paInvoiceInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paInvoiceInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPAInvoiceInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CreatePARequest.PAInvoiceInfo }
     * 
     * 
     */
    public List<CreatePARequest.PAInvoiceInfo> getPAInvoiceInfo() {
        if (paInvoiceInfo == null) {
            paInvoiceInfo = new ArrayList<CreatePARequest.PAInvoiceInfo>();
        }
        return this.paInvoiceInfo;
    }

    /**
     * Gets the value of the paReminderFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAReminderFlag() {
        return paReminderFlag;
    }

    /**
     * Sets the value of the paReminderFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAReminderFlag(String value) {
        this.paReminderFlag = value;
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
     *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "invoiceNo"
    })
    public static class PAInvoiceInfo {

        @XmlElement(name = "InvoiceNo", required = true)
        protected String invoiceNo;

        /**
         * Gets the value of the invoiceNo property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getInvoiceNo() {
            return invoiceNo;
        }

        /**
         * Sets the value of the invoiceNo property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setInvoiceNo(String value) {
            this.invoiceNo = value;
        }

    }

}
