/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.api.agent.NewRelic;
import com.newrelic.api.agent.Trace;
import hn.com.tigo.ocep.utils.OcepUtils;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.dto.AttributeValuePair;
import hn.com.tigo.ocep.dto.DetailsEvents;
import hn.com.tigo.ocep.dto.GeneralResponse;
import hn.com.tigo.ocep.dto.NotifyMessageDTO;
import hn.com.tigo.ocep.impl.NotifyEventsImpl;
import hn.com.tigo.ocep.manager.OcepManager;
import hn.com.tigo.ocep.utils.NotifyMdwConstants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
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
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.xml.transform.TransformerConfigurationException;
import org.apache.commons.lang.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * REST Web Service
 *
 * @author Leovijil
 */
@Path("NotifyQueue")
public class NotifyEventMdwApis {

    @Context
    private UriInfo context;

    private final NotifyEventsImpl impl = new NotifyEventsImpl();

    /**
     * The Constant PATH.
     */
    private static final String PATH = "./properties/configEvents/configEventFwd.json";

    private static final Logger LOGGER = LoggerFactory.getLogger(NotifyEventMdwApis.class);

    //private QueueConnectionFactory targetCF;
    private TopicConnectionFactory targetCF;

    private Topic targetTopic;

    /**
     * Creates a new instance of NotifyEventMdwApis
     */
    public NotifyEventMdwApis() {
    }

    /**
     * POST method for call to service OCEP
     *
     * @param state
     * @return
     * @throws hn.com.tigo.josm.persistence.exception.PersistenceException
     */
    
    @POST
    @Path("/activateAgents/{state}")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Trace(dispatcher = true)
    public Response activateAgents(@PathParam("state") String state) throws PersistenceException {
        GeneralResponse response = new GeneralResponse();
        OcepManager manager = null;
        OcepUtils utils;
        try {
            int r=100;
            ServiceSessionEJBLocal<OcepManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (OcepManager) serviceSession.getSessionDataSource(OcepManager.class, "OCEP");
            HashMap<String, DetailsEvents> config = impl.openFileConfigurationSocket(PATH);
            
            r=manager.changeStateAllAgents(state);
            switch (r) {
                case 0:
                    response.setCode(NotifyMdwConstants.CODE_ERROR);
                    response.setDescription(NotifyMdwConstants.ERROR_UPDATE);
                    break;
                case 6:
                    response.setCode(NotifyMdwConstants.CODE_EXITO);
                    response.setDescription(NotifyMdwConstants.MESSAGE_SUCESS);
                    break;
                default:   
                    response.setCode(NotifyMdwConstants.CODE_ERROR);
                    response.setDescription(NotifyMdwConstants.STATE_NO_VALID);
                    break;
            }
            return Response.ok(response).cacheControl(new CacheControl()).build();
        } catch (PersistenceException e) {
            LOGGER.error(e.getMessage());
            response.setCode(NotifyMdwConstants.CODE_ERROR);
            response.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).entity(response).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(NotifyMdwConstants.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
    
    @POST
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Trace(dispatcher = true)
    public GeneralResponse postJson(final NotifyMessageDTO request) throws PersistenceException {
        GeneralResponse response = new GeneralResponse();
        //OcepManager manager = null;
        OcepUtils utils;
        DetailsEvents event;
        try {
            HashMap<String, DetailsEvents> config = impl.openFileConfigurationSocket(PATH);
            event = config.get(request.getEventType());
            utils = new OcepUtils();
            //if (event != null) {
                //if(event.getLogsAdd() == 1){
                    //ServiceSessionEJBLocal<OcepManager> serviceSession = ServiceSessionEJB.getInstance();
                    //manager = (OcepManager) serviceSession.getSessionDataSource(OcepManager.class, "OCEP");
                //}
            //}
            if (event == null) {
                response.setCode(NotifyMdwConstants.CODE_ERROR);
                response.setDescription(NotifyMdwConstants.EVENT_NOT_FOUND);
                response.setQueueDQ(request.getEventType());
                return response;
            } else {
                if (request.getAdditionalsParams().isEmpty()) {
                    response.setCode(NotifyMdwConstants.CODE_ERROR);
                    response.setDescription(NotifyMdwConstants.NOT_CONTAIN_ATTRIBUTES);
                    response.setQueueDQ(event.getQueueDQ());
                    return response;
                } else {
                    for (AttributeValuePair add : request.getAdditionalsParams()) {
                        if ("NOTIFY".equalsIgnoreCase(add.getAttribute())) {
                            if (add.getValue() == null) {
                                response.setCode(NotifyMdwConstants.CODE_ERROR);
                                response.setDescription(NotifyMdwConstants.VALUE_IS_NULL);
                                response.setQueueDQ(event.getQueueDQ());
                            }
                            Gson gson = new GsonBuilder().disableHtmlEscaping().create();
                            String jsonStringRequest = gson.toJson(request);
                            //try {
                                //if(event.getLogsAdd() == 1){
                                    //manager.insertLogProcessEvent(utils.contructLogProcessEvent(request.getTransactionId(), event.getRequestAdd() == 1?jsonStringRequest:null, "Operation Success", "P", "Added to queue successfully", request.getEventType(), InetAddress.getLocalHost().getHostAddress()));
                                //}
                            //} catch (PersistenceException e) {
                                //LOGGER.error(e.getMessage());
                            //}
                            sendMessage(event, request);
                            break;
                        }
                    }
                }
            }
            response.setCode(NotifyMdwConstants.CODE_EXITO);
            response.setDescription(NotifyMdwConstants.MESSAGE_SUCESS);
            response.setQueueDQ(event.getQueueDQ());
            LOGGER.info(NotifyMdwConstants.SUCCESS_WRITE_QUEUE + " " + event.getQueueDQ());
        } catch (JMSException | NamingException | TransformerConfigurationException ex) {
            LOGGER.error(ex.getMessage());
            response.setCode(NotifyMdwConstants.CODE_ERROR);
            response.setDescription(ex.getMessage());
        } finally {
            NewRelicImpl.addNewRelic("NotifyQueue", request, response);
            //if (manager != null) {
                //try {
                    //manager.close();
                //} catch (PersistenceException e) {
                    //LOGGER.error(NotifyMdwConstants.MESSAGE_CLOSE_DB);
                //}
            //}
        }
        return response;
    }
    
    public void sendMessage(final DetailsEvents event, final NotifyMessageDTO request) throws JMSException, NamingException {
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

    public void sendMessage2(final DetailsEvents event, final NotifyMessageDTO request) throws JMSException {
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

            subscriber = session.createDurableSubscriber(targetTopic, event.getSubs());
            TopicPublisher topicPublisher = session.createPublisher(targetTopic);
            TextMessage message = session.createTextMessage();
            Gson gson = new GsonBuilder().disableHtmlEscaping().create();
            String jsonString = gson.toJson(request);
            message.setText(jsonString);
            topicPublisher.publish(message);
            topicPublisher.close();
        } catch (NullPointerException ex) {
            LOGGER.error(NotifyMdwConstants.THE_EVENT_WAS_NOT_FOUND);
            throw new NullPointerException(NotifyMdwConstants.THE_EVENT_WAS_NOT_FOUND);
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
        }
    }

    private String removeQuotesAndUnescape(String uncleanJson) {
        String noQuotes = uncleanJson.replaceAll("^\"|\"$", "");
        return StringEscapeUtils.unescapeJava(noQuotes);
    }
}
