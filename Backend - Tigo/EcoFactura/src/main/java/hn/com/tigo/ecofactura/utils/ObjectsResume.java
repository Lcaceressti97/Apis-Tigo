package hn.com.tigo.ecofactura.utils;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import hn.com.tigo.ecofactura.utils.BILLLIST.BILLINFO.BILLRUN.ACCTINFO;

public class ObjectsResume {
	
	public static BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY getCategory(
			final BILLLIST.BILLINFO request, final String nameCategory) {
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY category = null;
		for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY obj : request
				.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
			if (nameCategory.equalsIgnoreCase(obj.getDISPFEECATEGORY())) {
				category = obj;
			}
		}
		return category;
	}
	
	public static String spaceTableSubs(String st1,String st2,String st3,String st4,String st5,String st6,String st7
			,String st8,String st10,String st12,String st13,String st14,String st15,
			boolean fin) {
		String nLine="   ";
		st1=String.format("%1$3s", st1);
		st2=String.format("%1$10s", st2);
		st3=String.format("%1$18s", st3);
		st4=String.format("%1$11s", st4);
		st5=String.format("%1$11s", st5);
		st6=String.format("%1$11s", st6);
		st7=String.format("%1$11s", st7);
		st8=String.format("%1$11s", st8);
		st10=String.format("%1$11s", st10);
		st12=String.format("%1$11s", st12);
		st13=String.format("%1$11s", st13);
		st14=String.format("%1$11s", st14);
		st15=String.format("%1$11s", st15);
		
		nLine+=st1+"  "+st2+"      "+st3+"  "+st4+st5+st6+st7+st8+st10+st12+st13+st14+st15;

		if(!fin){
			nLine+="\r\n";
		}
		return nLine.replace("  .00", "     ");
	}
	
