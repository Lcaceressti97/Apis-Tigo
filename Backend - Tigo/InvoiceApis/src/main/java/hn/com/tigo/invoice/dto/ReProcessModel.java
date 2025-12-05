package hn.com.tigo.invoice.dto;

/**
 *
 * @author Antony
 */
public class ReProcessModel {

    private String cycle;
    private String subscriber;
    private String billMedium;
    private String validateCycle;
    private String validateSubscriber;
    private String notifyStatus;

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getBillMedium() {
        return billMedium;
    }

    public void setBillMedium(String billMedium) {
        this.billMedium = billMedium;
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

    public String getNotifyStatus() {
        return notifyStatus;
    }

    public void setNotifyStatus(String notifyStatus) {
        this.notifyStatus = notifyStatus;
    }
    
    
    
}
