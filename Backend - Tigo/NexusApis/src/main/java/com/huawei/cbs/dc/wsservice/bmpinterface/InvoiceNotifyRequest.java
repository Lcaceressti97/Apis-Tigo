
package com.huawei.cbs.dc.wsservice.bmpinterface;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InvoiceNotifyRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InvoiceNotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NotifyType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="NotifySource" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NotifyFileList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="NotifyFile" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ARNode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="RowNum" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="CutOffFile" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="FileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ARNode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="RowNum" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="BatchSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InvoiceNotifyRequest", propOrder = {
    "notifyType",
    "status",
    "transDate",
    "notifySource",
    "remark",
    "notifyFileList",
    "cutOffFile",
    "batchSerialNo"
})
public class InvoiceNotifyRequest {

    @XmlElement(name = "NotifyType", required = true)
    protected String notifyType;
    @XmlElement(name = "Status", required = true)
    protected String status;
    @XmlElement(name = "TransDate", required = true)
    protected String transDate;
    @XmlElement(name = "NotifySource", required = true)
    protected String notifySource;
    @XmlElement(name = "Remark")
    protected String remark;
    @XmlElement(name = "NotifyFileList")
    protected InvoiceNotifyRequest.NotifyFileList notifyFileList;
    @XmlElement(name = "CutOffFile")
    protected InvoiceNotifyRequest.CutOffFile cutOffFile;
    @XmlElement(name = "BatchSerialNo")
    protected String batchSerialNo;

    /**
     * Gets the value of the notifyType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNotifyType() {
        return notifyType;
    }

    /**
     * Sets the value of the notifyType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNotifyType(String value) {
        this.notifyType = value;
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
     * Gets the value of the transDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransDate() {
        return transDate;
    }

    /**
     * Sets the value of the transDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransDate(String value) {
        this.transDate = value;
    }

    /**
     * Gets the value of the notifySource property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNotifySource() {
        return notifySource;
    }

    /**
     * Sets the value of the notifySource property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNotifySource(String value) {
        this.notifySource = value;
    }

    /**
     * Gets the value of the remark property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the value of the remark property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

    /**
     * Gets the value of the notifyFileList property.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceNotifyRequest.NotifyFileList }
     *     
     */
    public InvoiceNotifyRequest.NotifyFileList getNotifyFileList() {
        return notifyFileList;
    }

    /**
     * Sets the value of the notifyFileList property.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceNotifyRequest.NotifyFileList }
     *     
     */
    public void setNotifyFileList(InvoiceNotifyRequest.NotifyFileList value) {
        this.notifyFileList = value;
    }

    /**
     * Gets the value of the cutOffFile property.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceNotifyRequest.CutOffFile }
     *     
     */
    public InvoiceNotifyRequest.CutOffFile getCutOffFile() {
        return cutOffFile;
    }

    /**
     * Sets the value of the cutOffFile property.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceNotifyRequest.CutOffFile }
     *     
     */
    public void setCutOffFile(InvoiceNotifyRequest.CutOffFile value) {
        this.cutOffFile = value;
    }

    /**
     * Gets the value of the batchSerialNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBatchSerialNo() {
        return batchSerialNo;
    }

    /**
     * Sets the value of the batchSerialNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBatchSerialNo(String value) {
        this.batchSerialNo = value;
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
     *         &lt;element name="FileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ARNode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="RowNum" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
        "fileName",
        "arNode",
        "rowNum"
    })
    public static class CutOffFile {

        @XmlElement(name = "FileName", required = true)
        protected String fileName;
        @XmlElement(name = "ARNode", required = true)
        protected String arNode;
        @XmlElement(name = "RowNum")
        protected long rowNum;

        /**
         * Gets the value of the fileName property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFileName() {
            return fileName;
        }

        /**
         * Sets the value of the fileName property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFileName(String value) {
            this.fileName = value;
        }

        /**
         * Gets the value of the arNode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARNode() {
            return arNode;
        }

        /**
         * Sets the value of the arNode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARNode(String value) {
            this.arNode = value;
        }

        /**
         * Gets the value of the rowNum property.
         * 
         */
        public long getRowNum() {
            return rowNum;
        }

        /**
         * Sets the value of the rowNum property.
         * 
         */
        public void setRowNum(long value) {
            this.rowNum = value;
        }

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
     *         &lt;element name="NotifyFile" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ARNode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="RowNum" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
    @XmlType(name = "", propOrder = {
        "notifyFile"
    })
    public static class NotifyFileList {

        @XmlElement(name = "NotifyFile")
        protected List<InvoiceNotifyRequest.NotifyFileList.NotifyFile> notifyFile;

        /**
         * Gets the value of the notifyFile property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the notifyFile property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getNotifyFile().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link InvoiceNotifyRequest.NotifyFileList.NotifyFile }
         * 
         * 
         */
        public List<InvoiceNotifyRequest.NotifyFileList.NotifyFile> getNotifyFile() {
            if (notifyFile == null) {
                notifyFile = new ArrayList<InvoiceNotifyRequest.NotifyFileList.NotifyFile>();
            }
            return this.notifyFile;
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
         *         &lt;element name="FileName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ARNode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="RowNum" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "fileName",
            "arNode",
            "rowNum"
        })
        public static class NotifyFile {

            @XmlElement(name = "FileName", required = true)
            protected String fileName;
            @XmlElement(name = "ARNode", required = true)
            protected String arNode;
            @XmlElement(name = "RowNum")
            protected long rowNum;

            /**
             * Gets the value of the fileName property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFileName() {
                return fileName;
            }

            /**
             * Sets the value of the fileName property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFileName(String value) {
                this.fileName = value;
            }

            /**
             * Gets the value of the arNode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getARNode() {
                return arNode;
            }

            /**
             * Sets the value of the arNode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setARNode(String value) {
                this.arNode = value;
            }

            /**
             * Gets the value of the rowNum property.
             * 
             */
            public long getRowNum() {
                return rowNum;
            }

            /**
             * Sets the value of the rowNum property.
             * 
             */
            public void setRowNum(long value) {
                this.rowNum = value;
            }

        }

    }

}
