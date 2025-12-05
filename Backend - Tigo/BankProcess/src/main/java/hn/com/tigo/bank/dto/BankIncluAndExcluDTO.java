package hn.com.tigo.bank.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.*;

public class BankIncluAndExcluDTO extends DTO {
    @ApiModelProperty(value = "id", dataType = "String", allowableValues = "string formar id",example="d1aa50e8-48c9-44ca-9090-843b0e99b5e5")
    private String id; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "numpla", dataType = "String", allowableValues = "string formar numpla",example="")
    private String numpla; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "tiptra", dataType = "String", allowableValues = "string formar tiptra",example="1")
    private String tiptra; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "anexo", dataType = "String", allowableValues = "string formar anexo",example="6016012915")
    private String anexo; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "numtar", dataType = "String", allowableValues = "string formar numtar",example="5612650655311911")
    private String numtar; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "fecemi", dataType = "String", allowableValues = "string formar fecemi",example="")
    private String fecemi; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "fecven", dataType = "String", allowableValues = "string formar fecven",example="202110")
    private String fecven; // Tipo DB: VARCHAR2
    @ApiModelProperty(value = "status", dataType = "String", allowableValues = "string formar status",example="0")
    private long status; // Tipo DB: NUMBER
    @ApiModelProperty(value = "cycle", dataType = "String", allowableValues = "string formar subscriber",example="16")
    private String cycle;

    public final String getId() {
        return id;
    }

    public final void setId(final String id) {
        this.id = id;
    }

    public final String getNumpla() {
        return numpla;
    }

    public final void setNumpla(final String numpla) {
        this.numpla = numpla;
    }

    public final String getTiptra() {
        return tiptra;
    }

    public final void setTiptra(final String tiptra) {
        this.tiptra = tiptra;
    }

    public final String getAnexo() {
        return anexo;
    }

    public final void setAnexo(final String anexo) {
        this.anexo = anexo;
    }

    public final String getNumtar() {
        return numtar;
    }

    public final void setNumtar(final String numtar) {
        this.numtar = numtar;
    }

    public final String getFecemi() {
        return fecemi;
    }

    public final void setFecemi(final String fecemi) {
        this.fecemi = fecemi;
    }

    public final String getFecven() {
        return fecven;
    }

    public final void setFecven(final String fecven) {
        this.fecven = fecven;
    }

    public final long getStatus() {
        return status;
    }

    public final void setStatus(final long status) {
        this.status = status;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

}
