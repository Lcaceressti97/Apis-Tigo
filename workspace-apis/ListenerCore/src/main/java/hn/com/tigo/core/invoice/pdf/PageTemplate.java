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

import com.itextpdf.io.IOException;
import com.itextpdf.io.font.FontConstants;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;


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
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/initNotes.gif");
		Image image = new Image(data);
		image.setFixedPosition(6, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		
		Paragraph title = new Paragraph("FACTURA");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(25).setFont(cf.fontBold);
		title.setFixedPosition(16, 790, 200);
		document.add(title);
		
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.gif");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));

		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/line.gif");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, 34);
		document.add(imageFooterPage.setAutoScale(true));
		
		ResumenInformation resumenInfor = new ResumenInformation();
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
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
		document.add(TitleHeaderTable.bodyTitle());
	}
	
	public void secondPageUnified(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI, boolean active) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/initNotes.gif");
		Image image = new Image(data);
		image.setFixedPosition(6, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		Paragraph title = new Paragraph("FACTURA");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(25).setFont(cf.fontBold);
		title.setFixedPosition(16, 790, 200);
		document.add(title);
		
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.gif");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));
		
		Paragraph titleTable = new Paragraph("DETALLE CONSUMO RESUMEN");
		titleTable.setFontSize(16).setFont(cf.fontBold);
		//PdfFont fontTab = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		//titleTable.setFontSize(16).setFont(fontTab);
		titleTable.setFixedPosition(180, 725, 800);
		document.add(titleTable);

		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/line.gif");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, 34);
		document.add(imageFooterPage.setAutoScale(true));
		
		ResumenInformation resumenInfor = new ResumenInformation();
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}
		String[] parts = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
		document.add(TitleHeaderTable.header("Número Padre:", parts[1].toString().trim(), "No. Factura:  ", numberDEI));
	    if(active) {
		   document.add(TitleHeaderTable.bodyTitleUnified());
	    }
	}
	
	public void newPageAll(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/initNotes.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		
		Paragraph title = new Paragraph("FACTURA");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(25).setFont(cf.fontBold);
		title.setFixedPosition(16, 790, 200);
		document.add(title);
		
		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/line.gif");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		ResumenInformation resumenInfor = new ResumenInformation();
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}
		/**if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}*/
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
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
		data = ImageDataFactory.create("./properties/InvoiceProcessListener/Fondo.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.marginRightPlanDescription);
		document.add(image.setAutoScale(true));
		
		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(2, 57, 145)));
		PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		document.setFont(font);
		
		Paragraph title = new Paragraph("FACTURA");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(25).setFont(cf.fontBold);
		title.setMarginLeft(12);
		title.setMarginTop(12);
		document.add(title);
		ImageData dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.footer);
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		
		ResumenInformation resumenInfor = new ResumenInformation();

		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}
		
		document.add(resumenInfor.titleGeneric("Representantelegal@tigo.com.hn|Nomenclatura: E=Exento Ex=Exonerado G=Gravable", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 6));
		document.add(resumenInfor.titleGeneric("Fecha Limite de Emisión:", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 0));
		document.add(resumenInfor.titleGeneric("|Rango de Documentos Fiscales Autorizados", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 129, 0));
		
	}
	
	/**
	 * The page show the balance
	 * @author kimberly Ardon
	 * @param document
	 */
	public void pageAccountStatus(Document document, PdfDocument pdfDoc, final BILLINFO objBill, int img, int esc, int parr) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		
		ImageData data;
		data = ImageDataFactory.create("./properties/InvoiceProcessListener/FondoStatus.gif");
		Image image = new Image(data);
		//image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.marginRightPlanDescription);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 565);
		document.add(image.setAutoScale(true));
		
		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(2, 57, 145)));
		PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		document.setFont(font);
		
		//estado de cuenta mensual
		ImageData dataCentro;
		dataCentro = ImageDataFactory.create("./properties/InvoiceProcessListener/CargoServiciosTigo.gif");	
		Image imageCenter = new Image(dataCentro);
		imageCenter.setFixedPosition(6, 390);
		document.add(imageCenter.scaleAbsolute(252, 150));
		
		ImageData dataCentro1;
		dataCentro1 = ImageDataFactory.create("./properties/InvoiceProcessListener/CargoServiciosTigo1.gif");	
		Image imageCenter1 = new Image(dataCentro1);
		imageCenter1.setFixedPosition(260, 390);
		document.add(imageCenter1.scaleAbsolute(110, 150));
		
		ImageData dataCentro2;
		dataCentro2 = ImageDataFactory.create("./properties/InvoiceProcessListener/CargoServiciosTigo1.gif");	
		Image imageCenter2 = new Image(dataCentro2);
		imageCenter2.setFixedPosition(370, 390);
		document.add(imageCenter2.scaleAbsolute(110, 150));
		
		ImageData dataCentro3;
		dataCentro3 = ImageDataFactory.create("./properties/InvoiceProcessListener/CargoServiciosTigo1.gif");	
		Image imageCenter3 = new Image(dataCentro3);
		imageCenter3.setFixedPosition(480, 390);
		document.add(imageCenter3.scaleAbsolute(110, 150));

		//barraGriss
		ImageData dataGris0;
		dataGris0 = ImageDataFactory.create("./properties/InvoiceProcessListener/BarraGris.png");	
		Image imagenGris0 = new Image(dataGris0);
		imagenGris0.setFixedPosition(260, 390);
		document.add(imagenGris0.scaleAbsolute(330, 21));
				
		//imagen adaptable al texto
		ImageData dataExpand;
		dataExpand = ImageDataFactory.create("./properties/InvoiceProcessListener/Centro-001.png");	
		Image imagenExpand = new Image(dataExpand);
		imagenExpand.setFixedPosition(0, img);
		document.add(imagenExpand.scaleAbsolute(590, esc));
		
		//iconPage
		ImageData pageIcon;
		pageIcon = ImageDataFactory.create("./properties/InvoiceProcessListener/paginaIcon.png");	
		Image imagenPageIcon = new Image(pageIcon);
		imagenPageIcon.setFixedPosition(12, 500);
		document.add(imagenPageIcon.scaleAbsolute(20, 30));
		
		ImageData dataTelicon;
		dataTelicon = ImageDataFactory.create("./properties/InvoiceProcessListener/iconoTel.png");	
		Image imagenTelicon = new Image(dataTelicon);
		imagenTelicon.setFixedPosition(16, 460);
		document.add(imagenTelicon.scaleAbsolute(12, 20));
		
		ImageData page2Icon;
		page2Icon = ImageDataFactory.create("./properties/InvoiceProcessListener/pagina2Icon.png");	
		Image imagenPage2Icon = new Image(page2Icon);
		imagenPage2Icon.setFixedPosition(12, 415);
		document.add(imagenPage2Icon.scaleAbsolute(20, 28));
		
		//iconoSync
		ImageData dataSync;
		dataSync = ImageDataFactory.create("./properties/InvoiceProcessListener/iconoSync.png");	
		Image imagenSync = new Image(dataSync);
		imagenSync.setFixedPosition(12, 340);
		document.add(imagenSync.scaleAbsolute(20, 20));
		
		//iconoTelefono
		ImageData dataTel;
		dataTel = ImageDataFactory.create("./properties/InvoiceProcessListener/iconoTel.png");	
		Image imagenTel = new Image(dataTel);
		imagenTel.setFixedPosition(16, 290);
		document.add(imagenTel.scaleAbsolute(12, 20));
		
		//barraGriss
		ImageData dataGris;
		dataGris = ImageDataFactory.create("./properties/InvoiceProcessListener/BarraGris.png");	
		Image imagenGris = new Image(dataGris);
		imagenGris.setFixedPosition(267, img);
		document.add(imagenGris.scaleAbsolute(322, 21));
		
		ImageData dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.footer);
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		
		ResumenInformation resumenInfor = new ResumenInformation();
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		} else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}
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
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/initNotes.gif");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		
		Paragraph title = new Paragraph("FACTURA");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(25).setFont(cf.fontBold);
		title.setFixedPosition(16, 790, 200);
		document.add(title);
		
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.gif");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));
		
		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/line.gif");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, 34);
		document.add(imageFooterPage.setAutoScale(true));
		
		ResumenInformation resumenInfor = new ResumenInformation();
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/navegaFooter.gif");
			document.add(resumenInfor.titleGeneric("NAVEGA S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 80, 18));
			document.add(resumenInfor.titleGeneric("Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}else {
			//dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.gif");
			document.add(resumenInfor.titleGeneric("Telefónica Celular S.A. de C.V.", FontConstants.TIMES_BOLD, 6, 0, 46, 110, 16, 18));
			document.add(resumenInfor.titleGeneric("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 102, 18));
			document.add(resumenInfor.titleGeneric("tu celular *611|Ingresa a www.tigo.com.hn", FontConstants.TIMES_ROMAN, 6, 0, 46, 110, 16, 12));
		}
		
		//Image imageFooterPage = new Image(dataImgFooterPage);
		//imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		//document.add(imageFooterPage.setAutoScale(true));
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
