/**
 * Class CallTables.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;

import hn.com.tigo.core.invoice.pdf.structure.Calls;
import hn.com.tigo.core.invoice.pdf.structure.Roaming;
import hn.com.tigo.core.invoice.pdf.structure.RoamingNav;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;

public class CallTables {

	Cells cell = new Cells();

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
				InvoiceConstantListener.paramYHeaderInvoiceCallsDetail,
				InvoiceConstantListener.paramWidthHeaderInvoiceCallsDetail);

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
	
	public Table bodyRoaming(Roaming call) {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		bodyInformationInvoiceCallsDetail.setTextAlignment(TextAlignment.CENTER);
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getNo()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getDate()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getHour()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsDuration(call.getDuration()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getNumero()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getDestination()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getOperador()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getValue()));

		bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyInformationInvoiceCallsDetail;
	}
	
	public Table bodyRoamingNav(RoamingNav call) {
		float[] pointColumnWidths = { 50F, 75F, 75F, 75F, 75F, 75F, 75F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		bodyInformationInvoiceCallsDetail.setTextAlignment(TextAlignment.CENTER);
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getNo()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getDate()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getHour()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsRight(call.getDuration()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getApn()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getOperador()));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(call.getValue()));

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
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Fecha"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Hora"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Destino"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCallsDuracion("Duración"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Valor"));

		bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginTop(InvoiceConstantListener.marginTopBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyTitleInvoiceCallsDetail;
	}
	
	public Table bodyTitleRoaming() {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);

		// title table
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("No."));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Fecha"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Hora"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCallsDuracion("Duración"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Número"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Destino"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Operador"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Valor"));

		bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginTop(0);
		bodyTitleInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyTitleInvoiceCallsDetail;
	}
	
	public Table bodyTitleRoamingMsj() {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);

		// title table
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("No."));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Fecha"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Hora"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Cantidad"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Número"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Destino"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Operador"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Valor"));

		bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginTop(0);
		bodyTitleInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

		return bodyTitleInvoiceCallsDetail;
	}

	public Table bodyTitleRoamingApn() {
		float[] pointColumnWidths = { 50F, 75F, 75F, 75F, 75F, 75F, 75F };
		Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);

		// title table
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("No."));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Fecha"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Hora"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Duración KB"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("APN"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Operador"));
		bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls("Valor"));

		bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		bodyTitleInvoiceCallsDetail.setMarginTop(0);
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
		float[] pointColumnWidths = { 300F, 100F, 100F };
		Table totalMinutesPlan = new Table(pointColumnWidths);

		totalMinutesPlan.addCell(cell.cellGeneralEightRight(detail).setBold());
		totalMinutesPlan.addCell(cell.cellGeneralSevenCenter(totalDuration));
		totalMinutesPlan.addCell(cell.cellGeneralEightLeft(totalValue));

		totalMinutesPlan.setMarginTop(InvoiceConstantListener.tenGeneral);
		totalMinutesPlan.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
		totalMinutesPlan.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
		// totalMinutesPlan.setMarginLeft(InvoiceConstantListener.marginTotalMinutesPlan);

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
	public Table totalMinutesPlanAll(final int count, final String title1, final String monto1, final String title2,
			final String monto2, final String title3, final String monto3) {
		float[] pointColumnWidths = { 50F, 40F, 30F, 30F, 50F, 40F };
		Table totalMinutesPlanAll = new Table(pointColumnWidths);
		if (count == 1) {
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

	public Table titleResume(final BILLLIST.BILLINFO request) throws ParseException {

		float[] pointColumnWidths = { 60F, 60F, 80F, 10F, 60F, 20F, 60F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		Locale locale = new Locale("es", "ES");
		SimpleDateFormat dfp = new SimpleDateFormat("dd-MM-yyyy", locale);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date beginDate = sdf.parse(request.getBILLCYCLEINFO().getBILLCYCLEBEGIN());
		Date endDate = sdf.parse(request.getBILLCYCLEINFO().getBILLCYCLEEND());
		Date dueDate = sdf.parse(request.getBILLCYCLEINFO().getDUEDATE());
		bodyInformationInvoiceCallsDetail
				.addCell(cell.cellGeneralSevenCenter(request.getBILLRUN().get(0).getCUSTOMINFO().getCUSTID()));
		bodyInformationInvoiceCallsDetail
				.addCell(cell.cellGeneralSevenCenter(request.getBILLRUN().get(0).getBILLPROP().getINVOICEID()));
		bodyInformationInvoiceCallsDetail
				.addCell(cell.cellGeneralSevenCenter("Del " + dfp.format(beginDate) + " al " + dfp.format(endDate)));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellGeneralEightRight("."));
		bodyInformationInvoiceCallsDetail
				.addCell(cell.cellGeneralEightRight(request.getBILLRUN().get(0).getCURBILL().getCHARGE() + "00"));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellGeneralEightRight("."));
		bodyInformationInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(dfp.format(dueDate)));

		bodyInformationInvoiceCallsDetail.setWidth(350);
		bodyInformationInvoiceCallsDetail.setMarginLeft(198);

		bodyInformationInvoiceCallsDetail.setMarginTop(60);
		return bodyInformationInvoiceCallsDetail;
	}

	public Table titleResumePlans(final BILLLIST.BILLINFO request) throws ParseException {

		float[] pointColumnWidths = { 100F };
		Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
		int count = 0;
		for (hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY obj : request.getBILLRUN().get(0).getBILLSUMCHARGESUMM().getDISPFEECATEGORY()) {
			if("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(obj.getDISPFEECATEGORY())) {
				for (CATEGORYCHARGESUMM category : obj.getCATEGORYCHARGESUMM()) {
					if("C_PRIMARY_VOICE".equalsIgnoreCase(category.getDISPFEEITEMGROUP())){
						bodyInformationInvoiceCallsDetail.addCell(cell.cellGeneralSevenLeft(category.getDESC()));
						count++;
						if(count ==10) {
							break;
						}
					}
				}
			}
		}
		bodyInformationInvoiceCallsDetail.setFixedPosition(40, 60, 100);
		return bodyInformationInvoiceCallsDetail;
	}

}
