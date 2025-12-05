
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getDocCaisFindByIddocResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getDocCaisFindByIddocResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}getDocCaisFindByIddocResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getDocCaisFindByIddocResponse", propOrder = {
    "getDocCaisFindByIddocResponse"
})
public class GetDocCaisFindByIddocResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected DocCaisWithDetailsDto getDocCaisFindByIddocResponse;

    /**
     * Gets the value of the getDocCaisFindByIddocResponse property.
     * 
     * @return
     *     possible object is
     *     {@link DocCaisWithDetailsDto }
     *     
     */
    public DocCaisWithDetailsDto getGetDocCaisFindByIddocResponse() {
        return getDocCaisFindByIddocResponse;
    }

    /**
     * Sets the value of the getDocCaisFindByIddocResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link DocCaisWithDetailsDto }
     *     
     */
    public void setGetDocCaisFindByIddocResponse(DocCaisWithDetailsDto value) {
        this.getDocCaisFindByIddocResponse = value;
    }

}
