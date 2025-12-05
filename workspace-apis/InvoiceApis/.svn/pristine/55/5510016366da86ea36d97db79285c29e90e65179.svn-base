/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.utils;

import hn.com.tigo.invoice.dto.AccountBillDTO;
import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.NotifyEcoFacturaEmailModel;
import hn.com.tigo.invoice.service.EmailServiceProvider;
import hn.com.tigo.invoice.service.KannelAdapterServiceProvider;
import hn.tigo.resources.emailservice.AttachmentDto;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

/**
 *
 * @author htc
 */
public class SendSmsEmails {
    
    EmailServiceProvider serviceEmail = null;
    
    public SendSmsEmails() {
        KannelAdapterServiceProvider service = null;
        EmailServiceProvider serviceEmail = null;
    }
    
    public void sendSms(){
    
    }
    public void sendEmails(final AccountBillDTO accountBillDTO,InvoiceList dto,final String invoieB64) throws MalformedURLException{
        serviceEmail = new EmailServiceProvider("http://192.168.185.90:7006/EmailService/EmailService");
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
        SentDTO sendTo = new SentDTO();
        String[] emails = accountBillDTO.getEmail().split(";");
        for (String ml : emails) {
            ToDto email = new ToDto();
            email.setTo(ml);
            sendTo.getSend().add(email);
        }
        AttachmentsDTO attachments = new AttachmentsDTO();
        AttachmentDto file = new AttachmentDto();
        file.setAttachContent(invoieB64.replace("data:application/pdf;base64,", ""));
        file.setAttachName(dto.getBillingcycleid() + dto.getPrimaryidentity() + ".pdf");
        file.setMimeType("data:application/pdf;base64");
        attachments.getAttachments().add(file);
        serviceEmail.sendMessage("Invoice Eco Factura" + df.format(Calendar.getInstance().getTime()), sendTo, "",
                "Invoice Eco Factura", "Invoice Eco Factura file: : " + dto.getBillingcycleid() + dto.getPrimaryidentity() + ".pdf", attachments);
    }
}
