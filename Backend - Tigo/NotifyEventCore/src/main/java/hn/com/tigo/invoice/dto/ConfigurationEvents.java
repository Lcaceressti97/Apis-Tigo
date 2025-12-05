/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import java.util.List;

/**
 *
 * @author Leovijil
 */
public class ConfigurationEvents {
    private List<DetailsEvents> events;
    
    public List<DetailsEvents> getEvents() {
        return events;
    }

    public void setEvents(List<DetailsEvents> events) {
        this.events = events;
    }
}
