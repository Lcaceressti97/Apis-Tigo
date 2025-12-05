package com.tigo.enterprise.resources.order.parameters.simple.v1.schema;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "parameter_array", propOrder = {"parameter"})
public class ParameterArray {
  @XmlElement(nillable = true)
  protected List<ParameterType> parameter;
  
  public List<ParameterType> getParameter() {
    if (this.parameter == null)
      this.parameter = new ArrayList<>(); 
    return this.parameter;
  }
}
