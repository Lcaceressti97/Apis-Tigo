/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ussd.api.dto;

import java.util.Date;

/**
 * Class LogActivationUssdDTO: class that defines the parameters of the
 * LogActivationUssdDTO table.
 *
 * @author Laurent G. Caceres
 * @since 24/04/2023
 */
public class LogActivationUssdDTO extends DTO{

    /**
     * Attribute that determine id.
     */
    private long id; // Tipo DB: NUMBER

    /**
     * Attribute that determine user.
     */
    private String user; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine productId.
     */
    private String productId; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine service.
     */
    private String service; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine request.
     */
    private String request; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine response.
     */
    private String response; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine subscriber.
     */
    private String subscriber; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine numberPhone.
     */
    private String numberPhone; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine balancePrevius.
     */
    private String balancePrevius; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine balanceNew.
     */
    private String balanceNew; // Tipo DB: NVARCHAR2

    /**
     * Attribute that determine status.
     */
    private String status; // Tipo DB: NVARCHAR2
    

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getNumberPhone() {
        return numberPhone;
    }

    public void setNumberPhone(String numberPhone) {
        this.numberPhone = numberPhone;
    }

    public String getBalancePrevius() {
        return balancePrevius;
    }

    public void setBalancePrevius(String balancePrevius) {
        this.balancePrevius = balancePrevius;
    }

    public String getBalanceNew() {
        return balanceNew;
    }

    public void setBalanceNew(String balanceNew) {
        this.balanceNew = balanceNew;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
