package hn.com.tigo.invoice.dto;

/**
 * Class InvoiceListFileDTO.
 * class that defines the parameters of the INVOICE_LIST table
 * @author Leonardo Vijil
 * @since 15/8/2023
 */
public class InvoiceListFileDTO extends DTO{
    
    // Atributes
    /**
     * Attribute that determine BILLINGTYPE.
     */
    private String billingType; // DB: VARCHAR2

        /**
     * Attribute that determine PRIMARYIDENTITY.
     */
    private String primaryIdentity; // DB: VARCHAR2

        /**
     * Attribute that determine acctcode.
     */
    private String acctcode; // DB: VARCHAR2

    public String getBillingType() {
        return billingType;
    }

    public void setBillingType(String billingType) {
        this.billingType = billingType;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    
    public String getAcctcode() {
        return acctcode;
    }

    public void setAcctcode(String acctcode) {
        this.acctcode = acctcode;
    }
    
    

}
