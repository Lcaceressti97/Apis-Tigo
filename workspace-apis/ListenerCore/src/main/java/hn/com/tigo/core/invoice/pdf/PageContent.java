/**
 * Class PageContent.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import com.itextpdf.io.font.FontConstants;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;

import hn.com.tigo.core.invoice.pdf.structure.Calls;
import hn.com.tigo.core.invoice.pdf.structure.Customers;
import hn.com.tigo.core.invoice.pdf.structure.DataInvoice;
import hn.com.tigo.core.invoice.pdf.structure.Roaming;
import hn.com.tigo.core.invoice.pdf.structure.RoamingNav;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeDetail;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeSpecific;
import hn.com.tigo.core.invoice.pdf.structure.ValuePay;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.ARTRANS;

public class PageContent {

	private final InvoiceUtils utils;

	public PageContent(final InvoiceUtils utils) {
		this.utils = utils;
	}

	/**
	 * The header page invoice calls detail
	 * 
	 * @param value
	 * @param dateInvoiceInformation
	 */
	public void firstPageContent(final ValuePay value, final DataInvoice dateInvoiceInformation,
			final Customers customersInformation, Document document, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit,
			final String invoiceEnd) {

		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		PdfFont font = getPdfFont(FontConstants.TIMES_ROMAN);
		document.setFont(font);
		document.add(coustumer.fullName(customersInformation.getFullName()));

		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			document.add(coustumer.costumerInformations("Número de celular:", customersInformation.getCellPhoneNumber(),
					50, 755));
		} else if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			document.add(coustumer.costumerInformations("Número de celular:", customersInformation.getCellPhoneNumber(),
					50, 755));
		} else if (!""
				.equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())) {
			document.add(coustumer.costumerInformations("Número de celular:", customersInformation.getCellPhoneNumber(),
					50, 755));
		} else {
			document.add(coustumer.costumerInformations("Número de cuenta:", customersInformation.getCellPhoneNumber(),
					50, 755));
		}

		document.add(
				coustumer.costumerInformations("RTN/Número de Identidad:", customersInformation.getRtn(), 23, 744));
		document.add(coustumer.costumerInformations("Correo Electronico:", customersInformation.getEmail(), 50, 733));
		document.add(coustumer.costumerInformations("Dirección:", customersInformation.getAddres(), 80, 722));
		document.add(coustumer.titleFactInfo("Datos de tu Factura y Fecha de pago:"));
		document.add(coustumer.payDayLimit(dateInvoiceInformation.getPaydayLimit()));
		document.add(coustumer.dateOfIssue("Fecha de Emisión:", dateInvoiceInformation.getDateOfIssue()));
		document.add(coustumer.InvoiceDataAndDate("N° de Factura:", dateInvoiceInformation.getBillNumber(), 27, 622));
		document.add(
				coustumer.InvoiceDataAndDate("Periodo Facturado:", dateInvoiceInformation.getBilledPeriod(), 10, 611));
		document.add(coustumer.InvoiceDataAndDate("CAI:", dateInvoiceInformation.getCai(), 59, 600));
		document.add(coustumer.titleValTot("Valor total a pagar:", 355, 670, 400));
		document.add(coustumer.payValue(value.getValue(), 497, 645, 400));
		document.add(coustumer.basicPlanCharge("*Consumo del mes", value.getTotalUSD()));
		document.add(coustumer.additionalChargesAndTaxes("Impuestos", value.getTaxes()));
		// document.add(coustumer.basicPlanCharge(value.getBasicPlanCharge()));
		// document.add(coustumer.additionalChargesAndTaxes(value.getAdditionalCharges()));
		// document.add(coustumer.additionalChargesAndTaxes(value.getTaxes()));
		document.add(detail.planSubTotalDescription(objBill, this.utils));
		// document.add(coustumer.totalTitle("Total"));
		document.add(
				detail.planTotalSubDescription(
						"$" + utils.space(String.valueOf(utils.formatAmount(detail.getTotalPrecioSinIva())),
								17 - String
										.valueOf(utils.formatAmount(
												this.utils.roundOutDecimal(detail.getTotalPrecioSinIva(), 2)))
										.length()),
						"$                               0.00",
						"$ " + utils.formatAmount(
								this.utils.roundOutDecimal(detail.getTotalPrecioSinIva() - detail.getDescuento(), 2)),
						utils));
		document.add(detail.planTotalDescription(objBill, this.utils, detail));
		document.add(coustumer.titleFooter("Datos del Adquiriente exonerado"));
		try {
			if (!"E".equalsIgnoreCase(
					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
				document.add(coustumer
						.titlecorreExentaIncoiceNav("Número correlativo de la constancia de registro de exonerados:"));
				document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
			} else {
				if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
						document.add(coustumer.titlecorreExentaIncoiceNav(
								"Número correlativo de la constancia de registro de exonerados:"));
						document.add(
								coustumer.titlecorreExentaIncoice("Número carnet Diplomatico: " + objBill.getBILLRUN()
										.get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", "")));
					}
				} else {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()
								.split("~").length > 1) {
							document.add(coustumer.titleCarnetDiplo(
									"Número correlativo de la orden de compra exenta: " + objBill.getBILLRUN().get(0)
											.getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]));
							document.add(coustumer.titlecorreExentaIncoiceNav(
									"Número correlativo de la constancia de registro de exonerados: "
											+ objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP()
													.getACCOUNTINFO1().split("~")[1]));
							document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
						}
					}
				}
			}
		} catch (Exception e) {
			document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
			document.add(coustumer
					.titlecorreExentaIncoiceNav("Número correlativo de la constancia de registro de exonerados:"));
			document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
		}
		document.add(coustumer.titleAgricuGanader("Número identificativo del Registro de la Secretaria de Estado"));
		document.add(coustumer.titleAgricuGanader2("en el Despacho de Agricultura y Ganadería"));
		document.add(coustumer.titleTypeFact("Original: Cliente | Copia: Obligado Tributario Emisor"));
		document.add(coustumer.titleLegendUP("Puedes efectuar tus pagos en:"));
		document.add(
				coustumer.titleGeneric("micuenta.tigo.com.hn", FontConstants.TIMES_BOLD, 6, 255, 255, 255, 418, 83));
		document.add(coustumer.titleGeneric("También en los siguientes bancos:", FontConstants.TIMES_BOLD, 8, 255, 255,
				255, 380, 60));
		document.add(coustumer.titleGeneric("Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 335, 45));
		document.add(coustumer.titleGeneric("| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 355, 38));

		if ("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			document.add(coustumer.deadLineNav(deadLine));
			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
		} else {
			document.add(coustumer.deadLine(deadLine));
			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
		}
	}

	/**
	 * método encargado crear el contenido de la plantilla del balance
	 * 
	 * @param value
	 * @param dateInvoiceInformation
	 */
	public void statusPageContent(final ValuePay value, final DataInvoice dateInvoiceInformation,
			final Customers customersInformation, Document document, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit,
			final String invoiceEnd, String ajusteTexto, int img, int esc, int parr, HashMap<String, Double> mapa) {

		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		PdfFont font = getPdfFont(FontConstants.TIMES_ROMAN);
		document.setFont(font);

		// variables del balance
		DecimalFormat formato = new DecimalFormat("0.00");
		ArrayList<Double> cargos = new ArrayList<>();
		cargos = coustumer.getCargos(objBill);

		Double saldoAnterior = Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getPREVBALANCE());
		//Double pago1 = Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT());
		Double pago1 = 0.0;
		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS().isEmpty()) {
			for (ARTRANS map : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS()) {
				if (map.getDESC().toLowerCase().contains("payment")) {
					pago1 += Double.parseDouble(map.getTRANSAMT());
					
				}
			}
		}
			
		//Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT());
		Double pago = Math.abs(pago1);// su pago gracias pendiente
		//Double cargosServicios = cargos.get(0);// los disp que no son C_SPEC_RENTAL
		Double cargosEquipo = cargos.get(2);// C_SPEC_RENTAL
		Double financiamiento = cargos.get(3);// C_SPEC_RENTAL
		
		//Variables del estado de cuenta mensual
		Double cargoMensual = cargos.get(4);// L[inea disp C_VOICE_PLAN_SERVICE 
		Double consumoAdic = cargos.get(5); // consumos adicionales
		Double incluidoVoz = cargos.get(6);// Incluido voz
		Double descuento = cargos.get(1);// descuento el que esta en la parte del centro
		Double cargosServicios = cargos.get(0) + descuento;// los disp que no son C_SPEC_RENTAL cargos y servicios
		Double cargosServiciosSinDesc = cargos.get(0);// los disp que no son C_SPEC_RENTAL
		//Double total2 = cargoMensual + consumoAdic + incluidoVoz + descuento;
		Double total2 = cargos.get(7) 
				+ cargos.get(8) 
				+ cargos.get(9) 
				+ cargos.get(10) 
				+ cargos.get(11) 
				+ cargos.get(12) 
				+ cargos.get(13) 
				+ descuento ;

		Double total3 = 0.00;
		String total3String = "";
		String signo = "";
		String ajusteTexto1 = "";
		Double totalTest = 0.00;

		for (String nombre : mapa.keySet()) {
			Double precio = mapa.get(nombre);
			total3 += precio;
			signo += "$" + "\n";
			int indiceSigno = nombre.indexOf('*');
			ajusteTexto1 += nombre.substring(indiceSigno + 1) + "\n";
			total3String += formato.format(mapa.get(nombre)) + "\n";
			totalTest += (mapa.get(nombre)) < 0.00 ? mapa.get(nombre) : 0.00;
		}

		//pago = Math.abs(pago - totalTest + descuento);// su pago gracias, ARCREDIT - ajustes(creditos y debitos) + losNegativosDISPCategory 
		//Double ajuste = cargos.get(1) + total3;///////////////////////////////////////////////////////////////////////////////////
		Double ajuste = total3;
		System.out.println(ajuste +"ajuste");
		Double totalPagar1 = saldoAnterior + pago1 + cargosServicios + cargosEquipo + financiamiento + ajuste;
		
		// Header
		document.add(coustumer.fullName2(customersInformation.name(objBill)));
		String subscriber[] = customersInformation.getSubscriber(objBill).split(",");
		document.add(coustumer.costumerInformations(subscriber[0], subscriber[1], 5, 755));

		document.add(
				coustumer.InvoiceDataAndDate("Fecha de corte:", dateInvoiceInformation.getCyclePeriod(), 10, 744));
		
		document.add(coustumer.notes("*No representa documento fiscal", 160, 711));

		// balance
		document.add(coustumer.titleFactInfo("BALANCE"));
		document.add(coustumer.subtitlePayDayLimit(dateInvoiceInformation.getCycleLimit()));

		// saldo anterior
		document.add(coustumer.descriptionBalance("Saldo" + "\n" + "Anterior", 15, 630, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(saldoAnterior), 15, 580, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("-", 70, 578, 18, 18, "b", 2));
		// document.add(coustumer.titleFactInfo2("-",85,580,18,false));
		// su pago
		document.add(coustumer.descriptionBalance("Su pago" + "\n" + "Gracias", 85, 630, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(pago), 85, 580, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.titleFactInfo2("+", 140, 580, 18, false));
		// cargos y servicios
		document.add(coustumer.descriptionBalance("Cargos y" + "\n" + "Servicios", 160, 630, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(cargosServicios), 160, 580, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.titleFactInfo2("+", 220, 580, 18, false));
		// cargos por equipo
		document.add(coustumer.descriptionBalance("Cuota" + "\n" + "  Equipo", 238, 630, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(cargosEquipo), 241, 580, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.titleFactInfo2("+", 305, 580, 18, false));
		// financiamientos
		document.add(coustumer.descriptionBalance("Cuota" + "\n" + "Financiamientos", 305, 630, 100, InvoiceConstantListener.tenGeneral,
				"b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(financiamiento), 270, 580, 100,
				InvoiceConstantListener.tenGeneral, "b", 1));
		if (ajuste > 0) {
			document.add(coustumer.titleFactInfo2("+", 390, 578, 18, false));
		} else {
			document.add(coustumer.descriptionBalance("-", 390, 578, 18, 18, "b", 2));
		}

		// document.add(coustumer.titleFactInfo2("-",420,580,18,false));
		// Ajustes
		document.add(coustumer.descriptionBalance("Equipo y Ajustes Administrativos", 400, 630, 100,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(Math.abs(ajuste)), 424, 580, 50,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.titleFactInfo2("=", 505, 580, 18, false));
		// Total a pagar
		document.add(coustumer.descriptionBalance("Total a" + "\n" + "pagar", 523, 630, 40,
				InvoiceConstantListener.tenGeneral, "b", 2));
		document.add(coustumer.descriptionBalance("$ " + formato.format(totalPagar1).replaceAll("\\n", ""),
				523, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2));

		// ESTADO DE CUENTA MENSUAL
		document.add(coustumer.titleFactInfo2("ESTADO DE CUENTA MENSUAL", 16, 794, 25, false));
		// header
		document.add(coustumer.titleFactInfo2("Cargos y Servicios Tigo", 36, 510, 14, false));
		document.add(coustumer.titleFactInfo2("Importe con ISV", 267, 510, 14, false));
		document.add(coustumer.titleFactInfo2("Descuento", 393, 510, 14, false));
		document.add(coustumer.titleFactInfo2("Total", 518, 510, 14, false));
		// cargoMensual
		// document.add(coustumer.descriptionBalance(subscriber[0].contains("uenta")?"Cuenta
		// ":"Línea "+ subscriber[1] + ", Cargos mensuales", 36, 480, 400, 8, "w", 0));
		
//		document.add(coustumer.descriptionBalance(
//				(subscriber[0].contains("uenta") ? "Cuenta " :(subscriber[0].contains("Padre") ?subscriber[0]: "Línea ")) + subscriber[1].replaceAll("\\n", ""), 36, 480,
//				400, 8, "w", 0));
		int y = 490;
		if(cargos.get(7) != 0) {
			document.add(coustumer.descriptionBalance("Paquete y plan de servicio de voz", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(7)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 40, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(7)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		
		if(cargos.get(8) != 0) {
			document.add(coustumer.descriptionBalance("Paquete de mensajería y servicio", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(8)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 40, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(8)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(cargos.get(9) != 0) {
			document.add(coustumer.descriptionBalance("Mensajitos recibidos rifas y encuestas", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(9)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 40, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(9)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(cargos.get(10) != 0) {
			document.add(coustumer.descriptionBalance("Otros cargos y servicios utilizados", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(10)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 40, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(10)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(cargos.get(11) != 0) {
			document.add(coustumer.descriptionBalance("Consumo otros cargos y servicios sin impuesto", 36, y, 400, 8, "w", 0));
//			document.add(coustumer.descriptionBalance("$", 390, y, 50, 8, "w", 0));
//			document.add(coustumer.descriptionBalance(formato.format(cargos.get(11)), 390, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(11)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(cargos.get(12) != 0) {
			document.add(coustumer.descriptionBalance("Paquete y plan de Internet", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(12)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(12)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(cargos.get(13) != 0) {
			document.add(coustumer.descriptionBalance("Cuotas de equipo y financiamientos", 36, y, 400, 8,"w", 0));
//			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
//			document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 280, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
		if(descuento != 0) {
			document.add(coustumer.descriptionBalance("Rebajas y descuentos", 36, y, 400, 8, "w", 0));
			document.add(coustumer.descriptionBalance("$", 390, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(descuento), 390, y, 50, 8, "w", 1));
			document.add(coustumer.descriptionBalance("$", 503, y, 50, 8, "w", 0));
			document.add(coustumer.descriptionBalance(formato.format(descuento), 507, y, 40, 8, "w", 1));
			y = y - 12;
		}
//		document.add(coustumer.descriptionBalance("Cuotas de Equipo y Financiamientos", 36, 406, 400, 8,
//				"w", 0));
//		document.add(coustumer.descriptionBalance("$", 280, 394, 50, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 280, 394, 50, 8, "w", 1));
//		document.add(coustumer.descriptionBalance("$", 503, 394, 50, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 507, 394, 40, 8, "w", 1));
		
		// total
		document.add(coustumer.titleFactInfo2("Total cargos y servicios Tigo", 342, 390, 12, true));
		document.add(coustumer.titleFactInfo3("$ " + formato.format(total2), 518, 390, 12, true));

		// AJUSTES
		// headers
		document.add(coustumer.titleFactInfo2("Equipo y Ajustes Administrativos", 36, 340, 14, false));
		document.add(coustumer.titleFactInfo2("Total", 518, 340, 14, false));
		// cuenta
//		document.add(coustumer.descriptionBalance(
//				"Cuenta " + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), 36, 350 -40, 400,
//				8, "w", 0));
//		document.add(coustumer.descriptionBalance("$ " , 503, 350, 40, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(valorCuenta), 507, 350, 40, 8, "w", 1));
		// ajustes
		document.add(coustumer.descriptionBalance(ajusteTexto1, 36, parr + 5, 430, 8, "w", 0));
		document.add(coustumer.descriptionBalance(signo, 503, parr + 5, 50, 8, "w", 0));
		document.add(coustumer.descriptionBalance(total3String, 507, parr + 5, 40, 8, "w", 1));
		// total3
		document.add(coustumer.titleFactInfo2("Total ajustes", 350, img + 1, 12, true));
		document.add(coustumer.titleFactInfo3("$ " + formato.format((total3)), 518, img + 1, 12, true));
		// document.add(coustumer.descriptionBalance("$ " + formato.format(total3), 518,
		// img + 1, 12, 8, "b", 1));
		// nota 2
		document.add(coustumer.descriptionBalance(
				"Todos los totales del estado de cuenta incluyen IVA, para mayor detalle consulta tu factura.", 300,
				img - 15, 430, 7, "w", 0));

		document.add(coustumer.titleLegendUP("Puedes efectuar tus pagos en:"));
		document.add(
				coustumer.titleGeneric("micuenta.tigo.com.hn", FontConstants.TIMES_BOLD, 6, 255, 255, 255, 418, 83));
		document.add(coustumer.titleGeneric("También en los siguientes bancos:", FontConstants.TIMES_BOLD, 8, 255, 255,
				255, 380, 60));
		document.add(coustumer.titleGeneric("Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 335, 45));
		document.add(coustumer.titleGeneric("| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 355, 38));

//		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
//			document.add(coustumer.deadLineNav(deadLine));
//			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
//		}else {
//			document.add(coustumer.deadLine(deadLine));
//			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
//		}

	}

	public void firstPageContentUnified(final ValuePay value, final DataInvoice dateInvoiceInformation,
			final Customers customersInformation, Document document, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit,
			final String invoiceEnd) {
		document.setFontColor(Color.convertRgbToCmyk(new DeviceRgb(0, 46, 110)));
		PdfFont font = getPdfFont(FontConstants.TIMES_ROMAN);
		document.setFont(font);
		document.add(coustumer.fullName(customersInformation.getFullName()));

		String[] parts = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
		document.add(coustumer.costumerInformations("Número Padre:", parts[1].toString().trim(), 61, 755));

		document.add(
				coustumer.costumerInformations("RTN/Número de Identidad:", customersInformation.getRtn(), 21, 744));
		document.add(coustumer.costumerInformations("Correo Electrónico:", customersInformation.getEmail(), 47, 733));
		document.add(coustumer.costumerInformations("Dirección:", customersInformation.getAddres(), 77, 722));
		document.add(coustumer.titleFactInfo("Datos de tu Factura y Fecha de pago:"));
		document.add(coustumer.payDayLimit(dateInvoiceInformation.getPaydayLimit()));
		document.add(coustumer.dateOfIssue("Fecha de Emisión:", dateInvoiceInformation.getDateOfIssue()));
		document.add(coustumer.InvoiceDataAndDate("N° de Factura:", dateInvoiceInformation.getBillNumber(), 27, 622));
		document.add(
				coustumer.InvoiceDataAndDate("Periodo Facturado:", dateInvoiceInformation.getBilledPeriod(), 10, 611));
		document.add(coustumer.InvoiceDataAndDate("CAI:", dateInvoiceInformation.getCai(), 58, 600));

		document.add(coustumer.titleValTot("Total a pagar:", 420, 650, 350));
		document.add(coustumer.titleGeneric(value.getValue(), FontConstants.TIMES_BOLD, 13, 2, 57, 150, 435, 630));
		document.add(coustumer.titleGeneric("Cantidad Lineas: " + String.valueOf(
				(Long.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getSUBSCOUNT()) - 1)),
				FontConstants.TIMES_BOLD, 11, 2, 57, 150, 420, 615));
		document.add(coustumer.titleGeneric("Más detalle a continuación", FontConstants.TIMES_BOLD, 11, 2, 57, 145, 400,
				600));

		document.add(detail.planSubTotalDescripUnified(objBill, this.utils));

		document.add(
				detail.planTotalSubDescription(
						"$" + utils.space(String.valueOf(utils.formatAmount(detail.getTotalPrecioSinIva())),
								17 - String
										.valueOf(utils.formatAmount(
												this.utils.roundOutDecimal(detail.getTotalPrecioSinIva(), 2)))
										.length()),
						"$                               0.00",
						"$ " + utils.formatAmount(
								this.utils.roundOutDecimal(detail.getTotalPrecioSinIva() - detail.getDescuento(), 2)),
						utils));
		document.add(detail.planTotalDescriptionUnified(objBill, this.utils, detail));
		document.add(coustumer.titleFooter("Datos del Adquiriente exonerado"));
		try {
			if (!"E".equalsIgnoreCase(
					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
				document.add(coustumer
						.titlecorreExentaIncoiceNav("Número correlativo de la constancia de registro de exonerados:"));
				document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
			} else {
				if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
						document.add(coustumer.titlecorreExentaIncoiceNav(
								"Número correlativo de la constancia de registro de exonerados:"));
						document.add(
								coustumer.titlecorreExentaIncoice("Número carnet Diplomatico: " + objBill.getBILLRUN()
										.get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", "")));
					}
				} else {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()
								.split("~").length > 1) {
							document.add(coustumer.titleCarnetDiplo(
									"Número correlativo de la orden de compra exenta: " + objBill.getBILLRUN().get(0)
											.getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]));
							document.add(coustumer.titlecorreExentaIncoiceNav(
									"Número correlativo de la constancia de registro de exonerados: "
											+ objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP()
													.getACCOUNTINFO1().split("~")[1]));
							document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
						}
					}
				}
			}
		} catch (Exception e) {
			document.add(coustumer.titleCarnetDiplo("Número correlativo de la orden de compra exenta:"));
			document.add(coustumer
					.titlecorreExentaIncoiceNav("Número correlativo de la constancia de registro de exonerados:"));
			document.add(coustumer.titlecorreExentaIncoice("Número carnet Diplomatico:"));
		}
		document.add(coustumer.titleAgricuGanader("Número identificativo del Registro de la Secretaria de Estado"));
		document.add(coustumer.titleAgricuGanader2("en el Despacho de Agricultura y Ganaderúa"));
		document.add(coustumer.titleTypeFact("Original: Cliente | Copia: Obligado Tributario Emisor"));
		document.add(coustumer.titleLegendUP("Puedes efectuar tus pagos en:"));
		document.add(
				coustumer.titleGeneric("micuenta.tigo.com.hn", FontConstants.TIMES_BOLD, 6, 255, 255, 255, 418, 83));
		document.add(coustumer.titleGeneric("También en los siguientes bancos:", FontConstants.TIMES_BOLD, 8, 255, 255,
				255, 380, 60));
		document.add(coustumer.titleGeneric("Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 335, 45));
		document.add(coustumer.titleGeneric("| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
				FontConstants.TIMES_ROMAN, 8, 0, 46, 110, 355, 38));

		if ("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			document.add(coustumer.deadLineNav(deadLine));
			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
		} else {
			document.add(coustumer.deadLine(deadLine));
			document.add(coustumer.rangeIncoice("Del " + invoiceInit + " al " + invoiceEnd));
		}
	}

	public static PdfFont getPdfFont(final String font) {
		try {
			return PdfFontFactory.createFont(font);
		} catch (final Exception e) {
			System.out.println("Error " + e);
		}
		return null;
	}

	public void callPageContent(final List<Calls> calls, final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI)
			throws MalformedURLException {
		int registrationCounter = 0;
		for (Calls call : calls) {
			if (registrationCounter == InvoiceConstantListener.maximumRegistrationPage) {

				pageTemplate.newPage(document, pdfDoc, objBill, numberDEI);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.body(call));
			registrationCounter++;
		}
		document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1, totalFinal2));
	}

	public void callPageContentUnified(final List<SumConsumeDetail> summary, final CallTables titleHeaderTable,
			Document document, final PdfDocument pdfDoc, final PageTemplate pageTemplate, final BILLINFO objBill,
			final String numberDEI) throws MalformedURLException {
		int registrationCounter = 0;
		String totalPOP = "0.00", totalPSV = "0.00", totalMS = "0.00", totalRE = "0.00", totalPSI = "0.00",
				totalOCS = "0.00", totalOCSSinIva = "0.00", totalRDO = "0.00", totalImpRP = "0.00", totalIva = "0.00",
				totalCE = "0.00", totalTP = "0.00";
		SumConsumeDetail totales;
		for (SumConsumeDetail call : summary) {
			if (registrationCounter == 37) {

				pageTemplate.secondPageUnified(document, pdfDoc, objBill, numberDEI, true);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.bodyUnified(call));
			totalPOP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPOP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanOferPrimar()), 2));
			totalPSV = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPSV), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanServiVoz()), 2));
			totalMS = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalMS), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getMensjServicios()), 2));
			totalRE = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalRE), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getRifasEncue()), 2));
			totalPSI = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPSI), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanServInter()), 2));
			totalOCS = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalOCS), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getOtroCargosServ()), 2));
			totalOCSSinIva = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalOCSSinIva), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getOtroCargoServSinImp()), 2));
			totalRDO = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalRDO), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getRebajasDescuentos()), 2));
			totalImpRP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalImpRP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getImpuestoRifasPremios()), 2));
			totalIva = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalIva), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getImpuesto15()), 2));
			totalCE = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalCE), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getCuotaEquipo()), 2));
			totalTP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalTP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getTotalPagar()), 2));
			registrationCounter++;
		}
		totales = new SumConsumeDetail();
		totales.setNumero(" ");
		totales.setTelefono("TOTALES");
		totales.setPlanOferPrimar(totalPOP);
		totales.setPlanServiVoz(totalPSV);
		totales.setMensjServicios(totalMS);
		totales.setRifasEncue(totalRE);
		totales.setPlanServInter(totalPSI);
		totales.setOtroCargosServ(totalOCS);
		totales.setOtroCargoServSinImp(totalOCSSinIva);
		totales.setRebajasDescuentos(totalRDO);
		totales.setImpuestoRifasPremios(totalImpRP);
		totales.setImpuesto15(totalIva);
		totales.setCuotaEquipo(totalCE);
		totales.setTotalPagar(totalTP);
		document.add(titleHeaderTable.bodyUnified(totales));
	}

	public void callPageContentRoaming(final List<Roaming> calls, final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI,
			final long type, final ResumenInformation resumenInformation) throws MalformedURLException {
		int registrationCounter = 0;
		for (Roaming call : calls) {
			if (registrationCounter == 48) {

				pageTemplate.newPageRoaming(document, pdfDoc, objBill, numberDEI, type, resumenInformation);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.bodyRoaming(call));
			registrationCounter++;
		}
		// document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1,
		// totalFinal2));
	}

	public void callPageContentRoamingNav(final List<RoamingNav> calls, final CallTables titleHeaderTable,
			Document document, final PdfDocument pdfDoc, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI,
			final long type, final ResumenInformation resumenInformation) throws MalformedURLException {
		int registrationCounter = 0;
		for (RoamingNav call : calls) {
			if (registrationCounter == 48) {

				pageTemplate.newPageRoaming(document, pdfDoc, objBill, numberDEI, type, resumenInformation);

				registrationCounter = 0;
			}
			document.add(titleHeaderTable.bodyRoamingNav(call));
			registrationCounter++;
		}
		// document.add(titleHeaderTable.bodyTotal(totalFinal0, totalFinal1,
		// totalFinal2));
	}

	public void callFinalPageContent(final CallTables titleHeaderTable, Document document, final PdfDocument pdfDoc,
			final PageTemplate pageTemplate, final BILLINFO objBill, final String numberDEI, final String monto1,
			final String monto2, final String monto3, final String tiempo1, final String tiempo2, final String tiempo3)
			throws MalformedURLException {
		document.add(titleHeaderTable.totalMinutesPlanAll(0, "Total Minutos", tiempo1, " ", " ", "Valor Total Minutos",
				monto1));
	}

	public void callPageContentUnifiedSummary(final List<SumConsumeSpecific> primarOferList,
			final List<SumConsumeSpecific> serviVozferList, final List<SumConsumeSpecific> mensajServList,
			final List<SumConsumeSpecific> planInternetList, final List<SumConsumeSpecific> rifaEncuestaList,
			final List<SumConsumeSpecific> otrosCargosExentosList,
			final List<SumConsumeSpecific> otrosCargosServiciosList,
			final List<SumConsumeSpecific> rebajasDescuentosList, final CallTables titleHeaderTable, Document document)
			throws MalformedURLException, TransformerConfigurationException, JAXBException,
			TransformerFactoryConfigurationError {

		CallTables TitleHeaderTable = new CallTables();
		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE PLANES DE VOZ", 280, 145, 10));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(280, 0, 10));
		for (SumConsumeSpecific call : primarOferList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 280, 10));
		}

		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE PARTICIPACION EN RIFAS Y PREMIOS", 280, 25,
				10));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(280, 0, 10));
		for (SumConsumeSpecific call : rifaEncuestaList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 280, 10));
		}

		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE PAQUETES ADICIONALES DE INTERNET", 280, 25,
				10));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(280, 0, 10));
		for (SumConsumeSpecific call : planInternetList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 280, 10));
		}

		float height = -200;
		if (primarOferList.size() > 1) {
			int size = (primarOferList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		if (rifaEncuestaList.size() > 1) {
			int size = (rifaEncuestaList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		if (planInternetList.size() > 1) {
			int size = (planInternetList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		// height = (height==-220)?height+6:height;
		document.add(
				TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLEPAQUETES ADICIONALES DE VOZ", 270, height, 300));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(270, 0, 300));
		for (SumConsumeSpecific call : serviVozferList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 270, 300));
		}

		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE MENSAJERIA Y SERVICIOS", 270, 25, 300));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(270, 0, 300));
		for (SumConsumeSpecific call : mensajServList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 270, 300));
		}

		document.add(
				TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE CARGOS Y SERVICIOS EXENTOS", 270, 25, 300));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(270, 0, 300));
		for (SumConsumeSpecific call : otrosCargosExentosList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 270, 300));
		}

		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE OTROS CARGOS Y SERVICIOS", 270, 25, 300));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(270, 0, 300));
		for (SumConsumeSpecific call : otrosCargosServiciosList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 270, 300));
		}

		document.add(TitleHeaderTable.bodyTitleUnifiedSummHeader("DETALLE DE REBAJAS Y DESCUENTOS", 270, 25, 300));
		document.add(TitleHeaderTable.bodyTitleUnifiedSumm(270, 0, 300));
		for (SumConsumeSpecific call : rebajasDescuentosList) {
			document.add(titleHeaderTable.bodyUnifiedSummary(call, 270, 300));
		}
	}

}
