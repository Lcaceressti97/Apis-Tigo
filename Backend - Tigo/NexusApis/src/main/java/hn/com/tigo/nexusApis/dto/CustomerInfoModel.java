
package hn.com.tigo.nexusApis.dto;

public class CustomerInfoModel {
     private String cDueDateType;
     private String cAccountInfo3;
     private String acctKey;
     private int billCycleType;
     private String acctName;
     private String email;
     private String autoPayChannel;
     private String acctNo;
     private int expDate;
     private String cvvNumber;
     private String bankCode;

    public String getcDueDateType() {
        return cDueDateType;
    }

    public void setcDueDateType(String cDueDateType) {
        this.cDueDateType = cDueDateType;
    }

    public String getcAccountInfo3() {
        return cAccountInfo3;
    }

    public void setcAccountInfo3(String cAccountInfo3) {
        this.cAccountInfo3 = cAccountInfo3;
    }

    public String getAcctKey() {
        return acctKey;
    }

    public void setAcctKey(String acctKey) {
        this.acctKey = acctKey;
    }

    public int getBillCycleType() {
        return billCycleType;
    }

    public void setBillCycleType(int billCycleType) {
        this.billCycleType = billCycleType;
    }

    public String getAcctName() {
        return acctName;
    }

    public void setAcctName(String acctName) {
        this.acctName = acctName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAutoPayChannel() {
        return autoPayChannel;
    }

    public void setAutoPayChannel(String autoPayChannel) {
        this.autoPayChannel = autoPayChannel;
    }

    public String getAcctNo() {
        return acctNo;
    }

    public void setAcctNo(String acctNo) {
        this.acctNo = acctNo;
    }

    public int getExpDate() {
        return expDate;
    }

    public void setExpDate(int expDate) {
        this.expDate = expDate;
    }

    public String getCvvNumber() {
        return cvvNumber;
    }

    public void setCvvNumber(String cvvNumber) {
        this.cvvNumber = cvvNumber;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }
}
