    package hn.com.tigo.invoice.dta;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO;
import hn.com.tigo.invoice.dto.ListenerDistFilePrintDTO;
import hn.com.tigo.invoice.utils.ObjectsNormal;
import java.util.HashMap;

public class CreateNormalSp {

	private int pag_num=0;
	private String value="";
	private String basicPlanCharge="";
	private String additionalCharges="";
	private String taxes="";

	private Double totalPrecioSinIva = 0.0;
    private Double exento = 0.0;
    private Double descuento = 0.0;
    private String totalAPagar="";
    
    //Cuota equipo
    private Double cuota = 0.00;
    private String volumeInit="";
    private String volumeEnd="";
    private String code="";
    private boolean cuotaEquipo = false;
    private int countCuotaEquipo=0;
    
    //Cuota Financiamiento
    private String cuotaFinanciamiento = "0.0";
    private String volumeInitFinanciamiento="";
    private String volumeEndFinanciamiento="";
    private String codeFinanciamiento="";
    private boolean cuotaEquipoFinanciamiento = false;
    Locale locale = new Locale("es", "ES");
	SimpleDateFormat dfp = new SimpleDateFormat("dd MMM", locale);
    
    public static String spaceItems(String st1,String st2,String st3,String st4,String st5,String st6,String st7) {
		String nLine="";
		st1=String.format("%1$-60s", st1);
		st2=String.format("%1$11s", st2);
		st3=String.format("%1$11s", st3);
		st4=String.format("%1$11s", st4);
		st5=String.format("%1$11s", st5);
		st6=String.format("%1$10s", st6);
		
	    nLine+="   "+st1+st2+" $"+st3+"  $"+st4+"  $"+st5+" $"+st6+"  "+st7+"\r\n";
		return nLine;
	}
    
    public static String spaceLlamadas(String st1,String st2,String st3,String st4,String st5,String st6,String st7) {
		String nLine="";
		st5=String.format("%1$7s", st5);
		st3=String.format("%1$-16s", st3);
		st7=String.format("%1$5s", st7).replace(" ", "0");
		//  14 Jan CBSC 50495742672      09:35:25 00001:04 N   0.000
	    nLine+=st1+" "+st2+" "+st3+" "+st4+" "+st5+" "+st6+"   "+st7+"0";
		return nLine;
	}
    
	public String[] createSp(String documentDta, final BILLINFO objBill, final ListenerDistFilePrintDTO dtoNormal,final boolean isExo, final HashMap<String, String> params,InvoiceUtils utils)
			throws TransformerFactoryConfigurationError, Exception {
		String[] arrayReturn = new String[2];
		String fullName = "";
		if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
			fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME();
		} else {
			fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME();
		}
		String cellPhoneNumber = "";
		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
					.getPRIMARYIDENTIFIER();
		} else if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
					.getPRIMARYIDENTIFIER();
		} else if (!""
				.equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())) {
			cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
		} else {
			cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE();
		}
		String rtn = "";
		
		if("".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN()) || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN() == null || "0".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN())) {
			rtn = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
			rtn = rtn.replace("CCHN", "");
			rtn = rtn.replace("NIHN", "");
			rtn = rtn.replace("ASHN", "");
		}else {
			rtn = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
			rtn = rtn.replace("CCHN", "");
			rtn = rtn.replace("NIHN", "");
			rtn = rtn.replace("ASHN", "");
		}
		if ("".equals(rtn)) {
			rtn = "N/A";
		}
		String email = (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE()
				.getEMAILADDR() == null ? "N/A"
						: objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE()
								.getEMAILADDR());
		String address = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1();
		if (address == null) {
			address = "N/A";
		}
		if ("".equals(address)) {
			address = "N/A";
		}
		if ("".equals(address.trim())) {
			address = "N/A";
		}
		String paydayLimit;
		String dateOfIssue;
		String billNumber;
		String billedPeriod;
		String cai;
		Locale locale = new Locale("es", "ES");
		SimpleDateFormat df = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", locale);
		SimpleDateFormat dfp = new SimpleDateFormat("dd-MMM-yyyy", locale);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		Calendar dateEmi = Calendar.getInstance();
		dateEmi.setTime(sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getINVOICEDATE()));
		if(isExo) {
			dateEmi.set(Calendar.DAY_OF_MONTH, Integer.valueOf(params.get("DAY_OF_ISSUE")));
		}else {
			dateEmi.add(Calendar.DAY_OF_MONTH, -1);
		}
		Calendar dateDue = Calendar.getInstance();
		dateDue.setTime(sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getDUEDATE()));
		dateDue.add(Calendar.DAY_OF_MONTH, -1);
		paydayLimit = df.format(dateDue.getTime());
		dateOfIssue = df.format(dateEmi.getTime());
		billNumber = dtoNormal.getNoFactura();
		Date periodInit = sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getFROMDATE());
		Date periodEnd = sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getTODATE());
		Calendar periodEndC = Calendar.getInstance();
		periodEndC.setTime(periodEnd);
		periodEndC.add(Calendar.DAY_OF_MONTH, -1);
		billedPeriod = "Del " + dfp.format(periodInit) + " al " + dfp.format(periodEndC.getTime());
		cai = dtoNormal.getCai();
		valuesPay(objBill);
		String amounts = "";
