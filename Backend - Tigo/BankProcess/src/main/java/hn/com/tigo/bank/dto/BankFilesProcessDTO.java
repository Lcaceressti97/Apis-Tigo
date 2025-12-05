/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.dto;

import java.util.Date;
import java.util.List;

/**
 *
 * @author Leovijil
 */
public class BankFilesProcessDTO extends DTO {
    private String id;
    private long bankId;
    private String billingCycleId;
    private Date dateTime;
    private String sequence;
    private Date created;
    private String fileName;
    private long rowsfile;
    private Double amount;
    private long status;
    private List<BankFileDetailDTO> bankFileDetail;
    private long statusProcess;
    private String uuidProcessFile;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getBankId() {
        return bankId;
    }

    public void setBankId(long bankId) {
        this.bankId = bankId;
    }

    public String getBillingCycleId() {
        return billingCycleId;
    }

    public void setBillingCycleId(String billingCycleId) {
        this.billingCycleId = billingCycleId;
    }

    public Date getDateTime() {
        return dateTime;
    }

    public void setDateTime(Date dateTime) {
        this.dateTime = dateTime;
    }

    public String getSequence() {
        return sequence;
    }

    public void setSequence(String sequence) {
        this.sequence = sequence;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public long getRowsfile() {
        return rowsfile;
    }

    public void setRowsfile(long rowsfile) {
        this.rowsfile = rowsfile;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public List<BankFileDetailDTO> getBankFileDetail() {
        return bankFileDetail;
    }

    public void setBankFileDetail(List<BankFileDetailDTO> bankFileDetail) {
        this.bankFileDetail = bankFileDetail;
    }

    public long getStatusProcess() {
        return statusProcess;
    }

    public void setStatusProcess(long statusProcess) {
        this.statusProcess = statusProcess;
    }

    public String getUuidProcessFile() {
        return uuidProcessFile;
    }

    public void setUuidProcessFile(String uuidProcessFile) {
        this.uuidProcessFile = uuidProcessFile;
    }

    
}
