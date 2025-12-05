
package hn.com.tigo.pcc;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.AdditionalParameters;
import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.Parameter;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.Order;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.gateway.ExecuteOrderService;
import hn.com.tigo.pcc.utils.Constants;
import hn.com.tigo.pcc.utils.EventDetailRecord;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.jms.Connection;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.MessageConsumer;
import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.xml.ws.BindingProvider;


public class PccTriggerProcessorThread extends Thread {

    private static String urlColas = Constants.URLCOLAS;
  
    private static String connectionFactory = Constants.CONNECTIONFACTORY;

    private static String queueName = Constants.QUEUENAME;

    private static String cpe = Constants.EXECUTE_ORDER_SERVICE;
  
    Logger log = Logger.getLogger("PccTriggerProcessorThread");

    DataOutputStream outToServer;
    
    Socket clientSocket;
    
    Queue _queue;
  
    Connection _queueConn;

    MessageConsumer _consumer;
    
    public void run() {
        if (!startUp()) {
            this.log.log(Level.SEVERE, "Initialization of connections was not successful, execution cancelled.");
            return;
        }
        while (true) {
            readFromQueue();
            while (!startUp()) {
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.log.log(Level.INFO, "Reattempting connection to servers...");
            }
        }
    }
    
    private boolean startUp() {
    if (!startupDestionationServerConnection()) {
      this.log.log(Level.SEVERE, "Destination server connection could not be established.");
      return false;
    } 
    if (!startupQueueConnection()) {
      this.log.log(Level.SEVERE, "Queue connection could not be established.");
      return false;
    } 
    return true;
  }
  
