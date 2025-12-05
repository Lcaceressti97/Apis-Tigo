package hn.com.tigo.bank.dto;

import java.util.Date;

public class NotifyDADTO extends DTO {
    public String id;
    public Date created;
    public int status;
    public String bankFileId;
    public String typeNotify;
    public String path;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getBankFileId() {
        return bankFileId;
    }

    public void setBankFileId(String bankFileId) {
        this.bankFileId = bankFileId;
    }

    public String getTypeNotify() {
        return typeNotify;
    }

    public void setTypeNotify(String typeNotify) {
        this.typeNotify = typeNotify;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
    
}
