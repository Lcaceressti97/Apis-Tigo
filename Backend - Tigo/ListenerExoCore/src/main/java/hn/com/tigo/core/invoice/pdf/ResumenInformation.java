/**
 * Class ResumenInformation.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import com.itextpdf.layout.element.Paragraph;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;


public class ResumenInformation {
	
	public ResumenInformation() {
	};

	/**
	 * @param nameString
	 * @return fullName type Paragraph itext for format the name of costumer
	 */
	public Paragraph fullName(String nameString) {

		Paragraph fullName = new Paragraph(nameString);
		fullName.setFontSize(InvoiceConstantListener.sizeFullName).setBold();
		fullName.setMarginLeft(InvoiceConstantListener.marginLeftFullName);
		fullName.setMarginTop(InvoiceConstantListener.marginTopFullName);

		return fullName;
	}

	/**
	 * 
	 * @param costumerInformationsString
	 * @return costumerInformations type Paragraph itext for format the information
	 *         general of costumer
	 */
	public Paragraph costumerInformations(String costumerInformationsString) {

		Paragraph costumerInformations = new Paragraph(costumerInformationsString);
		costumerInformations.setFontSize(InvoiceConstantListener.sizeCostumerInformations);
		costumerInformations.setMarginLeft(InvoiceConstantListener.marginLeftCostumerInformations);
		costumerInformations.setMarginTop(InvoiceConstantListener.marginTopCostumerInformations);

		return costumerInformations;
	}

	/**
	 * 
	 * @param paydayLimitString
	 * @return paydayLimit type Paragraph itext for format the pay day limit the
	 *         invoice of costumer
	 */
	public Paragraph payDayLimit(String payDayLimitString) {

		Paragraph payDayLimit = new Paragraph(payDayLimitString);
		payDayLimit.setFontSize(InvoiceConstantListener.tenGeneral).setBold();
		payDayLimit.setMarginLeft(InvoiceConstantListener.marginLeftPaydayLimit);
		payDayLimit.setMarginTop(InvoiceConstantListener.marginTopPaydayLimit);

		return payDayLimit;
	}

	/**
	 * 
	 * @param dataAndDateString
	 * @return dataAndDate type Paragraph itext for format the data and date of page
	 *         the invoice
	 */
	public Paragraph InvoiceDataAndDate(String dataAndDateString) {

		Paragraph dataAndDate = new Paragraph(dataAndDateString);
		dataAndDate.setFontSize(InvoiceConstantListener.eighGeneral);
		dataAndDate.setMarginLeft(InvoiceConstantListener.marginLeftGeneralBillDataAndDate);
		dataAndDate.setMarginTop(InvoiceConstantListener.marginTopBillDataAndDate);

		return dataAndDate;
	}

	/**
	 * 
	 * @param dateString
	 * @return dateOfIssue type Paragraph itext for format the data of issue of page
	 *         the invoice
	 */
	public Paragraph dateOfIssue(String dateOfIssueString) {

		Paragraph dateOfIssue = new Paragraph(dateOfIssueString);
		dateOfIssue.setFontSize(InvoiceConstantListener.eighGeneral);
		dateOfIssue.setMarginLeft(InvoiceConstantListener.marginLeftGeneralBillDataAndDate);
		dateOfIssue.setMarginTop(InvoiceConstantListener.marginTopCostumerInformations);

		return dateOfIssue;
	}

	/**
	 * 
	 * @param valueString
	 * @return value type Paragraph itext for format the pay value of invoice
	 */
	public Paragraph payValue(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(InvoiceConstantListener.sizePayValue).setBold();
		value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		return value;
	}

	/**
	 * 
	 * @param basicPlanChargeString
	 * @return basicPlanCharge type Paragraph itext for format the basic plan charge
	 *         of invoice
	 */
	public Paragraph basicPlanCharge(String basicPlanChargeString) {

		Paragraph basicPlanCharge = new Paragraph(basicPlanChargeString);
		basicPlanCharge.setFontSize(9);
		basicPlanCharge.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		basicPlanCharge.setMarginTop(-4);

		return basicPlanCharge;
	}

	/**
	 * 
	 * @param additionalChargesAndTaxesString
	 * @return additionalChargesAndTaxes type Paragraph itext for format the
	 *         additional charges and taxes of invoice
	 */
	public Paragraph additionalChargesAndTaxes(String additionalChargesAndTaxesString) {

		Paragraph additionalChargesAndTaxes = new Paragraph(additionalChargesAndTaxesString);
		additionalChargesAndTaxes.setFontSize(9);
		additionalChargesAndTaxes.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		additionalChargesAndTaxes.setMarginTop(-3);

		return additionalChargesAndTaxes;
	}
	
	/**
	 * @param nameString
	 * @return totalTitle type Paragraph itext for format the total of invoice page of costumer 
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
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(90, InvoiceConstantListener.constMarginZero, 350);
		return value;
	}
	
	public Paragraph rangeIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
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
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(180, 92, 200);
		return value;
	}
	
	public Paragraph correRegExentaIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(215, 85, 200);
		return value;
	}
	
	public Paragraph carnetDiploIncoice(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(120, 79, 200);
		return value;
	}
	
	public Paragraph deadLineNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(90, 5, 350);
		return value;
	}
	
	public Paragraph rangeIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(262, 5, 200);
		return value;
	}
	
	public Paragraph carnetDiploIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(120, 84, 200);
		return value;
	}
	
	public Paragraph correExentaIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(180, 97, 200);
		return value;
	}
	
	public Paragraph correRegExentaIncoiceNav(String valueString) {

		Paragraph value = new Paragraph(valueString);
		value.setFontSize(6).setBold();
		//value.setMarginLeft(InvoiceConstantListener.marginLeftPayValue);
		//value.setMarginTop(InvoiceConstantListener.marginTopPayValue);
		value.setFixedPosition(215, 90, 200);
		return value;
	}
}
