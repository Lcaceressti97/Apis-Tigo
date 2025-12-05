/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.com.ecofactura.util;

import hn.com.tigo.ecofactura.service.EmailServiceProvider;
import hn.com.tigo.ecofactura.service.KannelAdapterServiceProvider;
import hn.tigo.com.ecofactura.dto.AccountBillDTO;
import hn.tigo.com.ecofactura.dto.InvoiceList;
import hn.tigo.com.ecofactura.dto.NotifyEcoFacturaEmailModel;
import hn.tigo.resources.emailservice.AttachmentDto;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.GeneralResponse;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import tigo.com.invoice.utils.Constants;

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
    public GeneralResponse sendEmails(final List<NotifyEcoFacturaEmailModel> emailRequest,final AccountBillDTO accountBillDTO,InvoiceList dto,final String invoieB64,HashMap<String, String> params) throws MalformedURLException{
        serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER_FACTURA_PROFORMA"));
        SimpleDateFormat df = new SimpleDateFormat(Constants.DATE_FORMAT);
        SentDTO sendTo = new SentDTO();
        String[] emails = accountBillDTO.getEmail().split(";");
        
        if (emailRequest != null) {
			for (NotifyEcoFacturaEmailModel mail : emailRequest) {
				ToDto email = new ToDto();
				email.setTo(mail.getEmail());
				sendTo.getSend().add(email);
			}
		}
		if (dto.getAccountInfo5() != null) {

			if(dto.getAccountInfo5().contains("Unificada")) {
				ToDto email = new ToDto();
				email.setTo(dto.getEmailaddr());
				sendTo.getSend().add(email);
			}else {

				for (String ml : emails) {
					ToDto email = new ToDto();
					email.setTo(ml);
					sendTo.getSend().add(email);
				}
			}
		} else {
			
			for (String ml : emails) {
				ToDto email = new ToDto();
				email.setTo(ml);
				sendTo.getSend().add(email);
			}
		}

        AttachmentsDTO attachments = new AttachmentsDTO();
        AttachmentDto file = new AttachmentDto();
        file.setAttachContent(invoieB64.replace(Constants.BASE_64_DATA, ""));
        file.setAttachName(dto.getBillingcycleid() + dto.getPrimaryidentity() + Constants.PDF_EXTENSION);
        file.setMimeType(Constants.BASE_64_MYME);
        attachments.getAttachments().add(file);
        return serviceEmail.sendMessage(Constants.INVOICE_ECOFACTURA + df.format(Calendar.getInstance().getTime()), sendTo, "",
                Constants.INVOICE_ECOFACTURA, Constants.INVOICE_ECOFACTURA_FILE + dto.getBillingcycleid() + dto.getPrimaryidentity() + Constants.PDF_EXTENSION, attachments);
    }
}
