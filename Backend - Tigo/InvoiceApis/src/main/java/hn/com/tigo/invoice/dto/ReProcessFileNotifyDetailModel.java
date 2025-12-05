package hn.com.tigo.invoice.dto;

import java.util.List;

/**
 *
 * @author Antony
 */
public class ReProcessFileNotifyDetailModel {
    private List<ReProcessNotifyDetailDTO> request;

    public List<ReProcessNotifyDetailDTO> getRequest() {
        return request;
    }

    public void setRequest(List<ReProcessNotifyDetailDTO> request) {
        this.request = request;
    }
    
    
}
