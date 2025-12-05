
package hn.com.tigo.invoice.dto;

public class OceProcessDTO extends DTO{
    private String id;
    private String created;
    private String dateInit;
    private String dateEnd;
    private long status;
    private String fileName;
    private String b64File;
    private long numRegister;
    private String userRegister;
    private String cycle;
    private String csv;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getB64File() {
        return b64File;
    }

    public void setB64File(String b64File) {
        this.b64File = b64File;
    }

    public long getNumRegister() {
        return numRegister;
    }

    public void setNumRegister(long numRegister) {
        this.numRegister = numRegister;
    }

    public String getUserRegister() {
        return userRegister;
    }

    public void setUserRegister(String userRegister) {
        this.userRegister = userRegister;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public String getDateInit() {
        return dateInit;
    }

    public void setDateInit(String dateInit) {
        this.dateInit = dateInit;
    }

    public String getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(String dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getCsv() {
        return csv;
    }

    public void setCsv(String csv) {
        this.csv = csv;
    }
}
