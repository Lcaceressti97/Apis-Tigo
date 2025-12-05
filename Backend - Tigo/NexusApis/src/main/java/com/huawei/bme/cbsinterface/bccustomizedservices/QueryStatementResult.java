
package com.huawei.bme.cbsinterface.bccustomizedservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bccommon.Address;
import com.huawei.bme.cbsinterface.bccommon.Statement;
import com.huawei.bme.cbsinterface.bccommon.StatementScenario;


/**
 * <p>Java class for QueryStatementResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="QueryStatementResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BillStatementInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Statement" type="{http://www.huawei.com/bme/cbsinterface/bccommon}Statement"/>
 *                   &lt;element name="StatementScenario" type="{http://www.huawei.com/bme/cbsinterface/bccommon}StatementScenario" minOccurs="0"/>
 *                   &lt;element name="AddressInfo" type="{http://www.huawei.com/bme/cbsinterface/bccommon}Address" minOccurs="0"/>
 *                   &lt;element name="EffectiveTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                   &lt;element name="ExpireTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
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
@XmlType(name = "QueryStatementResult", propOrder = {
    "billStatementInfo"
})
public class QueryStatementResult {

    @XmlElement(name = "BillStatementInfo")
    protected List<QueryStatementResult.BillStatementInfo> billStatementInfo;

    /**
     * Gets the value of the billStatementInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the billStatementInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBillStatementInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryStatementResult.BillStatementInfo }
     * 
     * 
     */
    public List<QueryStatementResult.BillStatementInfo> getBillStatementInfo() {
        if (billStatementInfo == null) {
            billStatementInfo = new ArrayList<QueryStatementResult.BillStatementInfo>();
        }
        return this.billStatementInfo;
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
     *         &lt;element name="Statement" type="{http://www.huawei.com/bme/cbsinterface/bccommon}Statement"/>
     *         &lt;element name="StatementScenario" type="{http://www.huawei.com/bme/cbsinterface/bccommon}StatementScenario" minOccurs="0"/>
     *         &lt;element name="AddressInfo" type="{http://www.huawei.com/bme/cbsinterface/bccommon}Address" minOccurs="0"/>
     *         &lt;element name="EffectiveTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *         &lt;element name="ExpireTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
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
        "statement",
        "statementScenario",
        "addressInfo",
        "effectiveTime",
        "expireTime"
    })
    public static class BillStatementInfo {

        @XmlElement(name = "Statement", required = true)
        protected Statement statement;
        @XmlElement(name = "StatementScenario")
        protected StatementScenario statementScenario;
        @XmlElement(name = "AddressInfo")
        protected Address addressInfo;
        @XmlElement(name = "EffectiveTime", required = true)
        protected String effectiveTime;
        @XmlElement(name = "ExpireTime", required = true)
        protected String expireTime;

        /**
         * Gets the value of the statement property.
         * 
         * @return
         *     possible object is
         *     {@link Statement }
         *     
         */
        public Statement getStatement() {
            return statement;
        }

        /**
         * Sets the value of the statement property.
         * 
         * @param value
         *     allowed object is
         *     {@link Statement }
         *     
         */
        public void setStatement(Statement value) {
            this.statement = value;
        }

        /**
         * Gets the value of the statementScenario property.
         * 
         * @return
         *     possible object is
         *     {@link StatementScenario }
         *     
         */
        public StatementScenario getStatementScenario() {
            return statementScenario;
        }

        /**
         * Sets the value of the statementScenario property.
         * 
         * @param value
         *     allowed object is
         *     {@link StatementScenario }
         *     
         */
        public void setStatementScenario(StatementScenario value) {
            this.statementScenario = value;
        }

        /**
         * Gets the value of the addressInfo property.
         * 
         * @return
         *     possible object is
         *     {@link Address }
         *     
         */
        public Address getAddressInfo() {
            return addressInfo;
        }

        /**
         * Sets the value of the addressInfo property.
         * 
         * @param value
         *     allowed object is
         *     {@link Address }
         *     
         */
        public void setAddressInfo(Address value) {
            this.addressInfo = value;
        }

        /**
         * Gets the value of the effectiveTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEffectiveTime() {
            return effectiveTime;
        }

        /**
         * Sets the value of the effectiveTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEffectiveTime(String value) {
            this.effectiveTime = value;
        }

        /**
         * Gets the value of the expireTime property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getExpireTime() {
            return expireTime;
        }

        /**
         * Sets the value of the expireTime property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setExpireTime(String value) {
            this.expireTime = value;
        }

    }

}
