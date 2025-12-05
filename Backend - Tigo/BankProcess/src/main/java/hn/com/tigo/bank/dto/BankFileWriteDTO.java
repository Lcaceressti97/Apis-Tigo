package hn.com.tigo.bank.dto;

import java.util.*;

public class BankFileWriteDTO extends DTO {
    private String id; // Tipo DB: VARCHAR2
    private String bankFileId; // Tipo DB: VARCHAR2
    private Date created; // Tipo DB: DATE
    private long status; // Tipo DB: NUMBER
    private String base64; // Tipo DB: CLOB
    private long rowsComplete; // Tipo DB: NUMBER
    private String base64Bank;
    private String base64Final;
    private String fileNameBank;
    private String cycleId;
    private String fileNamePay;
    private String base64BankConso;
    private String base64IncluExclu;
    private String fileNameIncluExclu;
    private String uuidIncluExclu;
    HashMap<String, BankFileDetailDTO> detail;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBankFileId() {
        return bankFileId;
    }

    public void setBankFileId(String bankFileId) {
        this.bankFileId = bankFileId;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getBase64() {
        return base64;
    }

    public void setBase64(String base64) {
        this.base64 = base64;
    }

    public long getRowsComplete() {
        return rowsComplete;
    }

    public void setRowsComplete(long rowsComplete) {
        this.rowsComplete = rowsComplete;
    }

    public String getBase64Bank() {
        return base64Bank;
    }

    public void setBase64Bank(String base64Bank) {
        this.base64Bank = base64Bank;
    }

    public String getBase64Final() {
        return base64Final;
    }

    public void setBase64Final(String base64Final) {
        this.base64Final = base64Final;
    }

    public String getFileNameBank() {
        return fileNameBank;
    }

    public void setFileNameBank(String fileNameBank) {
        this.fileNameBank = fileNameBank;
    }

    public String getCycleId() {
        return cycleId;
    }

    public void setCycleId(String cycleId) {
        this.cycleId = cycleId;
    }

    public String getFileNamePay() {
        return fileNamePay;
    }

    public void setFileNamePay(String fileNamePay) {
        this.fileNamePay = fileNamePay;
    }

    public String getBase64BankConso() {
        return base64BankConso;
    }

    public void setBase64BankConso(String base64BankConso) {
        this.base64BankConso = base64BankConso;
    }

    public HashMap<String, BankFileDetailDTO> getDetail() {
        return detail;
    }

    public void setDetail(HashMap<String, BankFileDetailDTO> detail) {
        this.detail = detail;
    }

    public String getBase64IncluExclu() {
        return base64IncluExclu;
    }

    public void setBase64IncluExclu(String base64IncluExclu) {
        this.base64IncluExclu = base64IncluExclu;
    }

    public String getFileNameIncluExclu() {
        return fileNameIncluExclu;
    }

    public void setFileNameIncluExclu(String fileNameIncluExclu) {
        this.fileNameIncluExclu = fileNameIncluExclu;
    }

    public String getUuidIncluExclu() {
        return uuidIncluExclu;
    }

    public void setUuidIncluExclu(String uuidIncluExclu) {
        this.uuidIncluExclu = uuidIncluExclu;
    }

}
