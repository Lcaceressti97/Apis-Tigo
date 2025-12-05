
package request.service.config.voucher.rfac.tigo.com.hn;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getCaisFindByCriteria complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getCaisFindByCriteria"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idcai" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="cai" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="idsystem" type="{http://www.w3.org/2001/XMLSchema}short" minOccurs="0"/&gt;
 *         &lt;element name="idcompany" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="idpoint" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="point" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="documenttype" type="{http://www.w3.org/2001/XMLSchema}short" minOccurs="0"/&gt;
 *         &lt;element name="printedVersion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="deleted" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="first" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="pageSize" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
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
@XmlType(name = "getCaisFindByCriteria", propOrder = {
    "idcai",
    "cai",
    "idsystem",
    "idcompany",
    "idpoint",
    "point",
    "documenttype",
    "printedVersion",
    "deleted",
    "first",
    "pageSize",
    "usert",
    "terminal"
})
public class GetCaisFindByCriteria {

    protected BigDecimal idcai;
    protected String cai;
    protected Short idsystem;
    protected String idcompany;
    protected BigInteger idpoint;
    protected String point;
    protected Short documenttype;
    protected String printedVersion;
    protected String deleted;
    protected int first;
    protected int pageSize;
    @XmlElement(required = true)
    protected String usert;
    @XmlElement(required = true)
    protected String terminal;

    /**
     * Gets the value of the idcai property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getIdcai() {
        return idcai;
    }

    /**
     * Sets the value of the idcai property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setIdcai(BigDecimal value) {
        this.idcai = value;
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
     * Gets the value of the idsystem property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getIdsystem() {
        return idsystem;
    }

    /**
     * Sets the value of the idsystem property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setIdsystem(Short value) {
        this.idsystem = value;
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
     * Gets the value of the idpoint property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getIdpoint() {
        return idpoint;
    }

    /**
     * Sets the value of the idpoint property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setIdpoint(BigInteger value) {
        this.idpoint = value;
    }

    /**
     * Gets the value of the point property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPoint() {
        return point;
    }

    /**
     * Sets the value of the point property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPoint(String value) {
        this.point = value;
    }

    /**
     * Gets the value of the documenttype property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getDocumenttype() {
        return documenttype;
    }

    /**
     * Sets the value of the documenttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setDocumenttype(Short value) {
        this.documenttype = value;
    }

    /**
     * Gets the value of the printedVersion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrintedVersion() {
        return printedVersion;
    }

    /**
     * Sets the value of the printedVersion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrintedVersion(String value) {
        this.printedVersion = value;
    }

    /**
     * Gets the value of the deleted property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeleted() {
        return deleted;
    }

    /**
     * Sets the value of the deleted property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeleted(String value) {
        this.deleted = value;
    }

    /**
     * Gets the value of the first property.
     * 
     */
    public int getFirst() {
        return first;
    }

    /**
     * Sets the value of the first property.
     * 
     */
    public void setFirst(int value) {
        this.first = value;
    }

    /**
     * Gets the value of the pageSize property.
     * 
     */
    public int getPageSize() {
        return pageSize;
    }

    /**
     * Sets the value of the pageSize property.
     * 
     */
    public void setPageSize(int value) {
        this.pageSize = value;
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
