package hn.com.tigo.invoice.responses;

/**
 * Class ResponseInvoiceStatus
 * This class is the response of the POST request.
 * 
 * @author Antony Amador
 * @since 10/4/2023
 */
public class ResponseInvoiceStatus {
        /** Attribute that determine code. */
    private String code;
    
    /** Attribute that determine description. */
    private String description;
    
    /** Attribute that determine List<LogInfoNotifyStatusDTO>. */
    private int rows;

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

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }
    
    
}
