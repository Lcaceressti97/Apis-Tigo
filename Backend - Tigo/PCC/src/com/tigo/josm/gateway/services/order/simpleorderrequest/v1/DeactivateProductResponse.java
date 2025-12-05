package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "deactivateProductResponse", propOrder = {"simpleOrderResponse"})
public class DeactivateProductResponse {
  protected OrderResponse simpleOrderResponse;
  
  public OrderResponse getSimpleOrderResponse() {
    return this.simpleOrderResponse;
  }
  
  public void setSimpleOrderResponse(OrderResponse value) {
    this.simpleOrderResponse = value;
  }
}
