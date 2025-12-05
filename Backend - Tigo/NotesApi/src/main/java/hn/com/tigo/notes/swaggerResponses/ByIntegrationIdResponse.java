package hn.com.tigo.notes.swaggerResponses;

import hn.com.tigo.notes.dto.InvoiceList;
import hn.com.tigo.notes.dto.NotasModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class ByIntegrationIdResponse {

   @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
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
