
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for saveExchangeSettingsResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveExchangeSettingsResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}saveExchangeSettingsResponse"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "saveExchangeSettingsResponse", propOrder = {
    "saveExchangeSettingsResponse"
})
public class SaveExchangeSettingsResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected boolean saveExchangeSettingsResponse;

    /**
     * Gets the value of the saveExchangeSettingsResponse property.
     * 
     */
    public boolean isSaveExchangeSettingsResponse() {
        return saveExchangeSettingsResponse;
    }

    /**
     * Sets the value of the saveExchangeSettingsResponse property.
     * 
     */
    public void setSaveExchangeSettingsResponse(boolean value) {
        this.saveExchangeSettingsResponse = value;
    }

}
