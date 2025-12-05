
package com.tigo.electronicbilling.service.voucher.v1.schema;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for VoucherACK_PostType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="VoucherACK_PostType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IDVoucher" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDReference" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="IDTransaction" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Company" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Company_Type"/>
 *         &lt;element name="NumberDEI" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CAI" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="DeadLine" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         &lt;element name="DocumentTitle" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Range" type="{http://www.tigo.com/ElectronicBilling/Service/Voucher/v1/schema}Range_Type"/>
 *         &lt;element name="Literal" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="LiteralAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="Test" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherACK_PostType", propOrder = {
    "idVoucher",
    "idReference",
    "idTransaction",
    "company",
    "numberDEI",
    "cai",
    "deadLine",
    "documentTitle",
    "range",
    "literal",
    "literalAmount",
    "test"
})
public class VoucherACKPostType {

    @XmlElement(name = "IDVoucher")
    protected long idVoucher;
    @XmlElement(name = "IDReference")
    protected long idReference;
    @XmlElement(name = "IDTransaction")
    protected long idTransaction;
    @XmlElement(name = "Company", required = true)
    protected CompanyType company;
    @XmlElement(name = "NumberDEI", required = true)
    protected String numberDEI;
    @XmlElement(name = "CAI", required = true)
    protected String cai;
    @XmlElement(name = "DeadLine", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar deadLine;
    @XmlElement(name = "DocumentTitle", required = true)
    protected String documentTitle;
    @XmlElement(name = "Range", required = true)
    protected RangeType range;
    @XmlElement(name = "Literal", required = true)
    protected String literal;
    @XmlElement(name = "LiteralAmount")
    protected BigDecimal literalAmount;
    @XmlElement(name = "Test")
    protected Boolean test;

    /**
     * Gets the value of the idVoucher property.
     * 
     */
    public long getIDVoucher() {
        return idVoucher;
    }

    /**
     * Sets the value of the idVoucher property.
     * 
     */
    public void setIDVoucher(long value) {
        this.idVoucher = value;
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

    /**
     * Gets the value of the idTransaction property.
     * 
     */
    public long getIDTransaction() {
        return idTransaction;
    }

    /**
     * Sets the value of the idTransaction property.
     * 
     */
    public void setIDTransaction(long value) {
        this.idTransaction = value;
    }

    /**
     * Gets the value of the company property.
     * 
     * @return
     *     possible object is
     *     {@link CompanyType }
     *     
     */
    public CompanyType getCompany() {
        return company;
    }

    /**
     * Sets the value of the company property.
     * 
     * @param value
     *     allowed object is
     *     {@link CompanyType }
     *     
     */
    public void setCompany(CompanyType value) {
        this.company = value;
    }

    /**
     * Gets the value of the numberDEI property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumberDEI() {
        return numberDEI;
    }

    /**
     * Sets the value of the numberDEI property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumberDEI(String value) {
        this.numberDEI = value;
    }

    /**
     * Gets the value of the cai property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCAI() {
        return cai;
    }

    /**
     * Sets the value of the cai property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCAI(String value) {
        this.cai = value;
    }

    /**
     * Gets the value of the deadLine property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDeadLine() {
        return deadLine;
    }

    /**
     * Sets the value of the deadLine property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDeadLine(XMLGregorianCalendar value) {
        this.deadLine = value;
    }

    /**
     * Gets the value of the documentTitle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentTitle() {
        return documentTitle;
    }

    /**
     * Sets the value of the documentTitle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentTitle(String value) {
        this.documentTitle = value;
    }

    /**
     * Gets the value of the range property.
     * 
     * @return
     *     possible object is
     *     {@link RangeType }
     *     
     */
    public RangeType getRange() {
        return range;
    }

    /**
     * Sets the value of the range property.
     * 
     * @param value
     *     allowed object is
     *     {@link RangeType }
     *     
     */
    public void setRange(RangeType value) {
        this.range = value;
    }

    /**
     * Gets the value of the literal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiteral() {
        return literal;
    }

    /**
     * Sets the value of the literal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiteral(String value) {
        this.literal = value;
    }

    /**
     * Gets the value of the literalAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLiteralAmount() {
        return literalAmount;
    }

    /**
     * Sets the value of the literalAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLiteralAmount(BigDecimal value) {
        this.literalAmount = value;
    }

    /**
     * Gets the value of the test property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isTest() {
        return test;
    }

    /**
     * Sets the value of the test property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setTest(Boolean value) {
        this.test = value;
    }

}
