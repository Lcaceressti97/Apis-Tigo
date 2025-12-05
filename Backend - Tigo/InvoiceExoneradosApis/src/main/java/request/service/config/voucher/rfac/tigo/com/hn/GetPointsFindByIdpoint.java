
package request.service.config.voucher.rfac.tigo.com.hn;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for getPointsFindByIdpoint complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="getPointsFindByIdpoint"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idpoint" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="usert" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="terminal" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getPointsFindByIdpoint", propOrder = {
    "idpoint",
    "usert",
    "terminal"
})
public class GetPointsFindByIdpoint {

    @XmlElement(required = true)
    protected BigDecimal idpoint;
    @XmlElement(required = true)
    protected String usert;
    @XmlElement(required = true)
    protected String terminal;

    /**
     * Gets the value of the idpoint property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getIdpoint() {
        return idpoint;
    }

    /**
     * Sets the value of the idpoint property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setIdpoint(BigDecimal value) {
        this.idpoint = value;
    }

    /**
     * Gets the value of the usert property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsert() {
        return usert;
    }

    /**
     * Sets the value of the usert property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsert(String value) {
        this.usert = value;
    }

    /**
     * Gets the value of the terminal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTerminal() {
        return terminal;
    }

    /**
     * Sets the value of the terminal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTerminal(String value) {
        this.terminal = value;
    }

}
