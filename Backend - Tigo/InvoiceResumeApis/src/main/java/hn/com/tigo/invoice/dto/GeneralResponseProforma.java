package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;


/**
 * Class GeneralResponseProforma.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class GeneralResponseProforma {

    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the customerName", dataType = "String", allowableValues = "string only",example="EXO SA")
    private String customerName;
    @ApiModelProperty(value = "Attribute that determine the totalAmount", dataType = "String", allowableValues = "string only",example="$ 59.1")
    private String totalAmount;
    @ApiModelProperty(value = "Attribute that determine the issueDate", dataType = "String", allowableValues = "string only",example="24-02-2021")
    private String issueDate;
    @ApiModelProperty(value = "Attribute that determine the accounts", dataType = "String", allowableValues = "String[]",example="751000000000005710")
    private String[] accounts;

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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String[] getAccounts() {
        return accounts;
    }

    public void setAccounts(String[] accounts) {
        this.accounts = accounts;
    }
}
