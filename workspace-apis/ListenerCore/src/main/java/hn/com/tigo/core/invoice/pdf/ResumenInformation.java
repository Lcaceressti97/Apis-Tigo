/**
 * Class ResumenInformation.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.util.ArrayList;

import com.itextpdf.io.font.FontConstants;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.ARTRANS;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO;
//import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY;
//import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;;
public class ResumenInformation {

	public ResumenInformation() {
	};

	/**
	 * @param nameString
	 * @return fullName type Paragraph itext for format the name of costumer
	 */
	public Paragraph fullName(String nameString) {

		Paragraph title = new Paragraph("Nombre del Cliente:");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(14).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(14).setFont(font);

		Paragraph fullName = new Paragraph(nameString);
		fullName.setFontSize(InvoiceConstantListener.sizeFullName).setBold();
		fullName.setMarginLeft(8);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(fullName);
		comb.setFixedPosition(16, 767, 500);

		return comb;
	}

	/**
	 * 
	 * @param costumerInformationsString
	 * @return costumerInformations type Paragraph itext for format the information
	 *         general of costumer
	 */
	public Paragraph costumerInformations(String costumerTitleInfo, String costumerInformationsString, int marginLeft,
			float y) {

		Paragraph title = new Paragraph(costumerTitleInfo);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(7).setFont(font);

		Paragraph costumerInformations = new Paragraph(costumerInformationsString);
		costumerInformations.setFontSize(InvoiceConstantListener.sizeCostumerInformations);
		costumerInformations.setMarginLeft(marginLeft);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(costumerInformations);
		comb.setFixedPosition(16, y, 800);

		return comb;
	}

	/**
	 * 
	 * @param paydayLimitString
	 * @return paydayLimit type Paragraph itext for format the pay day limit the
	 *         invoice of costumer
	 */
	public Paragraph payDayLimit(String payDayLimitString) {

		Paragraph title = new Paragraph("Fecha límite de pago:");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(14).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(13).setFont(font);

		Paragraph payDayLimit = new Paragraph(payDayLimitString);
		payDayLimit.setFontSize(InvoiceConstantListener.tenGeneral).setBold();
		payDayLimit.setMarginLeft(2);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(payDayLimit);
		comb.setFixedPosition(16, 644, 400);

		return comb;
	}

	/**
	 * 
	 * @param dataAndDateString
	 * @return dataAndDate type Paragraph itext for format the data and date of page
	 *         the invoice
	 */
	public Paragraph InvoiceDataAndDate(String dataAndDateTitle, String dataAndDateString, int marginLeft, float y) {

		Paragraph title = new Paragraph(dataAndDateTitle);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(8).setFont(font);

		Paragraph dataAndDate = new Paragraph(dataAndDateString);
		dataAndDate.setFontSize(InvoiceConstantListener.eighGeneral);
		dataAndDate.setMarginLeft(marginLeft);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(dataAndDate);
		comb.setFixedPosition(16, y, 400);

		return comb;
	}

	/**
	 * 
	 * @param dateString
	 * @return dateOfIssue type Paragraph itext for format the data of issue of page
	 *         the invoice
	 */
	public Paragraph dateOfIssue(String dateOfIssueTitile, String dateOfIssueString) {

		Paragraph title = new Paragraph(dateOfIssueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(8).setFont(font);

		Paragraph dateOfIssue = new Paragraph(dateOfIssueString);
		dateOfIssue.setFontSize(InvoiceConstantListener.eighGeneral);
		dateOfIssue.setMarginLeft(14);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(dateOfIssue);
		comb.setFixedPosition(16, 633, 400);

		return comb;
	}

	/**
	 * 
	 * @param valueString
	 * @return value type Paragraph itext for format the pay value of invoice
	 */
	public Paragraph payValue(String valueString, float x, float y, float width) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(InvoiceConstantListener.sizePayValue).setBold();
		value.setFixedPosition(x, y, width);

		return value;
	}

	public Paragraph titleValTot(String valueTitile, float x, float y, float width) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(15).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(15).setFont(font);
		title.setFixedPosition(x, y, width);

		return title;
	}

	/**
	 * 
	 * @param basicPlanChargeString
	 * @return basicPlanCharge type Paragraph itext for format the basic plan charge
	 *         of invoice
	 */
	public Paragraph basicPlanCharge(String basicPlanChargeTitle, String basicPlanChargeString) {

		Paragraph title = new Paragraph(basicPlanChargeTitle);
		PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		title.setFontSize(11).setFont(font);

		Paragraph basicPlanCharge = new Paragraph(basicPlanChargeString);
		basicPlanCharge.setFontSize(9);
		basicPlanCharge.setMarginLeft(40);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(basicPlanCharge);
		comb.setFixedPosition(369, 625, 400);

		return comb;
	}

	/**
	 * 
	 * @param additionalChargesAndTaxesString
	 * @return additionalChargesAndTaxes type Paragraph itext for format the
	 *         additional charges and taxes of invoice
	 */
	public Paragraph additionalChargesAndTaxes(String additionalChargesAndTaxesTitle,
			String additionalChargesAndTaxesString) {

		Paragraph title = new Paragraph(additionalChargesAndTaxesTitle);
		PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		title.setFontSize(11).setFont(font);

		Paragraph additionalChargesAndTaxes = new Paragraph(additionalChargesAndTaxesString);
		additionalChargesAndTaxes.setFontSize(9);
		additionalChargesAndTaxes.setMarginLeft(75);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(additionalChargesAndTaxes);
		comb.setFixedPosition(373, 611, 400);

		return comb;
	}

	/**
	 * @param nameString
	 * @return totalTitle type Paragraph itext for format the total of invoice page
	 *         of costumer
	 */
	public Paragraph totalTitle(String totalTitleString) {

		Paragraph totalTitle = new Paragraph(totalTitleString);
		totalTitle.setFontSize(InvoiceConstantListener.sizeCostumerInformations).setBold();
		totalTitle.setMarginLeft(InvoiceConstantListener.marginLeftTotalTitle);
		totalTitle.setMarginTop(InvoiceConstantListener.marginTopTotalTitle);

		return totalTitle;
	}

	public Paragraph changeRate(String changeString) {

		Paragraph change = new Paragraph(changeString);
		change.setFontSize(InvoiceConstantListener.sizeCostumerInformations);
		change.setMarginLeft(285);
		change.setMarginTop(50);

		return change;
	}

	public Paragraph TotalDetailString(String TotalDetailString) {

		Paragraph TotalDetail = new Paragraph(TotalDetailString);
		TotalDetail.setFontSize(InvoiceConstantListener.sizeCostumerInformations);
		TotalDetail.setMarginLeft(285);
		TotalDetail.setMarginTop(-5);

		return TotalDetail;
	}

	public Paragraph rtnResume(String nameString) {

		Paragraph fullName = new Paragraph(nameString);
		fullName.setFontSize(InvoiceConstantListener.sizeFullName);
		fullName.setMarginLeft(40);
		fullName.setMarginTop(15);

		return fullName;
	}

	public Paragraph nameClientResume(String nameString) {

		Paragraph fullName = new Paragraph(nameString);
		fullName.setFontSize(InvoiceConstantListener.sizeFullName);
		fullName.setMarginLeft(140);
		fullName.setMarginTop(-6);

		return fullName;
	}

	public Paragraph deadLine(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(90, InvoiceConstantListener.constMarginZero, 350);
		return value;
	}

	public Paragraph rangeIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(262, InvoiceConstantListener.constMarginZero, 200);
		return value;
	}

	public Paragraph titleRoaming(String nameString) {

		Paragraph fullName = new Paragraph(nameString);
		fullName.setBold();
		fullName.setFontSize(InvoiceConstantListener.sizeFullName);
		fullName.setMarginLeft(200);

		fullName.setMarginTop(80);

		return fullName;
	}

	public Paragraph correExentaIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(180, 92, 200);
		return value;
	}

	public Paragraph correRegExentaIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(215, 85, 200);
		return value;
	}

	public Paragraph carnetDiploIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(120, 79, 200);
		return value;
	}

	public Paragraph deadLineNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(90, 0, 350);
		return value;
	}

	public Paragraph rangeIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(262, 5, 200);
		return value;
	}

	public Paragraph carnetDiploIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(120, 84, 200);
		return value;
	}

	public Paragraph correExentaIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(180, 97, 200);
		return value;
	}

	public Paragraph correRegExentaIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		// value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		// value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(215, 90, 200);
		return value;
	}

	public Paragraph titleFactInfo(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(15).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(15).setFont(font);
		title.setFixedPosition(16, 671, 400);

		return title;
	}

	public Paragraph titleFooter(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(8).setFont(font);
		title.setFixedPosition(16, 105, 200);

		return title;
	}

	public Paragraph titleCarnetDiplo(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(7).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(7).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(32, 32, 32)));
		title.setFixedPosition(16, 95, 200);

		return title;
	}

	public Paragraph titlecorreExentaIncoiceNav(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(7).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(7).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(32, 32, 32)));
		title.setFixedPosition(16, 89, 210);

		return title;
	}

	public Paragraph titlecorreExentaIncoice(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(7).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(7).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(32, 32, 32)));
		title.setFixedPosition(16, 83, 200);

		return title;
	}

	public Paragraph titleAgricuGanader(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(7).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(7).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(32, 32, 32)));
		title.setFixedPosition(16, 77, 200);

		return title;
	}

	public Paragraph titleAgricuGanader2(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(7).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(7).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(32, 32, 32)));
		title.setFixedPosition(16, 71, 200);

		return title;
	}

	public Paragraph titleTypeFact(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(62, 235, 250)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// title.setFontSize(8).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(62, 235, 250)));
		title.setFixedPosition(16, 38, 200);

		return title;
	}

	public Paragraph titleLegendUP(String valueTitile) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(8).setFont(cf.fontBold).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(8).setFont(font);

		Paragraph miCuenta = new Paragraph("Mi Cuenta");
		miCuenta.setFontSize(8).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// PdfFont font2 = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		// miCuenta.setFontSize(8).setFont(font2);
		miCuenta.setMarginLeft(2);

		Paragraph and = new Paragraph("y");
		and.setFontSize(8).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		// and.setFontSize(8).setFont(font2);
		and.setMarginLeft(60);

		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(miCuenta);
		comb.add(and);
		comb.setFixedPosition(325, 85, 200);

		return comb;
	}

	public Paragraph titleGeneric(String valueTitile, String TypeFont, float fontSize, int r, int g, int b, float x,
			float y) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		if (TypeFont.contains("Bold")) {
			title.setFontSize(fontSize).setFont(cf.fontBold)
					.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(r, g, b)));
		} else {
			title.setFontSize(fontSize).setFont(cf.font).setFontColor(Color.convertRgbToCmyk(new DeviceRgb(r, g, b)));
		}
		// PdfFont font = PageContent.getPdfFont(TypeFont);
		// title.setFontSize(fontSize).setFont(font).setFontColor(Color.convertRgbToCmyk(new
		// DeviceRgb(r, g, b)));
		title.setFixedPosition(x, y, 500);

		return title;
	}

