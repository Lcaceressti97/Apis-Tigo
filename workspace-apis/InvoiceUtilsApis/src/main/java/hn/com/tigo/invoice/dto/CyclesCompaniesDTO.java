
package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class CyclesCompaniesDTO.
 * class that defines the parameters of the INVOICE_COMPANIES table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CyclesCompaniesDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "4")
    /** Attribute that determine id. */
    private long id;

    @ApiModelProperty(value = "Attribute that determine name_company", dataType = "String", allowableValues = "String values available", example = "company")
    /** Attribute that determine name_company. */
    private String name_company;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName_company() {
        return name_company;
    }

    public void setName_company(String name_company) {
        this.name_company = name_company;
    }
    
}
