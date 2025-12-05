package hn.com.josm.dto;

import java.util.List;
public class GeneralResponse {

    private String code;
    private String description;
    private List<GatewayLogDTO> responseGatewayLog;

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

    public List<GatewayLogDTO> getResponseGatewayLog() {
        return responseGatewayLog;
    }

    public void setResponseGatewayLog(List<GatewayLogDTO> responseGatewayLog) {
        this.responseGatewayLog = responseGatewayLog;
    }
}
