package hn.tigo.com.group.dto;

import hn.com.tigo.josm.persistence.core.Entity;

/**
 * Class AccountDto: 
 * class that defines the parameters of the AccountDto table.
 * @author Edwin Zambrano
 * 
 */
public class AccountDto implements Entity {

    public String id;
    public String idaccount;
    public String integrationid;
    public String client;
    public String name;
    public String cycle;
    public String phone;
    public String email;
    public String billmedium;
    private long selected;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdaccount() {
        return idaccount;
    }

    public void setIdaccount(String idaccount) {
        this.idaccount = idaccount;
    }

    public String getIntegrationid() {
        return integrationid;
    }

    public void setIntegrationid(String integrationid) {
        this.integrationid = integrationid;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBillmedium() {
        return billmedium;
    }

    public void setBillmedium(String billmedium) {
        this.billmedium = billmedium;
    }

    public long getSelected() {
        return selected;
    }

    public void setSelected(long selected) {
        this.selected = selected;
    }

}
