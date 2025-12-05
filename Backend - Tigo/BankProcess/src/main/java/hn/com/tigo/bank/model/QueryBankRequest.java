/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.model;

import java.util.Date;

/**
 *
 * @author Leovijil
 */
public class QueryBankRequest {
    private String uuid;
    private long idBank;
    private long status;
    private String initDate;
    private String endDate;
    private long detailFiles;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public long getIdBank() {
        return idBank;
    }

    public void setIdBank(long idBank) {
        this.idBank = idBank;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getInitDate() {
        return initDate;
    }

    public void setInitDate(String initDate) {
        this.initDate = initDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public long getDetailFiles() {
        return detailFiles;
    }

    public void setDetailFiles(long detailFiles) {
        this.detailFiles = detailFiles;
    }

}
