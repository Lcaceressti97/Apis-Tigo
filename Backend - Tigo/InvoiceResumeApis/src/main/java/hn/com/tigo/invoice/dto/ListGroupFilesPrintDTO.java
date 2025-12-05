/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

/**
 *
 * @author Kerim Fortin
 */
public class ListGroupFilesPrintDTO extends DTO{
    private long count;
    private String group;
    private long printInvoice;

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public long getPrintInvoice() {
        return printInvoice;
    }

    public void setPrintInvoice(long printInvoice) {
        this.printInvoice = printInvoice;
    }
}
