/**
 * Class PageTemplate.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

import java.net.MalformedURLException;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Image;
import hn.com.tigo.notes.utils.SingletonInvoice;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;


public class PageTemplate {

	CallTables TitleHeaderTable = new CallTables();
        
        public PageTemplate() {
            
	}
        
        @EJB
        SingletonInvoiceLocal sLInvoice;
        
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
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-008.jpg");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.jpg");
                dataGray.setHeight(50);
		Image gray = new Image(dataGray);
		gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, 730);
		document.add(gray.setAutoScale(true));
		ImageData dataImgFooterPage;
		if(sLInvoice.getParams().get("PAGE_CONTENT_NUMBER_2").equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/navegaFooter.jpg");
		}else {
			dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.jpg");
		}
		
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			document.add(TitleHeaderTable.header(sLInvoice.getParams().get("PAGE_CONTENT_LABEL_TEL"), sLInvoice.getParams().get("PAGE_CONTENT_PREFIJO_AREA") + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), sLInvoice.getParams().get("PAGE_CONTENT_LABEL_N_FACTURA"), numberDEI));
		}else {
			document.add(TitleHeaderTable.header(sLInvoice.getParams().get("PAGE_CONTENT_LABEL_TEL"), sLInvoice.getParams().get("PAGE_CONTENT_PREFIJO_AREA") + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), sLInvoice.getParams().get("PAGE_CONTENT_LABEL_N_FACTURA"), numberDEI));
		}
		document.add(TitleHeaderTable.bodyTitle());
	}
	
	public void newPageAll(Document document, PdfDocument pdfDoc, final BILLINFO objBill, final String numberDEI) throws MalformedURLException {
		pdfDoc.addNewPage();
		AreaBreak pageChangeInitial = new AreaBreak();
		document.add(pageChangeInitial);
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-008.jpg");
		Image image = new Image(data);
		image.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.paramYNewPageHeader);
		document.add(image.setAutoScale(true));
		//ImageData dataGray = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-003.jpg");
		//Image gray = new Image(dataGray);
		//gray.setFixedPosition(InvoiceConstantListener.paramXNewPageFooter, InvoiceConstantListener.paramYNewPageFooter);
		//document.add(gray.setAutoScale(true));
		ImageData dataImgFooterPage = ImageDataFactory.create("./properties/InvoiceProcessListener/97594203F201908-004.jpg");
		Image imageFooterPage = new Image(dataImgFooterPage);
		imageFooterPage.setFixedPosition(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constMarginZero);
		document.add(imageFooterPage.setAutoScale(true));
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			document.add(TitleHeaderTable.header(sLInvoice.getParams().get("PAGE_CONTENT_LABEL_TEL"), sLInvoice.getParams().get("PAGE_CONTENT_PREFIJO_AREA") + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), sLInvoice.getParams().get("PAGE_CONTENT_LABEL_N_FACTURA"), numberDEI));
		}else {
			document.add(TitleHeaderTable.header(sLInvoice.getParams().get("PAGE_CONTENT_LABEL_TEL"), sLInvoice.getParams().get("PAGE_CONTENT_PREFIJO_AREA") + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), sLInvoice.getParams().get("PAGE_CONTENT_LABEL_N_FACTURA"), numberDEI));
		}
	}

	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 */
	public void firstPage(Document document, final BILLINFO objBill) throws MalformedURLException {
		ImageData data = ImageDataFactory.create(InvoiceConstantListener.imagenHeader);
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
	
}
