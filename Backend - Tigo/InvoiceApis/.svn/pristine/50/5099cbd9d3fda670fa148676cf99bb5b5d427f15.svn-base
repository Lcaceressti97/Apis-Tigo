package hn.com.tigo.invoice.service;

import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.soap.SOAPException;

import com.tigo.electronicbilling.service.voucher.v1.schema.GetVoucherType;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;

/**
 * this class is for connect to DEI get voucher api
 * Class DEIServiceProviderGetVoucher.
 * 
 * @author HIGHTECH
 */
public class DEIServiceProviderGetVoucher extends AbstractDriver<GetVoucherType> {
	protected HashMap<String, String> parametros;
	private HttpVoucher http;

	public DEIServiceProviderGetVoucher(final String endPoint, final HashMap<String, String> parametros) throws MalformedURLException, SOAPException {
		super();
		this.parametros = parametros;
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "application/soap+xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		http = new HttpVoucher(endPoint+"?wsdl", httpProperties);
		this.setHttpVoucher(http);
	}
	
	//Method used for obtain a voucher from api
	public String getVoucher(long idReference, final InvoiceUtils utils) throws Exception {		
		try {
 			GetVoucherType body = new GetVoucherType();
			body.setIDCompany(1);
			body.setIDReference(idReference);
			body.setIDSystem(8);
			String request = this.getRequest(body, GetVoucherType.class, "getVoucher");
			request = request.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
			final String response = http.invoke(request, StandardCharsets.UTF_8, utils);
			return response;
		}catch(Exception e) {
			throw new Exception("Error Get Voucher",e);
		}
			
	}
	
	//Get de calendar date from an xml calendar
	@SuppressWarnings("static-access")
	public Calendar getCalendar(XMLGregorianCalendar xmlCalendar) throws ParseException{  
		SimpleDateFormat dateFormat = new SimpleDateFormat(parametros.get("DEI_AMOUNT_DT_FORMAT_CALENDAR"));
	    String fechaString = dateFormat.format(xmlCalendar.toGregorianCalendar().getInstance().getTime());
	    Date fechaDate = dateFormat.parse(fechaString);
	    Calendar calendar = Calendar.getInstance();  
	    calendar.setTime(fechaDate);
	    return calendar;  
	}  
	
	//Get a gregorian calendat from a simple calendar
	public XMLGregorianCalendar getGregoriam(Calendar calendar) throws DatatypeConfigurationException{
		DatatypeFactory dtf = DatatypeFactory.newInstance();
		XMLGregorianCalendar xgc = dtf.newXMLGregorianCalendar(); 
		Calendar cal = Calendar.getInstance();
		xgc.setYear(cal.get(Calendar.YEAR));
		xgc.setDay(cal.get(Calendar.DAY_OF_MONTH));
		xgc.setMonth(cal.get(Calendar.MONTH)+ 1);
		return xgc;
	}
}