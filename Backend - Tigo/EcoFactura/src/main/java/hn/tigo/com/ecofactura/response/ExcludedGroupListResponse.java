/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.response;

import hn.tigo.com.ecofactura.dto.ExcludedListDto;
import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class ExcludedGroupListResponse {
    
    private int code;
    private String description;
    private List<ExcludedListDto> data ;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ExcludedListDto> getData() {
        return data;
    }

    public void setData(List<ExcludedListDto> data) {
        this.data = data;
    }

  
}
