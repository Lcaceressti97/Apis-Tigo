
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for copyDocCaisResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="copyDocCaisResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}copyDocCaisResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "copyDocCaisResponse", propOrder = {
    "copyDocCaisResponse"
})
public class CopyDocCaisResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected Copy copyDocCaisResponse;

    /**
     * Gets the value of the copyDocCaisResponse property.
     * 
     * @return
     *     possible object is
     *     {@link Copy }
     *     
     */
    public Copy getCopyDocCaisResponse() {
        return copyDocCaisResponse;
    }

    /**
     * Sets the value of the copyDocCaisResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link Copy }
     *     
     */
    public void setCopyDocCaisResponse(Copy value) {
        this.copyDocCaisResponse = value;
    }

}