public static String spaceAllPlansMin(String st1,String st2,String st3,boolean dolar,final boolean fin) {
		
		String nLine="";
		/*if(st1.length()>47){
			nLine2=st1.substring(0, 47)+"\r\n";
			st1="                  "+st1.substring(47)+" ";
		}*/
		st1=String.format("%1$17s", st1);
		st2=String.format("%1$-30s", st2);
		st3=String.format("%1$10s", st3);
		
		if(dolar) {
			
			nLine+=st1+" "+st2+" $ "+st3;
			System.out.println(st1.length()+" "+st2.length()+" "+st3.length()+"  "+nLine);
		}else {
			nLine+=st1+" "+st2+"  "+st3;
		}
		if(!fin) {
			nLine+="\r\n";	
		}
		return nLine;
	}
	
	public static String spaceAllPlans(String st1,String st2,boolean dolar,final boolean fin) {
		
		String nLine="";
		if(st1.length()>47){
			st1=st1.substring(0, 47);
		}
		st1=String.format("%1$-48s", st1);
		st2=String.format("%1$10s", st2);
		
		
		if(dolar) {
			nLine+=st1+" $ "+st2;
		}else {
			nLine+=st1+"   "+st2;
		}
		if(!fin) {
			nLine+="\r\n";	
		}
		return nLine;
	}
	
	public static String spaceDtailsPaquetes(String st1,String st2,boolean dolar,final boolean fin) {
		String nLine="";
		if(st1.length()>47){
			st1=st1.substring(0, 47);
		}
		st1=String.format("%1$-48s", st1);
		st2=String.format("%1$10s", st2);
		
		
		if(dolar) {
			nLine+=st1+" $ "+st2;
		}else {
			nLine+=st1+"   "+st2;
		}
		if(!fin) {
			nLine+="\r\n";	
		}
		return nLine;
	}
	
	public static String getTitleResume(final BILLLIST.BILLINFO request) throws ParseException {
		DecimalFormat decimalFormat = new DecimalFormat("###,##0.00");
		Locale locale = new Locale("es", "ES");
		SimpleDateFormat dfp = new SimpleDateFormat("dd-MMM-yyyy", locale);
		SimpleDateFormat mes = new SimpleDateFormat("MMMM", locale);
		SimpleDateFormat dia = new SimpleDateFormat("dd", locale);
		SimpleDateFormat year = new SimpleDateFormat("yyyy", locale);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date beginDate = sdf.parse(request.getBILLCYCLEINFO().getBILLCYCLEBEGIN());
		Date endDate = sdf.parse(request.getBILLCYCLEINFO().getBILLCYCLEEND());

		Date yesterday = new Date(endDate.getTime() - (1000 * 60 * 60 * 24));
		Date dueDate = sdf.parse(request.getBILLCYCLEINFO().getDUEDATE());
		Date dueDateYesterday = new Date(dueDate.getTime() - (1000 * 60 * 60 * 24));
		String titleResume=request.getBILLRUN().get(0).getBILLSUMINFO().getGROUPDFTACCTCODE()+"\r\n";
		titleResume+="   "+request.getBILLRUN().get(0).getBILLPROP().getINVOICEID()+"\r\n";
		titleResume+="   Del " + dfp.format(beginDate) + " al " + dfp.format(yesterday)+"\r\n";
		titleResume+="   "+dia.format(dueDateYesterday)+" de "+mes.format(dueDateYesterday)+" de "+year.format(dueDateYesterday)+"\r\n";
		titleResume+="     " + decimalFormat.format(Double.valueOf(request.getBILLRUN().get(0).getCURBILL().getCHARGE()));
		
		return titleResume;
	}
	
	public static String getPlans(final BILLLIST.BILLINFO request) {
		String Plans="";
		int count=0;
		for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY obj : request
				.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
			String a = obj.getDISPFEECATEGORY();
			if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(obj.getDISPFEECATEGORY())) {
				for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : obj
						.getCATEGORYCHARGESUMM()) {
					String b = category.getDISPFEEITEMGROUP();
					if ("C_PRIMARY_VOICE".equalsIgnoreCase(category.getDISPFEEITEMGROUP())) {
						count++;
						if(count<10) {
							Plans+="   "+category.getDESC()+"\r\n";
						}else {
							Plans+="   "+category.getDESC();
						}
						if (count == 10) {
							break;
						}
						
					}
				}
				if (count > 0 && count<=10) {
					for (int i = count; i < 10; i++) {
						if(i<9) {
							Plans+="   .\r\n";
						}else {
							Plans+="   .";
						}
					}
				}
			}
		}
		return Plans;
	}
	
	public static String getObjectPage3PlansInt(final BILLLIST.BILLINFO request){
		HashMap<String, ArrayList<String>> mapDesc = new HashMap<String, ArrayList<String>>();
		HashMap<String, ArrayList<String>> mapCantidad = new HashMap<String, ArrayList<String>>();
		String intPlansString="";
		for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY feeCategory : request.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
                    if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(feeCategory.getDISPFEECATEGORY())) {
                        for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM chargeSumm : feeCategory.getCATEGORYCHARGESUMM()) {
                            if(!"internet de paquete".equalsIgnoreCase(chargeSumm.getDESC())) {
                                if (!mapDesc.containsKey(chargeSumm.getDESC())) {
                                        ArrayList<String> valoresNew = new ArrayList<String>();
                                        ArrayList<String> newCantidad = new ArrayList<String>();
                                        newCantidad.add(chargeSumm.getQUANTITY());
                                        valoresNew.add((String) chargeSumm.getCHGFEEWOTAX());
                                        mapCantidad.put((String) chargeSumm.getDESC(), newCantidad);
                                        mapDesc.put((String) chargeSumm.getDESC(), valoresNew);
                                } else {
                                        ArrayList<String> valoresOld = mapDesc.get(chargeSumm.getDESC());
                                        ArrayList<String> OldCantidad = mapCantidad.get(chargeSumm.getDESC());
                                        valoresOld.add((String) chargeSumm.getCHGFEEWOTAX());
                                        OldCantidad.add(chargeSumm.getQUANTITY());
                                        mapDesc.put((String) chargeSumm.getDESC(), valoresOld);
                                        mapCantidad.put((String) chargeSumm.getDESC(), OldCantidad);
                                }
                            }
                        }   
                    }
 		}
 		

 		// SUMAR LOS VALORES INDIVIDUALES
 		int cc=0;
 		intPlansString+="0  Detalle Planes de Internet Alta Velocidad\r\n";
 		Map<Integer, String[]> intPlans = new LinkedHashMap<Integer, String[]>();
 		Double totales=0.0;
 		int sumCantidad=0;
 		int cantGlobal=0;
 		for (Entry<String, ArrayList<String>> entry : mapDesc.entrySet()) {
 			Double sumItems = 0.0;
 			//int count=0;
 			sumCantidad=0;
 			for (int i = 0; i < entry.getValue().size(); i++) {
 				sumItems += Double.valueOf(entry.getValue().get(i));
 			}
 			for (int k = 0; k < mapCantidad.get(entry.getKey()).size(); k++) {
 				sumCantidad += Integer.valueOf(mapCantidad.get(entry.getKey()).get(k));
 			}
			cantGlobal+=sumCantidad;
 			totales+=sumItems;
 			String[] valores = new String[2];
 			valores[0]="("+sumCantidad+") "+entry.getKey();
 			valores[1]=sumItems.toString();
 			intPlansString+=spaceAllPlans("   "+String.format("%1$14s","("+sumCantidad+")")+" "+entry.getKey(), sumItems.toString(),true, false);
 			intPlans.put(cc, valores);
 			cc++;
 		}
 		String[] val = new String[2];
 		val[0]="("+String.valueOf(cantGlobal)+") Tolal";
 		intPlansString+=spaceAllPlans("   "+String.format("%1$14s","("+String.valueOf(cantGlobal)+")")+" Total",totales.toString(),true, true);
 		val[1]=totales.toString();
 		intPlans.put(cc, val);
 		
 		if(intPlans.isEmpty()) {
 			intPlansString="";
 		}
 		
 		return intPlansString;
	}
	
	public static String getObjectPage3Minutos(final BILLLIST.BILLINFO request){
            String minPlansString = "";
            DecimalFormat decimalFormat = new DecimalFormat("#0.00");
            HashMap<String, ArrayList<String>> mapDesc = new HashMap<String, ArrayList<String>>();
            HashMap<String, ArrayList<String>> mapSegundos = new HashMap<String, ArrayList<String>>();
            for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY feeCategory : request.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
                if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(feeCategory.getDISPFEECATEGORY())) {
                    for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM chargeSumm : feeCategory.getCATEGORYCHARGESUMM()) {
                            if (chargeSumm.getDISPFEEITEMGROUP().contains("C_VOICE")) {
                                if (!mapDesc.containsKey(chargeSumm.getDESC())) {
                                    if (chargeSumm.getDURATIONVOLUME() != null && !"".equalsIgnoreCase(chargeSumm.getDURATIONVOLUME())) {
                                            ArrayList<String> valoresNew = new ArrayList<String>();
                                            ArrayList<String> newSeconds = new ArrayList<String>();
                                            valoresNew.add((String) chargeSumm.getCHGFEEWOTAX());
                                            if("1Second".equalsIgnoreCase(chargeSumm.getDURATIONVOLUME())) {
                                                    newSeconds.add(chargeSumm.getDURATIONVOLUME().replace("Second",""));
                                            }else {
                                                    newSeconds.add(chargeSumm.getDURATIONVOLUME().replace("Seconds",""));
                                            }
                                            mapSegundos.put((String) chargeSumm.getDESC(), newSeconds);
                                            mapDesc.put((String) chargeSumm.getDESC(), valoresNew);
                                    }
                                } else {
                                        ArrayList<String> valoresOld = mapDesc.get(chargeSumm.getDESC());
                                        ArrayList<String> oldSeconds = mapSegundos.get(chargeSumm.getDESC());
                                        valoresOld.add((String) chargeSumm.getCHGFEEWOTAX());
                                        if("1Second".equalsIgnoreCase(chargeSumm.getDURATIONVOLUME())) {
                                                oldSeconds.add(chargeSumm.getDURATIONVOLUME().replace("Second", ""));
                                        }else {
                                                oldSeconds.add(chargeSumm.getDURATIONVOLUME().replace("Seconds", ""));
                                        }
                                        mapDesc.put((String) chargeSumm.getDESC(), valoresOld);
                                        mapSegundos.put((String) chargeSumm.getDESC(), oldSeconds);
                                }
                            }
                    }
                }
            }

            int cc = 0;
            double sumSeconds = 0.0;
            double globalSumSeconds = 0.0;
            double totales = 0.0;
            Map<Integer, String[]> minPlans = new LinkedHashMap<Integer, String[]>();
            minPlansString += "   Detalle de Minutos en Paquete\r\n";
            for (Entry<String, ArrayList<String>> entry : mapDesc.entrySet()) {
                    Double sumItems = 0.0;
                    int count = 0;
                    for (int i = 0; i < entry.getValue().size(); i++) {
                            sumItems += Double.valueOf(entry.getValue().get(i));
                            count++;
                    }
                    totales += sumItems;
                    for (int k = 0; k < mapSegundos.get(entry.getKey()).size(); k++) {
                            if (!"".equalsIgnoreCase(mapSegundos.get(entry.getKey()).get(k))) {
                                    sumSeconds += Double.valueOf(mapSegundos.get(entry.getKey()).get(k));
                                    globalSumSeconds += sumSeconds;
                            }

                    }
                    String[] valores = new String[2];
                    if (entry.getKey().length() > 29) {
                            minPlansString += spaceAllPlansMin("   " + decimalFormat.format(sumSeconds / 60),
                                            entry.getKey().substring(0, 29) + "-", "", false, false);
                            minPlansString += spaceAllPlansMin("   ", entry.getKey().substring(29), decimalFormat.format(sumItems),
                                            true, false);
                    } else {
                            minPlansString += spaceAllPlansMin("   " + decimalFormat.format(sumSeconds / 60), entry.getKey(),
                                            decimalFormat.format(sumItems), true, false);
                    }
                    valores[1] = (decimalFormat.format(sumItems)).toString();
                    minPlans.put(cc, valores);
                    cc++;
            }
            minPlansString += spaceAllPlans(
                            "   " + String.format("%1$14s", decimalFormat.format(globalSumSeconds / 60)) + " Total",
                            String.valueOf(decimalFormat.format(totales)), true, false);
            if (minPlans.isEmpty()) {
                    minPlansString = "";
            }
            return minPlansString;
    }
	
	public static String getObjectPage3Voz(final BILLLIST.BILLINFO request){
		DecimalFormat decimalFormat = new DecimalFormat("#0.00"); 
		HashMap<String, ArrayList<String>> mapDesc = new HashMap<String, ArrayList<String>>();
		HashMap<String, ArrayList<String>> mapCantidad = new HashMap<String, ArrayList<String>>();
		String intPlansString="";
		for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY feeCategory : request
 				.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
 			if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(feeCategory.getDISPFEECATEGORY())) {
 				for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM chargeSumm : feeCategory
 						.getCATEGORYCHARGESUMM()) {
 					if(!chargeSumm.getDISPFEEITEMGROUP().contains("C_VOICE")) {
 						if (!mapDesc.containsKey(chargeSumm.getDESC())) {
 	 						ArrayList<String> valoresNew = new ArrayList<String>();
 	 						ArrayList<String> newCantidad = new ArrayList<String>();
 	 						newCantidad.add(chargeSumm.getQUANTITY());
 	 						valoresNew.add((String) chargeSumm.getCHGFEEWOTAX());
 	 						mapCantidad.put((String) chargeSumm.getDESC(), newCantidad);
 	 						mapDesc.put((String) chargeSumm.getDESC(), valoresNew);
 	 					} else {
 	 						ArrayList<String> valoresOld = mapDesc.get(chargeSumm.getDESC());
 	 						ArrayList<String> OldCantidad = mapCantidad.get(chargeSumm.getDESC());
 	 						valoresOld.add((String) chargeSumm.getCHGFEEWOTAX());
 	 						OldCantidad.add(chargeSumm.getQUANTITY());
 	 						mapDesc.put((String) chargeSumm.getDESC(), valoresOld);
 	 						mapCantidad.put((String) chargeSumm.getDESC(), OldCantidad);
 	 					}
 					}
 					
 				}
 			}
 		}
 		

 		// SUMAR LOS VALORES INDIVIDUALES
 		int cc=0;
 		intPlansString+="0  Detalle Planes de Voz\r\n";
 		Map<Integer, String[]> intPlans = new LinkedHashMap<Integer, String[]>();
 		Double totales=0.0;
 		int sumCantidad=0;
 		int cantGlobal=0;
 		for (Entry<String, ArrayList<String>> entry : mapDesc.entrySet()) {
 			if(!entry.getKey().contains("Min")) {
 				Double sumItems = 0.0;
 	 			//int count=0;
 	 			sumCantidad=0;
 	 			for (int i = 0; i < entry.getValue().size(); i++) {
 	 				sumItems += Double.valueOf(entry.getValue().get(i));
 	 			}
 	 			for (int k = 0; k < mapCantidad.get(entry.getKey()).size(); k++) {
 	 				sumCantidad += Integer.valueOf(mapCantidad.get(entry.getKey()).get(k));
 	 			}
 				cantGlobal+=sumCantidad;
 	 			totales+=sumItems;
 	 			String[] valores = new String[2];
 	 			valores[0]="("+sumCantidad+") "+entry.getKey();
 	 			valores[1]=sumItems.toString();
 	 			intPlansString+=spaceAllPlans("   "+String.format("%1$14s","("+sumCantidad+")")+" "+entry.getKey(), decimalFormat.format(sumItems).toString(),true, false);
 	 			intPlans.put(cc, valores);
 	 			cc++;
 			}
 		}
 		String[] val = new String[2];
 		val[0]="("+String.valueOf(cantGlobal)+") Tolal";
 		intPlansString+=spaceAllPlans("   "+String.format("%1$14s","("+String.valueOf(cantGlobal)+")")+" Total",decimalFormat.format(totales).toString(),true, true);
 		val[1]=totales.toString();
 		intPlans.put(cc, val);
 		
 		if(intPlans.isEmpty()) {
 			intPlansString="";
 		}
 		
 		return intPlansString;
	}
	
	public static String getTotalSubs(final BILLLIST.BILLINFO request) {
		String subs="";
		DecimalFormat decimalFormat = new DecimalFormat("#0.00"); 
		int i = 1;
		Double sumVoicePlanService = 0.0;
		Double sumSmsServices = 0.0;
		Double sumInternet = 0.0;
		Double sumOtherCharges = 0.0;
		Double sumTaxIva = 0.0;
		Double sumTaxReffle = 0.0;
		Double sumRifas = 0.0;
		Double sumTotalMes = 0.0;
		Double sumAbonosPeriodo = 0.0;
		Double sumDeudaAnterior = 0.0;
		Double sumTotalPago = 0.0;

		String pVoicePlanService = "0.00";
		String pSmsServices = "0.00";
		String pRifas = "0.00";
		String pInternet = "0.00";
		Double pOtherCharges = 0.0;
		
		String vTaxIva = "0.00";
		String vTax12 = "0.00";
		String vTaxReffle = "0.00";

		List<ACCTINFO> a = request.getBILLRUN().get(0).getACCTINFO();
		int cc = 0;
		for (int j = 0; j <a.size(); j++) {

			pVoicePlanService = "0.00";
			pSmsServices = "0.00";
			pRifas = "0.00";
			pInternet = "0.00";
			pOtherCharges = 0.0;
			
			for (BILLLIST.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY category : a
					.get(cc).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {

				if ("C_OTHER_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())
						|| "C_OTHER_CHARGES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumOtherCharges += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pOtherCharges += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
				}
				if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumVoicePlanService += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pVoicePlanService = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_SMS_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumSmsServices += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pSmsServices = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_RIFAS".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumRifas += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pRifas = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumInternet += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pInternet = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
			}
			
			vTaxIva = "0.00";
			
			for (BILLLIST.BILLINFO.BILLRUN.ACCTINFO.BILLINGTAX taxs : a
					.get(cc).getBILLINGTAX()) {
				if ("C_TAX_IVA".equalsIgnoreCase(taxs.getTAXID())) {
					vTaxIva = taxs.getCHGFEE();
					sumTaxIva += Double.valueOf(taxs.getCHGFEE());
				}
				/*if ("C_TAX_RAFFLE".equalsIgnoreCase(taxs.getTAXID())) {
					vTaxReffle = taxs.getCHGFEE();
					sumTaxReffle += Double.valueOf(taxs.getCHGFEE());
				}*/
			}

			
			String signo=( Double.valueOf(a.get(cc).getCURBILL().getARCREDIT())==0 )?"":"-";			
			sumTotalMes += Double.valueOf(a.get(cc).getCURBILL().getNEWCHARGE());
			sumAbonosPeriodo += Double.valueOf(a.get(cc).getCURBILL().getARCREDIT());
			sumDeudaAnterior += Double.valueOf(a.get(cc).getPREVBILL().getPREVBAL());
			sumTotalPago += Double.valueOf(a.get(cc).getCURBILL().getCHARGE());
			cc++;
			pOtherCharges = 0.0;
		}		
		subs+=spaceTableSubs("","", "TOTALES:", decimalFormat.format(sumVoicePlanService), decimalFormat.format(sumSmsServices), decimalFormat.format(sumRifas), decimalFormat.format(sumInternet), decimalFormat.format(sumOtherCharges), decimalFormat.format(sumTaxIva), decimalFormat.format(sumTotalMes), decimalFormat.format(sumAbonosPeriodo), decimalFormat.format(sumDeudaAnterior), decimalFormat.format(sumTotalPago), true);
		return subs;
	}
	
	public static String getSubs(final BILLLIST.BILLINFO request,final int inicio, final int fin) {
		String subs="";
		DecimalFormat decimalFormat = new DecimalFormat("#0.00"); 
		int i = 1;
		Double sumVoicePlanService = 0.0;
		Double sumSmsServices = 0.0;
		Double sumInternet = 0.0;
		Double sumOtherCharges = 0.0;
		Double sumTaxIva = 0.0;
		Double sumTaxReffle = 0.0;
		Double sumRifas = 0.0;
		Double sumTotalMes = 0.0;
		Double sumAbonosPeriodo = 0.0;
		Double sumDeudaAnterior = 0.0;
		Double sumTotalPago = 0.0;

		String pVoicePlanService = "0.00";
		String pSmsServices = "0.00";
		String pRifas = "0.00";
		String pInternet = "0.00";
		Double pOtherCharges = 0.0;
		
		String vTaxIva = "0.00";

		List<ACCTINFO> a = request.getBILLRUN().get(0).getACCTINFO();
		int cc = inicio - 1;
		for (int j = inicio - 1; j <= fin - 1; j++) {

			pVoicePlanService = "0.00";
			pSmsServices = "0.00";
			pRifas = "0.00";
			pInternet = "0.00";
			pOtherCharges = 0.0;
			
			for (BILLLIST.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY category : a
					.get(cc).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {

				if ("C_OTHER_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())
						|| "C_OTHER_CHARGES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumOtherCharges += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pOtherCharges += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
				}
				if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumVoicePlanService += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pVoicePlanService = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_SMS_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumSmsServices += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pSmsServices = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_RIFAS".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumRifas += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pRifas = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
				if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(category.getDISPFEECATEGORY())) {
					sumInternet += Double.valueOf(category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
					pInternet = category.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
				}
			}
			
			vTaxIva = "0.00";
			
			for (BILLLIST.BILLINFO.BILLRUN.ACCTINFO.BILLINGTAX taxs : a
					.get(cc).getBILLINGTAX()) {
				if ("C_TAX_IVA".equalsIgnoreCase(taxs.getTAXID())) {
					vTaxIva = taxs.getCHGFEE();
					sumTaxIva += Double.valueOf(taxs.getCHGFEE());
				}
				/*if ("C_TAX_RAFFLE".equalsIgnoreCase(taxs.getTAXID())) {
					vTaxReffle = taxs.getCHGFEE();
					sumTaxReffle += Double.valueOf(taxs.getCHGFEE());
				}*/
			}

			
			String signo=( Double.valueOf(a.get(cc).getCURBILL().getARCREDIT())==0 )?"":"-";
			subs+=spaceTableSubs(String.valueOf(cc + 1), a.get(cc).getACCOUNTINFO3(), a.get(cc).getINVOICENO(), pVoicePlanService, pSmsServices, pRifas, pInternet, decimalFormat.format(pOtherCharges), vTaxIva, a.get(cc).getCURBILL().getNEWCHARGE(), a.get(cc).getCURBILL().getARCREDIT(), a.get(cc).getPREVBILL().getPREVBAL(), a.get(cc).getCURBILL().getCHARGE(), false);
			sumTotalMes += Double.valueOf(a.get(cc).getCURBILL().getNEWCHARGE());
			sumAbonosPeriodo += Double.valueOf(a.get(cc).getCURBILL().getARCREDIT());
			sumDeudaAnterior += Double.valueOf(a.get(cc).getPREVBILL().getPREVBAL());
			sumTotalPago += Double.valueOf(a.get(cc).getCURBILL().getCHARGE());

			cc++;
			pOtherCharges = 0.0;
		}
		return subs;
	}
	
	public static String getDetailsPlans(final BILLLIST.BILLINFO objBill,final HashMap<String, String> params) {
		String detailsPlans="";
		String space12="               ";
		DecimalFormat decimalFormat = new DecimalFormat("#0.00");
		Map<Integer, String[]> resumeServicios = new HashMap<Integer, String[]>();
		Double globalIsv=0.0;
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY existeVoice = getCategory(
				objBill, "C_VOICE_PLAN_SERVICE");
		int index = 0;
		if (existeVoice != null) {
			int contPlanes=0;
			double sumVoicePlanServices = 0.0;
			double tax15VoicePlanServices = 0.0;
			double subTotalVoicePlanServices = 0.0;
			int contSegPlanes=0;
			int sumSegPlanes=0;
			int sumVozPlansServices=0;
			resumeServicios.put(index++, new String[] {"Planes y Servicios de Voz","","B"});
			detailsPlans+="   Planes y Servicios de Voz\r\n";
			
			for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : existeVoice
					.getCATEGORYCHARGESUMM()) {
				if("C_PRIMARY_VOICE".equalsIgnoreCase(category.getDISPFEEITEMGROUP())) {
					contPlanes+= Integer.parseInt(category.getQUANTITY());
					sumVoicePlanServices += Double.valueOf((String) category.getCHGFEEWOTAX());
					/*if(!"".equalsIgnoreCase(category.getDURATIONVOLUME())) {
						contSegPlanes+= Integer.parseInt(category.getDURATIONVOLUME().replace("Seconds",""));
					}*/
				}
				//sumVoicePlanServices += Double.valueOf((String) category.getCHGFEEWOTAX());
				//sumSegPlanes+=contSegPlanes;
			}
			resumeServicios.put(index++, new String[] {"("+contPlanes+") Planes de voz",String.valueOf (decimalFormat.format(sumVoicePlanServices)),"S"});
			
			//detailsPlans+=space12+"("+contPlanes+") Planes de voz"+space12+String.valueOf (decimalFormat.format(sumVoicePlanServices))+"\r\n";
			detailsPlans+=spaceAllPlans("   "+String.format("%1$11s", "("+contPlanes+")")+" Planes de voz", String.valueOf (decimalFormat.format(sumVoicePlanServices)),true, false);
			tax15VoicePlanServices = sumVoicePlanServices * 0.15;
			globalIsv+=tax15VoicePlanServices;
			subTotalVoicePlanServices = sumVoicePlanServices + tax15VoicePlanServices;
			resumeServicios.put(index++, new String[] {"Consumo Planes y Servicios de Voz",decimalFormat.format(sumVoicePlanServices),"B"});
			//detailsPlans+="   "+"Consumo Planes y Servicios de Voz"+space12+"$ " + decimalFormat.format(sumVoicePlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Consumo Planes y Servicios de Voz",decimalFormat.format(sumVoicePlanServices),true, false);
			resumeServicios.put(index++, new String[] {"15% Impuesto Sobre Ventas",decimalFormat.format(tax15VoicePlanServices),"N"});
			
			//detailsPlans+="   "+"15% Impuesto Sobre Ventas"+space12+"$ " + decimalFormat.format(tax15VoicePlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"15% Impuesto Sobre Ventas",decimalFormat.format(globalIsv),true, false);
			resumeServicios.put(index++, new String[] {"Subtotal",decimalFormat.format(subTotalVoicePlanServices),"C"});
			
			//detailsPlans+="   "+"Subtotal"+space12+"$ " + decimalFormat.format(subTotalVoicePlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Subtotal",decimalFormat.format(subTotalVoicePlanServices),true, false);
		}
		
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY existeSms = getCategory(
				objBill, "C_SMS_SERVICES");
		if (existeSms != null) {
			double sumSmsServices = 0.0;
			double tax15SmsServices = 0.0;
			double subTotalSmsPlanServices = 0.0;
			resumeServicios.put(index++, new String[] {"Mensajeria y Servicios","","B"});
			detailsPlans+="0  Mensajeria y Servicios\r\n";
			for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : existeSms
					.getCATEGORYCHARGESUMM()) {
				resumeServicios.put(index++, new String[] {(String) category.getDESC(),(String) category.getCHGFEEWOTAX(),"S"});
				//detailsPlans+=space12+category.getDESC()+space12+category.getCHGFEEWOTAX()+"\r\n";
				detailsPlans+=spaceAllPlans("   "+String.format("%1$11s", category.getDURATIONVOLUME().replace("Items", "")) +" "+category.getDESC(), category.getCHGFEEWOTAX(),true, false);
				sumSmsServices += Double.valueOf((String) category.getCHGFEEWOTAX());
			}
			tax15SmsServices = sumSmsServices * 0.15;
			globalIsv+=tax15SmsServices;
			subTotalSmsPlanServices = sumSmsServices + tax15SmsServices;
			resumeServicios.put(index++, new String[] {"Consumo Mensajeria y Servicios","$ " + decimalFormat.format(sumSmsServices),"B"});

			detailsPlans+=spaceAllPlans("   "+"Consumo Mensajeria y Servicios",decimalFormat.format(sumSmsServices),true, false);
			resumeServicios.put(index++, new String[] {"15% Impuesto Sobre Ventas",decimalFormat.format(tax15SmsServices),"N"});
			
			//detailsPlans+="   "+"15% Impuesto Sobre Ventas"+space12+"$ " + decimalFormat.format(tax15SmsServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"15% Impuesto Sobre Ventas",decimalFormat.format(tax15SmsServices),true, false);
			resumeServicios.put(index++, new String[] {"Subtotal","$ " + decimalFormat.format(subTotalSmsPlanServices),"C"});
			
			//detailsPlans+="   "+"Subtotal"+space12+"$ " + decimalFormat.format(subTotalSmsPlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Subtotal",decimalFormat.format(subTotalSmsPlanServices),true, false);
		}
		
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY existeInt = getCategory(
				objBill, "C_INT_PLANS_SERVICES");
		if (existeInt != null) {
			HashMap<String, ArrayList<String>> mapPlansInt = new HashMap<String, ArrayList<String>>();
			HashMap<String, ArrayList<String>> mapCantidad = new HashMap<String, ArrayList<String>>();
			int contPlanesInt=0;
			double sumIntPlanServices = 0.0;
			double tax15IntPlanServices = 0.0;
			double subTotalIntPlanServices = 0.0;
			resumeServicios.put(index++, new String[] {"Planes Internet Limitado - Alta Velocidad","","B"});
			detailsPlans+="0  Planes Internet Limitado - Alta Velocidad\r\n";
			for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : existeInt
					.getCATEGORYCHARGESUMM()) {
                            if(!"internet de paquete".equalsIgnoreCase(category.getDESC())) {
                                    contPlanesInt+= Integer.parseInt(category.getQUANTITY());
                                    sumIntPlanServices += Double.valueOf((String) category.getCHGFEEWOTAX());
                            }	
			}
			resumeServicios.put(index++, new String[] {"("+contPlanesInt+") Planes Internet Limitado",String.valueOf (decimalFormat.format(sumIntPlanServices)),"S"});
			//detailsPlans+=space12+"("+contPlanesInt+") Planes Internet Limitado"+space12+String.valueOf (decimalFormat.format(sumIntPlanServices))+"\r\n";
			detailsPlans+=spaceAllPlans("   "+String.format("%1$11s", "("+contPlanesInt+")")+" Planes Internet Limitado",decimalFormat.format(sumIntPlanServices),true, false);
			tax15IntPlanServices = sumIntPlanServices * 0.15;
			globalIsv+=tax15IntPlanServices;
			subTotalIntPlanServices = sumIntPlanServices + tax15IntPlanServices;
			resumeServicios.put(index++, new String[] {"Consumo Planes Internet Limitado - Alta Velocidad","$ " + decimalFormat.format(sumIntPlanServices),"B"});
			//detailsPlans+="   "+"Consumo Planes Internet Limitado - Alta Velocidad"+space12+"$ " + decimalFormat.format(sumIntPlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Consumo Planes Internet Limitado - Alta Velocidad",decimalFormat.format(sumIntPlanServices),true,false);
			resumeServicios.put(index++, new String[] {"15% Impuesto Sobre Ventas",decimalFormat.format(tax15IntPlanServices),"N"});
			//detailsPlans+="   "+"15% Impuesto Sobre Ventas"+space12+"$ " + decimalFormat.format(tax15IntPlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"15% Impuesto Sobre Ventas",decimalFormat.format(tax15IntPlanServices),true,false);
			resumeServicios.put(index++, new String[] {"Subtotal","$ " + decimalFormat.format(subTotalIntPlanServices),"C"});
			//detailsPlans+="   "+"Subtotal"+space12+"$ " + decimalFormat.format(subTotalIntPlanServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Subtotal",decimalFormat.format(subTotalIntPlanServices),true, false);
		}
		
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY existeCargoServ = getCategory(
				objBill, "C_OTHER_SERVICES");
		if (existeCargoServ != null) {
			HashMap<String, ArrayList<String>> mapDesc = new HashMap<String, ArrayList<String>>();
			double sumOtherServices = 0.0;
			double taxOtherServices = 0.0;
			double subTotalOtherServices = 0.0;
			resumeServicios.put(index++, new String[] {"Otros cargos y Servicios Utilizados","","B"});
			detailsPlans+="0  Otros cargos y Servicios Utilizados\r\n";
			for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : existeCargoServ
					.getCATEGORYCHARGESUMM()) {
				if (!mapDesc.containsKey(category.getDESC())) {
					sumOtherServices += Double.valueOf((String) category.getCHGFEEWOTAX());
					ArrayList<String> valoresNew = new ArrayList<String>();
					valoresNew.add((String) category.getCHGFEEWOTAX());
					mapDesc.put((String) category.getDESC(), valoresNew);
				} else {
					ArrayList<String> valoresOld = mapDesc.get(category.getDESC());
					valoresOld.add((String) category.getCHGFEEWOTAX());
					mapDesc.put((String) category.getDESC(), valoresOld);
					sumOtherServices += Double.valueOf((String) category.getCHGFEEWOTAX());
				}

			}

			for (Entry<String, ArrayList<String>> entry : mapDesc.entrySet()) {
				Double sumItems = 0.0;
				for (int i = 0; i < entry.getValue().size(); i++) {
					sumItems += Double.valueOf(entry.getValue().get(i));
				}
				//detailsPlans+=space12+entry.getKey()+"$ " +space12+decimalFormat.format(sumItems)+"\r\n";
				detailsPlans+=spaceAllPlans(space12+entry.getKey(), decimalFormat.format(sumItems),true, false);
				resumeServicios.put(index++, new String[] {entry.getKey(),"$ " + decimalFormat.format(sumItems),"S"});
			}

			taxOtherServices = sumOtherServices * 0.15;
			subTotalOtherServices = sumOtherServices + taxOtherServices;
			globalIsv+=taxOtherServices;
			resumeServicios.put(index++, new String[] {"Consumo Otros cargos y Servicios","$ " + decimalFormat.format(sumOtherServices),"B"});
			//detailsPlans+="   "+"Consumo Otros cargos y Servicios"+space12+"$ " + decimalFormat.format(sumOtherServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Consumo Otros cargos y Servicios",decimalFormat.format(sumOtherServices),true, false);
			resumeServicios.put(index++, new String[] {"15% Impuesto Sobre Ventas",decimalFormat.format(taxOtherServices),"N"});
			//detailsPlans+="   "+"15% Impuesto Sobre Ventas"+space12+"$ " + decimalFormat.format(taxOtherServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"15% Impuesto Sobre Ventas",decimalFormat.format(taxOtherServices), true,false);
			resumeServicios.put(index++, new String[] {"Subtotal","$ " + decimalFormat.format(subTotalOtherServices),"C"});
			//detailsPlans+="   "+"Subtotal"+space12+"$ " + decimalFormat.format(subTotalOtherServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Subtotal",decimalFormat.format(subTotalOtherServices),true, false);
		}
		
		
		
		
		
		BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY existeCargoNoTax = getCategory(
				objBill, "C_OTHER_CHARGES");
		if (existeCargoNoTax != null) {
			double sumOtherServices = 0.0;
			resumeServicios.put(index++, new String[] {"Otros Cargos y Servicios Sin Impuesto","","B"});
			detailsPlans+="0  Otros Cargos y Servicios Sin Impuesto\r\n";
			for (BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM category : existeCargoNoTax
					.getCATEGORYCHARGESUMM()) {
				resumeServicios.put(index++, new String[] {(String) category.getDESC(),(String) category.getCHGFEEWOTAX(),"S"});
				
				sumOtherServices += Double.valueOf((String) category.getCHGFEEWOTAX());
				//detailsPlans+=space12+category.getDESC()+"$ " +space12+category.getCHGFEEWOTAX()+"\r\n";
				detailsPlans+=spaceAllPlans(space12+category.getDESC(), category.getCHGFEEWOTAX(),true, false);
			}
			resumeServicios.put(index++, new String[] {"Consumo Otros Cargos y Servicios Sin Impuesto",decimalFormat.format(sumOtherServices),"B"});
			//detailsPlans+="   "+"Consumo Otros Cargos y Servicios Sin Impuesto"+space12+"$ " + decimalFormat.format(sumOtherServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Consumo Otros Cargos y Servicios Sin Impuesto",decimalFormat.format(sumOtherServices),true, false);
			resumeServicios.put(index++, new String[] {"Subtotal","$ " + decimalFormat.format(sumOtherServices),"C"});
			//detailsPlans+="   "+"Subtotal"+space12+"$ " + decimalFormat.format(sumOtherServices)+"\r\n";
			detailsPlans+=spaceAllPlans("   "+"Subtotal",decimalFormat.format(sumOtherServices),true, false);
		}
		// SUMAR LOS IMPUESTOS
		Double total=Double.parseDouble(objBill.getBILLRUN().get(0).getCURBILL().getNEWCHARGE());
		resumeServicios.put(index++, new String[] {"Total del Mes","$ " + total,"B"});
		if("1".equals(params.get("SET_ARCREDIT-PREVBAL_RESUMEN"))) {
			detailsPlans+=spaceAllPlans("0  "+"Total del Mes",objBill.getBILLRUN().get(0).getCURBILL().getNEWCHARGE(),true, false);
			detailsPlans+=spaceAllPlans("   "+"(-) Abonos del Periodo","0.00",true, false);
			detailsPlans+=spaceAllPlans("   "+"+ Deuda Anterior","0.00",true, false);
			detailsPlans+=spaceAllPlans("   "+"Total a Pagar",objBill.getBILLRUN().get(0).getCURBILL().getNEWCHARGE(),true, true);
		}else {
			detailsPlans+=spaceAllPlans("0  "+"Total del Mes",objBill.getBILLRUN().get(0).getCURBILL().getNEWCHARGE(),true, false);
			detailsPlans+=spaceAllPlans("   "+"(-) Abonos del Periodo",objBill.getBILLRUN().get(0).getCURBILL().getARCREDIT(),true, false);
			detailsPlans+=spaceAllPlans("   "+"+ Deuda Anterior",objBill.getBILLRUN().get(0).getPREVBILL().getPREVBAL(),true, false);
			detailsPlans+=spaceAllPlans("   "+"Total a Pagar",objBill.getBILLRUN().get(0).getCURBILL().getCHARGE(),true, true);
		}
		return detailsPlans;
	}
	
}
