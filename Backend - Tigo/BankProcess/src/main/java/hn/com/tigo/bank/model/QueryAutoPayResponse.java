/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.bank.model;

import java.util.List;

/**
 *
 * @author Leovijil
 */
public class QueryAutoPayResponse {
    private List<FilesResponse> autoPayFiles;

    public List<FilesResponse> getAutoPayFiles() {
        return autoPayFiles;
    }

    public void setAutoPayFiles(List<FilesResponse> autoPayFiles) {
        this.autoPayFiles = autoPayFiles;
    }
    
}
