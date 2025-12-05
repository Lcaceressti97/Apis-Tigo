
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getCaisFindByCriteriaResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getCaisFindByCriteriaResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}getCaisFindByCriteriaResponse" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getCaisFindByCriteriaResponse", propOrder = {
    "getCaisFindByCriteriaResponse"
})
public class GetCaisFindByCriteriaResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected CaisDto getCaisFindByCriteriaResponse;

    /**
     * Gets the value of the getCaisFindByCriteriaResponse property.
     * 
     * @return
     *     possible object is
     *     {@link CaisDto }
     *     
     */
    public CaisDto getGetCaisFindByCriteriaResponse() {
        return getCaisFindByCriteriaResponse;
    }

    /**
     * Sets the value of the getCaisFindByCriteriaResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link CaisDto }
     *     
     */
    public void setGetCaisFindByCriteriaResponse(CaisDto value) {
        this.getCaisFindByCriteriaResponse = value;
    }

}
