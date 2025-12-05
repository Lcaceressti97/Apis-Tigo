
package hn.com.tigo.debtcollection.dto;

public class ProcessLogDTO extends DTO{
    private long index;
    private long id;
    private long client;
    private String data;
    private String createDate;
    private String Cycle;
    private String FileName;
    private String ResponseCode;
    private String status;
    private String cpeResponse;
    /*@ApiModelProperty(value = "Attribute that determine the index", dataType = "String", allowableValues = "String values available", example = "1", required = true)
   private long index;
    @ApiModelProperty(value = "Attribute that determine the id", dataType = "String", allowableValues = "String values available", example = "40781", required = true)
   private long id;
    @ApiModelProperty(value = "Attribute that determine the client", dataType = "String", allowableValues = "String values available", example = "94893932", required = true)
   private long client;
    @ApiModelProperty(value = "Attribute that determine the data",hidden=true, dataType = "String", allowableValues = "String values available", example = "0", required = true)
   private String data;
    @ApiModelProperty(value = "Attribute that determine the createDate", dataType = "String", allowableValues = "String values available", example = "2020-09-07 23:59:15", required = true)
   private String createDate;
    @ApiModelProperty(value = "Attribute that determine the Cycle",hidden=true, dataType = "String", allowableValues = "String values available", example = "20210402", required = true)
   private String Cycle;
    
    @ApiModelProperty(value = "Attribute that determine the FileName", dataType = "String", allowableValues = "String values available", example = "DEACTIVATION_101_20200907_1349.txt", required = true)
   private String FileName;
    @ApiModelProperty(value = "Attribute that determine the ResponseCode", dataType = "String", allowableValues = "String values available", example = "0", required = true)
   private String ResponseCode;
    @ApiModelProperty(value = "Attribute that determine the status", dataType = "String", allowableValues = "String values available", example = "F", required = true)
   private String status;
    @ApiModelProperty(value = "Attribute that determine the cpeResponse", dataType = "String", allowableValues = "String values available", example = "Error de ejecucion de bpmn de baja de contrato.", required = true)
   private String cpeResponse;*/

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
        return Cycle;
    }

    public void setCycle(String Cycle) {
        this.Cycle = Cycle;
    }

    public String getFileName() {
        return FileName;
    }

    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    public String getResponseCode() {
        return ResponseCode;
    }

    public void setResponseCode(String ResponseCode) {
        this.ResponseCode = ResponseCode;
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

    public long getIndex() {
        return index;
    }

    public void setIndex(long index) {
        this.index = index;
    }
   
}
