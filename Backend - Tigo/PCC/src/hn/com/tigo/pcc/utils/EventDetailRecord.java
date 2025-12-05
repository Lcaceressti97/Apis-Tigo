package hn.com.tigo.pcc.utils;

import hn.com.tigo.pcc.model.AttributeValuePair;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

public class EventDetailRecord {
  private String notificationType;
  
  private String channelId;
  
  private String orderType;
  
  private int productId;
  
  private String subscriberNumber;
  
  private Date date;
  
  private String transactionId;
  
  private List<AttributeValuePair> additionalsParams = new ArrayList<>();
  
  private Hashtable<String, String> params = new Hashtable<>();
  
  public String getnotificationType() {
    return this.notificationType;
  }
  
  public void setnotificationType(String notificationType) {
    this.notificationType = notificationType;
  }
  
  public String getChannelId() {
    return this.channelId;
  }
  
  public void setChannelId(String channelId) {
    this.channelId = channelId;
  }
  
  public String getsubscriberNumber() {
    return this.subscriberNumber;
  }
  
  public void setsubscriberNumber(String subscriberNumber) {
    this.subscriberNumber = subscriberNumber;
  }
  
  public Date getDate() {
    return this.date;
  }
  
  public void setDate(Date date) {
    this.date = date;
  }
  
  public String getTransactionId() {
    return this.transactionId;
  }
  
  public void setTransactionId(String transactionId) {
    this.transactionId = transactionId;
  }
  
  public String getOrderType() {
    return this.orderType;
  }
  
  public void setOrderType(String orderType) {
    this.orderType = orderType;
  }
  
  public int getProductId() {
    return this.productId;
  }
  
  public void setProductId(int productId) {
    this.productId = productId;
  }
  
  public List<AttributeValuePair> getAdditionalParams() {
    return this.additionalsParams;
  }
  
  public void setAdditionalParams(List<AttributeValuePair> additionalParams) {
    this.additionalsParams = additionalParams;
  }
  
  public String getParameterValue(String parameterName) {
    return this.params.get(parameterName);
  }
  
  public void updateParametersHash() {
    this.params.clear();
    if (this.additionalsParams == null)
      return; 
    for (AttributeValuePair a : this.additionalsParams)
      this.params.put(a.getAttribute(), a.getValue()); 
  }
  
  public String toString() {
    StringBuilder params = new StringBuilder();
    for (AttributeValuePair avp : this.additionalsParams) {
      params.append(String.format("{\"%s\":\"%s\"},", new Object[] { avp.getAttribute(), avp.getValue() }));
    } 
    String json = String.format("{\"notificationType\":\"%s\",\"channelId\":\"%s\",\"orderType\":\"%s\",\"productId\":%d,\"subscriberId\":\"%s\",\"date\":\"%s\",\"transactionId\":\"%s\",\"additionalsParams\":[%s]}", new Object[] { this.notificationType, this.channelId, this.orderType, Integer.valueOf(this.productId), this.subscriberNumber, this.date, this.transactionId, params.substring(0, params.length() - 1) });
    return json;
  }
}
