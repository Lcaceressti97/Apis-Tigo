
package request.service.config.voucher.rfac.tigo.com.hn;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for saveDocCais complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveDocCais"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="iddoc" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="operation" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="cai" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="idcompany" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="expirationdate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="usert" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="terminal" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "saveDocCais", propOrder = {
    "iddoc",
    "operation",
    "cai",
    "idcompany",
    "expirationdate",
    "usert",
    "terminal"
})
public class SaveDocCais {

    @XmlElement(required = true)
    protected BigDecimal iddoc;
    @XmlElement(required = true)
    protected String operation;
    @XmlElement(required = true)
    protected String cai;
    @XmlElement(required = true)
    protected String idcompany;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar expirationdate;
    @XmlElement(required = true)
    protected String usert;
    @XmlElement(required = true)
    protected String terminal;

    /**
     * Gets the value of the iddoc property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getIddoc() {
        return iddoc;
    }

    /**
     * Sets the value of the iddoc property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setIddoc(BigDecimal value) {
        this.iddoc = value;
    }

    /**
     * Gets the value of the operation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperation() {
        return operation;
    }

    /**
     * Sets the value of the operation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperation(String value) {
        this.operation = value;
    }

    /**
     * Gets the value of the cai property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCai() {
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
    public void setCai(String value) {
        this.cai = value;
    }

    /**
     * Gets the value of the idcompany property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdcompany() {
        return idcompany;
    }

    /**
     * Sets the value of the idcompany property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdcompany(String value) {
        this.idcompany = value;
    }

    /**
     * Gets the value of the expirationdate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getExpirationdate() {
        return expirationdate;
    }

    /**
     * Sets the value of the expirationdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setExpirationdate(XMLGregorianCalendar value) {
        this.expirationdate = value;
    }

    /**
     * Gets the value of the usert property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsert() {
        return usert;
    }

    /**
     * Sets the value of the usert property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsert(String value) {
        this.usert = value;
    }

    /**
     * Gets the value of the terminal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTerminal() {
        return terminal;
    }

    /**
     * Sets the value of the terminal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTerminal(String value) {
        this.terminal = value;
    }

}
