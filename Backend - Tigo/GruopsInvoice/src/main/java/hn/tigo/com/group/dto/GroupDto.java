/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.group.dto;

import hn.com.tigo.josm.persistence.core.Entity;

/**
 * Class GroupDto: 
 * class that defines the parameters of the GroupDto table.
 * @author Edwin Zambrano
 * 
 */
public class GroupDto implements Entity {

    public String idasset;
    public String idcustomer;
    private String status;
    private String billingAccount;

    public String getIdasset() {
        return idasset;
    }

    public void setIdasset(String idasset) {
        this.idasset = idasset;
    }

    public String getIdcustomer() {
        return idcustomer;
    }

    public void setIdcustomer(String idcustomer) {
        this.idcustomer = idcustomer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }
    
    

}
