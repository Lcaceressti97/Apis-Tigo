package hn.com.tigo.invoice.dto;

/**
 * Clase que nos ayuda a mapear el body del request
 *
 * @author Baas
 */
public class ReExclusionMassiveFileModel {

    private String fileBase64;

    public String getFileBase64() {
        return fileBase64;
    }

    public void setFileBase64(String fileBase64) {
        this.fileBase64 = fileBase64;
    }

}
