
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for deleteDocCaisDetResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="deleteDocCaisDetResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}deleteDocCaisDetResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "deleteDocCaisDetResponse", propOrder = {
    "deleteDocCaisDetResponse"
})
public class DeleteDocCaisDetResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCaisDet deleteDocCaisDetResponse;

    /**
     * Gets the value of the deleteDocCaisDetResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCaisDet }
     *     
     */
    public DocCaisDet getDeleteDocCaisDetResponse() {
        return deleteDocCaisDetResponse;
    }

    /**
     * Sets the value of the deleteDocCaisDetResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCaisDet }
     *     
     */
    public void setDeleteDocCaisDetResponse(DocCaisDet value) {
        this.deleteDocCaisDetResponse = value;
    }

}
