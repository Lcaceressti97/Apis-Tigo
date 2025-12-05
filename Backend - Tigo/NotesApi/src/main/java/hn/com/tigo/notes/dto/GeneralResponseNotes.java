package hn.com.tigo.notes.dto;

import java.util.List;

/**
 * Class GeneralResponse.
 * class used to define the response models of the Notes Api with their data types and in Json format 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponseNotes {

    private String code;
    private String description;
    private List<NotasModel> response;
    private List<InvoiceList> invoiceList;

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

    public List<NotasModel> getResponse() {
        return response;
    }

    public void setResponse(List<NotasModel> response) {
        this.response = response;
    }

    public List<InvoiceList> getInvoiceList() {
        return invoiceList;
    }

    public void setInvoiceList(List<InvoiceList> invoiceList) {
        this.invoiceList = invoiceList;
    }
    
    
}
