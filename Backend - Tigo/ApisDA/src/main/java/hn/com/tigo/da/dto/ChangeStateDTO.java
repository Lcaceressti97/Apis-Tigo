package hn.com.tigo.da.dto;

import io.swagger.annotations.ApiModelProperty;

public class ChangeStateDTO  extends DTO{
    @ApiModelProperty(value = "id", dataType = "String", allowableValues = "Integer values available", example = "1000")
    private String id;
    @ApiModelProperty(value = "status", dataType = "String", allowableValues = "Integer values available", example = "0")
    private long status;
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }
}
