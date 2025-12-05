/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

/**
 * Class ClientByGroupDTO
 * class that defines the ClientByGroupDTO model to manipulate the entity to the database
 * @author htc
 */
public class ClientByGroupDTO extends DTO{
   private String idgc;
   private String client;
   private String selected;

    public String getIdgc() {
        return idgc;
    }

    public void setIdgc(String idgc) {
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
}
