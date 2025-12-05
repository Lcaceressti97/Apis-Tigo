package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import com.tigo.enterprise.resources.order.parameters.simple.v1.schema.ObjectFactory;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;
import javax.jws.WebMethod;

import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.ws.Action;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;

@WebService(targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "Order")
@XmlSeeAlso({ObjectFactory.class, ObjectFactory.class, ObjectFactory.class, ObjectFactory.class, ObjectFactory.class})
public interface Order {
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/sellProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/sellProductResponse")
  @RequestWrapper(localName = "sellProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SellProduct")
  @WebMethod
  @ResponseWrapper(localName = "sellProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SellProductResponse")
  OrderResponse sellProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
  
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/transferProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/transferProductResponse")
  @RequestWrapper(localName = "transferProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProduct")
  @WebMethod
  @ResponseWrapper(localName = "transferProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProductResponse")
  OrderResponse transferProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
  
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/purchaseProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/purchaseProductResponse")
  @RequestWrapper(localName = "purchaseProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.PurchaseProduct")
  @WebMethod
  @ResponseWrapper(localName = "purchaseProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.PurchaseProductResponse")
  OrderResponse purchaseProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
  
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/activateProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/activateProductResponse")
  @RequestWrapper(localName = "activateProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.ActivateProduct")
  @WebMethod
  @ResponseWrapper(localName = "activateProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.ActivateProductResponse")
  OrderResponse activateProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
  
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/loanProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/loanProductResponse")
  @RequestWrapper(localName = "loanProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.LoanProduct")
  @WebMethod
  @ResponseWrapper(localName = "loanProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.LoanProductResponse")
  OrderResponse loanProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
  
  @WebResult(name = "simpleOrderResponse", targetNamespace = "")
  @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/deactivateProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/deactivateProductResponse")
  @RequestWrapper(localName = "deactivateProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.DeactivateProduct")
  @WebMethod
  @ResponseWrapper(localName = "deactivateProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "com.tigo.josm.gateway.services.order.simpleorderrequest.v1.DeactivateProductResponse")
  OrderResponse deactivateProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1") SimpleOrderRequest paramSimpleOrderRequest);
}
