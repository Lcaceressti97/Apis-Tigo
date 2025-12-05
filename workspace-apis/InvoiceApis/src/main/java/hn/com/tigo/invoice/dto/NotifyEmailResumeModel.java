
package hn.com.tigo.invoice.dto;

/**
 * Class NotifyEmailResumeModel
 * class that defines the NotifyEmailResumeModel model to manipulate the entity to the database
 * @author Kerim Fortin
 */
public class NotifyEmailResumeModel {
    private boolean resume;
    private String uuidResume; 
    private String emails;
    private String periodoFacturado;

    public String getUuidResume() {
        return uuidResume;
    }

    public void setUuidResume(String uuidResume) {
        this.uuidResume = uuidResume;
    }

    public String getEmails() {
        return emails;
    }

    public void setEmails(String emails) {
        this.emails = emails;
    }

    public boolean isResume() {
        return resume;
    }

    public void setResume(boolean resume) {
        this.resume = resume;
    }

    public String getPeriodoFacturado() {
        return periodoFacturado;
    }

    public void setPeriodoFacturado(String periodoFacturado) {
        this.periodoFacturado = periodoFacturado;
    }
}
