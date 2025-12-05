
package request.service.config.voucher.rfac.tigo.com.hn;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for saveDocCaisDet complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveDocCaisDet"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="iddet" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="iddoc" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="idsystem" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="idlocation" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="locationCode" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="pointCode" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="documentTypeCode" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="documenttype" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="idpoint" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="startnumber" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="finishnumber" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="lastReservedNumber" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="printedVersion" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="currentIdcai" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="overrideCurrentNumber" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
@XmlType(name = "saveDocCaisDet", propOrder = {
    "iddet",
    "iddoc",
    "idsystem",
    "idlocation",
    "locationCode",
    "pointCode",
    "documentTypeCode",
    "documenttype",
    "idpoint",
    "startnumber",
    "finishnumber",
    "lastReservedNumber",
    "printedVersion",
    "currentIdcai",
    "overrideCurrentNumber",
    "usert",
    "terminal"
})
public class SaveDocCaisDet {

    @XmlElement(required = true)
    protected BigDecimal iddet;
    @XmlElement(required = true)
    protected BigDecimal iddoc;
    protected short idsystem;
    protected int idlocation;
    @XmlElement(required = true)
    protected String locationCode;
    @XmlElement(required = true)
    protected String pointCode;
    @XmlElement(required = true)
    protected String documentTypeCode;
    protected short documenttype;
    @XmlElement(required = true)
    protected BigDecimal idpoint;
    protected long startnumber;
    protected long finishnumber;
    protected long lastReservedNumber;
    @XmlElement(required = true)
    protected String printedVersion;
    @XmlElement(required = true)
    protected BigDecimal currentIdcai;
    @XmlElement(required = true)
    protected String overrideCurrentNumber;
    @XmlElement(required = true)
    protected String usert;
    @XmlElement(required = true)
    protected String terminal;

    /**
     * Gets the value of the iddet property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getIddet() {
        return iddet;
    }

    /**
     * Sets the value of the iddet property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setIddet(BigDecimal value) {
        this.iddet = value;
    }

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
     * Gets the value of the idsystem property.
     * 
     */
    public short getIdsystem() {
        return idsystem;
    }

    /**
     * Sets the value of the idsystem property.
     * 
     */
    public void setIdsystem(short value) {
        this.idsystem = value;
    }

    /**
     * Gets the value of the idlocation property.
     * 
     */
    public int getIdlocation() {
        return idlocation;
    }

    /**
     * Sets the value of the idlocation property.
     * 
     */
    public void setIdlocation(int value) {
        this.idlocation = value;
    }

    /**
     * Gets the value of the locationCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLocationCode() {
        return locationCode;
    }

    /**
     * Sets the value of the locationCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLocationCode(String value) {
        this.locationCode = value;
    }

    /**
     * Gets the value of the pointCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPointCode() {
        return pointCode;
    }

    /**
     * Sets the value of the pointCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPointCode(String value) {
        this.pointCode = value;
    }

    /**
     * Gets the value of the documentTypeCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentTypeCode() {
        return documentTypeCode;
    }

    /**
     * Sets the value of the documentTypeCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentTypeCode(String value) {
        this.documentTypeCode = value;
    }

    /**
     * Gets the value of the documenttype property.
     * 
     */
    public short getDocumenttype() {
        return documenttype;
    }

    /**
     * Sets the value of the documenttype property.
     * 
     */
    public void setDocumenttype(short value) {
        this.documenttype = value;
    }

    /**
     * Gets the value of the idpoint property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getIdpoint() {
        return idpoint;
    }

    /**
     * Sets the value of the idpoint property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setIdpoint(BigDecimal value) {
        this.idpoint = value;
    }

    /**
     * Gets the value of the startnumber property.
     * 
     */
    public long getStartnumber() {
        return startnumber;
    }

    /**
     * Sets the value of the startnumber property.
     * 
     */
    public void setStartnumber(long value) {
        this.startnumber = value;
    }

    /**
     * Gets the value of the finishnumber property.
     * 
     */
    public long getFinishnumber() {
        return finishnumber;
    }

    /**
     * Sets the value of the finishnumber property.
     * 
     */
    public void setFinishnumber(long value) {
        this.finishnumber = value;
    }

    /**
     * Gets the value of the lastReservedNumber property.
     * 
     */
    public long getLastReservedNumber() {
        return lastReservedNumber;
    }

    /**
     * Sets the value of the lastReservedNumber property.
     * 
     */
    public void setLastReservedNumber(long value) {
        this.lastReservedNumber = value;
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
     * Gets the value of the currentIdcai property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCurrentIdcai() {
        return currentIdcai;
    }

    /**
     * Sets the value of the currentIdcai property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCurrentIdcai(BigDecimal value) {
        this.currentIdcai = value;
    }

    /**
     * Gets the value of the overrideCurrentNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOverrideCurrentNumber() {
        return overrideCurrentNumber;
    }

    /**
     * Sets the value of the overrideCurrentNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOverrideCurrentNumber(String value) {
        this.overrideCurrentNumber = value;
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
