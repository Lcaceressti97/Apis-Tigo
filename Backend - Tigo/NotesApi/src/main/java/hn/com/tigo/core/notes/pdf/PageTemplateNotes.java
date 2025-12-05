/**
 * Class PageTemplateNotes.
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


public class PageTemplateNotes {

	CallTables TitleHeaderTable = new CallTables();
	
	public PageTemplateNotes() {
		
	}
	

	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 */
	public void firstPage(Document document) throws MalformedURLException {
		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/initNotes.png");
		Image image = new Image(data);
		image.setFixedPosition(-420, 750);
		document.add(image.setAutoScale(true));
                ImageData dataLine = ImageDataFactory.create("./properties/InvoiceProcessListener/line.png");
		Image imageLine = new Image(dataLine);
		imageLine.setFixedPosition(0, 745);
		document.add(imageLine.setAutoScale(true));
                ImageData dataClient = ImageDataFactory.create("./properties/InvoiceProcessListener/client.png");
		Image imageClient = new Image(dataClient);
		imageClient.setFixedPosition(InvoiceConstantListener.constMarginZero, 590);
		document.add(imageClient.setAutoScale(true));
                ImageData dataLine2 = ImageDataFactory.create("./properties/InvoiceProcessListener/line.png");
		Image imageLine2 = new Image(dataLine2);
		imageLine2.setFixedPosition(0, 40);
		document.add(imageLine2.setAutoScale(true));
	}
	
}
