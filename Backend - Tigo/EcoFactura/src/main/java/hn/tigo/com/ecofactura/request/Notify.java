/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.request;

import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class Notify {

    private String billingAccount;
    private String serviceAccount;
    private String loginName;
    private String date;
    private String type;
    private String notifyType;
    private String location;
    private String subLocation;
    private String allClient;
    private List<Emails> email;

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }

    public String getServiceAccount() {
        return serviceAccount;
    }

    public void setServiceAccount(String serviceAccount) {
        this.serviceAccount = serviceAccount;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNotifyType() {
        return notifyType;
    }

    public void setNotifyType(String notifyType) {
        this.notifyType = notifyType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSubLocation() {
        return subLocation;
    }

    public void setSubLocation(String subLocation) {
        this.subLocation = subLocation;
    }

    public String getAllClient() {
        return allClient;
    }

    public void setAllClient(String allClient) {
        this.allClient = allClient;
    }

    public List<Emails> getEmail() {
        return email;
    }

    public void setEmail(List<Emails> email) {
        this.email = email;
    }

}
