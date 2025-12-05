/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.services;

import com.google.gson.Gson;
import hn.com.tigo.invoice.dto.AttributeValuePair;
import hn.com.tigo.invoice.dto.DetailsEvents;
import hn.com.tigo.invoice.dto.GeneralResponse;
import hn.com.tigo.invoice.dto.NotifyMessageDTO;
import hn.com.tigo.invoice.impl.NotifyEventsImpl;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Properties;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import javax.jms.TopicConnection;
import javax.jms.TopicConnectionFactory;
import javax.jms.TopicPublisher;
import javax.jms.TopicSession;
import javax.jms.TopicSubscriber;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * REST Web Service
 *
 * @author Leovijil
 */
@Path("NotifyQueue")
public class NotifyEventResource {

    @Context
    private UriInfo context;

    private final NotifyEventsImpl impl = new NotifyEventsImpl();

    /**
     * The Constant PATH.
     */
    private static final String PATH = "./properties/configEvents/configEvent.json";

    private static final Logger LOGGER = LoggerFactory.getLogger(NotifyEventResource.class);

    private TopicConnectionFactory targetCF;

    private Topic targetTopic;

    /**
     * Creates a new instance of NotifyEventResource
     */
    public NotifyEventResource() {

    }

    /**
     * Retrieves representation of an instance of
     * hn.com.tigo.invoice.core.NotifyEventResource
     *
     * @return an instance of java.lang.String
     */
    @POST
    @Path("/dist")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public GeneralResponse postJson2(final NotifyMessageDTO request) {
        GeneralResponse response = new GeneralResponse();
        try {
            HashMap<String, DetailsEvents> config = impl.openFileConfigurationSocket(PATH);
            DetailsEvents event = config.get(request.getEventType());
            if (event == null) {
                response.setCode("-1");
                response.setDescription("No se encontro configuracion del evento.");
                response.setQueueDQ(request.getEventType());
                return response;
            } else {
                if (request.getAdditionalsParams().isEmpty()) {
                    response.setCode("-1");
                    response.setDescription("No contiene el arreglo de atributos.");
                    response.setQueueDQ(event.getQueueDQ());
                    return response;
                } else {
                    for (AttributeValuePair add : request.getAdditionalsParams()) {
                        if ("EVENT".equalsIgnoreCase(add.getAttribute())) {
                            if (add.getValue() == null) {
                                response.setCode("-1");
                                response.setDescription("El value event es nulo.");
                                response.setQueueDQ(event.getQueueDQ());
                            }
                            sendMessage2(event, request);
                            break;
                        }
                    }
                }
            }
            response.setCode("0");
            response.setDescription("SUCESS");
            response.setQueueDQ(event.getQueueDQ());
            LOGGER.info("Sucess write Queue");
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage());
            response.setCode("-1");
            response.setDescription(ex.getMessage());
        }
        return response;
    }

    /**
     * POST method for call to service OCEP
     *
     * @param request
     * @return
     */
    @POST
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public GeneralResponse postJson(final NotifyMessageDTO request) {
        GeneralResponse response = new GeneralResponse();
        try {
            HashMap<String, DetailsEvents> config = impl.openFileConfigurationSocket(PATH);
            DetailsEvents event = config.get(request.getEventType());
            if (event == null) {
                response.setCode("-1");
                response.setDescription("No se encontro configuracion del evento.");
                response.setQueueDQ(request.getEventType());
                return response;
            } else {
                if (request.getAdditionalsParams().isEmpty()) {
                    response.setCode("-1");
                    response.setDescription("No contiene el arreglo de atributos.");
                    response.setQueueDQ(event.getQueueDQ());
                    return response;
                } else {
                    for (AttributeValuePair add : request.getAdditionalsParams()) {
                        if ("EVENT".equalsIgnoreCase(add.getAttribute())) {
                            if (add.getValue() == null) {
                                response.setCode("-1");
                                response.setDescription("El value event es nulo.");
                                response.setQueueDQ(event.getQueueDQ());
                            }
                            sendMessage(event, add.getValue());
                            break;
                        }
                    }
                }
            }
            response.setCode("0");
            response.setDescription("SUCESS");
            response.setQueueDQ(event.getQueueDQ());
            LOGGER.info("Sucess write Queue");
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage());
            response.setCode("-1");
            response.setDescription(ex.getMessage());
        }
        return response;
    }

    public void sendMessage(final DetailsEvents event, final String request) throws JMSException {
        TopicConnection topicConnection = null;
        TopicSession session = null;
        try {
            Properties properties = new Properties();
            InitialContext ctx = null;
            properties.put(javax.naming.Context.INITIAL_CONTEXT_FACTORY, "weblogic.jndi.WLInitialContextFactory");
            properties.put(javax.naming.Context.PROVIDER_URL, "t3://" + event.getIp() + ":" + event.getPort());
            ctx = new InitialContext(properties);
            if (targetCF == null) {
                targetCF = (TopicConnectionFactory) ctx.lookup(event.getConnectionFactory());
            }

            if (targetTopic == null) {
                targetTopic = (Topic) ctx.lookup(event.getQueueDQ());
            }
            topicConnection = targetCF.createTopicConnection();
            topicConnection.setClientID(event.getClientId());
            session = topicConnection.createTopicSession(false, Session.AUTO_ACKNOWLEDGE);
            TopicSubscriber subscriber;

            subscriber = session.createDurableSubscriber(targetTopic, event.getSubs(), "", false);
            TopicPublisher topicPublisher = session.createPublisher(targetTopic);
            TextMessage message = session.createTextMessage();
            message.setText(request);
            topicPublisher.publish(message);
            topicPublisher.close();

            ////////////////////////////////////////
        } catch (NullPointerException ex) {
            LOGGER.error("No se encontro evento o configuracion para enviar el mensaje.");
            throw new NullPointerException("No se encontro evento o configuracion para enviar el mensaje.");
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage());
        } finally {
            try {
                if (topicConnection != null) {
                    topicConnection.close();
                }
                if (session != null) {
                    session.close();
                }
            } catch (JMSException ignored) {

            }
            if (session != null) {
                session.close();
            }
        }
    }
    
    public void sendMessage2(final DetailsEvents event, final NotifyMessageDTO request) throws JMSException, NamingException {
        Gson json = new Gson();
        InitialContext ctx = null;
        QueueConnectionFactory qcf = null;
        Hashtable<String, String> properties = new Hashtable<>();
        properties.put("java.naming.factory.initial", "weblogic.jndi.WLInitialContextFactory");
        properties.put("java.naming.provider.url", "t3://" + event.getIp() + ":" + event.getPort());
        QueueConnection _queueConnr = null;
        try {
            ctx = new InitialContext(properties);
            qcf = (QueueConnectionFactory) ctx.lookup(event.getConnectionFactory());
            Queue _queuer = (Queue) ctx.lookup(event.getQueueDQ());
            _queueConnr = qcf.createQueueConnection();
            _queueConnr.start();
            ctx.close();
            Session session = null;
            session = _queueConnr.createSession(false, 1);
            MessageProducer producer = session.createProducer((Destination) _queuer);
            TextMessage msg = session.createTextMessage();
            msg.setText(json.toJson(request));
            producer.send((Message) msg);
            producer.close();
            session.close();
        } catch (NamingException e) {
            LOGGER.error(e.getMessage());
        } catch (JMSException e) {
            LOGGER.error(e.getMessage());
        } finally {
            if (_queueConnr != null) {
                _queueConnr.close();
            }
        }
    }

}
