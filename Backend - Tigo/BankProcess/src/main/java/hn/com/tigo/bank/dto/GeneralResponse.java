/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.dto;

import hn.com.tigo.bank.model.DeleteListModel;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Leovijil
 */
public class GeneralResponse {
    private String code;
    private String description;
    private String uuid;
    private List<BankFileWriteDTO> response;
    private List<BankIncluAndExcluDTO> responseInclu;
    private List<BankExcluAutoPayDTO> responseExcluAutoPay;
    private DeleteAccountDTO responseDelete;
    private DeleteListModel responseDeleteAll;
    private List<PendingFtpFileDTO>responseStatusFile;
    private List<BankPayTempDTO> responsePay;
    private List<LogIncluProcessDTO> responseLogInclu;

    public List<BankExcluAutoPayDTO> getResponseExcluAutoPay() {
        return responseExcluAutoPay;
    }

    public void setResponseExcluAutoPay(List<BankExcluAutoPayDTO> responseExcluAutoPay) {
        this.responseExcluAutoPay = responseExcluAutoPay;
    }
    
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<BankFileWriteDTO> getResponse() {
        return response;
    }

    public void setResponse(List<BankFileWriteDTO> response) {
        this.response = response;
    }

    public List<BankIncluAndExcluDTO> getResponseInclu() {
        return responseInclu;
    }

    public void setResponseInclu(List<BankIncluAndExcluDTO> responseInclu) {
        this.responseInclu = responseInclu;
    }

    public DeleteAccountDTO getResponseDelete() {
        return responseDelete;
    }

    public void setResponseDelete(DeleteAccountDTO responseDelete) {
        this.responseDelete = responseDelete;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public DeleteListModel getResponseDeleteAll() {
        return responseDeleteAll;
    }

    public void setResponseDeleteAll(DeleteListModel responseDeleteAll) {
        this.responseDeleteAll = responseDeleteAll;
    }

    public List<PendingFtpFileDTO> getResponseStatusFile() {
        return responseStatusFile;
    }

    public void setResponseStatusFile(List<PendingFtpFileDTO> responseStatusFile) {
        this.responseStatusFile = responseStatusFile;
    }

    public List<BankPayTempDTO> getResponsePay() {
        return responsePay;
    }

    public void setResponsePay(List<BankPayTempDTO> responsePay) {
        this.responsePay = responsePay;
    }

    public List<LogIncluProcessDTO> getResponseLogInclu() {
        return responseLogInclu;
    }

    public void setResponseLogInclu(List<LogIncluProcessDTO> responseLogInclu) {
        this.responseLogInclu = responseLogInclu;
    }
    
    
}
