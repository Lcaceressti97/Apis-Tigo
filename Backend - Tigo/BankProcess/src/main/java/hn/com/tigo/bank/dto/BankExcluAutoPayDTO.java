package hn.com.tigo.bank.dto;

import java.util.Date;

/**
 *
 * @author Maria Fernanda
 */
public class BankExcluAutoPayDTO extends DTO{
    
    private String uuid;
    private String idBankProcess;
    private Date createdDate;
    private String trama;
    private int type;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getIdBankProcess() {
        return idBankProcess;
    }

    public void setIdBankProcess(String idBankProcess) {
        this.idBankProcess = idBankProcess;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date create) {
        this.createdDate = create;
    }

    public String getTrama() {
        return trama;
    }

    public void setTrama(String trama) {
        this.trama = trama;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
    
}
