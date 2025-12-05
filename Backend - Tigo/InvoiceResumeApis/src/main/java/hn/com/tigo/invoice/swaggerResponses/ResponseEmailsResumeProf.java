
package hn.com.tigo.invoice.swaggerResponses;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Kerim Fortin
 */
public class ResponseEmailsResumeProf {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the emailsResumen", dataType = "String", allowableValues = "String values available", example = "correo@mail.com", required = true)
    private String[] emailsResumen;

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

    public String[] getEmailsResumen() {
        return emailsResumen;
    }

    public void setEmailsResumen(String[] emailsResumen) {
        this.emailsResumen = emailsResumen;
    }
}
