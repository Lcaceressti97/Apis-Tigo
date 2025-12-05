/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.debtcollection.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Kerim Fortin
 */
public class ProcessLogsDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine the index", dataType = "String", allowableValues = "String values available", example = "1", required = true)
   private long index;
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "String", allowableValues = "String values available", example = "40781", required = true)
   private long id;
    @ApiModelProperty(value = "Attribute that determine the client", dataType = "String", allowableValues = "String values available", example = "94893932", required = true)
   private long client;
    @ApiModelProperty(value = "Attribute that determine the data",hidden=true, dataType = "String", allowableValues = "String values available", example = "0", required = true)
   private String data;
    @ApiModelProperty(value = "Attribute that determine the createDate", dataType = "String", allowableValues = "String values available", example = "2020-09-07 23:59:15", required = true)
   private String createDate;
    @ApiModelProperty(value = "Attribute that determine the Cycle",hidden=true, dataType = "String", allowableValues = "String values available", example = "0", required = true)
   private String cycle;
    @ApiModelProperty(value = "Attribute that determine the FileName", dataType = "String", allowableValues = "String values available", example = "DEACTIVATION_101_20200907_1349.txt", required = true)
   private String fileName;
    @ApiModelProperty(value = "Attribute that determine the ResponseCode", dataType = "String", allowableValues = "String values available", example = "0", required = true)
   private String responseCode;
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available", example = "F", required = true)
   private String status;
    @ApiModelProperty(value = "Attribute that determine the cpeResponse", dataType = "String", allowableValues = "String values available", example = "Error de ejecucion de bpmn de baja de contrato.", required = true)
   private String cpeResponse;

    public long getIndex() {
        return index;
    }

    public void setIndex(long index) {
        this.index = index;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getClient() {
        return client;
    }

    public void setClient(long client) {
        this.client = client;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCpeResponse() {
        return cpeResponse;
    }

    public void setCpeResponse(String cpeResponse) {
        this.cpeResponse = cpeResponse;
    }
}
