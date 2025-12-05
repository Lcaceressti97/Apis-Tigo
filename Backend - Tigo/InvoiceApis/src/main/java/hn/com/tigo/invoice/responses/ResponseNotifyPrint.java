/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.responses;

/**
 *
 * @author htc
 */
public class ResponseNotifyPrint {
    private boolean sendNotify;
    private String fileNameDTA;
    private String statusNotifyPrint;
    private String errorNotifyPrint;

    public boolean isSendNotify() {
        return sendNotify;
    }

    public void setSendNotify(boolean sendNotify) {
        this.sendNotify = sendNotify;
    }

    public String getFileNameDTA() {
        return fileNameDTA;
    }

    public void setFileNameDTA(String fileNameDTA) {
        this.fileNameDTA = fileNameDTA;
    }

    public String getStatusNotifyPrint() {
        return statusNotifyPrint;
    }

    public void setStatusNotifyPrint(String statusNotifyPrint) {
        this.statusNotifyPrint = statusNotifyPrint;
    }

    public String getErrorNotifyPrint() {
        return errorNotifyPrint;
    }

    public void setErrorNotifyPrint(String errorNotifyPrint) {
        this.errorNotifyPrint = errorNotifyPrint;
    }
}