//        InvoiceUtils utils = new InvoiceUtils();
		amounts+="    "+String.format("%1$18s", value)+"\r\n";
		amounts+="   $"+String.format("%1$18s", utils.roundOutDecimal(Double.valueOf(basicPlanCharge)+Double.valueOf(additionalCharges),2))+"\r\n";
		amounts+="   $"+String.format("%1$18s", taxes) + "\r\n";
		amounts+="    "+String.format("%1$18s", ".");
		String correExento = "";
		String correConstExonerado = "";
		String carnetDiplomatico = "";
		boolean exonerado = false;
		boolean diplomatico = false;
		
		if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
			if ("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
					diplomatico = true;
					carnetDiplomatico = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", "");
				}
			}
		} else {
			if ("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				exonerado = true;
				if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
					if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~").length > 1) {
						correExento = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0];
						correConstExonerado = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[1];
					}
				}
			}
		}
		/*if ("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
			exonerado = true;
			if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]!=null && objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[1]!=null) {
				correExento = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0];
				correConstExonerado = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[1];
			}else {
				throw new Exception("Error xml, ACCOUNTINFO1");
			}
		}*/
		/**if ("D".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
			diplomatico = true;
			carnetDiplomatico = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[2];
		}*/
		String itemsSP = planSubTotalDescription(objBill, utils);	
		String totalSP="   "+String.format("%1$-86s", "Total")+"$"+String.format("%1$11s", utils.formatAmount(totalPrecioSinIva))+"  $"+String.format("%1$11s", "0.00")+" $"+String.format("%1$10s", utils.roundOutDecimal(totalPrecioSinIva - descuento, 2));
		
		/*String totalSP = "   Total                                                                                 $" + 
					utils.space(String.valueOf(utils.formatAmount(totalPrecioSinIva)), 11 - String.valueOf(utils.formatAmount(totalPrecioSinIva)).length()) + "  $" +
					utils.space("0.00", 11 - "0.00".length()) + "  $" + 
					utils.space(utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - descuento, 2)), 10 - 
					utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - descuento, 2)).length());*/
		String detailSP = planTotalDescription(objBill, utils);
		String fileText = String.format(documentDta, fullName, cellPhoneNumber, rtn, email, address, ".", paydayLimit,
				dateOfIssue, billNumber, billedPeriod, cai, amounts, itemsSP, totalSP, detailSP, exonerado?correExento:".", exonerado?correConstExonerado:".", diplomatico?carnetDiplomatico:".", "", dtoNormal.getDeadLine(),dtoNormal.getDeiNumberStart(),
				dtoNormal.getDeiNumberEnd(), callRegistrySP(objBill, utils, cellPhoneNumber, billNumber));
		arrayReturn[0]=fileText.replace("<REPLACE>", "%");
		arrayReturn[1]=String.valueOf(this.pag_num);
		return arrayReturn;
		//return InvoiceConstantListener.INIT_DOC_DTA+fileText.replace("<REPLACE>", "%");
	}
	
	private String callRegistrySP(final BILLINFO objBill, final InvoiceUtils utils, final String subs, final String invoiceNo) throws ParseException {
		String callSP = "";
		boolean validCall = false;
		List<String> allMinutos= new ArrayList<String>();
		List<Calls> minIcluPlan = new ArrayList<Calls>(), freeInternationalCall = new ArrayList<Calls>(), minAdicionalesTigo = new ArrayList<Calls>(),
                minTigoFijoAdicional = new ArrayList<Calls>(), minAdicionalOtrosOperadores = new ArrayList<Calls>(), minNumerosAsterisco = new ArrayList<Calls>(),
                minDestinosInternacionales = new ArrayList<Calls>(),minDestinosInternacionalesIncluPlan = new ArrayList<Calls>(), 
                minTigoFijo = new ArrayList<Calls>(), minTigoFijoOtrosOperadores = new ArrayList<Calls>();
        
        Double montoMinIcluPlan = 0.0, montoFreeInternationalCall = 0.0, montoMinAdicionalesTigo = 0.0,
                montoMinTigoFijoAdicional = 0.0, montoMinAdicionalOtrosOperadores = 0.0, montoMinNumerosAsterisco = 0.0, montoMinDestinosInternacionales = 0.0, montoMinDestinosInternacionalesIncluPlan = 0.0, 
                montoMinTigoFijo = 0.0, montoMinTigoFijoOtrosOperadores = 0.0;
       
        long tiempoMinIcluPlan = 0, tiempoFreeInternationalCall = 0, tiempoMinAdicionalesTigo = 0,
                tiempoMinTigoFijoAdicional = 0, tiempoMinAdicionalOtrosOperadores = 0, tiempoMinNumerosAsterisco = 0, tiempoMinDestinosInternacionales = 0, tiempoMinDestinosInternacionalesIncluPlan = 0,
                tiempoMinTigoFijo = 0, tiempoMinTigoFijoOtrosOperadores = 0;
        if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
            for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY calls : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getDETAILCHARGE().getCDRDISPLAYCATEGORY()) {
            	String tiempoBaseGlobal = "";
                String[] tiempoSeparadoGlobal;
                long tiempoMinutosGlobal = 0;
                String duracionGlobal="";
            	if ("Minutos Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        //dfp.format(beginDate)
                        //utils.dfcbsFecha.format(fechaCBS)
                       // spaceLlamadas(dfp.format(fechaCBS), "CBSC", "CBSC", "CBSC", "CBSC", "CBSC", "CBSC");
                        
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        //allMinutos.add(new Calls(dfp.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"1",false));
                        minIcluPlan.add(new Calls(dfp.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"1",false));
                        montoMinIcluPlan = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos Incluidos en Plan")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Free International Call".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        freeInternationalCall.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"2",false));
                        montoFreeInternationalCall = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoFreeInternationalCall = tiempoFreeInternationalCall + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Free International Call")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales a Tigo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minAdicionalesTigo.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"3",false));
                        montoMinAdicionalesTigo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos Adicionales a Tigo")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Min.Tigo-Fijo Adicional".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijoAdicional.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"4",false));
                        montoMinTigoFijoAdicional = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min.Tigo-Fijo Adicional")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Otros Operadores".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":").replace(" ", "0");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos);
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minAdicionalOtrosOperadores.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"5",false));
                        montoMinAdicionalOtrosOperadores = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adic. Otros Operadore")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos a Números Asterisco".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minNumerosAsterisco.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"6",false));
                        montoMinNumerosAsterisco = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos a Números Asterisco")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Destinos Internacionales".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minDestinosInternacionales.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"7",false));
                        montoMinDestinosInternacionales = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Destinos Internacional")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Internacionales Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minDestinosInternacionalesIncluPlan.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"8",false));
                        montoMinDestinosInternacionalesIncluPlan = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinDestinosInternacionalesIncluPlan = tiempoMinDestinosInternacionalesIncluPlan + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Inter. Incluidos en Plan")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Tigo-Fijo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijo.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"9",false));
                        montoMinTigoFijo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijo + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijo = tiempoMinTigoFijo + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adicionales Tigo-Fijo")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Otros Operadores Fijos".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijoOtrosOperadores.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"10",false));
                        montoMinTigoFijoOtrosOperadores = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijoOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijoOtrosOperadores = tiempoMinTigoFijoOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adic. Otros Oper. Fijos")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
            }
        } else if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
            for (CDRDISPLAYCATEGORY calls : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getDETAILCHARGE().getCDRDISPLAYCATEGORY()) {
            	String tiempoBaseGlobal = "";
                String[] tiempoSeparadoGlobal;
                long tiempoMinutosGlobal = 0;
                String duracionGlobal="";
            	if ("Minutos Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minIcluPlan.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"1",false));
                        montoMinIcluPlan = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos Incluidos en Plan")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Free International Call".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        freeInternationalCall.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"2",false));
                        montoFreeInternationalCall = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoFreeInternationalCall = tiempoFreeInternationalCall + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Free International Call")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales a Tigo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minAdicionalesTigo.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"3",false));
                        montoMinAdicionalesTigo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos Adicionales a Tigo")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Min.Tigo-Fijo Adicional".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijoAdicional.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"4",false));
                        montoMinTigoFijoAdicional = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min.Tigo-Fijo Adicional")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Otros Operadores".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minAdicionalOtrosOperadores.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"5",false));
                        montoMinAdicionalOtrosOperadores = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adic. Otros Operadores")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos a Números Asterisco".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minNumerosAsterisco.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"6",false));
                        montoMinNumerosAsterisco = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Minutos a Números Asterisco")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Destinos Internacionales".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minDestinosInternacionales.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"7",false));
                        montoMinDestinosInternacionales = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Destinos Internacional")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Internacionales Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minDestinosInternacionalesIncluPlan.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"8",false));
                        montoMinDestinosInternacionalesIncluPlan = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinDestinosInternacionalesIncluPlan = tiempoMinDestinosInternacionalesIncluPlan + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Inter. Incluidos en Plan")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Tigo-Fijo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijo.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"9",false));
                        montoMinTigoFijo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijo + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijo = tiempoMinTigoFijo + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adicionales Tigo-Fijo")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
                if ("Minutos Adicionales Otros Operadores Fijos".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                    for (CDRINFO cdrs : calls.getCDRINFO()) {
                        String msisdn = "";
                        String duracion = "";
                        Date fechaCBS = utils.dfcbs.parse(cdrs.getSTARTTIME());
                        msisdn = cdrs.getOTHERNUM();
                        String tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(".", ":");
                        String[] tiempoSeparado = tiempoBase.split(":");
                        long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                        tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                        duracion=String.format("%1$4s", tiempoSeparado[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutos).replace(" ", "0");
                        /*if (tiempoMinutos < 10) {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                        } else {
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                        }*/
                        allMinutos.add(spaceLlamadas(dfp.format(fechaCBS), "CBSC", msisdn, utils.dfcbsHora.format(fechaCBS), duracion, "N",utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2))));
                        minTigoFijoOtrosOperadores.add(new Calls(utils.dfcbsFecha.format(fechaCBS), utils.dfcbsHora.format(fechaCBS), msisdn, duracion,utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()),2)),"10",false));
                        montoMinTigoFijoOtrosOperadores = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoMinTigoFijoOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),2)));
                        tiempoMinTigoFijoOtrosOperadores = tiempoMinTigoFijoOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        validCall = true;
                    }
                    tiempoBaseGlobal = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
                    tiempoSeparadoGlobal = tiempoBaseGlobal.split(":");
                    tiempoMinutosGlobal = 60 * Long.valueOf(tiempoSeparadoGlobal[0]);
                    tiempoMinutosGlobal = tiempoMinIcluPlan - tiempoMinutosGlobal;
                    duracionGlobal=String.format("%1$4s", tiempoSeparadoGlobal[0]).replace(" ", "0")+":"+String.format("%1$2s", tiempoMinutosGlobal).replace(" ", "0");
                    allMinutos.add(" "+String.format("%1$-28s", "Min. Adic. Otros Oper. Fijos")+"         "+String.format("%1$7s",duracionGlobal).replace(" ", "0"));
                }
            }
        }
        ObjectsNormal objects= new ObjectsNormal();
        String[] callsPages=objects.getPagesCalls(allMinutos,subs,invoiceNo);
        
        this.pag_num+=Integer.valueOf(callsPages[1]);
        
        String duracion = "";
        String tiempoBase = "";
        String[] tiempoSeparado;
        long tiempoMinutos = 0;
        if(validCall) {
        	callSP = callSP + "1\r\n" ;
        	callSP = callSP + "          F1\r\n" ;
        	callSP = callSP + "1  &\r\n" ;
        	callSP = callSP + "   (504)" + subs + "\r\n";
        	callSP = callSP + "   " + invoiceNo + "\r\n";
        }
        int contadorFilas = 1;
        LinkedHashMap<String, String> mapUni =new LinkedHashMap<String, String>();
        if (!minIcluPlan.isEmpty()) {
            tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinIcluPlan - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinIcluPlan = utils.roundOutDecimal(montoMinIcluPlan, 2);
            for (Calls call : minIcluPlan) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {

            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas))+spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	// MINUTOS INCLUIDOS EN PLAN           1105:39
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Minutos Incluidos en Plan")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal("TOTAL Minutos Incluidos en Plan", 38 - " TOTAL Minutos Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinIcluPlan)), 9 - String.valueOf(utils.formatAmount(montoMinIcluPlan)).length()));
        	}else {
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Incluidos en Plan", 38 - " TOTAL Minutos Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinIcluPlan)), 9 - String.valueOf(utils.formatAmount(montoMinIcluPlan)).length()));
        		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas))+"  "+String.format("%1$-28s", "Minutos Incluidos en Plan")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//String.format("%1$-35s", "  TOTAL Minutos Incluidos en Plan");
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!freeInternationalCall.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoFreeInternationalCall) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoFreeInternationalCall - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoFreeInternationalCall = utils.roundOutDecimal(montoFreeInternationalCall, 2);
            for (Calls call : freeInternationalCall) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas))+spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Free International Call")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Free International Call ", 38 - " TOTAL Free International Call ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoFreeInternationalCall)), 9 - String.valueOf(utils.formatAmount(montoFreeInternationalCall)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Free International Call")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Free International Call ", 38 - " TOTAL Free International Call ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoFreeInternationalCall)), 9 - String.valueOf(utils.formatAmount(montoFreeInternationalCall)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!minAdicionalesTigo.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinAdicionalesTigo) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinAdicionalesTigo - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinAdicionalesTigo = utils.roundOutDecimal(montoMinAdicionalesTigo, 2);
            for (Calls call : minAdicionalesTigo) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Minutos Adicionales a Tigo")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Adicionales a Tigo ", 38 - " TOTAL Minutos Adicionales a Tigo ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinAdicionalesTigo)), 9 - String.valueOf(utils.formatAmount(montoMinAdicionalesTigo)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) + "  "+String.format("%1$-28s", "Minutos Adicionales a Tigo")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Adicionales a Tigo ", 38 - " TOTAL Minutos Adicionales a Tigo ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinAdicionalesTigo)), 9 - String.valueOf(utils.formatAmount(montoMinAdicionalesTigo)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!minTigoFijoAdicional.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinTigoFijoAdicional) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinTigoFijoAdicional - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinTigoFijoAdicional = utils.roundOutDecimal(montoMinTigoFijoAdicional, 2);
            for (Calls call : minTigoFijoAdicional) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) + spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min.Tigo-Fijo Adicional")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Min.Tigo-Fijo Adicional", 38 - " TOTAL Min.Tigo-Fijo Adicional".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijoAdicional)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijoAdicional)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Min.Tigo-Fijo Adicional")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Min.Tigo-Fijo Adicional", 38 - " TOTAL Min.Tigo-Fijo Adicional".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijoAdicional)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijoAdicional)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!minAdicionalOtrosOperadores.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinAdicionalOtrosOperadores) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinAdicionalOtrosOperadores - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinAdicionalOtrosOperadores = utils.roundOutDecimal(montoMinAdicionalOtrosOperadores, 2);
            for (Calls call : minAdicionalOtrosOperadores) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min. Adic. Otros Operadores")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Adicionales Otros Operadores", 38 - " TOTAL Minutos Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinAdicionalOtrosOperadores)), 9 - String.valueOf(utils.formatAmount(montoMinAdicionalOtrosOperadores)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas),  mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Min. Adic. Otros Operadore")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Adicionales Otros Operadores", 38 - " TOTAL Minutos Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinAdicionalOtrosOperadores)), 9 - String.valueOf(utils.formatAmount(montoMinAdicionalOtrosOperadores)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!minNumerosAsterisco.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinNumerosAsterisco) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinNumerosAsterisco - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinNumerosAsterisco = utils.roundOutDecimal(montoMinNumerosAsterisco, 2);
            for (Calls call : minNumerosAsterisco) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Minutos a Números Asterisco")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos a Números Asterisco ", 38 - " TOTAL Minutos a Números Asterisco ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinNumerosAsterisco)), 9 - String.valueOf(utils.formatAmount(montoMinNumerosAsterisco)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Minutos a Números Asterisco")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos a Números Asterisco ", 38 - " TOTAL Minutos a Números Asterisco ".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinNumerosAsterisco)), 9 - String.valueOf(utils.formatAmount(montoMinNumerosAsterisco)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
            ////////////////////////////////////////////////////////////////////
        if (!minDestinosInternacionales.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinDestinosInternacionales) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinDestinosInternacionales - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinDestinosInternacionales = utils.roundOutDecimal(montoMinDestinosInternacionales, 2);
            for (Calls call : minDestinosInternacionales) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) + spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min. Destinos Internacional")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Destinos Internacionales", 38 - " TOTAL Minutos Destinos Internacionales".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinDestinosInternacionales)), 9 - String.valueOf(utils.formatAmount(montoMinDestinosInternacionales)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) + "  "+String.format("%1$-28s", "Min. Destinos Internacional")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Destinos Internacionales", 38 - " TOTAL Minutos Destinos Internacionales".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinDestinosInternacionales)), 9 - String.valueOf(utils.formatAmount(montoMinDestinosInternacionales)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
        ////////////////////////////////////////////////////////////////////
        if (!minDestinosInternacionalesIncluPlan.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinDestinosInternacionalesIncluPlan) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinDestinosInternacionalesIncluPlan - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinDestinosInternacionalesIncluPlan = utils.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan, 2);
            for (Calls call : minDestinosInternacionalesIncluPlan) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		////mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min. Inter. Incluidos en Plan")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Internacionales Incluidos en Plan", 38 - " TOTAL Minutos Internacionales Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinDestinosInternacionalesIncluPlan)), 9 - String.valueOf(utils.formatAmount(montoMinDestinosInternacionalesIncluPlan)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) + "  "+String.format("%1$-28s", "Min. Inter. Incluidos en Plan")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Internacionales Incluidos en Plan", 38 - " TOTAL Minutos Internacionales Incluidos en Plan".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinDestinosInternacionalesIncluPlan)), 9 - String.valueOf(utils.formatAmount(montoMinDestinosInternacionalesIncluPlan)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
        ////////////////////////////////////////////////////////////////////
        if (!minTigoFijo.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinTigoFijo) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinTigoFijo - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinTigoFijo = utils.roundOutDecimal(montoMinTigoFijo, 2);
            for (Calls call : minTigoFijo) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min. Adicionales Tigo-Fijo")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Adicionales Tigo-Fijo", 38 - " TOTAL Minutos Adicionales Tigo-Fijo".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijo)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijo)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Min. Adicionales Tigo-Fijo")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Adicionales Tigo-Fijo", 38 - " TOTAL Minutos Adicionales Tigo-Fijo".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijo)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijo)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
        ////////////////////////////////////////////////////////////////////
        if (!minTigoFijoOtrosOperadores.isEmpty()) {
        	tiempoBase = String.valueOf(utils.formatAmount(Double.valueOf(tiempoMinTigoFijoOtrosOperadores) / 60)).replace(".", ":");
            tiempoSeparado = tiempoBase.split(":");
            tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
            tiempoMinutos = tiempoMinTigoFijoOtrosOperadores - tiempoMinutos;
            if (tiempoMinutos < 10) {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
            } else {
                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":" + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
            }
            montoMinTigoFijoOtrosOperadores = utils.roundOutDecimal(montoMinTigoFijoOtrosOperadores, 2);
            for (Calls call : minTigoFijoOtrosOperadores) {
            	if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            		mapUni.put(String.valueOf(contadorFilas),spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}else {
            		mapUni.put(String.valueOf(contadorFilas),mapUni.get(String.valueOf(contadorFilas)) +spaceLlamadas(call.getDateCall(), "CBSC", call.getDestinationCall(), call.getHourCall(), call.getDurationCall(), "N",call.getValeCall()));
            		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + " " + call.getDateCall() + " CBSC " + call.getDestinationCall() + "         " + call.getHourCall() + " " + call.getDurationCall() + " N " + utils.space(call.getValeCall(), 9 - call.getValeCall().length()));
            	}
            	contadorFilas = contadorFilas + 1;
            	if(contadorFilas==45) {
            		contadorFilas = 1;
            	}
            			
			}
            if(mapUni.get(String.valueOf(contadorFilas)) == null) {
            	mapUni.put(String.valueOf(contadorFilas), "  "+String.format("%1$-28s", "Min. Adic. Otros Oper. Fijos")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), utils.spaceFinal(" TOTAL Minutos Adicionales Otros Operadores Fijos", 38 - " TOTAL Minutos Adicionales Otros Operadores Fijos".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijoOtrosOperadores)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijoOtrosOperadores)).length()));
        	}else {
        		mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) +"  "+String.format("%1$-28s", "Min. Adic. Otros Oper. Fijos")+"         "+String.format("%1$7s",duracion).replace(" ", "0"));
        		//mapUni.put(String.valueOf(contadorFilas), mapUni.get(String.valueOf(contadorFilas)) + utils.spaceFinal(" TOTAL Minutos Adicionales Otros Operadores Fijos", 38 - " TOTAL Minutos Adicionales Otros Operadores Fijos".length()) + duracion + "  " + utils.space(String.valueOf(utils.formatAmount(montoMinTigoFijoOtrosOperadores)), 9 - String.valueOf(utils.formatAmount(montoMinTigoFijoOtrosOperadores)).length()));
        	}
            contadorFilas = contadorFilas + 1;
        	if(contadorFilas==45) {
        		contadorFilas = 1;
        	}
        }
        for (Entry<String, String> obj2 : mapUni.entrySet()) {
        	callSP = callSP + obj2.getValue() + "\r\n";
        }
		return callsPages[0];
	}
	
	public String planSubTotalDescription(final BILLINFO objBill, final InvoiceUtils utils) {
        List<Description> description = new ArrayList<Description>();
        boolean exonerado = false;
        String itemsSP = "";
        int count = 0 ;
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        
        for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
            for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
            	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
            		obj.setCHGFEEWOTAX("0.00");
            	}
            	if("0".equalsIgnoreCase(obj.getCHGFEEWTAX())) {
            		obj.setCHGFEEWTAX("0.00");
            	}
            	if (obj.getDESC().contains("Cuota Equipo")) {
            		if(Double.valueOf(obj.getCHGFEEWTAX())>0.0) {
	            		cuota+=Double.valueOf(obj.getCHGFEEWTAX());
	            		volumeInit = obj.getCYCLES();
	            		volumeEnd= obj.getTOTALCYCLES();
	            		code = obj.getDESC();
	            		code = code.replace("replace", "(" + volumeInit + "/" + volumeEnd + ")");
	            		cuotaEquipo =  true;
	            		countCuotaEquipo++;
            		}
            	}else if (obj.getDESC().contains("Cuota Financiamiento")){
            		if(Double.valueOf(obj.getCHGFEEWTAX())>0.0 && !cuotaEquipoFinanciamiento) {
	            		cuotaFinanciamiento = String.valueOf(Double.valueOf(obj.getCHGFEEWTAX()) + Double.valueOf(cuotaFinanciamiento));
	            		volumeInitFinanciamiento = obj.getCYCLES();
	            		volumeEndFinanciamiento= obj.getTOTALCYCLES();
	            		codeFinanciamiento = obj.getDESC();
	            		codeFinanciamiento = codeFinanciamiento.replace("replace", "(" + volumeInitFinanciamiento + "/" + volumeEndFinanciamiento + ")");
	            		cuotaEquipoFinanciamiento =  true;
            		}
            	}else if(obj.getDESC().contains("Recargo por Mora")) {
            		description.add(new Description(obj.getDESC().toString(), "1", obj.getCHGFEEWOTAX() + "00", obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"E":"E"));
            		exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
            		totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
            	}else if(obj.getDESC().contains("Cuota financiamiento arreglo de pago pendiente")) {
            		description.add(new Description(obj.getDESC().toString(), "1", obj.getCHGFEEWOTAX() + "00", obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(E)":"(E)"));
            		exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
            		totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
            	}else if(obj.getDISPFEEITEMGROUP().contains("C_GPRS_FREE")){
            		continue;
            	}else {
	                String priceUnit = "";
	                if (Double.valueOf(obj.getCHGFEEWOTAX()) > 0) {
	                	String cantidad;
	                    totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
	                    if("".equalsIgnoreCase(obj.getDURATIONVOLUME())) {
	                    	if("B2B Licencias".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
	                    		if ("C_CORPORATE_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                    			//TODO
	                    			if(obj.getDESC().contains("_x")) {
		                    			cantidad = obj.getDESC().split("_x")[1];
		                    			obj.setDESC(obj.getDESC().split("_x")[0]);
		                    			cantidad = String.valueOf(Long.valueOf(cantidad) * Long.valueOf(obj.getQUANTITY()));
			                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(cantidad), 4));
	                    			}else {
	                    				cantidad = obj.getQUANTITY();
			                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    			}
	                    		}else {
	                    			cantidad = obj.getQUANTITY();
		                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    		}
	                    	}else {
	                    		cantidad = obj.getQUANTITY();
	                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    	}
	                    }else {
	                    	cantidad = obj.getDURATIONVOLUME();
	                    	if(cantidad.contains("Seconds")) {
	                    		cantidad =cantidad.replace("Seconds", "");
	                    		cantidad = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cantidad)/60, 2));
	                    		
	                    		String tiempoBase = String.valueOf(cantidad);
	                            String [] tiempoSeparado = tiempoBase.split("\\.");
	                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
	                            tiempoMinutos = Long.valueOf(obj.getDURATIONVOLUME().replace("Seconds", "")) - tiempoMinutos;
	                            if (tiempoMinutos < 10) {
	                            	cantidad = tiempoSeparado[0] + ".0" + tiempoMinutos;
	                            } else {
	                            	cantidad = tiempoSeparado[0] + "." + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
	                            }
	                    	}else if (cantidad.contains("Items")) {
	                    		cantidad =cantidad.replace("Items", "");
	                    	}else {
	                    		cantidad = obj.getQUANTITY();
	                    	}
	                    	priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(cantidad), 4));
	                    }
	                    if (Double.valueOf(priceUnit) > 0) {
	                        String[] completeDecimal = priceUnit.split("\\.");
	                        priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                        priceUnit = String.valueOf(utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4)));
	                    } else {
	                        priceUnit = "0.0000";
	                    }
	                    if ("C_OTHER_CHARGES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                        exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
	                        description.add(new Description(obj.getDESC().toString(), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"E":"E"));
	                    }else{
	                        description.add(new Description(obj.getDESC().toString(), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"E":"G"));
	                    }
	                } else if (Double.valueOf(obj.getCHGFEEWOTAX()) < 0) {
	                    String[] completeDecimal = obj.getCHGFEEWOTAX().split("\\.");
	                    description.add(new Description("(-) " + obj.getDESC().toString(), obj.getQUANTITY(), completeDecimal[0].replace("-", "") + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length()), "0.00", obj.getCHGFEEWOTAX().replace("-", ""), obj.getCHGFEEWOTAX().replace("-", ""), exonerado?"E":"E"));
	                    descuento = descuento + Double.valueOf(obj.getCHGFEEWOTAX().replace("-", ""));
	                }
	                if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                		obj.setCHGFEEWOTAX("0.00");
	                	}
	                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                        priceUnit = "0.0000";
	                        totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
	                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"E":"G"));
	                    }
	                }
	               if ("C_SMS_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                		obj.setCHGFEEWOTAX("0.00");
	                	}
	                	if("C_SUPP_SMS".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			count = count + 1;
	                			itemsSP = itemsSP + "   " + obj.getDESC().toString() + "\r\n";
		                    }
	                	}
	                }
	                
	                if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if ("C_VOICE_FREE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
		                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
		                		obj.setCHGFEEWOTAX("0.00");
		                	}
		                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
		                    	String cantidad = obj.getDURATIONVOLUME();
		                    	if(cantidad.contains("Seconds")) {
		                    		cantidad =cantidad.replace("Seconds", "");
		                    		cantidad = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cantidad)/60, 2));
		                    		
		                    		String tiempoBase = String.valueOf(cantidad);
		                            String [] tiempoSeparado = tiempoBase.split("\\.");
		                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
		                            tiempoMinutos = Long.valueOf(obj.getDURATIONVOLUME().replace("Seconds", "")) - tiempoMinutos;
		                            if (tiempoMinutos < 10) {
		                            	cantidad = tiempoSeparado[0] + ".0" + tiempoMinutos;
		                            } else {
		                            	cantidad = tiempoSeparado[0] + "." + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
		                            }
		                    	}else if (cantidad.contains("Items")) {
		                    		cantidad =cantidad.replace("Items", "");
		                    	}else {
		                    		cantidad = obj.getQUANTITY();
		                    	}
		                        priceUnit = "0.0000";
		                        totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
		                        description.add(new Description(obj.getDESC().toString(), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"E":"G"));
		                    }
		                }
	                	if("C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			count = count + 1;
	                			itemsSP = itemsSP + "   " + obj.getDESC().toString() + "\r\n";
		                    }
	                	}else if("C_PRIMARY_OFFERING".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			count = count + 1;
	                			itemsSP = itemsSP + "   " + obj.getDESC().toString() + "\r\n";
		                    }
	                	}else if("C_SUPP_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			count = count + 1;
	                			itemsSP = itemsSP + "   " + obj.getDESC().toString() + "\r\n";
		                    }
	                	}
	                }
            	}
            }
        }
        Double tax = 0.0;
		Double taxRifas = 0.0;
		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
			if(taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
			if(taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
		}
		if(taxRifas  > 0.0) {
			String priceUnit = String.valueOf(taxRifas);
			String[] completeDecimal = priceUnit.split("\\.");
            priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
            priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
			description.add(new Description("5% Rifas y Premios ", "1", priceUnit, utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)), "0.00", utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)), exonerado?"E":"G"));
			totalPrecioSinIva = totalPrecioSinIva + Double.valueOf(utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)));
		}
		
        for (Description cellDescription : description) {
        	count = count + 1;
        	String cant = cellDescription.getQuantityData();
        	if(cant.contains(".")) {
        		cant = cellDescription.getQuantityData();
        	}else {
        		cant = cellDescription.getQuantityData() + ".00";
        	}
        	
        	itemsSP+="";
        	itemsSP+=spaceItems(cellDescription.getDescriptionData(),cant, 
        						cellDescription.getPriceData(), 
			        			cellDescription.getSubTotalData(), 
			        			cellDescription.getDiscountData(), 
			        			cellDescription.getTotal(), 
			        			cellDescription.getType());
        	/*itemsSP = itemsSP + "   " + utils.spaceFinal(cellDescription.getDescriptionData(), 61 - cellDescription.getDescriptionData().length()) + 
        			utils.space(cant, 10 - cant.length()) + " $" + 
        			utils.space(cellDescription.getPriceData(), 11 - cellDescription.getPriceData().length()) + "  $" + 
        			utils.space(cellDescription.getSubTotalData(), 11 - cellDescription.getSubTotalData().length()) + "  $" + 
        			utils.space(cellDescription.getDiscountData(), 11 - cellDescription.getDiscountData().length()) + " $" + 
        			utils.space(cellDescription.getTotal(), 10 - cellDescription.getTotal().length()) + "  " + 
        			cellDescription.getType() + "\r\n";*/
        }
        if (count > 0 && count!=20) {
			for (int i = count; i < 20; i++) {
				if(i<19) {
					itemsSP+="   .\r\n";
				}else {
					itemsSP+="   .";
				}
			}
		}
        return itemsSP;
    }
	
	public String planTotalDescription(final BILLINFO objBill, final InvoiceUtils utils) {
		String detailSP = "";
        Double iva = 0.0;
        Double taxRifas = 0.0;
        Double taxRifasTotal = 0.0;
        boolean exonerado = false;
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
            if (taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
                iva = utils.roundOutDecimal(iva + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
            }
            if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
                taxRifas = utils.roundOutDecimal(taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
                taxRifasTotal = taxRifas;
            }
        }
        Double tasaCambio = Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE());
        taxRifasTotal = taxRifasTotal * tasaCambio;
        String valorNumeros = String.valueOf(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2));
        String separador = Pattern.quote(".");
        String[] numeroDecimal = valorNumeros.split(separador);
        valorNumeros = utils.cantidadConLetra(numeroDecimal[0]);
        detailSP = detailSP + "   Subtotal                                                                                                                          $"  + utils.space(String.valueOf(utils.formatAmount(totalPrecioSinIva)), 11 - String.valueOf(utils.formatAmount(totalPrecioSinIva)).length())+ "\r\n";
        detailSP = detailSP + "   (-)Descuentos y Rebajas Otorgados                                                                                                 $"  + utils.space(utils.formatAmount(utils.roundOutDecimal(descuento,2)), 11 - utils.formatAmount(utils.roundOutDecimal(descuento,2)).length())+ "\r\n";
        detailSP = detailSP + "   Valores Exentos                                                                                                                   $"  + utils.space(utils.formatAmount(utils.roundOutDecimal(exento,2)), 11 - utils.formatAmount(utils.roundOutDecimal(exento,2)).length())+ "\r\n";
        detailSP = detailSP + "   Valores Exonerados                                                                                                                $"  + utils.space((exonerado?String.valueOf(utils.formatAmount(totalPrecioSinIva-utils.roundOutDecimal(exento,2))):"0.00"), 11 - (exonerado?String.valueOf(utils.formatAmount(totalPrecioSinIva-utils.roundOutDecimal(exento,2))):"0.00").length())+ "\r\n";
        detailSP = detailSP + "   Valores Alicuota Tasa Cero                                                                                                        $"  + utils.space("0.00", 11 - "0.00".length())+ "\r\n";
        detailSP = detailSP + "   Valores Gravables 15% ISV                                                                                                         $"  + utils.space((exonerado?"0.00":String.valueOf(utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - exento - descuento,2)))), 11 - (exonerado?"0.00":String.valueOf(utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - exento - descuento,2)))).length())+ "\r\n";
        detailSP = detailSP + "   Impuesto Sobre Venta 15% sobre Valores Gravables                                                                                  $"  + utils.space(utils.formatAmount(utils.roundOutDecimal(iva,2)), 11 - utils.formatAmount(utils.roundOutDecimal(iva,2)).length())+ "\r\n";
        detailSP = detailSP + "   Impuesto Sobre Venta Sobre Valores Alicuota Tasa Cero                                                                             $"  + utils.space("0.00", 11 - "0.00".length())+ "\r\n";
        detailSP = detailSP + "   Total Facturado del mes                                                                                                           $"  + utils.space(utils.formatAmount(utils.roundOutDecimal((totalPrecioSinIva - descuento) + iva,2)), 11 - utils.formatAmount(utils.roundOutDecimal((totalPrecioSinIva - descuento) + iva,2)).length())+ "\r\n";
        detailSP = detailSP + "   Tasa de Cambio                                                                                                                    L"  + utils.space(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE()), 11 - String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE()).length())+ "\r\n";
        String totalLpsMes = String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2)));
        if(totalLpsMes.split("\\.").length>1) {
			if(totalLpsMes.split("\\.")[1].length() == 1){
				totalLpsMes = totalLpsMes + "0";
            }
		}else {
			totalLpsMes = totalLpsMes + ".00";
		}
        detailSP = detailSP + "   Total Facturado del mes(Lempiras)                                                                                                 L"  + utils.space(totalLpsMes, 11 - totalLpsMes.length())+ "\r\n";
        detailSP = detailSP + utils.spaceFinal(("   "  + valorNumeros + " Lempiras con " + numeroDecimal[1] + "/100" ), 142 - ("   "  + valorNumeros + " Lempiras con " + numeroDecimal[1] + "/100").length()) + ".00" + "\r\n";
        
        if(countCuotaEquipo>1) {
        	code="Cuota Equipo";
        }
        
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	detailSP = detailSP + utils.spaceFinal(("   " + code), 133 - ("   " + code).length()) + "L" + utils.space(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuota) * tasaCambio), 2))), 11 - String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuota) * tasaCambio), 2))).length()) + "\r\n";
        	detailSP = detailSP + utils.spaceFinal(("   " + codeFinanciamiento), 133 - ("   " + codeFinanciamiento).length()) + "L" + utils.space(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))), 11 - String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))).length()) + "\r\n";	        
	        detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
    	}else if(cuotaEquipo) {
    		detailSP = detailSP + utils.spaceFinal(("   " + code), 133 - ("   " + code).length()) + "L" + utils.space(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuota) * tasaCambio), 2))), 11 - String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuota) * tasaCambio), 2))).length()) + "\r\n";
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        }else if(cuotaEquipoFinanciamiento) {
        	detailSP = detailSP + utils.spaceFinal(("   " + codeFinanciamiento), 133 - ("   " + codeFinanciamiento).length()) + "L" + utils.space(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))), 11 - String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))).length()) + "\r\n";	        
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        }else {
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        	detailSP = detailSP + "   .                                                                                                                                 L        .00\r\n";
        }
        Double montoARCredit = 0.0;
        Double abono = 0.0;
        if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0 && Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) < 0) {
	        if(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) + (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) < 0) {
	        	abono = utils.roundOutDecimal(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()) * tasaCambio, 2);
	            Double tt= totalPrecioSinIva - descuento;
	            tt = tt + iva;
	            tt = tt + Double.valueOf(cuota);
	            tt = tt + Double.valueOf(cuotaFinanciamiento);
	            tt = tt * tasaCambio;
	            if(abono >= tt) {
	            	abono = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(tt,2)));
	            }
	            String abonoStr = String.valueOf(utils.decimalformatAmount(abono));
	            if(abonoStr.split("\\.").length>1) {
	    			if(abonoStr.split("\\.")[1].length() == 1){
	    				abonoStr = abonoStr + "0";
	                }
	    		}else {
	    			abonoStr = abonoStr + ".00";
	    		}
	            detailSP = detailSP + "   (-) Abonos del Período                                                                                                            L"  + utils.space(abonoStr, 11 - abonoStr.length())+ "\r\n";
	            montoARCredit= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
				montoARCredit = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoARCredit,2)));
        	}else {
        		abono = 0.00;
        		detailSP = detailSP + "   (-) Abonos del Período                                                                                                            L"  + utils.space("0.00", 11 - "0.00".length())+ "\r\n";
        	}
        } else {
            abono = 0.00;
            detailSP = detailSP + "   (-) Abonos del Período                                                                                                            L"  + utils.space("0.00", 11 - "0.00".length())+ "\r\n";
        }
        
        Double monto= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
        monto = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(monto,2)));
        
		totalAPagar = utils.decimalformatAmount(utils.roundOutDecimal(monto-montoARCredit, 2));
        if(totalAPagar.split("\\.").length>1) {
			if(totalAPagar.split("\\.")[1].length() == 1){
                totalAPagar = totalAPagar + "0";
            }
		}else {
			totalAPagar = totalAPagar + ".00";
		}
        if((monto-montoARCredit) < 0.0) {
        	totalAPagar =  "0.00";
        }
        detailSP = detailSP + "   Total a pagar del mes                                                                                                             L"  + utils.space(totalAPagar, 11 - totalAPagar.length());
        this.pag_num++;	
        return detailSP;
    }

	private void valuesPay(final BILLINFO objBill) {
		Double monto = (Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())
				* Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
		monto = Double.valueOf(formatAmount(roundOutDecimal(monto, 2)));
		Double montoARCredit = 0.0;
		if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0
				&& Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) < 0) {
			if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) + (Double
					.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) < 0) {
				montoARCredit = (Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())
						* Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
				montoARCredit = Double.valueOf(formatAmount(roundOutDecimal(montoARCredit, 2)));

			}
		}
		value = decimalformatAmount(roundOutDecimal(monto - montoARCredit, 2));
		/*if (value.split("\\.").length > 1) {
			if (value.split("\\.")[1].length() == 1) {
				value = value + "0";
			}
		} else {
			value = value + ".00";
		}*/
		if ((monto - montoARCredit) < 0.0) {
			value = "0.00";
		}
		//value = space(value, 22 - value.length());
		//basicPlanCharge = "   $" + space("0.00", 18 - "0.00".length());
		//basicPlanCharge = "   $" + space("0.00", 18 - "0.00".length());
		basicPlanCharge = "0.00";
		for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM()
				.getDISPFEECATEGORY()) {
			if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
				for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
					if ("C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
						basicPlanCharge = obj.getCHGFEEWOTAX();
						//basicPlanCharge = "   $" + space(obj.getCHGFEEWOTAX(), 18 - obj.getCHGFEEWOTAX().length()
								//- (obj.getCHGFEEWOTAX().split("\\.")[0].length() - 1));
						break;
					}
				}
			}
		}

		Double subAdittionalCharges = 0.0;
		for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM()
				.getDISPFEECATEGORY()) {
			for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
				if (!"C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
					if (obj.getDESC().contains("Descuento")) {
						continue;
					} else if (obj.getDESC().contains("Cuota Equipo")) {
						continue;
					} else if (obj.getDESC().contains("Cuota Financiamiento")) {
						continue;
					} else {
						subAdittionalCharges = subAdittionalCharges + Double.valueOf(obj.getCHGFEEWOTAX());
					}
				}
			}
		}

		Double tax = 0.0, taxRifas = 0.0;
		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
			if (taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
			if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
		}
		additionalCharges = "0.00";
		taxes = formatAmount(roundOutDecimal(tax, 2));
		/*taxes = "   $"
				+ space(formatAmount(roundOutDecimal(tax, 2)), 18 - formatAmount(roundOutDecimal(tax, 2)).length()
						- (formatAmount(roundOutDecimal(tax, 2)).split("\\.")[0].length() - 1));*/
		subAdittionalCharges = subAdittionalCharges + taxRifas;
		additionalCharges = formatAmount(roundOutDecimal(subAdittionalCharges, 2));
		/*additionalCharges = "   $" + space(formatAmount(roundOutDecimal(subAdittionalCharges, 2)),
				18 - formatAmount(roundOutDecimal(subAdittionalCharges, 2)).length()
						- (formatAmount(roundOutDecimal(subAdittionalCharges, 2)).split("\\.")[0].length() - 1));*/
	}

	/**
	 *
	 * @param monto
	 * @return
	 */
	public String formatAmount(Double monto) {
		return String.format("%.2f", monto);
	}

	public String formatAmountFour(Double monto) {
		return String.format("%.4f", monto);
	}

	public String space(String value, int space) {
		String response = value;
		for (int i = 1; i <= space; i++)
			response = " " + response;
		return response;
	}

	public String decimalformatAmount(Double value) {
		DecimalFormat df = new DecimalFormat("###,###.##");
		return df.format(value);
	}

	/**
	 *
	 * @param amount
	 * @param cantDecimal
	 * @return
	 */
	public double roundOutDecimal(double amount, int cantDecimal) {
		double parteEntera, result;
		result = amount;
		parteEntera = Math.floor(result);
		result = (result - parteEntera) * Math.pow(10, cantDecimal);
		result = Math.round(result);
		result = (result / Math.pow(10, cantDecimal)) + parteEntera;
		return result;
	}
}
