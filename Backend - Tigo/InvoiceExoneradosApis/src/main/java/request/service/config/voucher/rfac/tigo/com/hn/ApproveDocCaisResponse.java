
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for approveDocCaisResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="approveDocCaisResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}approveDocCaisResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "approveDocCaisResponse", propOrder = {
    "approveDocCaisResponse"
})
public class ApproveDocCaisResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCais approveDocCaisResponse;

    /**
     * Gets the value of the approveDocCaisResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCais }
     *     
     */
    public DocCais getApproveDocCaisResponse() {
        return approveDocCaisResponse;
    }

    /**
     * Sets the value of the approveDocCaisResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCais }
     *     
     */
    public void setApproveDocCaisResponse(DocCais value) {
        this.approveDocCaisResponse = value;
    }

}
