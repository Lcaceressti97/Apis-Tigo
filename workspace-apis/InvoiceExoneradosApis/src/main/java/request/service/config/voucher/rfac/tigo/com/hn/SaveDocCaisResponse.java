
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for saveDocCaisResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveDocCaisResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}saveDocCaisResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "saveDocCaisResponse", propOrder = {
    "saveDocCaisResponse"
})
public class SaveDocCaisResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCais saveDocCaisResponse;

    /**
     * Gets the value of the saveDocCaisResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCais }
     *     
     */
    public DocCais getSaveDocCaisResponse() {
        return saveDocCaisResponse;
    }

    /**
     * Sets the value of the saveDocCaisResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCais }
     *     
     */
    public void setSaveDocCaisResponse(DocCais value) {
        this.saveDocCaisResponse = value;
    }

}
