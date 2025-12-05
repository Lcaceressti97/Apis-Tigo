/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.debtcollection.dto;

/**
 *
 * @author htc
 */
public class ModelRequest extends DTO{
    private String transactionId;
    private String programName;
    private String keyIn;
    private String usuari;
    private String trama;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getKeyIn() {
        return keyIn;
    }

    public void setKeyIn(String keyIn) {
        this.keyIn = keyIn;
    }

    public String getUsuari() {
        return usuari;
    }

    public void setUsuari(String usuari) {
        this.usuari = usuari;
    }

    public String getTrama() {
        return trama;
    }

    public void setTrama(String trama) {
        this.trama = trama;
    }
  
}
