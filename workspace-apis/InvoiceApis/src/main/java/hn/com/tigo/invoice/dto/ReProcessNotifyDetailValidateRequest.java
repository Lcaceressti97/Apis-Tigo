package hn.com.tigo.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

/**
 * Esta clase es la encargada de mapear el body del request
 * 
 * @author Antony
 */
@JsonPropertyOrder({
"data"
})
public class ReProcessNotifyDetailValidateRequest {
    
    @JsonProperty("data")
    List<ProcessCycleAndSubscriber> data;

    @Override
    public String toString() {
        return "ReProcessNotifyDetailValidateRequest{" + "data=" + data + '}';
    }
    
    public List<ProcessCycleAndSubscriber> getBody() {
        return data;
    }

    public void setBody(List<ProcessCycleAndSubscriber> data) {
        this.data = data;
    }
    
}