  private void readFromQueue() {
    Session session = null;
    try {
      session = this._queueConn.createSession(false, 1);
      this._consumer = session.createConsumer((Destination)this._queue);
    } catch (JMSException e) {
      this.log.log(Level.SEVERE, "Error ocurred while attempting creation of queue session.");
      e.printStackTrace();
      return;
    } 
    ExecuteOrderService service1 = new ExecuteOrderService();
    Order port = service1.getExecuteOrderPort();
    BindingProvider bpgateway = (BindingProvider)port;
    bpgateway.getRequestContext().put("javax.xml.ws.service.endpoint.address", cpe);
    try {
      while (true) {
        EventDetailRecord edr;
        TextMessage message = (TextMessage)this._consumer.receive();
        Gson json = new Gson();
        try {
          edr = (EventDetailRecord)json.fromJson(message.getText(), EventDetailRecord.class);
        } catch (JsonSyntaxException e) {
          this.log.log(Level.WARNING, "Discarding unrecognized element read from queue: {0}", message.getText());
          continue;
        } 
        edr.updateParametersHash();
        String subscriber = edr.getsubscriberNumber();
        SimpleOrderRequest simpleOrderRequest = new SimpleOrderRequest();
        simpleOrderRequest.setSubscriberId(subscriber);
        simpleOrderRequest.setChannelId(1);
        simpleOrderRequest.setQuantity(1);
        simpleOrderRequest.setComment("NE2" + hashCode());
        simpleOrderRequest.setExternalTransacionId(String.valueOf(hashCode()));
        AdditionalParameters additional = new AdditionalParameters();
        if (edr.getnotificationType() == null)
          return; 
        if (edr.getnotificationType().equalsIgnoreCase("DataQueue create")) {
          simpleOrderRequest.setProductId(790L);
          Parameter param = new Parameter();
          param.setKey("NOTIFICATION_TYPE");
          param.setValue(edr.getnotificationType());
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("SUBSCRIBERPRIMARYID");
          param.setValue("1");
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("ACCOUNTCODE");
          param.setValue(edr.getParameterValue("AccountCode"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_ID");
          param.setValue(edr.getParameterValue("FreeResource_ID"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("REGISTERCUSTKEY");
          param.setValue(edr.getParameterValue("RegisterCustKey"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_CODE");
          param.setValue(edr.getParameterValue("FreeResource Code"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EFFECTIVETIME");
          param.setValue(edr.getParameterValue("EffectiveTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EXPIRATIONTIME");
          param.setValue(edr.getParameterValue("FreeResourceNewExpiryDate"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGID");
          param.setValue(edr.getParameterValue("OfferingID"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_INITIALVALUE");
          param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("PURCHASESEQ");
          param.setValue(edr.getParameterValue("PurchaseSeq"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGEXPIRYTIME");
          param.setValue(edr.getParameterValue("OfferingExpiryTime"));
          additional.getParameter().add(param);
          simpleOrderRequest.setAdditionalParameters(additional);
          try {
            OrderResponse response = port.activateProduct(simpleOrderRequest);
            System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
          } catch (Exception e) {
            System.out.println(String.valueOf(e.getMessage()) + "\nEvent: DataQueue create");
          } 
          System.out.println(Calendar.getInstance().getTime());
        } 
          if (edr.getnotificationType().equalsIgnoreCase("Activate_FU")) {
          simpleOrderRequest.setProductId(795L);
          Parameter param = new Parameter();
          param.setKey("NOTIFICATION_TYPE");
          param.setValue(edr.getnotificationType());
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("SUBSCRIBERPRIMARYID");
          param.setValue("1");
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("ACCOUNTCODE");
          param.setValue(edr.getParameterValue("AccountCode"));
          param = new Parameter();
          param.setKey("FREERESOURCE_ID");
          param.setValue(edr.getParameterValue("FreeResource_ID"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("REGISTERCUSTKEY");
          param.setValue(edr.getParameterValue("RegisterCustKey"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_CODE");
          param.setValue(edr.getParameterValue("FreeResource Code"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EFFECTIVETIME");
          param.setValue(edr.getParameterValue("EffectiveTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EXPIRATIONTIME");
          param.setValue(edr.getParameterValue("FreeResourceNewExpiryDate"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGID");
          param.setValue(edr.getParameterValue("OfferingID"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("PURCHASESEQ");
          param.setValue(edr.getParameterValue("PurchaseSeq"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGEXPIRYTIME");
          param.setValue(edr.getParameterValue("OfferingExpiryTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_INITIALVALUE");
          param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
          additional.getParameter().add(param);
          simpleOrderRequest.setAdditionalParameters(additional);
          try {
            OrderResponse response = port.transferProduct(simpleOrderRequest);
            System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
          } catch (Exception e) {
            System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Activate_FU");
          } 
          System.out.println(Calendar.getInstance().getTime());
        } 
        if (edr.getnotificationType().equalsIgnoreCase("Low balance 0"))
          if (edr.getParameterValue("FreeResource Code") != null) {
            if (edr.getParameterValue("FreeResource Code").equalsIgnoreCase("C_Internet_Pack")) {
              simpleOrderRequest.setProductId(483L);
              Parameter param = new Parameter();
              param.setKey("NOTIFICATION_TYPE");
              param.setValue(edr.getnotificationType());
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("SUBSCRIBERPRIMARYID");
              param.setValue("1");
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("ACCOUNTCODE");
              param.setValue(edr.getParameterValue("AccountCode"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("REGISTERCUSTKEY");
              param.setValue(edr.getParameterValue("RegisterCustKey"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_CODE");
              param.setValue(edr.getParameterValue("FreeResource Code"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EFFECTIVETIME");
              param.setValue(edr.getParameterValue("EffectiveTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EXPIRATIONTIME");
              param.setValue(edr.getParameterValue("ExpirationTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGID");
              param.setValue(edr.getParameterValue("OfferingID"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("PURCHASESEQ");
              param.setValue(edr.getParameterValue("PurchaseSeq"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGEXPIRYTIME");
              param.setValue(edr.getParameterValue("OfferingExpiryTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_INITIALVALUE");
              param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
              additional.getParameter().add(param);
              simpleOrderRequest.setAdditionalParameters(additional);
              try {
                OrderResponse response = port.transferProduct(simpleOrderRequest);
                System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
              } catch (Exception e) {
                System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 0");
              } 
              System.out.println(Calendar.getInstance().getTime());
            } 
            if (edr.getParameterValue("FreeResource Code").equalsIgnoreCase("C_Internet_Suscripcion")) {
              simpleOrderRequest.setProductId(483L);
              Parameter param = new Parameter();
              param.setKey("NOTIFICATION_TYPE");
              param.setValue(edr.getnotificationType());
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("SUBSCRIBERPRIMARYID");
              param.setValue("1");
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("ACCOUNTCODE");
              param.setValue(edr.getParameterValue("AccountCode"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("REGISTERCUSTKEY");
              param.setValue(edr.getParameterValue("RegisterCustKey"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_CODE");
              param.setValue(edr.getParameterValue("FreeResource Code"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EFFECTIVETIME");
              param.setValue(edr.getParameterValue("EffectiveTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EXPIRATIONTIME");
              param.setValue(edr.getParameterValue("ExpirationTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_INITIALVALUE");
              param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_INITIALVALUE");
              param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
              additional.getParameter().add(param);
              simpleOrderRequest.setAdditionalParameters(additional);
              try {
                OrderResponse response = port.transferProduct(simpleOrderRequest);
                System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
              } catch (Exception e) {
                System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 0");
              } 
              System.out.println(Calendar.getInstance().getTime());
            } 
            if (edr.getParameterValue("FreeResource Code").equalsIgnoreCase("C_Data_Include")) {
              simpleOrderRequest.setProductId(483L);
              Parameter param = new Parameter();
              param.setKey("NOTIFICATION_TYPE");
              param.setValue(edr.getnotificationType());
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("SUBSCRIBERPRIMARYID");
              param.setValue("1");
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("ACCOUNTCODE");
              param.setValue(edr.getParameterValue("AccountCode"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("REGISTERCUSTKEY");
              param.setValue(edr.getParameterValue("RegisterCustKey"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_ID");
              param.setValue(edr.getParameterValue("FreeResource_ID"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_CODE");
              param.setValue(edr.getParameterValue("FreeResource Code"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EFFECTIVETIME");
              param.setValue(edr.getParameterValue("EffectiveTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EXPIRATIONTIME");
              param.setValue(edr.getParameterValue("ExpirationTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGID");
              param.setValue(edr.getParameterValue("OfferingID"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("PURCHASESEQ");
              param.setValue(edr.getParameterValue("PurchaseSeq"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGEXPIRYTIME");
              param.setValue(edr.getParameterValue("OfferingExpiryTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_INITIALVALUE");
              param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
              additional.getParameter().add(param);
              simpleOrderRequest.setAdditionalParameters(additional);
              try {
                OrderResponse response = port.transferProduct(simpleOrderRequest);
                System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
              } catch (Exception e) {
                System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 0");
              } 
              System.out.println(Calendar.getInstance().getTime());
            } 
            if (edr.getParameterValue("FreeResource Code").equalsIgnoreCase("C_Data_Add")) {
              simpleOrderRequest.setProductId(483L);
              Parameter param = new Parameter();
              param.setKey("NOTIFICATION_TYPE");
              param.setValue(edr.getnotificationType());
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("SUBSCRIBERPRIMARYID");
              param.setValue("1");
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("ACCOUNTCODE");
              param.setValue(edr.getParameterValue("AccountCode"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("REGISTERCUSTKEY");
              param.setValue(edr.getParameterValue("RegisterCustKey"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_ID");
              param.setValue(edr.getParameterValue("FreeResource_ID"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_CODE");
              param.setValue(edr.getParameterValue("FreeResource Code"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EFFECTIVETIME");
              param.setValue(edr.getParameterValue("EffectiveTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("EXPIRATIONTIME");
              param.setValue(edr.getParameterValue("ExpirationTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGID");
              param.setValue(edr.getParameterValue("OfferingID"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("PURCHASESEQ");
              param.setValue(edr.getParameterValue("PurchaseSeq"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("OFFERINGEXPIRYTIME");
              param.setValue(edr.getParameterValue("OfferingExpiryTime"));
              additional.getParameter().add(param);
              param = new Parameter();
              param.setKey("FREERESOURCE_INITIALVALUE");
              param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
              additional.getParameter().add(param);
              simpleOrderRequest.setAdditionalParameters(additional);
              try {
                OrderResponse response = port.transferProduct(simpleOrderRequest);
                System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
              } catch (Exception e) {
                System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 0");
              } 
              System.out.println(Calendar.getInstance().getTime());
            } 
            if (edr.getParameterValue("FreeResource Code").equalsIgnoreCase("C_GPRS_RG10")) {
                simpleOrderRequest.setProductId(9005189L);
                Parameter param = new Parameter();
                param.setKey("EVENT_NAME");
                param.setValue(edr.getnotificationType());
                additional.getParameter().add(param);
                param = new Parameter();
                param.setKey("ACCOUNT_CODE");
                param.setValue(edr.getParameterValue("AccountCode"));
                additional.getParameter().add(param);
                param = new Parameter();
                param.setKey("FREE_RESOURCE_CODE");
                param.setValue(edr.getParameterValue("FreeResource Code"));
                additional.getParameter().add(param);
                simpleOrderRequest.setAdditionalParameters(additional);
                try {
                  OrderResponse response = port.activateProduct(simpleOrderRequest);
                  System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
                } catch (Exception e) {
                  System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 0");
                } 
                System.out.println(Calendar.getInstance().getTime());
            }
          }  
        if (edr.getnotificationType().equalsIgnoreCase("Low balance 20Percent")) {
          simpleOrderRequest.setProductId(791L);
          Parameter param = new Parameter();
          param.setKey("NOTIFICATION_TYPE");
          param.setValue(edr.getnotificationType());
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("SUBSCRIBERPRIMARYID");
          param.setValue("1");
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("ACCOUNTCODE");
          param.setValue(edr.getParameterValue("AccountCode"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("REGISTERCUSTKEY");
          param.setValue(edr.getParameterValue("RegisterCustKey"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_CODE");
          param.setValue(edr.getParameterValue("FreeResource Code"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EFFECTIVETIME");
          param.setValue(edr.getParameterValue("EffectiveTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("EXPIRATIONTIME");
          param.setValue(edr.getParameterValue("ExpirationTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGID");
          param.setValue(edr.getParameterValue("OfferingID"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("PURCHASESEQ");
          param.setValue(edr.getParameterValue("PurchaseSeq"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("OFFERINGEXPIRYTIME");
          param.setValue(edr.getParameterValue("OfferingExpiryTime"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("FREERESOURCE_INITIALVALUE");
          param.setValue(edr.getParameterValue("FreeResourceInitialValue"));
          additional.getParameter().add(param);
          simpleOrderRequest.setAdditionalParameters(additional);
          try {
            OrderResponse response = port.sellProduct(simpleOrderRequest);
            System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
          } catch (Exception e) {
            System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Low balance 20Percent");
          } 
          System.out.println(Calendar.getInstance().getTime());
        } 
        if (edr.getnotificationType().equalsIgnoreCase("Finish_FU_All")) {
          simpleOrderRequest.setProductId(791L);
          Parameter param = new Parameter();
          param.setKey("NOTIFICATION_TYPE");
          param.setValue(edr.getnotificationType());
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("ACCOUNTCODE");
          param.setValue(edr.getParameterValue("AccountCode"));
          additional.getParameter().add(param);
          param = new Parameter();
          param.setKey("REGISTERCUSTKEY");
          param.setValue(edr.getParameterValue("RegisterCustKey"));
          additional.getParameter().add(param);
          simpleOrderRequest.setAdditionalParameters(additional);
          try {
            OrderResponse response = port.purchaseProduct(simpleOrderRequest);
            System.out.println(String.valueOf(subscriber) + " CPE " + response.getCode() + " /  Response CPE " + response.getMessage());
          } catch (Exception e) {
            System.out.println(String.valueOf(e.getMessage()) + "\nEvent: Finish_FU_All");
          } 
          System.out.println(Calendar.getInstance().getTime());
        } 
      } 
    } catch (JMSException e) {
      this.log.log(Level.SEVERE, "Error occured while attempting queue read.");
      e.printStackTrace();
    } finally {
      if (this._consumer != null)
        try {
          this._consumer.close();
        } catch (JMSException e1) {
          this.log.log(Level.WARNING, "Consumer instance object was unable to close properly.");
          e1.printStackTrace();
        }  
      if (session != null)
        try {
          session.close();
        } catch (JMSException e) {
          this.log.log(Level.WARNING, "Session instance object was unable to close properly.");
          e.printStackTrace();
        }  
    } 
  }
  
  private boolean startupQueueConnection() {
    if (this._queueConn != null)
      try {
        this._queueConn.close();
        this._queueConn = null;
      } catch (JMSException e2) {
        this.log.log(Level.WARNING, "Queue connection could not be closed while performing cleanup.");
        e2.printStackTrace();
      }  
    InitialContext ctx = null;
    QueueConnectionFactory qcf = null;
    Hashtable<String, String> properties = new Hashtable<>();
    properties.put("java.naming.factory.initial", "weblogic.jndi.WLInitialContextFactory");
    properties.put("java.naming.provider.url", urlColas);
    try {
      ctx = new InitialContext(properties);
      qcf = (QueueConnectionFactory)ctx.lookup(connectionFactory);
      this._queue = (Queue)ctx.lookup(queueName);
      this._queueConn = (Connection)qcf.createQueueConnection();
      this._queueConn.start();
      this.log.log(Level.INFO, "Queue connection successful!");
      ctx.close();
      return true;
    } catch (NamingException e) {
      this.log.log(Level.SEVERE, "JNDI-related problems while trying to retrieve Queue/QueueConnectionFactory.");
      e.printStackTrace();
      return false;
    } catch (JMSException e) {
      this.log.log(Level.SEVERE, "Problems while trying to establish connection to queue.");
      e.printStackTrace();
      return false;
    } 
  }
  
  private boolean startupDestionationServerConnection() {
    return true;
  }
  
  public void writeToServer(String data) {
    try {
      if (this.clientSocket.isClosed() || this.clientSocket.isOutputShutdown()) {
        this.log.log(Level.WARNING, "Communication to server seems down, attempting to reconnect...");
        if (!startupDestionationServerConnection())
          this.log.log(Level.SEVERE, "Unable to reestablish communication to server."); 
      } 
      this.outToServer.writeBytes(String.valueOf(data) + '\n');
    } catch (IOException e) {
      this.log.log(Level.SEVERE, "Error while attempting write to server. Additional info: {0}", e.getMessage());
      e.printStackTrace();
    } 
  }
    
}
