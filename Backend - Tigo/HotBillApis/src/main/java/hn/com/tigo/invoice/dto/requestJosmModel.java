package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class requestJosmModel
 * class that defines the requestJosmModel model
 * @author htc
 */
public class requestJosmModel {
    @ApiModelProperty(value = "Attribute that determine typeBusqueda", dataType = "Number", allowableValues = "Number values available", example = "1")
    private int typeBusqueda;

    @ApiModelProperty(value = "Attribute that determine logdate", dataType = "String", allowableValues = "String values available", example = "11/10/10")
    private String logdate;

    @ApiModelProperty(value = "Attribute that determine subsId", dataType = "String", allowableValues = "String values available", example = "1")
    private String subsId;

    @ApiModelProperty(value = "Attribute that determine productId", dataType = "String", allowableValues = "String values available", example = "1")
    private String productId;

    @ApiModelProperty(value = "Attribute that determine orderType", dataType = "String", allowableValues = "String values available", example = "1")
    private String orderType;

    @ApiModelProperty(value = "Attribute that determine transId", dataType = "String", allowableValues = "String values available", example = "1")
    private String transId;

    public int getTypeBusqueda() {
        return typeBusqueda;
    }

    public void setTypeBusqueda(int typeBusqueda) {
        this.typeBusqueda = typeBusqueda;
    }

    public String getLogdate() {
        return logdate;
    }

    public void setLogdate(String logdate) {
        this.logdate = logdate;
    }

    public String getSubsId() {
        return subsId;
    }

    public void setSubsId(String subsId) {
        this.subsId = subsId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }
}
