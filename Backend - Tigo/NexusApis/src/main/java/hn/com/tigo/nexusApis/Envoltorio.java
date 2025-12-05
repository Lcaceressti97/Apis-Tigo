/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.nexusApis;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoResultMsg;

/**
 *
 * @author htc
 */
public class Envoltorio {
    @JsonProperty("QueryCustomerInfoResultMsg")
    protected QueryCustomerInfoResultMsg queryCustomerInfoResultMsg;

    public QueryCustomerInfoResultMsg getQueryCustomerInfoResultMsg() {
        return queryCustomerInfoResultMsg;
    }

    public void setQueryCustomerInfoResultMsg(QueryCustomerInfoResultMsg queryCustomerInfoResultMsg) {
        this.queryCustomerInfoResultMsg = queryCustomerInfoResultMsg;
    }
}
