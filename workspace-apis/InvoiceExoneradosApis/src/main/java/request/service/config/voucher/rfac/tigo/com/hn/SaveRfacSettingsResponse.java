
package request.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for saveRfacSettingsResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="saveRfacSettingsResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}saveRfacSettingsResponse"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "saveRfacSettingsResponse", propOrder = {
    "saveRfacSettingsResponse"
})
public class SaveRfacSettingsResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected boolean saveRfacSettingsResponse;

    /**
     * Gets the value of the saveRfacSettingsResponse property.
     * 
     */
    public boolean isSaveRfacSettingsResponse() {
        return saveRfacSettingsResponse;
    }

    /**
     * Sets the value of the saveRfacSettingsResponse property.
     * 
     */
    public void setSaveRfacSettingsResponse(boolean value) {
        this.saveRfacSettingsResponse = value;
    }

}
