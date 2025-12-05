package hn.com.tigo.invoice.dto;

import com.google.gson.annotations.SerializedName;
import hn.com.tigo.core.invoice.model.DetailInvoiceResponseModel;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponse {

    private String code;
    private String description;
    
    @SerializedName("response")
 
    private List<ListenerProcessFileDTO> ListenerProcessFile;
    
    private List<ListenerDistFileParamDTO> ListenerDistFilePreFactura;
    
    private String responseNote;
    private String cuenta;
    private String xml;
    private List<String> sftpFiles;
    private String idTrx;
    private String primaryIdentity;
    
    private String automaticProcess;
    
    private String[] emailsResumen;
    
    ////////////////////////ECOFACTURA
    
    private DetailInvoiceResponseModel responseQueryDetailnvoice;

    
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

    public List<ListenerProcessFileDTO> getListenerProcessFile() {
        return ListenerProcessFile;
    }

    public void setListenerProcessFile(List<ListenerProcessFileDTO> ListenerProcessFile) {
        this.ListenerProcessFile = ListenerProcessFile;
    }

   
    public List<ListenerDistFileParamDTO> getListenerDistFilePreFactura() {
        return ListenerDistFilePreFactura;
    }

    public void setListenerDistFilePreFactura(List<ListenerDistFileParamDTO> ListenerDistFilePreFactura) {
        this.ListenerDistFilePreFactura = ListenerDistFilePreFactura;
    }

   
    public DetailInvoiceResponseModel getResponseQueryDetailnvoice() {
        return responseQueryDetailnvoice;
    }

    public void setResponseQueryDetailnvoice(DetailInvoiceResponseModel responseQueryDetailnvoice) {
        this.responseQueryDetailnvoice = responseQueryDetailnvoice;
    }

    public String getResponseNote() {
        return responseNote;
    }

    public void setResponseNote(String responseNote) {
        this.responseNote = responseNote;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
    
    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

    public List<String> getSftpFiles() {
        return sftpFiles;
    }
    
    public void setSftpFiles(List<String> sftpFiles) {
        this.sftpFiles = sftpFiles;
    }

    public String getIdTrx() {
        return idTrx;
    }

    public void setIdTrx(String idTrx) {
        this.idTrx = idTrx;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    public String getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(String automaticProcess) {
        this.automaticProcess = automaticProcess;
    }
    public String[] getEmailsResumen() {
        return emailsResumen;
    }

    public void setEmailsResumen(String[] emailsResumen) {
        this.emailsResumen = emailsResumen;
    }
}
