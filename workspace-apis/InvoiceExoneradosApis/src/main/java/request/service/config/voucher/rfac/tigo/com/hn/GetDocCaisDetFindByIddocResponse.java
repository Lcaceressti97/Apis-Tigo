
package request.service.config.voucher.rfac.tigo.com.hn;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getDocCaisDetFindByIddocResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getDocCaisDetFindByIddocResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://hn.com.tigo.rfac.voucher.config.service.response/}getDocCaisDetFindByIddocResponse" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getDocCaisDetFindByIddocResponse", propOrder = {
    "getDocCaisDetFindByIddocResponse"
})
public class GetDocCaisDetFindByIddocResponse {

    @XmlElement(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/")
    protected List<DocCaisDet> getDocCaisDetFindByIddocResponse;

    /**
     * Gets the value of the getDocCaisDetFindByIddocResponse property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the getDocCaisDetFindByIddocResponse property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGetDocCaisDetFindByIddocResponse().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DocCaisDet }
     * 
     * 
     */
    public List<DocCaisDet> getGetDocCaisDetFindByIddocResponse() {
        if (getDocCaisDetFindByIddocResponse == null) {
            getDocCaisDetFindByIddocResponse = new ArrayList<DocCaisDet>();
        }
        return this.getDocCaisDetFindByIddocResponse;
    }

}
