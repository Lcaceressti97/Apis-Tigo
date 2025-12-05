
package hn.com.tigo.debtcollection.dto;

import java.util.List;


public class GeneralResponse {
    
    private List<TotalDbLogDTO> tDb;
    private String code;
    private String description;
    private List<ProcessLogFilesDTO> responseFileName;
    private List<ProcessLogDTO> responseLogs;
    private List<AllPerCiclosDTO> responseAll;
    private String respuesta;

    public List<TotalDbLogDTO> gettDb() {
        return tDb;
    }

    public void settDb(List<TotalDbLogDTO> tDb) {
        this.tDb = tDb;
    }
    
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
   
     public List<ProcessLogFilesDTO> getFileName() {
        return responseFileName;
    }
    
     public void setFileName(List<ProcessLogFilesDTO> ProcessLogFilesDTO) {
        this.responseFileName = ProcessLogFilesDTO;
    }
     
    public List<AllPerCiclosDTO> getResponseAllPerCiclos() {
        return responseAll;
    }

    public void setResponseAllPerCiclos(List<AllPerCiclosDTO> responseAll) {
        this.responseAll = responseAll;
    }

    public List<ProcessLogDTO> getResponseLogs() {
        return responseLogs;
    }

    public void setResponseLogs(List<ProcessLogDTO> responseLogs) {
        this.responseLogs = responseLogs;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
       
    
}
