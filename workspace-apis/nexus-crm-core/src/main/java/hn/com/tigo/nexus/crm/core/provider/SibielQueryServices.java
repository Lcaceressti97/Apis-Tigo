package hn.com.tigo.nexus.crm.core.provider;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import hn.com.tigo.nexus.crm.services.soap.siebel.queryservice.CuentaCliente;
import hn.com.tigo.nexus.crm.services.soap.siebel.queryservice.CuentaServicio;


@Service
public class SibielQueryServices {

	
	// Methods
	@Autowired
	private Environment env;
	
	public List<CuentaServicio> testSibielQueryService(final String accountCustomer) throws Exception {
		
		List<CuentaServicio> accounts = null;
		String url = env.getProperty("siebel.service");
		
		UtilSoap util = new UtilSoap(url);
		// Construimos el request
		String request = Request.TEST.replace("<?>", accountCustomer);
		//System.out.println(request);
		String response = util.consumeSibielQueryService(request);

		// Buscamos el índice de inicio y fin de la cadena deseada en caso de ERROR
        int startIndex = response.indexOf("<cuentaCliente>");
        int endIndex = response.indexOf("</cuentaCliente>") + "</cuentaCliente>".length();
		
		
		
		if (startIndex != -1 && endIndex != -1) {
			
			// Extraemos la subcadena deseada
            String subString = response.substring(startIndex, endIndex);
            //System.out.println(subString);
            CuentaCliente responseConverter = util.XMLtoConverter(subString);
            //System.out.println(responseConverter);
            
            if(responseConverter!=null) {
            	
            	if(responseConverter.getErrorMessage()!= null && responseConverter.getErrorMessage().equalsIgnoreCase("OK")) {
            		accounts = responseConverter.getCuentasServicioDetail().getCuentaServicio();
            	}else {
            		throw new Exception(responseConverter.getErrorMessage());
            	}
            	
            }else {
            	throw new Exception("Error converter response");
            }
			
		}else {
			
		}
		
		
		return accounts;
		
	}
	
}
