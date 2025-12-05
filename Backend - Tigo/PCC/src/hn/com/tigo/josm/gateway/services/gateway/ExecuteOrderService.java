package hn.com.tigo.josm.gateway.services.gateway;

import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.Order;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceFeature;

@WebServiceClient(name = "ExecuteOrderService", wsdlLocation = "http://cpe.tigohn.local:7003/ExecuteOrder/ExecuteOrderService?wsdl", targetNamespace = "http://gateway.services.gateway.josm.tigo.com.hn/")
public class ExecuteOrderService extends Service {
  public static final URL WSDL_LOCATION;
  
  public static final QName SERVICE = new QName("http://gateway.services.gateway.josm.tigo.com.hn/", "ExecuteOrderService");
  
  public static final QName ExecuteOrderPort = new QName("http://gateway.services.gateway.josm.tigo.com.hn/", "ExecuteOrderPort");
  
  static {
    URL url = null;
    try {
      url = new URL("http://cpe.tigohn.local:7003/ExecuteOrder/ExecuteOrderService?wsdl");
    } catch (MalformedURLException e) {
      Logger.getLogger(ExecuteOrderService.class.getName())
        .log(Level.INFO, 
          "Can not initialize the default wsdl from {0}", "http://cpe.tigohn.local:7003/ExecuteOrder/ExecuteOrderService?wsdl");
    } 
    WSDL_LOCATION = url;
  }
  
  public ExecuteOrderService(URL wsdlLocation) {
    super(wsdlLocation, SERVICE);
  }
  
  public ExecuteOrderService(URL wsdlLocation, QName serviceName) {
    super(wsdlLocation, serviceName);
  }
  
  public ExecuteOrderService() {
    super(WSDL_LOCATION, SERVICE);
  }
  
  public ExecuteOrderService(WebServiceFeature... features) {
    super(WSDL_LOCATION, SERVICE, features);
  }
  
  public ExecuteOrderService(URL wsdlLocation, WebServiceFeature... features) {
    super(wsdlLocation, SERVICE, features);
  }
  
  public ExecuteOrderService(URL wsdlLocation, QName serviceName, WebServiceFeature... features) {
    super(wsdlLocation, serviceName, features);
  }
  
  @WebEndpoint(name = "ExecuteOrderPort")
  public Order getExecuteOrderPort() {
    return getPort(ExecuteOrderPort, Order.class);
  }
  
  @WebEndpoint(name = "ExecuteOrderPort")
  public Order getExecuteOrderPort(WebServiceFeature... features) {
    return getPort(ExecuteOrderPort, Order.class, features);
  }
}
