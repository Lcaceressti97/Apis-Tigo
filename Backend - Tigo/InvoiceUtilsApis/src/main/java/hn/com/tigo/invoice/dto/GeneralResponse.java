package hn.com.tigo.invoice.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 * class used to define the response models to each Api with their data types and in Json format
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponse {
    @ApiModelProperty(hidden=true,value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "", required = true)
    private String xml;
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<ListenerDistPreDTO> ListenerDistFile;
    private List<CyclesCompaniesDTO> companies;
    private List<String> sftpFiles;
    private List<AcuseAllPerCiclosDTO> responseAll ;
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

    public List<ListenerDistPreDTO> getListenerDistFile() {
        return ListenerDistFile;
    }

    public void setListenerDistFile(List<ListenerDistPreDTO> ListenerDistFile) {
        this.ListenerDistFile = ListenerDistFile;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

    public List<CyclesCompaniesDTO> getCompanies() {
        return companies;
    }

    public void setCompanies(List<CyclesCompaniesDTO> companies) {
        this.companies = companies;
    }

    public List<String> getSftpFiles() {
        return sftpFiles;
    }

    public void setSftpFiles(List<String> sftpFiles) {
        this.sftpFiles = sftpFiles;
    }

    public List<AcuseAllPerCiclosDTO> getResponseAll() {
        return responseAll;
    }

    public void setResponseAll(List<AcuseAllPerCiclosDTO> responseAll) {
        this.responseAll = responseAll;
    }
}
