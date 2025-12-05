/**
 * Class PageContent.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.net.MalformedURLException;
import java.util.List;

import com.itextpdf.io.font.FontConstants;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;

import hn.com.tigo.core.invoice.pdf.structure.Calls;
import hn.com.tigo.core.invoice.pdf.structure.Customers;
import hn.com.tigo.core.invoice.pdf.structure.DataInvoice;
import hn.com.tigo.core.invoice.pdf.structure.Roaming;
import hn.com.tigo.core.invoice.pdf.structure.RoamingNav;
import hn.com.tigo.core.invoice.pdf.structure.ValuePay;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

public class PageContent {
	
	private final InvoiceUtils utils;
	
	public PageContent(final InvoiceUtils utils) {
		this.utils = utils;
	}
        
        /**
	 * The header page invoice calls detail
	 * 
	 * @param value
	 * @param dateInvoiceInformation
	 */
	public void firstPageContent(final ValuePay value, final DataInvoice dateInvoiceInformation,
			final Customers customersInformation, Document document, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit, final String invoiceEnd) {
		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(2, 57, 145)));
		PdfFont font = getPdfFont(FontConstants.TIMES_ROMAN);
		document.setFont(font);
		document.add(coustumer.fullName(customersInformation.getFullName()));
		document.add(coustumer.costumerInformations(customersInformation.getCellPhoneNumber()));
		document.add(coustumer.costumerInformations(customersInformation.getRtn()));
		document.add(coustumer.costumerInformations(customersInformation.getEmail()));
		document.add(coustumer.costumerInformations(customersInformation.getAddres()));
		document.add(coustumer.payDayLimit(dateInvoiceInformation.getPaydayLimit()));
		document.add(coustumer.dateOfIssue(dateInvoiceInformation.getDateOfIssue()));
		document.add(coustumer.InvoiceDataAndDate(dateInvoiceInformation.getBillNumber()));
		document.add(coustumer.InvoiceDataAndDate(dateInvoiceInformation.getBilledPeriod()));
		document.add(coustumer.InvoiceDataAndDate(dateInvoiceInformation.getCai()));
		document.add(coustumer.payValue(value.getValue()));
		document.add(coustumer.basicPlanCharge(value.getTotalUSD()));
		document.add(coustumer.additionalChargesAndTaxes(value.getTaxes()));
		//document.add(coustumer.basicPlanCharge(value.getBasicPlanCharge()));
		//document.add(coustumer.additionalChargesAndTaxes(value.getAdditionalCharges()));
		//document.add(coustumer.additionalChargesAndTaxes(value.getTaxes()));
		document.add(detail.planSubTotalDescription(objBill, this.utils));
		//document.add(coustumer.totalTitle("Total"));
		document.add(detail.planTotalSubDescription("$" + utils.space(String.valueOf(utils.formatAmount(detail.getTotalPrecioSinIva())), 17 - String.valueOf(utils.formatAmount(this.utils.roundOutDecimal(detail.getTotalPrecioSinIva(), 2))).length()), "$                               0.00", "$ " + utils.formatAmount(this.utils.roundOutDecimal(detail.getTotalPrecioSinIva() - detail.getDescuento(), 2)), utils));
		document.add(detail.planTotalDescription(objBill, this.utils, detail));
		if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
			if ("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
					if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
						document.add(coustumer.carnetDiploIncoiceNav(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", "")));
					}else {
						document.add(coustumer.carnetDiploIncoice(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", "")));
					}
				}
			}
		} else {
			if ("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
					if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~").length > 1) {
						if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
							document.add(coustumer.correExentaIncoiceNav(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]));
							document.add(coustumer.correRegExentaIncoiceNav(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[1]));
						}else {
							document.add(coustumer.correExentaIncoice(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]));
							document.add(coustumer.correRegExentaIncoice(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[1]));
						}
						
					}
				}
			}
		}
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			document.add(coustumer.deadLineNav(deadLine));
			document.add(coustumer.rangeIncoiceNav("Del " + invoiceInit + " al " + invoiceEnd));
		}else {
			document.add(coustumer.deadLine(deadLine));
			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
		}
	}
	
	public static PdfFont getPdfFont(final String font){
	    try{
	        return PdfFontFactory.createFont(font);
	    }catch (final Exception e){
	        System.out.println("Error " + e);
	    }
	    return null;
	}

	public void callPageContent(final List<Calls> calls, final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI) throws MalformedURLException {
		int registrationCounter = 0;
		for (Calls call : calls) {
			if (registrationCounter == InvoiceConstantListener.maximumRegistrationPage) {
					
				pageTemplate.newPage(document, pdfDoc, objBill, numberDEI);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.body(call));
			registrationCounter++;
		}
		document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1, totalFinal2));
	}
	
	public void callPageContentRoaming(final List<Roaming> calls, final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI, final long type, final ResumenInformation resumenInformation) throws MalformedURLException {
		int registrationCounter = 0;
		for (Roaming call : calls) {
			if (registrationCounter ==48) {
					
				pageTemplate.newPageRoaming(document, pdfDoc, objBill, numberDEI, type, resumenInformation);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.bodyRoaming(call));
			registrationCounter++;
		}
		//document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1, totalFinal2));
	}
	
	public void callPageContentRoamingNav(final List<RoamingNav> calls, final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI, final long type, final ResumenInformation resumenInformation) throws MalformedURLException {
		int registrationCounter = 0;
		for (RoamingNav call : calls) {
			if (registrationCounter ==48) {
					
				pageTemplate.newPageRoaming(document, pdfDoc, objBill, numberDEI, type, resumenInformation);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.bodyRoamingNav(call));
			registrationCounter++;
		}
		//document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1, totalFinal2));
	}
	
	public void callFinalPageContent(final CallTables titleHeaderTable, Document document, final PdfDocument pdfDoc, final PageTemplate pageTemplate, final BILLINFO objBill, final String numberDEI, 
			final String monto1, final String monto2, final String monto3, final String tiempo1, final String tiempo2, final String tiempo3) throws MalformedURLException {
		document.add(titleHeaderTable.totalMinutesPlanAll(0, "Total Minutos", tiempo1, " ", " ", "Valor Total Minutos", monto1));
	}
}
