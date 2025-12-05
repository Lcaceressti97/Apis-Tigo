/**
 * Class CallTables.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;

import hn.com.tigo.core.notes.pdf.structure.Calls;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.notes.utils.SingletonInvoice;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;

public class CallTables {

	Cells cell = new Cells();
        public CallTables() {
        }
        
        @EJB
        SingletonInvoiceLocal sLInvoice;
        
	/**
	 * The header page invoice calls detail
	 * 
	 * @param titleNumber
	 * @param number
	 * @param titleNumberInvoice
	 * @param NumberInvoice
	 * @return headerInvoiceCallsDetail type Table itext
	 */
	public Table header(String titleNumber, String number, String titleNumberInvoice, String NumberInvoice) {
		float[] pointColumnWidths = { 78F, 100F };
		Table headerInvoiceCallsDetail = new Table(pointColumnWidths);

		headerInvoiceCallsDetail.addCell(cell.cellGeneralEightLeft(titleNumber).setBold());
		headerInvoiceCallsDetail.addCell(cell.cellGeneralEightLeft(number));
		headerInvoiceCallsDetail.addCell(cell.cellGeneralEightLeft(titleNumberInvoice).setBold());
		headerInvoiceCallsDetail.addCell(cell.cellGeneralEightLeft(NumberInvoice));

		headerInvoiceCallsDetail.setFixedPosition(InvoiceConstantListener.paramXHeaderInvoiceCallsDetail,
				InvoiceConstantListener.paramYHeaderInvoiceCallsDetail, InvoiceConstantListener.paramWidthHeaderInvoiceCallsDetail);

		return headerInvoiceCallsDetail;
	}

	/**
	 * This information the body invoice calls detail
	 * 
	 * @param call
	 * @return Table type Table itext
	 */
	public Table body(Calls call) {
		float[] pointColumnWidths = { 100F, 100F, 100F, 100F, 100F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		bodyInformationInvoiceCallsDetail.setTextAlignment(TextAlignment.CENTER);
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getDateCall()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getHourCall()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getDestinationCall()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsDuration(call.getDurationCall()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getValeCall()));

		bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyInformationInvoiceCallsDetail;
	}
        
        /**
	 * This information the body Total
	 * 
	 * @param title	 
         * @param totalMinutes
         * @param totalAmount
	 * @return Table with totalAmount
	 */
        public Table bodyTotal(final String title, final String totalMinutes, final String totalAmount) {
		float[] pointColumnWidths = { 100F, 40F, 158F, 100F, 100F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		bodyInformationInvoiceCallsDetail.setTextAlignment(TextAlignment.CENTER);
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(""));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(""));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsBold(title));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsDuration(totalMinutes));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(totalAmount));

		bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyInformationInvoiceCallsDetail;
	}

	/**
	 * This title the body invoice calls detail
	 * 
	 * @param call
	 * @return Table type Table itext
	 */
	public Table bodyTitle() {
		float[] pointColumnWidths = { 100F, 100F, 100F, 100F, 100F };
		Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);

		// title table
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(sLInvoice.getParams().get("CELLTABLES_FECHA")));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(sLInvoice.getParams().get("CELLTABLES_HORA")));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(sLInvoice.getParams().get("CELLTABLES_DESTINO")));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCallsDuracion(sLInvoice.getParams().get("CELLTABLES_DURACION")));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(sLInvoice.getParams().get("CELLTABLES_VALOR")));

		bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginTop(InvoiceConstantListener.marginTopBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyTitleInvoiceCallsDetail;
	}
	
        /**
	 * This information total Minutes Plan
	 * 
	 * @param detail	 
         * @param totalDuration
         * @param totalValue
	 * @return total Minutes Plan
	 */
	public Table totalMinutesPlan(String detail, String totalDuration, String totalValue) {
		float[] pointColumnWidths = { 300F, 100F, 100F};
		Table totalMinutesPlan = new Table(pointColumnWidths);

		totalMinutesPlan.addCell(cell.cellGeneralEightRight(detail).setBold());
		totalMinutesPlan.addCell(cell.cellGeneralSevenCenter(totalDuration));
		totalMinutesPlan.addCell(cell.cellGeneralEightLeft(totalValue));
		
		totalMinutesPlan.setMarginTop(InvoiceConstantListener.tenGeneral);
                totalMinutesPlan.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		totalMinutesPlan.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
		//totalMinutesPlan.setMarginLeft(InvoiceConstantListener.marginTotalMinutesPlan);

		return totalMinutesPlan;
	}
	
        /**
	 * This information total Minutes all plans
	 * 
	 * @param count	 
         * @param title1
         * @param monto1
         * @param title2
         * @param monto2
         * @param title3
         * @param monto3
	 * @return total Minutes all plans
	 */
	public Table totalMinutesPlanAll(final int count, final String title1, final String monto1, final String title2, final String monto2, final String title3, final String monto3) {
		float[] pointColumnWidths = { 50F, 40F, 30F, 30F, 50F, 40F};
		Table totalMinutesPlanAll = new Table(pointColumnWidths);
		if(count == 1) {
			totalMinutesPlanAll.setMarginTop(InvoiceConstantListener.marginTopBodyInvoiceCallsDetail);
		}
		
		totalMinutesPlanAll.addCell(cell.cellGeneralEightLeft(title1).setBold());
		totalMinutesPlanAll.addCell(cell.cellGeneralEightRight(monto1));
		totalMinutesPlanAll.addCell(cell.cellGeneralEightLeft(title2).setBold());
		totalMinutesPlanAll.addCell(cell.cellGeneralEightRight(monto2));
		totalMinutesPlanAll.addCell(cell.cellGeneralEightLeft(title3).setBold());
		totalMinutesPlanAll.addCell(cell.cellGeneralEightLeft(monto3));
		
                totalMinutesPlanAll.setMarginTop(20);
		totalMinutesPlanAll.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetailTotal);
		totalMinutesPlanAll.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return totalMinutesPlanAll;
	}
	
}
