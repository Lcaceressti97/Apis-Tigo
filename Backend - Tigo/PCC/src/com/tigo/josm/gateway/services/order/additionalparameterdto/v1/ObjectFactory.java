package com.tigo.josm.gateway.services.order.additionalparameterdto.v1;

import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
  public AdditionalParameters createAdditionalParameters() {
    return new AdditionalParameters();
  }
  
  public Parameter createParameter() {
    return new Parameter();
  }
}
