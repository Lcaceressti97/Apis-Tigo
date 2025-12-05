package hn.com.tigo.invoice.swaggerResponses;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 * class used to define the response models to each Api with their data types and in Json format
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class SftpResponse {
    @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    @ApiModelProperty(value = "Determine the Object List<String>", dataType = "Object", allowableValues = "The Json Format Values", example = "['BILL_751000000009341318.XML.xml','BILL_751000000009272320.XML']", required = false, reference = "The Object is Valid in: String")
    private List<String> sftpFiles;
    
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

    public List<String> getSftpFiles() {
        return sftpFiles;
    }

    public void setSftpFiles(List<String> sftpFiles) {
        this.sftpFiles = sftpFiles;
    }

}
