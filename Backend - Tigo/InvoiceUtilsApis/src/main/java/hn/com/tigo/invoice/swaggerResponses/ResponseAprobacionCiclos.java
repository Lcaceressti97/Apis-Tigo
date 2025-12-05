
package hn.com.tigo.invoice.swaggerResponses;

import hn.com.tigo.invoice.dto.AprobacionCiclosDTO;
import io.swagger.annotations.ApiModelProperty;

public class ResponseAprobacionCiclos {
     @ApiModelProperty(value = "Attribute that determine the code", dataType = "String", allowableValues = "String values available", example = "0", required = true)
    private String code;
    @ApiModelProperty(value = "Attribute that determine the description", dataType = "String", allowableValues = "String values available", example = "Operation Success.", required = true)
    private String description;
    private AprobacionCiclosDTO solicitudAprobacion;
    private boolean permiso;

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

    public AprobacionCiclosDTO getSolicitudAprobacion() {
        return solicitudAprobacion;
    }

    public void setSolicitudAprobacion(AprobacionCiclosDTO solicitudAprobacion) {
        this.solicitudAprobacion = solicitudAprobacion;
    }

    public boolean isPermiso() {
        return permiso;
    }

    public void setPermiso(boolean permiso) {
        this.permiso = permiso;
    }
}
