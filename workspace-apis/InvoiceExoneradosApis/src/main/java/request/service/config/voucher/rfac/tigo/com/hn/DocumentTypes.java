
package request.service.config.voucher.rfac.tigo.com.hn;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DocumentTypes complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DocumentTypes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="iddocumenttype" type="{http://www.w3.org/2001/XMLSchema}short" minOccurs="0"/&gt;
 *         &lt;element name="version" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="taxNumberLength" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="state" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="documentTypeCodesList" type="{http://hn.com.tigo.rfac.voucher.config.service.request/}DocumentTypeCodes" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DocumentTypes", propOrder = {
    "iddocumenttype",
    "version",
    "description",
    "taxNumberLength",
    "state",
    "documentTypeCodesList"
})
public class DocumentTypes {

    protected Short iddocumenttype;
    protected Long version;
    protected String description;
    protected short taxNumberLength;
    protected short state;
    @XmlElement(nillable = true)
    protected List<DocumentTypeCodes> documentTypeCodesList;

    /**
     * Gets the value of the iddocumenttype property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getIddocumenttype() {
        return iddocumenttype;
    }

    /**
     * Sets the value of the iddocumenttype property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setIddocumenttype(Short value) {
        this.iddocumenttype = value;
    }

    /**
     * Gets the value of the version property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getVersion() {
        return version;
    }

    /**
     * Sets the value of the version property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setVersion(Long value) {
        this.version = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the taxNumberLength property.
     * 
     */
    public short getTaxNumberLength() {
        return taxNumberLength;
    }

    /**
     * Sets the value of the taxNumberLength property.
     * 
     */
    public void setTaxNumberLength(short value) {
        this.taxNumberLength = value;
    }

    /**
     * Gets the value of the state property.
     * 
     */
    public short getState() {
        return state;
    }

    /**
     * Sets the value of the state property.
     * 
     */
    public void setState(short value) {
        this.state = value;
    }

    /**
     * Gets the value of the documentTypeCodesList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the documentTypeCodesList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentTypeCodesList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DocumentTypeCodes }
     * 
     * 
     */
    public List<DocumentTypeCodes> getDocumentTypeCodesList() {
        if (documentTypeCodesList == null) {
            documentTypeCodesList = new ArrayList<DocumentTypeCodes>();
        }
        return this.documentTypeCodesList;
    }

}
