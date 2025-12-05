
package hn.com.tigo.bank.dto;

public class ConfigCycleDTO extends DTO {
    private String currentCycleAs400 ;
    private String billCycleType;
    private String CodeCycleBac;
    private long dayInitCycle;
    private long dayEndCycle;
    private String bu;
    private String formatBillingCycle;

    public String getCurrentCycleAs400() {
        return currentCycleAs400;
    }

    public void setCurrentCycleAs400(String currentCycleAs400) {
        this.currentCycleAs400 = currentCycleAs400;
    }

    public String getBillCycleType() {
        return billCycleType;
    }

    public void setBillCycleType(String billCycleType) {
        this.billCycleType = billCycleType;
    }

    public String getCodeCycleBac() {
        return CodeCycleBac;
    }

    public void setCodeCycleBac(String CodeCycleBac) {
        this.CodeCycleBac = CodeCycleBac;
    }

    public long getDayInitCycle() {
        return dayInitCycle;
    }

    public void setDayInitCycle(long dayInitCycle) {
        this.dayInitCycle = dayInitCycle;
    }

    public long getDayEndCycle() {
        return dayEndCycle;
    }

    public void setDayEndCycle(long dayEndCycle) {
        this.dayEndCycle = dayEndCycle;
    }

    public String getBu() {
        return bu;
    }

    public void setBu(String bu) {
        this.bu = bu;
    }

    public String getFormatBillingCycle() {
        return formatBillingCycle;
    }

    public void setFormatBillingCycle(String formatBillingCycle) {
        this.formatBillingCycle = formatBillingCycle;
    }
}
