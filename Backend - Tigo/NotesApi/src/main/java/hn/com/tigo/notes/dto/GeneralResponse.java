package hn.com.tigo.notes.dto;

import com.google.gson.annotations.SerializedName;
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
    private List<InvoiceList> response;
    @SerializedName("response")
    private List<NotasModel> responseNotes;
    private List<ListenerDistFileParamDTO> ListenerDistFilePreFactura;
    private String responseNote;
    private String cuenta;
    private String xml;
    private List<String> sftpFiles;
    private String idTrx;
    private String primaryIdentity;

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

    public List<InvoiceList> getResponse() {
        return response;
    }

    public void setResponse(List<InvoiceList> response) {
        this.response = response;
    }

    public List<NotasModel> getResponseNotes() {
        return responseNotes;
    }

    public void setResponseNotes(List<NotasModel> responseNotes) {
        this.responseNotes = responseNotes;
    }

    public List<ListenerDistFileParamDTO> getListenerDistFilePreFactura() {
        return ListenerDistFilePreFactura;
    }

    public void setListenerDistFilePreFactura(List<ListenerDistFileParamDTO> ListenerDistFilePreFactura) {
        this.ListenerDistFilePreFactura = ListenerDistFilePreFactura;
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
    

   
}
