package hn.com.tigo.invoice.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Class GeneralResponse.
 * class used to define the response models of the Proforma Api with their data types and in Json format 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponseProforma {

    private String code;
    private String description;
    private String customerName;
    private String totalAmount;
    private String issueDate;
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
