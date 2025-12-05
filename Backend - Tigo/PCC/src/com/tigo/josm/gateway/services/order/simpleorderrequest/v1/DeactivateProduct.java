package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "deactivateProduct", propOrder = {"simpleOrderRequest"})
public class DeactivateProduct {
  @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1")
  protected SimpleOrderRequest simpleOrderRequest;
  
  public SimpleOrderRequest getSimpleOrderRequest() {
    return this.simpleOrderRequest;
  }
  
  public void setSimpleOrderRequest(SimpleOrderRequest value) {
    this.simpleOrderRequest = value;
  }
}
