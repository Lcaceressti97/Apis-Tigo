package hn.tigo.com.group.dto;

import hn.com.tigo.josm.persistence.core.Entity;

 /**
 * Class ClientByGroupDTO: 
 * class that defines the parameters of the ClientByGroupDTO table.
 * @author htc
 * 
 */
public class ClientByGroupDTO implements Entity{
   private long idgc;
   private String client;
   private String selected;
   private String subscriber;

    public long getIdgc() {
        return idgc;
    }

    public void setIdgc(long idgc) {
        this.idgc = idgc;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }
    
}
