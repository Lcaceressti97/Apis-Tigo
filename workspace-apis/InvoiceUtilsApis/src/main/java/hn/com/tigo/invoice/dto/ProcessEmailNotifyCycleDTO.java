/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.dto;

/**
 *
 * @author htc
 */
public class ProcessEmailNotifyCycleDTO extends DTO{
    private boolean reportInvoice;
    private boolean reportNotify;

    public boolean isReportInvoice() {
        return reportInvoice;
    }

    public void setReportInvoice(boolean reportInvoice) {
        this.reportInvoice = reportInvoice;
    }

    public boolean isReportNotify() {
        return reportNotify;
    }

    public void setReportNotify(boolean reportNotify) {
        this.reportNotify = reportNotify;
    }
}
