
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class UUIDModel.
 * class that defines the UUIDModel model
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class UUIDModel {
    /** Attribute that determine uuid. */
    @ApiModelProperty(example="f950fd26-6e7a-4af5-b8f9-c079b53de9c2",value = "Attribute that determine the uuid", dataType = "String", allowableValues = "String values available")
    private String uuid; // DB: VARCHAR2
    
    /** Attribute that determine reenvio. */
    @ApiModelProperty(example="1",value = "Attribute that determine the reenvio",hidden=true, dataType = "Integer", allowableValues = "Integer values available")
    private long reenvio; // DB: NUMBER
    
    /** Attribute that determine status. */
    @ApiModelProperty(example="1",value = "Attribute that determine the status",hidden=true, dataType = "Integer", allowableValues = "Integer values available")
    private long status;  // DB: NUMBER
    
    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public long getReenvio() {
        return reenvio;
    }

    public void setReenvio(long reenvio) {
        this.reenvio = reenvio;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }
    
}
