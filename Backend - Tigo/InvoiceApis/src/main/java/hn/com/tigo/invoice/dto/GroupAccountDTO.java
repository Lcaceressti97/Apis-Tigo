/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

/**
 * Class GroupAccountDTO
 * class that defines the parameters of the GROUP_ACCOUNT table
 * @author htc
 */
public class GroupAccountDTO extends DTO{
    private String idgc; //DB: VARCHAR2    
    private String acctClient; //DB: VARCHAR2  
    private String groupClient; //DB: VARCHAR2  
    private String selected; //DB: VARCHAR2  

    public String getIdgc() {
        return idgc;
    }

    public void setIdgc(String idgc) {
        this.idgc = idgc;
    }

    public String getAcctClient() {
        return acctClient;
    }

    public void setAcctClient(String acctClient) {
        this.acctClient = acctClient;
    }

    public String getGroupClient() {
        return groupClient;
    }

    public void setGroupClient(String groupClient) {
        this.groupClient = groupClient;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }
}
