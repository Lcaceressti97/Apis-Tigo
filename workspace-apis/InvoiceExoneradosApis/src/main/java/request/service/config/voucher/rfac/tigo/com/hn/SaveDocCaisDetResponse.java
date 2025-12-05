
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for saveDocCaisDetResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveDocCaisDetResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}saveDocCaisDetResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "saveDocCaisDetResponse", propOrder = {
    "saveDocCaisDetResponse"
})
public class SaveDocCaisDetResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCaisDet saveDocCaisDetResponse;

    /**
     * Gets the value of the saveDocCaisDetResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCaisDet }
     *     
     */
    public DocCaisDet getSaveDocCaisDetResponse() {
        return saveDocCaisDetResponse;
    }

    /**
     * Sets the value of the saveDocCaisDetResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCaisDet }
     *     
     */
    public void setSaveDocCaisDetResponse(DocCaisDet value) {
        this.saveDocCaisDetResponse = value;
    }

}
