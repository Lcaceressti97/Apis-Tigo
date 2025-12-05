
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for verifDocCaisResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="verifDocCaisResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}verifDocCaisResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "verifDocCaisResponse", propOrder = {
    "verifDocCaisResponse"
})
public class VerifDocCaisResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCais verifDocCaisResponse;

    /**
     * Gets the value of the verifDocCaisResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCais }
     *     
     */
    public DocCais getVerifDocCaisResponse() {
        return verifDocCaisResponse;
    }

    /**
     * Sets the value of the verifDocCaisResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCais }
     *     
     */
    public void setVerifDocCaisResponse(DocCais value) {
        this.verifDocCaisResponse = value;
    }

}
