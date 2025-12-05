/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep.dto;

import java.util.ArrayList;
import java.util.List;

public class GeneralResponse {
    private String code;
    private String description;
    private List<LogProcessErrorDTO> logProcessErrors;
    private ArrayList<DataGraficosDTO> dataGraficos;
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

    public List<LogProcessErrorDTO> getLogProcessErrors() {
        return logProcessErrors;
    }

    public void setLogProcessErrors(List<LogProcessErrorDTO> logProcessErrors) {
        this.logProcessErrors = logProcessErrors;
    }

    public ArrayList<DataGraficosDTO> getDataGraficos() {
        return dataGraficos;
    }

    public void setDataGraficos(ArrayList<DataGraficosDTO> dataGraficos) {
        this.dataGraficos = dataGraficos;
    }
}
