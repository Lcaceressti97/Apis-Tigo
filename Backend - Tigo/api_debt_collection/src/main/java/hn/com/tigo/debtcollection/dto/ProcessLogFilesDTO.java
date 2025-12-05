
package hn.com.tigo.debtcollection.dto;

import io.swagger.annotations.ApiModelProperty;

public class ProcessLogFilesDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine the fileName", dataType = "String", allowableValues = "String values available", example = "DEACTIVATION_101_20200907_1349.txt", required = true)
    private String fileName;
     @ApiModelProperty(value = "Attribute that determine the conteo", dataType = "Integer", allowableValues = "String values available", example = "110", required = true)
    private long conteo;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String filename) {
        this.fileName = filename;
    }

    public long getConteo() {
        return conteo;
    }

    public void setConteo(long conteo) {
        this.conteo = conteo;
    }
    
}
