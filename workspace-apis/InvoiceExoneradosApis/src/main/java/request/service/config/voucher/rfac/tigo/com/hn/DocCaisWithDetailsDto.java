
package request.service.config.voucher.rfac.tigo.com.hn;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DocCaisWithDetailsDto complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DocCaisWithDetailsDto"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="docCais" type="{http://hn.com.tigo.rfac.voucher.config.service.request/}DocCais" minOccurs="0"/&gt;
 *         &lt;element name="details" type="{http://hn.com.tigo.rfac.voucher.config.service.request/}DocCaisDet" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DocCaisWithDetailsDto", propOrder = {
    "docCais",
    "details"
})
public class DocCaisWithDetailsDto {

    protected DocCais docCais;
    @XmlElement(nillable = true)
    protected List<DocCaisDet> details;

    /**
     * Gets the value of the docCais property.
     * 
     * @return
     *     possible object is
     *     {@link DocCais }
     *     
     */
    public DocCais getDocCais() {
        return docCais;
    }

    /**
     * Sets the value of the docCais property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCais }
     *     
     */
    public void setDocCais(DocCais value) {
        this.docCais = value;
    }

    /**
     * Gets the value of the details property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the details property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DocCaisDet }
     * 
     * 
     */
    public List<DocCaisDet> getDetails() {
        if (details == null) {
            details = new ArrayList<DocCaisDet>();
        }
        return this.details;
    }

}
