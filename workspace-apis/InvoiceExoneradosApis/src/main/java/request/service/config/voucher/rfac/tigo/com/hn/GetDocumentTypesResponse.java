
package request.service.config.voucher.rfac.tigo.com.hn;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getDocumentTypesResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getDocumentTypesResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}getDocumentTypesResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getDocumentTypesResponse", propOrder = {
    "getDocumentTypesResponse"
})
public class GetDocumentTypesResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected List<DocumentTypes> getDocumentTypesResponse;

    /**
     * Gets the value of the getDocumentTypesResponse property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the getDocumentTypesResponse property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGetDocumentTypesResponse().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DocumentTypes }
     * 
     * 
     */
    public List<DocumentTypes> getGetDocumentTypesResponse() {
        if (getDocumentTypesResponse == null) {
            getDocumentTypesResponse = new ArrayList<DocumentTypes>();
        }
        return this.getDocumentTypesResponse;
    }

}
