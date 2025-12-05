
package hn.com.tigo.ocep.dto;

public class DataGraficosDTO {
    private String typeError;
    private String[][] arreglo;

    public String getTypeError() {
        return typeError;
    }

    public void setTypeError(String typeError) {
        this.typeError = typeError;
    }

    public String[][] getArreglo() {
        return arreglo;
    }

    public void setArreglo(String[][] arreglo) {
        this.arreglo = arreglo;
    }
}
