
package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Kerim Fortin
 */
public class NotifyEmailResumeModel {
    @ApiModelProperty(value = "resume", dataType = "boolean", allowableValues = "string formar uuid",example="true")
    private boolean resume;
    
    @ApiModelProperty(value = "uuidResume", dataType = "String", allowableValues = "string format uuid",example="27b8ab72-c667-42c1-b4be-8e321e7de949")
    private String uuidResume; 
    
    @ApiModelProperty(value = "emails", dataType = "String", allowableValues = "string format email",example="notificar@mail.com")
    private String emails;
    
    @ApiModelProperty(value = "periodoFacturado", dataType = "String", allowableValues = "string label file pdf",example="FacProforma_del_04-03-2021_al_04-04-2021")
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
