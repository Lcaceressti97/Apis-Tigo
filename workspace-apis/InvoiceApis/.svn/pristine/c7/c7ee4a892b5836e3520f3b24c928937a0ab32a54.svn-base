/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Kerim Fortin
 */
public class RequestHistoryPrint {
    @ApiModelProperty(value = "Attribute that determine the type", dataType = "Integer", allowableValues = "Integer values available", example = "1", required = true)
    /** Attribute that determine typeProcess. */
    private long typeProcess; // Tipo DB: NUMBER
  
    @ApiModelProperty(value = "Attribute that determine the idProcess", dataType = "Integer", allowableValues = "Integer values available", example = "1240", required = true)
    /** Attribute that determine idProcess. */
    private long idProcess; // Tipo DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine the billType", dataType = "Integer", allowableValues = "Integer values available", example = "1", required = true)
    /** Attribute that determine billType. */
    private long billType;// Tipo DB: NUMBER 
    
    private String group;
    
    private String client;
    
    private boolean reprocess;

    public long getTypeProcess() {
        return typeProcess;
    }

    public void setTypeProcess(long typeProcess) {
        this.typeProcess = typeProcess;
    }

    public long getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(long idProcess) {
        this.idProcess = idProcess;
    }

    public long getBillType() {
        return billType;
    }

    public void setBillType(long billType) {
        this.billType = billType;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public boolean isReprocess() {
        return reprocess;
    }

    public void setReprocess(boolean reprocess) {
        this.reprocess = reprocess;
    }
}
