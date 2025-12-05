package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.AdditionalParameters;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimpleOrderRequest", propOrder = {"channelId", "subscriberId", "productId", "quantity", "externalTransacionId", "comment", "additionalParameters"})
public class SimpleOrderRequest {
  protected int channelId;
  
  @XmlElement(required = true)
  protected String subscriberId;
  
  protected long productId;
  
  protected int quantity;
  
  protected String externalTransacionId;
  
  protected String comment;
  
  protected AdditionalParameters additionalParameters;
  
  public int getChannelId() {
    return this.channelId;
  }
  
  public void setChannelId(int value) {
    this.channelId = value;
  }
  
  public String getSubscriberId() {
    return this.subscriberId;
  }
  
  public void setSubscriberId(String value) {
    this.subscriberId = value;
  }
  
  public long getProductId() {
    return this.productId;
  }
  
  public void setProductId(long value) {
    this.productId = value;
  }
  
  public int getQuantity() {
    return this.quantity;
  }
  
  public void setQuantity(int value) {
    this.quantity = value;
  }
  
  public String getExternalTransacionId() {
    return this.externalTransacionId;
  }
  
  public void setExternalTransacionId(String value) {
    this.externalTransacionId = value;
  }
  
  public String getComment() {
    return this.comment;
  }
  
  public void setComment(String value) {
    this.comment = value;
  }
  
  public AdditionalParameters getAdditionalParameters() {
    return this.additionalParameters;
  }
  
  public void setAdditionalParameters(AdditionalParameters value) {
    this.additionalParameters = value;
  }
}
