package hn.com.tigo.invoice.responses;

import hn.com.tigo.invoice.dto.ReProcessFileNotifySinInvoiceDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author Antony
 */
public class ReProcessFileNotifySinInvoiceResponse {
        @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<ReProcessFileNotifySinInvoiceDTO> response;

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

    public List<ReProcessFileNotifySinInvoiceDTO> getResponse() {
        return response;
    }

    public void setResponse(List<ReProcessFileNotifySinInvoiceDTO> response) {
        this.response = response;
    }
    
    
}
