
package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.StatsNotifyStatusDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

public class ResponseStatsResume {
     @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<StatsNotifyStatusDTO> responseStatsNotify;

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

    public List<StatsNotifyStatusDTO> getResponseStatsNotify() {
        return responseStatsNotify;
    }

    public void setResponseStatsNotify(List<StatsNotifyStatusDTO> responseStatsNotify) {
        this.responseStatsNotify = responseStatsNotify;
    }
    
    
}
