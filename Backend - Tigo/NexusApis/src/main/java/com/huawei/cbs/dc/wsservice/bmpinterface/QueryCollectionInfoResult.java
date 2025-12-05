
package com.huawei.cbs.dc.wsservice.bmpinterface;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for QueryCollectionInfoResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryCollectionInfoResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CollectionInfoList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="DunningGroup" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="DunningAction" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="DunningInvoiceList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}DunningInvoiceInfo" maxOccurs="unbounded"/>
 *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ExecuteTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryCollectionInfoResult", propOrder = {
    "collectionInfoList"
})
public class QueryCollectionInfoResult {

    @XmlElement(name = "CollectionInfoList")
    protected List<QueryCollectionInfoResult.CollectionInfoList> collectionInfoList;

    /**
     * Gets the value of the collectionInfoList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the collectionInfoList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCollectionInfoList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryCollectionInfoResult.CollectionInfoList }
     * 
     * 
     */
    public List<QueryCollectionInfoResult.CollectionInfoList> getCollectionInfoList() {
        if (collectionInfoList == null) {
            collectionInfoList = new ArrayList<QueryCollectionInfoResult.CollectionInfoList>();
        }
        return this.collectionInfoList;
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
     *         &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="DunningGroup" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="DunningAction" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="DunningInvoiceList" type="{http://cbs.huawei.com/dc/wsservice/bmpinterface}DunningInvoiceInfo" maxOccurs="unbounded"/>
     *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ExecuteTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "msisdn",
        "dunningGroup",
        "dunningAction",
        "dunningInvoiceList",
        "status",
        "executeTime"
    })
    public static class CollectionInfoList {

        @XmlElement(name = "Msisdn")
        protected String msisdn;
        @XmlElement(name = "DunningGroup", required = true)
        protected String dunningGroup;
        @XmlElement(name = "DunningAction", required = true)
        protected String dunningAction;
        @XmlElement(name = "DunningInvoiceList", required = true)
        protected List<DunningInvoiceInfo> dunningInvoiceList;
        @XmlElement(name = "Status", required = true)
        protected String status;
        @XmlElement(name = "ExecuteTime", required = true)
        protected String executeTime;

        /**
         * Gets the value of the msisdn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMsisdn() {
            return msisdn;
        }

        /**
         * Sets the value of the msisdn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMsisdn(String value) {
            this.msisdn = value;
        }

        /**
         * Gets the value of the dunningGroup property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDunningGroup() {
            return dunningGroup;
        }

        /**
         * Sets the value of the dunningGroup property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDunningGroup(String value) {
            this.dunningGroup = value;
        }

        /**
         * Gets the value of the dunningAction property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDunningAction() {
            return dunningAction;
        }

        /**
         * Sets the value of the dunningAction property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDunningAction(String value) {
            this.dunningAction = value;
        }

        /**
         * Gets the value of the dunningInvoiceList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the dunningInvoiceList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDunningInvoiceList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DunningInvoiceInfo }
         * 
         * 
         */
        public List<DunningInvoiceInfo> getDunningInvoiceList() {
            if (dunningInvoiceList == null) {
                dunningInvoiceList = new ArrayList<DunningInvoiceInfo>();
            }
            return this.dunningInvoiceList;
        }

        /**
         * Gets the value of the status property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getStatus() {
            return status;
        }

        /**
         * Sets the value of the status property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setStatus(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the executeTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getExecuteTime() {
            return executeTime;
        }

        /**
         * Sets the value of the executeTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setExecuteTime(String value) {
            this.executeTime = value;
        }

    }

}
