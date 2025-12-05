package hn.com.tigo.invoice.dto;

/**
 * Esta clase es el cuerpo del body proveniente del request
 * 
 * @author Antony
 */
public class ProcessCycleAndSubscriber {
    
    private long cycle;
    private long subscriber;
    private String billMedium;
    private String validateCycle;
    private String validateSubscriber;
    private String notifyStatus;

    public String getBillMedium() {
        return billMedium;
    }

    public void setBillMedium(String billMedium) {
        this.billMedium = billMedium;
    }

    public String getNotify_status() {
        return notifyStatus;
    }

    public void setNotify_status(String notify_status) {
        this.notifyStatus = notify_status;
    }

    public long getCycle() {
        return cycle;
    }

    public void setCycle(long cycle) {
        this.cycle = cycle;
    }

    public long getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(long subscriber) {
        this.subscriber = subscriber;
    }

    public String getValidateCycle() {
        return validateCycle;
    }

    public void setValidateCycle(String validateCycle) {
        this.validateCycle = validateCycle;
    }

    public String getValidateSubscriber() {
        return validateSubscriber;
    }

    public void setValidateSubscriber(String validateSubscriber) {
        this.validateSubscriber = validateSubscriber;
    }
    
    
    
}
