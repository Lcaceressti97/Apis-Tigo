/**
 * Class PdfNotes.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.notes.dto.NotasModel;
import java.net.MalformedURLException;
import java.util.HashMap;
import javax.ejb.EJB;

public class PdfNotes {

    final static Logger logger = LoggerFactory.getLogger(PdfNotes.class);

    private final InvoiceUtils utils;

    HashMap<String, String> params= new HashMap<>();
    
    public PdfNotes(final InvoiceUtils utils,final HashMap<String, String> params_) {
        this.utils = utils;
        this.params=params_;
    }

    public String pdf(final NotasModel request) throws Exception {
        String encodedFile = "";
        final Base64 base64 = new Base64();
        //CLASS CLOSE
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final PdfWriter writer = new PdfWriter(out);
        final PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = null;
        //CLASS
        final PageTemplateNotes pageTemplate = new PageTemplateNotes();
        final CallTablesNotes titleHeaderTable = new CallTablesNotes(params);
        try {
            pdfDoc.addNewPage();
            document = new Document(pdfDoc);
            document.setMargins(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginTop,
                    InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginDown);
            pageTemplate.firstPage(document);
            callPageContent(titleHeaderTable, document, pdfDoc, pageTemplate, request);
            document.close();
            encodedFile = params.get("PDFINVOICE_MIME_PDF") + base64.encodeToString(out.toByteArray());
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(params.get("PDFINVOICE_LABEL_ERROR_PDF") + e.getMessage(), e);
        } finally {
            if (pdfDoc != null) {
                pdfDoc.close();
            }
            if (document != null) {
                document.close();
            }
            if (out != null) {
                out.close();
            }
            if (writer != null) {
                writer.close();
            }
        }
        return encodedFile;
    }
    
    public void callPageContent(final CallTablesNotes titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplateNotes pageTemplate, final NotasModel request) throws MalformedURLException {
            document.add(titleHeaderTable.title(request));
            document.add(titleHeaderTable.body(request));
            document.add(titleHeaderTable.bodyClient(request));
            document.add(titleHeaderTable.bodyTitle(request));
            document.add(titleHeaderTable.bodyTotal(request));
            document.add(titleHeaderTable.bodyFinal(request));
            document.add(titleHeaderTable.bodyFirma(request));
            document.add(titleHeaderTable.bodyCopy(request));
	}

}
