package tigo.com.hn.gruopsinvoice.model;

import io.swagger.annotations.ApiModelProperty;

/**
 * Class RequestCreateGroup
 * class that defines the RequestCreateGroup model.
 * @author edwin.zambrano
 */
public class RequestCreateGroup {
    @ApiModelProperty(example="461",value = "Attribute that determine the id", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id*/
    private long id;
    
    @ApiModelProperty(example="500",value = "Attribute that determine the id asset", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id asset*/
    private String idasset;
    
    @ApiModelProperty(example="0801198716837CCHN",value = "Attribute that determine the id customer", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id customer*/
    private String idcustomer;
    
    @ApiModelProperty(example="2-c7000000000",value = "Attribute that determine the service account", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the service accoun*/ 
    private String serviceaccount;
    
    @ApiModelProperty(example="7000000000",value = "Attribute that determine the id service account", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id service account*/
    private String idserviceaccount;
    
    @ApiModelProperty(example="1-F7000000000",value = "Attribute that determine the billing account", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id billing account*/
    private String billingaccount;
    
    @ApiModelProperty(example="7000000000",value = "Attribute that determine the id billing account", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the id billing account*/
    private String idbillingaccount;
    
    @ApiModelProperty(example="CUG_500PRUEBAEDITADO",value = "Attribute that determine the grupo Cug", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the grupo Cug*/
    private String grupoCug;
    
    @ApiModelProperty(example="ALTA",value = "Attribute that determine the name", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the name*/    
    private String grupoName;

    @ApiModelProperty(example="PRIVADO",value = "Attribute that determine the cicle Category", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the cicle Category*/ 
    private String circleCategory;
    
     @ApiModelProperty(example="1",value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available")
    /** Attribute that determine the status*/ 
    private String status;

    public String getIdasset() {
        return idasset;
    }

    public void setIdasset(String idasset) {
        this.idasset = idasset;
    }

    public String getIdcustomer() {
        return idcustomer;
    }

    public void setIdcustomer(String idcustomer) {
        this.idcustomer = idcustomer;
    }

    public String getServiceaccount() {
        return serviceaccount;
    }

    public void setServiceaccount(String serviceaccount) {
        this.serviceaccount = serviceaccount;
    }

    public String getIdserviceaccount() {
        return idserviceaccount;
    }

    public void setIdserviceaccount(String idserviceaccount) {
        this.idserviceaccount = idserviceaccount;
    }

    public String getBillingaccount() {
        return billingaccount;
    }

    public void setBillingaccount(String billingaccount) {
        this.billingaccount = billingaccount;
    }

    public String getIdbillingaccount() {
        return idbillingaccount;
    }

    public void setIdbillingaccount(String idbillingaccount) {
        this.idbillingaccount = idbillingaccount;
    }

    public String getGrupoCug() {
        return grupoCug;
    }

    public void setGrupoCug(String grupoCug) {
        this.grupoCug = grupoCug;
    }

    public String getGrupoName() {
        return grupoName;
    }

    public void setGrupoName(String grupoName) {
        this.grupoName = grupoName;
    }

    public String getCircleCategory() {
        return circleCategory;
    }

    public void setCircleCategory(String circleCategory) {
        this.circleCategory = circleCategory;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
