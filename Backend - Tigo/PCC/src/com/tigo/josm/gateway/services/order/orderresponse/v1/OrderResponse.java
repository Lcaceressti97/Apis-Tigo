package com.tigo.josm.gateway.services.order.orderresponse.v1;

import com.tigo.enterprise.resources.order.parameters.simple.v1.schema.ParameterArray;
import com.tigo.josm.gateway.services.order.orderresponsedetail.v1.OrderResponseDetail;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OrderResponse", propOrder = {"transactionID", "code", "message", "orderResponseDetail", "parameters"})
public class OrderResponse {
  protected String transactionID;
  
  protected int code;
  
  @XmlElement(required = true)
  protected String message;
  
  @XmlElement(nillable = true)
  protected List<OrderResponseDetail> orderResponseDetail;
  
  protected ParameterArray parameters;
  
  public String getTransactionID() {
    return this.transactionID;
  }
  
  public void setTransactionID(String value) {
    this.transactionID = value;
  }
  
  public int getCode() {
    return this.code;
  }
  
  public void setCode(int value) {
    this.code = value;
  }
  
  public String getMessage() {
    return this.message;
  }
  
  public void setMessage(String value) {
    this.message = value;
  }
  
  public List<OrderResponseDetail> getOrderResponseDetail() {
    if (this.orderResponseDetail == null)
      this.orderResponseDetail = new ArrayList<>(); 
    return this.orderResponseDetail;
  }
  
  public ParameterArray getParameters() {
    return this.parameters;
  }
  
  public void setParameters(ParameterArray value) {
    this.parameters = value;
  }
}
