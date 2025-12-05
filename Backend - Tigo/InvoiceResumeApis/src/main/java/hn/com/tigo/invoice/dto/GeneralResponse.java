package hn.com.tigo.invoice.dto;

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
    private List<InvoiceListResume> response;
    private QueryGeneralInvoiceResponseModel responseQueryGeneralInvoice;
    private List<ListenerProcessFileResumeDTO> ListenerDistFileResum;
    private String[] emailsResumen;
    private List<CycleStatsFtpDTO> responseStatsFtp;
    private List<AllStatsDTO> responseAllStats;
    private List<InvoiceStats> responseStats;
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

    public List<InvoiceListResume> getResponse() {
        return response;
    }

    public void setResponse(List<InvoiceListResume> response) {
        this.response = response;
    }
    
    public QueryGeneralInvoiceResponseModel getResponseQueryGeneralInvoice() {
        return responseQueryGeneralInvoice;
    }

    public void setResponseQueryGeneralInvoice(QueryGeneralInvoiceResponseModel responseQueryGeneralInvoice) {
        this.responseQueryGeneralInvoice = responseQueryGeneralInvoice;
    }

    public String[] getEmailsResumen() {
        return emailsResumen;
    }

    public void setEmailsResumen(String[] emailsResumen) {
        this.emailsResumen = emailsResumen;
    }

    public List<ListenerProcessFileResumeDTO> getListenerDistFileResum() {
        return ListenerDistFileResum;
    }

    public void setListenerDistFileResum(List<ListenerProcessFileResumeDTO> ListenerDistFileResum) {
        this.ListenerDistFileResum = ListenerDistFileResum;
    }

    public List<CycleStatsFtpDTO> getResponseStatsFtp() {
        return responseStatsFtp;
    }

    public void setResponseStatsFtp(List<CycleStatsFtpDTO> responseStatsFtp) {
        this.responseStatsFtp = responseStatsFtp;
    }

    public List<AllStatsDTO> getResponseAllStats() {
        return responseAllStats;
    }

    public void setResponseAllStats(List<AllStatsDTO> responseAllStats) {
        this.responseAllStats = responseAllStats;
    }

    public List<InvoiceStats> getResponseStats() {
        return responseStats;
    }

    public void setResponseStats(List<InvoiceStats> responseStats) {
        this.responseStats = responseStats;
    }
}
