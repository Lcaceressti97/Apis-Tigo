/**
 * Class PageTemplate.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;

import java.net.MalformedURLException;
import java.text.ParseException;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Image;


public class PageTemplate {

	CallTables TitleHeaderTable = new CallTables();
	
	public PageTemplate() {
		
	}
	
	/**
	 * Is the format the page of calls details
	 * 
	 * @param document
	 * @param pdfDoc
	 */
	public void newPage(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-008.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.gif");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));
		ImageData dataImgFooterPage;
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/navegaFooter.gif");
		}else {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.gif");
		}
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			if("B2B Corp SMS".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
			}else { 
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));		
			}
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			if("B2B Corp SMS".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
			}else { 
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));	
			}
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI));
		}
		document.add(TitleHeaderTable.bodyTitle());
	}
	
	public void newPageAll(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-008.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.gif");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		/**if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}*/
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			if("B2B Corp SMS".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
			}else { 
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));		
			}
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			if("B2B Corp SMS".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
			}else { 
				document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));		
			}
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI));
		}
	}

	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 */
	public void firstPage(Document document, final BILLINFO objBill) throws MalformedURLException {
		ImageData data;
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			data = ImageDataFactory.create(InvoiceConstantListener.imagenHeader);
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			data = ImageDataFactory.create(InvoiceConstantListener.imagenHeader);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			data = ImageDataFactory.create(InvoiceConstantListener.imagenHeader);
		}else {
			data = ImageDataFactory.create(InvoiceConstantListener.imagenHeaderCuenta);
		}
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.marginRightPlanDescription);
		document.add(image.setAutoScale(true));
		ImageData dataImgFooterPage;
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
		}else {
			dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
		}
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
	}
	
	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 */
	public void firstPageResume(Document document) throws MalformedURLException {
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag1.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
		document.add(image.setAutoScale(true));
	}
	
	public void secondPageResume(Document document, PdfDocument pdfDoc, final CallTables titleHeaderTable, final BILLLIST.BILLINFO request) throws MalformedURLException, ParseException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag2.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
		document.add(image.setAutoScale(true));
		document.add(titleHeaderTable.titleResume(request));
	}
	
	public void tercerPageResume(Document document, PdfDocument pdfDoc, final CallTables titleHeaderTable, final BILLLIST.BILLINFO request) throws MalformedURLException, ParseException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag3.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
		document.add(image.setAutoScale(true));
		document.add(titleHeaderTable.titleResume(request));
	}
	
	public void newPageRoaming(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI, final long type, final ResumenInformation resumenInformation) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-008.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.gif");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));
		ImageData dataImgFooterPage;
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/navegaFooter.gif");
		}else {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.gif");
		}
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		if(type==0) {
			document.add(resumenInformation.titleRoaming("DETALLE CONSUMO LLAMADAS ROAMING"));
		}else if( type==1) {
			document.add(resumenInformation.titleRoaming("DETALLE CONSUMO MENSAJES ROAMING"));
		}else {
			document.add(resumenInformation.titleRoaming("DETALLE CONSUMO NAVEGACION ROAMING"));
		}
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI));
		}
		if(type==0) {
			document.add(TitleHeaderTable.bodyTitleRoaming());
		}else if( type==1) {
			document.add(TitleHeaderTable.bodyTitleRoamingMsj());
		}else {
			document.add(TitleHeaderTable.bodyTitleRoamingApn());
		}
	}
	
}
