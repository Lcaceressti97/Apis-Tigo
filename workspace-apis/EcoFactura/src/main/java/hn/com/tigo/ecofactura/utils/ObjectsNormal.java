package hn.com.tigo.ecofactura.utils;

import java.util.List;

public class ObjectsNormal {
	
	public static String spaceLlamadas(String st1,String st2,String st3,String st4,String st5,String st6,String st7) {
		String nLine="";
		st5=String.format("%1$7s", st5);
		st3=String.format("%1$-16s", st3);
		st7=String.format("%1$5s", st7).replace(" ", "0");
		//  14 Jan CBSC 50495742672      09:35:25 00001:04 N   0.000
	    nLine+=" "+st1+" "+st2+" "+st3+" "+st4+" "+st5+" "+st6+"   "+st7+"0";
		return nLine;
	}
	
	
	public String[] getPagesCalls(List<String> allMinutos,final String subs,final String invoiceNo) {	
            String[] arrayReturn = new String[2];        
            String pub="1\r\n";
            pub += "          F1F\r\n" ;        
            String llamadasGlobal="";
            int pag_num=0;
            if(allMinutos.size()>0) {
                int paginasCompletas = (int) allMinutos.size()/135;
                if(paginasCompletas<1) {
                    pag_num++;
                    String subsInvoiceNo = "1  &F\r\n";
                    subsInvoiceNo += "   (504)" + subs + "\r\n";
                    subsInvoiceNo += "   " + invoiceNo + "\r\n";

                    int lineas=(allMinutos.size()>=45)?45:allMinutos.size();
                    String[] llamadasColumnas1=new String[lineas];
                    int cont=0;
                    int limitFIn=allMinutos.size();
                    int init=0;
                    for (int ii = init; ii < limitFIn; ii++) {
                            String row=llamadasColumnas1[cont];
                            if(row!=null) {
                                    llamadasColumnas1[cont]=row+" "+allMinutos.get(ii);
                            }else {
                                    llamadasColumnas1[cont]=" "+allMinutos.get(ii);
                            }
                            cont++;
                            if(cont==45) {
                                    cont=0;
                            }
                    }
                    llamadasGlobal+=subsInvoiceNo;
                    for (int i = 0; i < llamadasColumnas1.length; i++) {
                            llamadasGlobal+=llamadasColumnas1[i]+"\r\n";
                    }
                }else {
                    String subsMultipes="1  &F\r\n";
                    subsMultipes += "   (504)" + subs + "\r\n";
                    subsMultipes += "   " + invoiceNo + "\r\n";

                    int init=0;
                    int limitFIn=0;
                    int cont=0;
                    for (int i = 0; i < paginasCompletas; i++) {
                        pag_num++;	
                        String[] llamadasColumnas2=new String[45];
                        init=i*135;
                        limitFIn=init+135;
                        for (int k = init; k < limitFIn; k++) {
                                String row=llamadasColumnas2[cont];
                                if(row!=null) {
                                        llamadasColumnas2[cont]=row+" "+allMinutos.get(k);
                                }else {
                                        llamadasColumnas2[cont]=" "+allMinutos.get(k);
                                }
                                cont++;
                                if(cont==45) {
                                        cont=0;
                                }
                        }
                        cont=0;
                        llamadasGlobal+=subsMultipes;
                        for (int kk = 0; kk < llamadasColumnas2.length; kk++) {
                                llamadasGlobal+=llamadasColumnas2[kk]+"\r\n";
                        } 
                    }
                    int restoRegistros = allMinutos.size()-(paginasCompletas*135);
                    int initReg=paginasCompletas*135;
                    int finRegistrosPagina=allMinutos.size();
                    int cont2=0;
                    if(restoRegistros>0) {
                        pag_num++;	
                        int lineas=(restoRegistros>=45)?45:restoRegistros;
                        String[] llamadasColumnas3=new String[lineas];
                        for (int h = initReg; h < finRegistrosPagina; h++) {
                                String row=llamadasColumnas3[cont2];
                                if(row!=null) {
                                        llamadasColumnas3[cont2]=row+" "+allMinutos.get(h);
                                }else {
                                        llamadasColumnas3[cont2]=" "+allMinutos.get(h);
                                }
                                cont2++;
                                if(cont2==45) {
                                        cont2=0;
                                }
                            }
                        llamadasGlobal+=subsMultipes;
                        for (int kk = 0; kk < llamadasColumnas3.length; kk++) {
                                llamadasGlobal+=llamadasColumnas3[kk]+"\r\n";
                        } 
                    }
                }
            }
            arrayReturn[0]=pub+llamadasGlobal;
            arrayReturn[1]=String.valueOf(pag_num);
            return arrayReturn;
	}
}
