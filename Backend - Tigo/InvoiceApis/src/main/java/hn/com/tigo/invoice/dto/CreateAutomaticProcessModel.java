/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

/**
 * Class CreateAutomaticProcessModel.
 * class that defines the CreateAutomaticProcessModel model
 * @author WalterGarcia-HTC
 */
public class CreateAutomaticProcessModel {
    private String path;
    private String cycle;
    private String nameFile;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getNameFile() {
        return nameFile;
    }

    public void setNameFile(String nameFile) {
        this.nameFile = nameFile;
    }
}