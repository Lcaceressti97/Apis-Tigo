/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class LogAutoconsumoDTO
 * class that defines the parameters of the LOG_AUTOCONSUMO table
 * @author htc
 */
public class LogAutoconsumoDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "5")
    long id;

    @ApiModelProperty(value = "Attribute that determine created", dataType = "Date", allowableValues = "Date values available", example = "10/10/10")
    Date created;

    @ApiModelProperty(value = "Attribute that determine error", dataType = "Number", allowableValues = "Number values available", example = "error")
    String error;

    @ApiModelProperty(value = "Attribute that determine thread", dataType = "Number", allowableValues = "Number values available", example = "thread")
    String thread;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getThread() {
        return thread;
    }

    public void setThread(String thread) {
        this.thread = thread;
    }
}
