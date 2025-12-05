package com.tigo.enterprise.resources.order.parameters.simple.v1.schema;

import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
  public ParameterArray createParameterArray() {
    return new ParameterArray();
  }
  
  public ParameterType createParameterType() {
    return new ParameterType();
  }
}
