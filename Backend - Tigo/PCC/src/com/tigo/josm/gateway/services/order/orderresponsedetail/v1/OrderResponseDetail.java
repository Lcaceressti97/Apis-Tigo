package com.tigo.josm.gateway.services.order.orderresponsedetail.v1;

import com.tigo.enterprise.resources.order.parameters.simple.v1.schema.ParameterArray;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OrderResponseDetail", propOrder = {"productId", "responseCode", "responseDescription", "parameters"})
public class OrderResponseDetail {
  @XmlElement(required = true)
  protected String productId;
  
  protected int responseCode;
  
  @XmlElement(required = true)
  protected String responseDescription;
  
  protected ParameterArray parameters;
  
  public String getProductId() {
    return this.productId;
  }
  
  public void setProductId(String value) {
    this.productId = value;
  }
  
  public int getResponseCode() {
    return this.responseCode;
  }
  
  public void setResponseCode(int value) {
    this.responseCode = value;
  }
  
  public String getResponseDescription() {
    return this.responseDescription;
  }
  
  public void setResponseDescription(String value) {
    this.responseDescription = value;
  }
  
  public ParameterArray getParameters() {
    return this.parameters;
  }
  
  public void setParameters(ParameterArray value) {
    this.parameters = value;
  }
}
