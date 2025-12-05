
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getDocCaisFindByCriteriaResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getDocCaisFindByCriteriaResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}getDocCaisFindByCriteriaResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getDocCaisFindByCriteriaResponse", propOrder = {
    "getDocCaisFindByCriteriaResponse"
})
public class GetDocCaisFindByCriteriaResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCaisDto getDocCaisFindByCriteriaResponse;

    /**
     * Gets the value of the getDocCaisFindByCriteriaResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCaisDto }
     *     
     */
    public DocCaisDto getGetDocCaisFindByCriteriaResponse() {
        return getDocCaisFindByCriteriaResponse;
    }

    /**
     * Sets the value of the getDocCaisFindByCriteriaResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCaisDto }
     *     
     */
    public void setGetDocCaisFindByCriteriaResponse(DocCaisDto value) {
        this.getDocCaisFindByCriteriaResponse = value;
    }

}
