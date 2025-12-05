/**
 * HpdThread.java
 * HpdThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.ocep;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;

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
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.json.JSONObject;
import org.json.XML;
import org.w3c.dom.Document;
import hn.com.tigo.core.cache.ObjectFactoryCache;
import hn.com.tigo.ocep.utils.OcepConstants;
import java.util.Hashtable;
import javax.jms.Message;
import javax.jms.MessageProducer;
import javax.jms.QueueConnection;

import org.json.JSONException;

/**
 * RecyclerThread.
 *
 *
 * @author Kerim Fortin
 * @version 1.0.0
 * @since 20/12/2021
 */
public class RecyclerThread extends Thread {

    private int thread;
    private String queueRQ="";
    private String queueCf="";
    private String queue="";
    // =================================
    Queue _queue;

    Connection _queueConn;

    MessageConsumer _consumer;
    

    /**
     * Instantiates a new AccountCBSThread.
     */
    @SuppressWarnings("unchecked")
    public RecyclerThread(final int thread,final String queueCf,final String queue,final String queueRQ) {
        try {
            this.thread = thread;
            this.queueCf=queueCf;
            this.queue=queue;
            this.queueRQ=queueRQ;
            startupQueueConnection();
        } catch (Exception e) {
            System.out.println("Unable to initialize : " + e.getMessage());
        }
    }

    private boolean startupQueueConnection() {
        if (this._queueConn != null) {
            try {
                this._queueConn.close();
                this._queueConn = null;
            } catch (JMSException e2) {
                System.out.println("Queue connection could not be closed while performing cleanup.");
                e2.printStackTrace();
            }
        }
        InitialContext ctx = null;
        QueueConnectionFactory qcf = null;
        Hashtable<String, String> properties = new Hashtable<>();
        properties.put("java.naming.factory.initial", "weblogic.jndi.WLInitialContextFactory");
        properties.put("java.naming.provider.url", OcepConstants.T3_SERVER_TOPIC_PROD);
        try {
            ctx = new InitialContext(properties);
            qcf = (QueueConnectionFactory) ctx.lookup(this.queueCf);
            this._queue = (Queue) ctx.lookup(this.queueRQ);
            this._queueConn = (Connection) qcf.createQueueConnection();
            this._queueConn.start();
            ctx.close();
            return true;
        } catch (NamingException e) {
            System.out.println("JNDI-related problems while trying to retrieve Queue/QueueConnectionFactory.");
            return false;
        } catch (JMSException e) {
            System.out.println("Problems while trying to establish connection to queue.");
            return false;
        }
    }

    @Override
    public void run() {
        Session session = null;
        try {
            session = this._queueConn.createSession(false, 1);
            this._consumer = session.createConsumer((Destination) this._queue);
        } catch (JMSException e) {
            System.out.println("Error ocurred while attempting creation of queue session.");
            e.printStackTrace();
            return;
        }
        try {
            while (true) {
                try {
                    // MENSAJE DE RQ
                    String mensaje = null;
                    TextMessage message = (TextMessage) this._consumer.receive();
                    mensaje = message.getText();
                    if (mensaje != null || !"".equals(mensaje)) {
                        sendMessage(mensaje, this.queueCf, this.queue);
                    }
                } catch (Exception error) {
                    System.out.println(error.getMessage());
                    error.printStackTrace();
                }
            }
        } finally {
            if (this._consumer != null) {
                try {
                    this._consumer.close();
                } catch (JMSException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    protected JSONObject getJsonResponse(final String response) throws JSONException {

        JSONObject xmlJSONObj = null;

        try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
                response.getBytes(StandardCharsets.UTF_8))) {
            final SOAPMessage message = ObjectFactoryCache.getInstance().getMessageFactory().createMessage(null,
                    byteArrayInputStream);
            final Document responseDoc = message.getSOAPBody().extractContentAsDocument();
            xmlJSONObj = XML.toJSONObject(toString(responseDoc));
        } catch (IOException | SOAPException e) {
            System.out.println(e.getMessage());
        }

        return xmlJSONObj;
    }

    private String toString(final Document doc) {

        String output = null;

        try {
            final StringWriter writer = new StringWriter();
            final Transformer transformer = ObjectFactoryCache.getInstance().getTransformerFactory().newTransformer();
            transformer.transform(new DOMSource(doc), new StreamResult(writer));
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.setOutputProperty(OutputKeys.METHOD, "xml");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            output = writer.getBuffer().toString();
        } catch (TransformerException e) {
            System.out.println(e.getMessage());
        }

        return output;
    }
    
    public void sendMessage(final String messageRq,final String queueCf,final String queue) throws JMSException, NamingException {
        InitialContext ctx = null;
        QueueConnectionFactory qcf = null;
        Hashtable<String, String> properties = new Hashtable<>();
        properties.put("java.naming.factory.initial", "weblogic.jndi.WLInitialContextFactory");
        properties.put("java.naming.provider.url", OcepConstants.T3_SERVER_TOPIC_PROD);
        QueueConnection _queueConnr = null;
        try {
            ctx = new InitialContext(properties);
            qcf = (QueueConnectionFactory) ctx.lookup(queueCf);
            Queue _queuer = (Queue) ctx.lookup(queue);
            _queueConnr = qcf.createQueueConnection();
            _queueConnr.start();
            ctx.close();
            Session session = null;
            session = _queueConnr.createSession(false, 1);
            MessageProducer producer = session.createProducer((Destination) _queuer);
            TextMessage msg = session.createTextMessage();
            msg.setText(messageRq);
            producer.send((Message) msg);
            producer.close();
            session.close();
        } catch (NamingException e) {
            System.out.println(e.getMessage());
        } catch (JMSException e) {
            System.out.println(e.getMessage());
        } finally {
            if (_queueConnr != null) {
                _queueConnr.close();
            }
        }
    }
}
