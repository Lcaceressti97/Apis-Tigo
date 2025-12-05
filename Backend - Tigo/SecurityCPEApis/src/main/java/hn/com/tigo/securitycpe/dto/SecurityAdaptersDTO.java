/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.securitycpe.dto;

import io.swagger.annotations.ApiModelProperty;
import java.util.Date;

/**
 *
 * @author Leovijil
 */
public class SecurityAdaptersDTO extends hn.com.tigo.securitycpe.dto.DTO{
    private String uuid;
    private String adapter;
    private String key;
    private Date created;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getAdapter() {
        return adapter;
    }

    public void setAdapter(String adapter) {
        this.adapter = adapter;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }
}
