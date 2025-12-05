package hn.com.tigo.ecofactura.dta;


import hn.com.tigo.ecofactura.utils.BILLLIST.BILLINFO;
import hn.com.tigo.ecofactura.utils.BILLLIST.BILLINFO.BILLRUN.ACCTINFO;
import java.text.ParseException;
import java.util.List;

import hn.com.tigo.ecofactura.utils.ObjectsResume;
import java.util.HashMap;

public class CreateResumeSp {
	public String createSp(String documentDta,final BILLINFO objInvoice,final HashMap<String, String> params) throws ParseException {
		String titleResume=ObjectsResume.getTitleResume(objInvoice);
		
		String nameCLient=objInvoice.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME();
    	if(nameCLient.length()>45) {
    		nameCLient=nameCLient.substring(0, 45);
    	}
    	String address=objInvoice.getBILLRUN().get(0).getACCTPROP().get(0).getADDRESSTYPE().getADDR1();
    	if(address.length()>45) {
    		address=address.substring(0, 45);
    	}
    	String plans=ObjectsResume.getPlans(objInvoice);
    	String detailsPlans=ObjectsResume.getDetailsPlans(objInvoice,params);
    	List<ACCTINFO> subsObj = objInvoice.getBILLRUN().get(0).getACCTINFO();
    	String tableSubs="";
    	if(subsObj.size()<74){
            tableSubs="1  &R\r\n   "+titleResume+"\r\n";
            tableSubs+=ObjectsResume.getSubs(objInvoice,1,subsObj.size());
        }else {
                // MOSTRAR ENTONCES LA PRIMERA PAGINA
                tableSubs="1  &R\r\n   "+titleResume+"\r\n";
                tableSubs+=ObjectsResume.getSubs(objInvoice,1,74);
                int paginasCompletas = (int) ((subsObj.size())-74)/74;
                if(paginasCompletas<1) {
                        tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
                        tableSubs+=ObjectsResume.getSubs(objInvoice,75,subsObj.size());
                }else {
                        int restoRegistros = subsObj.size()-((paginasCompletas*74)+74);
                int contRegistros=74;
                int finRegistrosPagina=0;
                for (int i = 0; i < paginasCompletas; i++) {
                             tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
                                 finRegistrosPagina=contRegistros+74;
                                 tableSubs+=ObjectsResume.getSubs(objInvoice,contRegistros+1,finRegistrosPagina);
                                 contRegistros+=74;
                        }
                if(restoRegistros>0) {
                           tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
                                // CUANTOS QUEDAN
                                finRegistrosPagina+=restoRegistros;
                                tableSubs+=ObjectsResume.getSubs(objInvoice,contRegistros+1,finRegistrosPagina);
                        }
                }
        }
    	tableSubs+=ObjectsResume.getTotalSubs(objInvoice);
    	
    	// SI HAY TABLA CON MINUTOS Y PLANES INT Y VOZ
    	String dataPage3Min = ObjectsResume.getObjectPage3Minutos(objInvoice);
    	
    	String dataPage3Voz = ObjectsResume.getObjectPage3Voz(objInvoice);
    	
    	String dataPage3Int = ObjectsResume.getObjectPage3PlansInt(objInvoice);
        
        String minutosPlanes="1  @R\r\n   "+titleResume+"\r\n";
        
        
        if(dataPage3Min.length()>0) {
        	minutosPlanes+=dataPage3Min+"\r\n";
        }
        
        if(dataPage3Voz.length()>0) {
        	minutosPlanes+=dataPage3Voz+"\r\n \r\n";
        }
        
        if(dataPage3Int.length()>0) {
        	minutosPlanes+=dataPage3Int;
        }
        
            return String.format(documentDta,titleResume
                            ,nameCLient,address,"",plans,detailsPlans
                            ,tableSubs,minutosPlanes);
	}
}
