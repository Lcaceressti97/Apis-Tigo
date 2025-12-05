
package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;

/**
 * Class ListenerProcessFileDTO.
 * class that defines the parameters of the LIST_DIST_FILE table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistPreDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "5")
    /** Attribute that determine id. */
    private long id; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine custcode", dataType = "String", allowableValues = "String values available", example = "code1")
    /** Attribute that determine custcode. */
    private String custcode; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine primaryidentity", dataType = "String", allowableValues = "String values available", example = "1010")
    /** Attribute that determine primaryidentity. */
    private String primaryidentity; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine subtotal", dataType = "String", allowableValues = "String values available", example = "100")
    /** Attribute that determine subtotal. */
    private String subtotal; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine total", dataType = "String", allowableValues = "String values available", example = "100")
    /** Attribute that determine total. */
    private String total; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "xml")
    /** Attribute that determine total. */
    private String xml; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCustcode() {
        return custcode;
    }

    public void setCustcode(String custcode) {
        this.custcode = custcode;
    }

    public String getPrimaryidentity() {
        return primaryidentity;
    }

    public void setPrimaryidentity(String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public String getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(String subtotal) {
        this.subtotal = subtotal;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }
    
    
}

