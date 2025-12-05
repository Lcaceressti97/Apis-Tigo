/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep.dto;

/**
 *
 * @author Leovijil
 */
public class DetailsEvents {
    private String eventType;
    private String connectionFactory;
    private String ip;
    private String queueDQ;
    private String port;
    private String clientId;
    private String subs;
    private long requestAdd;
    private long logsAdd;
    
     public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getConnectionFactory() {
        return connectionFactory;
    }

    public void setConnectionFactory(String connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getQueueDQ() {
        return queueDQ;
    }

    public void setQueueDQ(String queueDQ) {
        this.queueDQ = queueDQ;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getSubs() {
        return subs;
    }

    public void setSubs(String subs) {
        this.subs = subs;
    }

    public long getRequestAdd() {
        return requestAdd;
    }

    public void setRequestAdd(long requestAdd) {
        this.requestAdd = requestAdd;
    }

    public long getLogsAdd() {
        return logsAdd;
    }

    public void setLogsAdd(long logsAdd) {
        this.logsAdd = logsAdd;
    }
    
    
}
