/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class CreateAutomaticProcessModel.
 * class that defines the CreateAutomaticProcessModel model
 * @author WalterGarcia-HTC
 */
public class CreateAutomaticProcessModel {
    @ApiModelProperty(value = "Attribute that determine path", dataType = "String", allowableValues = "String values available", example = "/out/101/0/XML/1/20201025/100/")
    /** Attribute that determine path*/
    private String path;

    @ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "20201010")
    /** Attribute that determine cycle */
    private String cycle;

    @ApiModelProperty(value = "Attribute that determine nameFile", dataType = "String", allowableValues = "String values available", example = "BILL_751000000007341163.XML")
    /** Attribute that determine nameFile */
    private String nameFile;
    
    @ApiModelProperty(value = "Attribute that determine nodeId", dataType = "String", allowableValues = "String values available", example = "491")
    /** Attribute that determine nodeId */
    private String nodeId;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getNameFile() {
        return nameFile;
    }

    public void setNameFile(String nameFile) {
        this.nameFile = nameFile;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }
    
    
}