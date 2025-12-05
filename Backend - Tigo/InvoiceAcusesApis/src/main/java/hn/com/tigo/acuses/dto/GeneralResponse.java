package hn.com.tigo.acuses.dto;

import com.google.gson.annotations.SerializedName;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponse {
@ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private List<AcuseAllPerCiclosDTO> responseAll;
    private List<AcuseAllMensajerosDTO> responseMensajeros;
    private List<AcuseAllMotivosDTO> responseMotivos;
    private List<AcuseAllStatsDTO> responseStatsAcuses;
    private List<AllstatsMensByPerCicloDTO> responseStatsMensajeros;
    private List<AcuseListDTO> responseAcuses;
    private List<AcuseBycicloPerClienteDTO> existe;
    private List<AcuseRowDTO> fullRowAcuses;
    private List<AcuseLocalidadDTO> localidadesAcuses;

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

    public List<AcuseAllPerCiclosDTO> getResponseAll() {
        return responseAll;
    }

    public void setResponseAll(List<AcuseAllPerCiclosDTO> responseAll) {
        this.responseAll = responseAll;
    }

    public List<AcuseAllMensajerosDTO> getResponseMensajeros() {
        return responseMensajeros;
    }

    public void setResponseMensajeros(List<AcuseAllMensajerosDTO> responseMensajeros) {
        this.responseMensajeros = responseMensajeros;
    }

    public List<AcuseAllMotivosDTO> getResponseMotivos() {
        return responseMotivos;
    }

    public void setResponseMotivos(List<AcuseAllMotivosDTO> responseMotivos) {
        this.responseMotivos = responseMotivos;
    }

    public List<AcuseAllStatsDTO> getResponseStatsAcuses() {
        return responseStatsAcuses;
    }

    public void setResponseStatsAcuses(List<AcuseAllStatsDTO> responseStatsAcuses) {
        this.responseStatsAcuses = responseStatsAcuses;
    }

    public List<AllstatsMensByPerCicloDTO> getResponseStatsMensajeros() {
        return responseStatsMensajeros;
    }

    public void setResponseStatsMensajeros(List<AllstatsMensByPerCicloDTO> responseStatsMensajeros) {
        this.responseStatsMensajeros = responseStatsMensajeros;
    }

    public List<AcuseListDTO> getResponseAcuses() {
        return responseAcuses;
    }

    public void setResponseAcuses(List<AcuseListDTO> responseAcuses) {
        this.responseAcuses = responseAcuses;
    }

    public List<AcuseBycicloPerClienteDTO> getExiste() {
        return existe;
    }

    public void setExiste(List<AcuseBycicloPerClienteDTO> existe) {
        this.existe = existe;
    }

    public List<AcuseRowDTO> getFullRowAcuses() {
        return fullRowAcuses;
    }

    public void setFullRowAcuses(List<AcuseRowDTO> fullRowAcuses) {
        this.fullRowAcuses = fullRowAcuses;
    }

    public List<AcuseLocalidadDTO> getLocalidadesAcuses() {
        return localidadesAcuses;
    }

    public void setLocalidadesAcuses(List<AcuseLocalidadDTO> localidadesAcuses) {
        this.localidadesAcuses = localidadesAcuses;
    }
    
    
}