//	public Double getCargoEquipo(final BILLINFO objBill) {
//		Double totalCuotaEquip = 0.00;
//		Double rebajaDescuen = 0.00;
//		for (SUBSINFO subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO()) {
//			for (DISPFEECATEGORY dispCategory : subs.getSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
//
//				if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
//
//					// Double totalCuotaEquip = 0.00;
//					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
//							totalCuotaEquip = totalCuotaEquip + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
//						}
////							if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
////								rebajaDescuen = rebajaDescuen
////										+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
////							}
//					}
//
////						if (totalCuotaEquip > 0) {
////							summary.setCuotaEquipo(utils.formatAmount(utils.roundOutDecimal(totalCuotaEquip, 2)));
////							totalPagar = totalPagar + totalCuotaEquip;
////						}
//				}
//			}
//		}
//		getCargos(objBill);
//		System.out.println(">>>>" + totalCuotaEquip);
//		return totalCuotaEquip;
//	}

//	public ArrayList<Double> ajustes(final BILLINFO objBill) {
//		ArrayList<Double> cargos = new ArrayList<>();
//		Double cargosServicios = 0.00;
//		Double rebajaDescuen = 0.00;
//		Double totalCuotaEquip = 0.00;
//		for (SUBSINFO subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO()) {
//			for (DISPFEECATEGORY dispCategory : subs.getSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
//				// Double totalCuotaEquip = 0.00;
//				if (!dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
//					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
//							cargosServicios = cargosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
//						}
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) < 0) {
//							rebajaDescuen = rebajaDescuen
//									+ Double.parseDouble(catChargeSumm.getCHGFEEWTAX().replace("-", ""));
//						}
//					}
//				}
//				if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
//
//					// Double totalCuotaEquip = 0.00;
//					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
//							totalCuotaEquip = totalCuotaEquip + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
//						}
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) < 0) {
//							rebajaDescuen = rebajaDescuen
//									+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
//						}
//					}
//				}
//			}
//		}
//		cargos.add(cargosServicios);
//		cargos.add(rebajaDescuen);
//		cargos.add(totalCuotaEquip);
//		System.out.println("totalCargos" + cargos.get(0) + cargos.get(1) + cargos.get(2));
//		// return totalCargos - rebajaDescuen;
//		return cargos;
//	}

	/**
	 * @author kimberly Ardon
	 * @param nameString
	 * @return fullName type Paragraph itext without label
	 */
	public Paragraph fullName2(String nameString) {

		CustomFontCronos cf = new CustomFontCronos();
		Paragraph fullName = new Paragraph(nameString);
		fullName.setFontSize(InvoiceConstantListener.sizeFullName2).setFont(cf.fontBold);
		;
		fullName.setMarginLeft(1);

		Paragraph comb = new Paragraph();

		comb.add(fullName);
		comb.setFixedPosition(16, 767, 500);

		return comb;
	}
	
	/**
	 * 
	 * @param description
	 * @return description of balance
	 */
	public Paragraph descriptionBalance(String descriptionString, int x, int y, int width, int fontSize, String bold,
			int margingR) {

		CustomFontCronos cf = new CustomFontCronos();
		Paragraph description = new Paragraph(descriptionString);

//		if(margingR == 0) {
//			description.setMarginRight(margingR);
//		}

		if (bold.contentEquals("b")) {
			description.setFontSize(fontSize).setBold();
		} else {
			description.setFontSize(fontSize);
		}
		Paragraph comb = new Paragraph();
		comb.add(description);
		comb.setFixedPosition(x, y, width);
		if (margingR == 1) {
			comb.setTextAlignment(TextAlignment.RIGHT);
		} else if (margingR == 2) {
			comb.setTextAlignment(TextAlignment.CENTER);
		}
		return comb;
	}
	
	/**
	 * 
	 * @param titulos en color blanco
	 * @return description of balance
	 */
	public Paragraph descriptionWhite(String descriptionString, int x, int y, int width, int fontSize, String bold) {

		CustomFontCronos cf = new CustomFontCronos();
		Paragraph description = new Paragraph(descriptionString);

		if (bold.contentEquals("b")) {
			description.setFontSize(fontSize).setBold().setFontColor(Color.BLACK);
		} else {
			description.setFontSize(fontSize).setFontColor(Color.BLACK);
		}
		Paragraph comb = new Paragraph();
		comb.add(description);
		comb.setFixedPosition(x, y, width);

		return comb;
	}
	
	public ArrayList<Double> getCargos(final BILLINFO objBill) {
		ArrayList<Double> cargos = new ArrayList<>();
		Double cargosServicios = 0.00;
		Double rebajaDescuen = 0.00;
		Double totalCuotaEquip = 0.00;
		Double financiamiento = 0.00;
		Double cargoCuenta = 0.00; //linea
		Double consumosAdic = 0.00; //consumos add
		Double incluido = 0.00; // incluido voz, SMS y Datos,
		
		Double servicioVoz = 0.00;//7
		Double mensajeria = 0.00;//8
		Double rifas = 0.00;//9
		Double otrosServicios = 0.00;//10
		Double otrosCargos = 0.00; //sin isv 11
		Double planInternet = 0.00;//12
		Double equipoFinanciamientos = 0.00;//13
		
		Double equipoFinanciamientosWOTax = 0.00;//14
		
			for (DISPFEECATEGORY dispCategory : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
				//Double totalCuotaEquip = 0.00;
				if (!dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							cargosServicios = cargosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) < 0) {
							rebajaDescuen = rebajaDescuen
									+ Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}	
				}
				//Cuotas de Equipo y Financiamientos C_SPEC_RENTAL
				if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
					// Double totalCuotaEquip = 0.00;
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							if(catChargeSumm.getDESC().toLowerCase().contains("financiamiento")) {
								financiamiento = financiamiento + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
							} else {
								totalCuotaEquip = totalCuotaEquip + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
							}
						}
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							if(catChargeSumm.getDESC().toLowerCase().contains("financiamiento")) {
								equipoFinanciamientosWOTax = equipoFinanciamientosWOTax + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
							} else {
								equipoFinanciamientosWOTax = equipoFinanciamientosWOTax + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
							}
						}
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) < 0) {
							rebajaDescuen = rebajaDescuen
									+ Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
					equipoFinanciamientos = financiamiento + totalCuotaEquip;
				}
				//Paquete y Plan de Internet C_INT_PLANS_SERVICES
				if (dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							planInternet = planInternet + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
				}
				//Consumo Otros Cargos y Servicios Sin Impuesto
				if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
							otrosCargos = otrosCargos + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
						}
					}
				}
				//Otros cargos y servicios Utilizados
				if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							otrosServicios = otrosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
				}  else if (!dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL") && !dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")
						&& !dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES") && !dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")
						&& !dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES") && !dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")
						&& !dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							otrosServicios = otrosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
				}
				//Mensajitos Recibidos Rifas y Encuestas
				if (dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							rifas = rifas + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
						
					}
				//	rifas = rifas + Double.parseDouble(dispCategory.getCATEGORYBILLINGTAX().get(0).getTAXAMT());
				}
				//Paquete de mensajeria y servicio
				if (dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							mensajeria = mensajeria + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
				} 
				//Otros cargos y servicios Utilizados
				if (dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
							servicioVoz = servicioVoz + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						}
					}
				}
