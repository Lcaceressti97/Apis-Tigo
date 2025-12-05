/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep.dto;

import java.util.List;

public class GeneralResponse {
    private String code;
    private String description;
    private LogProcessEventDTO logProcessModel;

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

    public LogProcessEventDTO getLogProcessModel() {
        return logProcessModel;
    }

    public void setLogProcessModel(LogProcessEventDTO logProcessModel) {
        this.logProcessModel = logProcessModel;
    }
}
