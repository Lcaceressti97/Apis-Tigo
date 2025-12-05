package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.ListenerProcessFileDTO;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

public class AllProcessFileResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Invoice generated.", required = true)
    private String description;
    @ApiModelProperty(value = "Attribute that determine the email", dataType = "String", allowableValues = "String values available", example = "example@gmail.com", required = true)
    private String emails;

    public String getEmails() {
        return emails;
    }

    public void setEmails(String emails) {
        this.emails = emails;
    }
    
    private List<ListenerProcessFileDTO> listenerProcessFileList;

    public List<ListenerProcessFileDTO> getListenerProcessFileList() {
        return listenerProcessFileList;
    }

    public void setListenerProcessFileList(List<ListenerProcessFileDTO> listenerProcessFileList) {
        this.listenerProcessFileList = listenerProcessFileList;
    }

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
}
