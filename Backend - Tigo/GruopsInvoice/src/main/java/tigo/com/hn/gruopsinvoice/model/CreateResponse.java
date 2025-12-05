/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tigo.com.hn.gruopsinvoice.model;

import hn.tigo.com.group.dto.QueryGroupDto;
import java.util.List;

/**
 *
 * @author edwin.zambrano
 */
public class CreateResponse {

    private int code;
    private String description;
    private List<ExcludeClientModel> data;
    private List<QueryGroupDto> groups;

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

    public List<ExcludeClientModel> getData() {
        return data;
    }

    public void setData(List<ExcludeClientModel> data) {
        this.data = data;
    }

    public List<QueryGroupDto> getGroups() {
        return groups;
    }

    public void setGroups(List<QueryGroupDto> groups) {
        this.groups = groups;
    }
    
}
