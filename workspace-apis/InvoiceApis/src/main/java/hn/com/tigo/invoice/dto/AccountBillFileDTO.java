package hn.com.tigo.invoice.dto;

/**
 * Class AccountBillFileDTO. class that defines the parameters of the
 * INVOICE_LIST table
 *
 * @author Leonardo Vijil
 * @since 15/8/2023
 */
public class AccountBillFileDTO extends DTO {

    // Atributes
    /**
     * Attribute that determine INTEGRATIONID.
     */
    private String integrationId; // DB: VARCHAR2

    /**
     * Attribute that determine EMAIL.
     */
    private String email; // DB: VARCHAR2

    /**
     * Attribute that determine BILLMEDIUM.
     */
    private String billMedium; // DB: VARCHAR2

    public String getIntegrationId() {
        return integrationId;
    }

    public void setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBillMedium() {
        return billMedium;
    }

    public void setBillMedium(String billMedium) {
        this.billMedium = billMedium;
    }

}