//				if (dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
//					int index = 0;
//					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
//							servicioVoz = servicioVoz + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
//						}
//						if(dispCategory.getCATEGORYCHARGESUMM().get(index).getDISPFEEITEMGROUP().contentEquals("C_PRIMARY_VOICE")) {
//							if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
//								cargoCuenta = cargoCuenta + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
//							}
//							
//						} else {
//							if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
//								consumosAdic = consumosAdic + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
//							}	
//						}
//						index++;
//					}
//				} else {
//					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
//						
//						if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
//							incluido = incluido + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
//						}
//					}
//				}	
			}
		
		cargos.add(cargosServicios);//0
		cargos.add(rebajaDescuen);//1
		cargos.add(totalCuotaEquip);//2
		cargos.add(financiamiento);//3
		cargos.add(cargoCuenta);//4
		cargos.add(consumosAdic);//5
		cargos.add(incluido);//6
		
		cargos.add(servicioVoz);//7
		cargos.add(mensajeria);//8
		cargos.add(rifas);//9
		cargos.add(otrosServicios);//10
		cargos.add(otrosCargos);//11
		cargos.add(planInternet);//12
		cargos.add(equipoFinanciamientos);//13
		cargos.add(equipoFinanciamientosWOTax);//14

		return cargos;
	}
	
	/**
	 * 
	 * @param costumerInformationsString
	 * @return costumerInformations type Paragraph notes in gray
	 */
	public Paragraph notes(String noteString, int marginLeft, float y) {

//		Paragraph title = new Paragraph(costumerTitleInfo); 
//		CustomFontCronos cf = new CustomFontCronos();
//		title.setFontSize(8).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(7).setFont(font);

		Paragraph notes = new Paragraph(noteString);
		notes.setFontSize(InvoiceConstantListener.sizeNotes);
		notes.setFontColor(Color.GRAY);
		notes.setMarginLeft(marginLeft);

		Paragraph comb = new Paragraph();
		comb.add(notes);
		comb.setFixedPosition(marginLeft, y, 800);

		return comb;
	}
	
	/**
	 * 
	 * @param paydayLimitString
	 * @return paydayLimit type Paragraph itext for format the pay day limit the
	 *         invoice of costumer
	 */
	public Paragraph subtitlePayDayLimit(String payDayLimitString) {

		Paragraph title = new Paragraph("Fecha límite de pago:            ");
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(15).setFont(cf.fontBold);
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(13).setFont(font);
		Paragraph payDayLimit = new Paragraph(payDayLimitString);
		payDayLimit.setFontSize(InvoiceConstantListener.tenGeneral).setBold();
		payDayLimit.setMarginLeft(2);
		Paragraph comb = new Paragraph();
		comb.add(title);
		comb.add(payDayLimit);
		comb.setFixedPosition(300, 671, 375);

		return comb;
	}
	
	public Paragraph titleFactInfo2(String valueTitile, int x, int y, int sizeFont, boolean white) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(sizeFont).setFont(cf.fontBold);
		if (white) {
			title.setFontSize(sizeFont).setFont(cf.fontBold).setFontColor(Color.WHITE);
		} else {
			title.setFontSize(sizeFont).setFont(cf.fontBold);
		}
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(15).setFont(font);
		title.setFixedPosition(x, y, 400);

		return title;
	}

	public Paragraph titleFactInfo3(String valueTitile, int x, int y, int sizeFont, boolean white) {

		Paragraph title = new Paragraph(valueTitile);
		CustomFontCronos cf = new CustomFontCronos();
		title.setFontSize(sizeFont).setBold();
		if (white) {
			title.setFontSize(sizeFont).setFontColor(Color.WHITE);
		} else {
			title.setFontSize(sizeFont).setFont(cf.fontBold);
		}
		// PdfFont font = PageContent.getPdfFont(FontConstants.TIMES_BOLD);
		// title.setFontSize(15).setFont(font);
		title.setFixedPosition(x, y, 400);

		return title;
	}
}
