package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.CyclesCompaniesDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 * class used to define the response models to each Api with their data types and in Json format
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class CyclesCompaniesResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    
    private List<CyclesCompaniesDTO> companies;
    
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
    public List<CyclesCompaniesDTO> getCompanies() {
        return companies;
    }

    public void setCompanies(List<CyclesCompaniesDTO> companies) {
        this.companies = companies;
    }
}
