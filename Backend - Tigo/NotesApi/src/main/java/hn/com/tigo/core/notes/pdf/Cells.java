/**
 * Class Cells.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;

public class Cells {

    /**
     * This is cell special for title of the table Plan
     */
    public Cell cellTitleTablePlan(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell title = new Cell();
        title.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeFullName).setBold());
        title.setBorder(null);
        title.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        title.setPaddingTop(InvoiceConstantListener.constMarginZero);
        title.setTextAlignment(TextAlignment.CENTER);

        return title;
    }

    /**
     * This is cell special for the table Detail
     */
    public Cell cellDetail(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCellDetail).setBold());
        titleDetail.setBorder(null);
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }

    /**
     * The Cell General is name whit size and alignment
     */
    public Cell cellGeneralSevenLeft(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.LEFT);

        return data;
    }

    public Cell cellGeneralSevenRight(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.RIGHT);

        return data;
    }

    public Cell cellGeneralSevenCenter(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.CENTER);

        return data;
    }

    public Cell cellGeneralEightLeft(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.eighGeneral));
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.LEFT);

        return data;
    }

    public Cell cellGeneralEightRight(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.eighGeneral));
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.RIGHT);

        return data;
    }

    /**
     * This is cell special for title of the table calls
     */
    public Cell cellTitleCalls(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.tenGeneral).setBold());
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }

    /**
     * This is cell special for title of the table calls
     */
    public Cell cellTitleCallsDuracion(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.tenGeneral).setBold());
        titleDetail.setBorder(null);
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }

    /**
     * This is cell special for the table calls
     */
    public Cell cellCalls(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }
    
    public Cell cellFirmas(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setTextAlignment(TextAlignment.LEFT);
        titleDetail.setHeight(30);
        return titleDetail;
    }
    
    public Cell cellCallsNoBorder(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setTextAlignment(TextAlignment.LEFT);
        titleDetail.setBorder(null);
        return titleDetail;
    }
    
    public Cell cellCallsNoBorderSize(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.setTextAlignment(TextAlignment.LEFT);
        titleDetail.setBorder(null);
        titleDetail.add(titleParagraph.setFontSize(12));
        return titleDetail;
    }

    /**
     * This is cell special for the table calls
     */
    public Cell cellCallsBold(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.CENTER);
        titleDetail.setBold();
        return titleDetail;
    }

    public Cell cellCallsDuration(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }

}
