package com.tigo.josm.gateway.services.order.additionalparameterdto.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Parameter", propOrder = {"key", "value"})
public class Parameter {
  @XmlElement(required = true)
  protected String key;
  
  @XmlElement(required = true)
  protected String value;
  
  public String getKey() {
    return this.key;
  }
  
  public void setKey(String value) {
    this.key = value;
  }
  
  public String getValue() {
    return this.value;
  }
  
  public void setValue(String value) {
    this.value = value;
  }
}
