/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.BillingAccountNotificationsDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 *
 * @author Laurent G. Caceres
 * @since 14/07/2022
 */
public class BillingAccountNotificationseResponse {

    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    
    private List<BillingAccountNotificationsDTO> responseAll;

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

    public List<BillingAccountNotificationsDTO> getResponseAll() {
        return responseAll;
    }

    public void setResponseAll(List<BillingAccountNotificationsDTO> responseAll) {
        this.responseAll = responseAll;
    }
    
    

}
