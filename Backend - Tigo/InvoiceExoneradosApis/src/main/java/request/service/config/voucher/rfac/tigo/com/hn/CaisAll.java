
package request.service.config.voucher.rfac.tigo.com.hn;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for CaisAll complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CaisAll"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idcai" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&gt;
 *         &lt;element name="cai" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="startnumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="finishnumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="currentnumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="expirationdate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="created" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="state" type="{http://www.w3.org/2001/XMLSchema}short" minOccurs="0"/&gt;
 *         &lt;element name="lastReservedNumber" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="reservationRange" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="printedVersion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="billingCycleCai" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="point" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="idpoint" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="points" type="{http://hn.com.tigo.rfac.voucher.config.service.request/}Points" minOccurs="0"/&gt;
 *         &lt;element name="documenttype" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="documenttypes" type="{http://hn.com.tigo.rfac.voucher.config.service.request/}DocumentTypes" minOccurs="0"/&gt;
 *         &lt;element name="deleted" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="documentTypeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="locationCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CaisAll", propOrder = {
    "idcai",
    "cai",
    "startnumber",
    "finishnumber",
    "currentnumber",
    "expirationdate",
    "created",
    "state",
    "lastReservedNumber",
    "reservationRange",
    "printedVersion",
    "billingCycleCai",
    "point",
    "idpoint",
    "points",
    "documenttype",
    "documenttypes",
    "deleted",
    "documentTypeCode",
    "locationCode"
})
public class CaisAll {

    protected BigInteger idcai;
    protected String cai;
    protected Long startnumber;
    protected Long finishnumber;
    protected Long currentnumber;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar expirationdate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar created;
    protected Short state;
    protected Long lastReservedNumber;
    protected Integer reservationRange;
    protected String printedVersion;
    protected String billingCycleCai;
    protected String point;
    protected BigDecimal idpoint;
    protected Points points;
    protected short documenttype;
    protected DocumentTypes documenttypes;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar deleted;
    protected String documentTypeCode;
    protected String locationCode;

    /**
     * Gets the value of the idcai property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getIdcai() {
        return idcai;
    }

    /**
     * Sets the value of the idcai property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setIdcai(BigInteger value) {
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
     * Gets the value of the startnumber property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getStartnumber() {
        return startnumber;
    }

    /**
     * Sets the value of the startnumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setStartnumber(Long value) {
        this.startnumber = value;
    }

    /**
     * Gets the value of the finishnumber property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFinishnumber() {
        return finishnumber;
    }

    /**
     * Sets the value of the finishnumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFinishnumber(Long value) {
        this.finishnumber = value;
    }

    /**
     * Gets the value of the currentnumber property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCurrentnumber() {
        return currentnumber;
    }

    /**
     * Sets the value of the currentnumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCurrentnumber(Long value) {
        this.currentnumber = value;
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
     * Gets the value of the created property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCreated() {
        return created;
    }

    /**
     * Sets the value of the created property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCreated(XMLGregorianCalendar value) {
        this.created = value;
    }

    /**
     * Gets the value of the state property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getState() {
        return state;
    }

    /**
     * Sets the value of the state property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setState(Short value) {
        this.state = value;
    }

    /**
     * Gets the value of the lastReservedNumber property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLastReservedNumber() {
        return lastReservedNumber;
    }

    /**
     * Sets the value of the lastReservedNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLastReservedNumber(Long value) {
        this.lastReservedNumber = value;
    }

    /**
     * Gets the value of the reservationRange property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getReservationRange() {
        return reservationRange;
    }

    /**
     * Sets the value of the reservationRange property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setReservationRange(Integer value) {
        this.reservationRange = value;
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
     * Gets the value of the billingCycleCai property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillingCycleCai() {
        return billingCycleCai;
    }

    /**
     * Sets the value of the billingCycleCai property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillingCycleCai(String value) {
        this.billingCycleCai = value;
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
     * Gets the value of the points property.
     * 
     * @return
     *     possible object is
     *     {@link Points }
     *     
     */
    public Points getPoints() {
        return points;
    }

    /**
     * Sets the value of the points property.
     * 
     * @param value
     *     allowed object is
     *     {@link Points }
     *     
     */
    public void setPoints(Points value) {
        this.points = value;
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
     * Gets the value of the documenttypes property.
     * 
     * @return
     *     possible object is
     *     {@link DocumentTypes }
     *     
     */
    public DocumentTypes getDocumenttypes() {
        return documenttypes;
    }

    /**
     * Sets the value of the documenttypes property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentTypes }
     *     
     */
    public void setDocumenttypes(DocumentTypes value) {
        this.documenttypes = value;
    }

    /**
     * Gets the value of the deleted property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDeleted() {
        return deleted;
    }

    /**
     * Sets the value of the deleted property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDeleted(XMLGregorianCalendar value) {
        this.deleted = value;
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

}
