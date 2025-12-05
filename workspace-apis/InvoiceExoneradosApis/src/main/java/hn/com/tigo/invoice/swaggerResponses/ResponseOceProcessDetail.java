
package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.OceProcessDetailDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;

public class ResponseOceProcessDetail {
     @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<OceProcessDetailDTO> responseProcessOceDetail;
    private ArrayList<String> responseProcessOceDetail2;
    private String csv;
            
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

    public List<OceProcessDetailDTO> getResponseProcessOceDetail() {
        return responseProcessOceDetail;
    }

    public void setResponseProcessOceDetail(List<OceProcessDetailDTO> responseProcessOceDetail) {
        this.responseProcessOceDetail = responseProcessOceDetail;
    }

    public String getCsv() {
        return csv;
    }

    public void setCsv(String csv) {
        this.csv = csv;
    }

    public ArrayList<String> getResponseProcessOceDetail2() {
        return responseProcessOceDetail2;
    }

    public void setResponseProcessOceDetail2(ArrayList<String> responseProcessOceDetail2) {
        this.responseProcessOceDetail2 = responseProcessOceDetail2;
    }
}
