/**
 * Class PlanTableDetail.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import hn.com.tigo.core.notes.pdf.structure.Description;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import com.itextpdf.kernel.color.Color;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import hn.com.tigo.notes.utils.SingletonInvoice;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;

public class PlanTableDetail {

    private Cells cell = new Cells();
    private Double totalPrecioSinIva = 0.0;
    private Double exento = 0.0;
    
    @EJB
    SingletonInvoiceLocal sLInvoice;
    
    public PlanTableDetail() {
    }

    public Table planSubTotalDescription(final BILLINFO objBill, final InvoiceUtils utils) {
        List<Description> description = new ArrayList<Description>();
        float[] pointColumnWidths = {190F, 35F, 40F, 50F, 100F, 30F, 5F};
        Table tablePlanDescription = new Table(pointColumnWidths);
        tablePlanDescription.setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellDetail(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DESCIPTION"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan(sLInvoice.getParams().get("TABLEDETAIL_LABEL_CANTIDAD"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan(sLInvoice.getParams().get("TABLEDETAIL_LABEL_P_UNITARIO"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan(sLInvoice.getParams().get("TABLEDETAIL_LABEL_SUB_TOTAL"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DESC_REBAJAS") + sLInvoice.getParams().get("TABLEDETAIL_LABEL_OTORGADOS"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan(sLInvoice.getParams().get("TABLEDETAIL_LABEL_TOTAL"))).setTextAlignment(TextAlignment.CENTER);
        tablePlanDescription.addCell(cell.cellTitleTablePlan("")).setTextAlignment(TextAlignment.CENTER);

        for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
            for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
                String priceUnit = "";
                if (Double.valueOf(obj.getCHGFEEWOTAX()) > 0) {
                    this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
                    priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
                    if (Double.valueOf(priceUnit) > 0) {
                        String[] completeDecimal = priceUnit.split("\\.");
                        priceUnit = completeDecimal[0] + sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT") + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
                        priceUnit = String.valueOf(utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4)));
                    } else {
                        priceUnit = "0.0000";
                    }
                    if (sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_OTHER_CHARGES").equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                        exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(E)")));
                    }else{
                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(G)")));
                    }
                } else if (Double.valueOf(obj.getCHGFEEWOTAX()) < 0) {
                    String[] completeDecimal = obj.getCHGFEEWOTAX().split("\\.");
                    description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), completeDecimal[0] + sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT") + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length()), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(G)")));
                }
                if (sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_INT_PLANS_SERVICES").equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
                        priceUnit = "0.0000";
                        this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(G)")));
                    }
                }
                if (sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_SMS_SERVICES").equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
                        priceUnit = "0.0000";
                        this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(G)")));
                    }
                }
                if (sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_VOICE_PLAN_SERVICE").equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
                        priceUnit = "0.0000";
                        this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
                        description.add(new Description(obj.getDESC().toString(), obj.getQUANTITY(), priceUnit, obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), obj.getCHGFEEWOTAX(), sLInvoice.getParams().get("TABLEDETAIL_LABEL_(G)")));
                    }
                }
            }
        }
        for (Description cellDescription : description) {
            tablePlanDescription.addCell(cell.cellGeneralSevenLeft(cellDescription.getDescriptionData()));
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(cellDescription.getQuantityData() + sLInvoice.getParams().get("TABLEDETAIL_LABEL_.00")));
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR") + utils.space(cellDescription.getPriceData(), 25 - cellDescription.getPriceData().length() - (cellDescription.getPriceData().split("\\.")[0].length() - 1))));
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR") + utils.space(cellDescription.getSubTotalData(), 18 - cellDescription.getSubTotalData().length() - (cellDescription.getSubTotalData().split("\\.")[0].length() - 1))));
            tablePlanDescription.addCell(cell.cellGeneralSevenCenter(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR") + utils.space(cellDescription.getDiscountData(), 35 - cellDescription.getDiscountData().length() - (cellDescription.getDiscountData().split("\\.")[0].length() - 1))));
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")+ utils.space(cellDescription.getTotal(), 8 - cellDescription.getTotal().length() - (cellDescription.getTotal().split("\\.")[0].length() - 1))));
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(cellDescription.getType()).setBold().setFontColor(Color.BLACK));
        }
        //tablePlanDescription.setFixedPosition(InvoiceConstantListener.planGeneralNumberV, 420,
        //        InvoiceConstantListener.marginWidthPlanTotalDescription);
        tablePlanDescription.setMarginTop(InvoiceConstantListener.tenGeneral);
        //tablePlanDescription.setMarginRight(InvoiceConstantListener.marginRightPlanDescription);
        tablePlanDescription.setMarginLeft(InvoiceConstantListener.planGeneralNumberV);
        tablePlanDescription.setWidth(InvoiceConstantListener.marginWidthPlanDescription);
        //tablePlanDescription.setHeight(InvoiceConstantListener.marginWidthPlanDescription);
        return tablePlanDescription;
    }

    public Table planTotalDescription(final BILLINFO objBill, final InvoiceUtils utils, final PlanTableDetail detail) {
        float[] pointColumnWidths = {180F, 5F, 50F, 215F};
        Double subTotal = Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE());
        Double iva = 0.0;
        Double taxRifas = 0.0;
        for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
            if (taxObj.getCHARGECODE().contains(sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_TAX_IVA"))) {
                iva = utils.roundOutDecimal(iva + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
            }
            if (taxObj.getCHARGECODE().contains(sLInvoice.getParams().get("TABLEDETAIL_LABEL_C_TAX_RAFFLE"))) {
                taxRifas = utils.roundOutDecimal(taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
            }
        }
        subTotal = utils.roundOutDecimal(subTotal - iva, 2);
        Double tasaCambio = Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE());
        String valorNumeros = String.valueOf(utils.roundOutDecimal(((subTotal + iva) * tasaCambio), 2));
        String separador = Pattern.quote(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"));
        String[] numeroDecimal = valorNumeros.split(separador);
        valorNumeros = utils.cantidadConLetra(numeroDecimal[0]);
        Table tablePlanDescription = new Table(pointColumnWidths);
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_SUB_TOTAL")).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(String.valueOf(utils.formatAmount(totalPrecioSinIva))));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_MENOS_DESC_Y_REBAJAS")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_VAL_EXCENTOS")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(utils.formatAmount(detail.exento)));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_VAL_EXONERADOS")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_VAL_ALICUOTA")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_VAL_GRAVABLES")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(String.valueOf(utils.formatAmount(totalPrecioSinIva - detail.exento))));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_ISV_GRAVABLES")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(utils.formatAmount(iva)));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_ISV_ALICUOTA_TASA_0")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_TOTAL_FACTURADO_MES")).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_DOLAR")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(utils.formatAmount(totalPrecioSinIva + iva)));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_LABEL_TASA_DE_CAMBIO") + sLInvoice.getParams().get("TABLEDETAIL_LABEL_LPS") + String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())));
        
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft("Total Facturado del mes en Lempiras ").setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenRight("L"));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal(((totalPrecioSinIva + iva) * tasaCambio), 2)))));
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft("   " + valorNumeros + sLInvoice.getParams().get("TABLEDETAIL_LABEL_LPS_CON") + numeroDecimal[1] + "/100"));
        
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft("-").setFontColor(Color.WHITE));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_MENOS_ABONOS_PERIODO")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_LPS")));
        Double abono = 0.0;
        if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0) {
            abono = utils.roundOutDecimal(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT().replace("-", "")) * tasaCambio, 2);
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(String.valueOf(utils.roundOutDecimal(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT().replace("-", "")) * tasaCambio, 2))));
        } else {
            abono = Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT());
            tablePlanDescription.addCell(cell.cellGeneralSevenRight(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()));
        }
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));

        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_TOTAL_PAGO_MES")).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(sLInvoice.getParams().get("TABLEDETAIL_LABEL_LPS")));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal(((totalPrecioSinIva + iva) * tasaCambio) - abono, 2)))));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(" "));
        tablePlanDescription.setFixedPosition(40, InvoiceConstantListener.marginLeftCostumerInformations,
                InvoiceConstantListener.marginWidthPlanTotalDescription);
        tablePlanDescription.setMarginTop(0);
        //tablePlanDescription.setMarginRight(InvoiceConstantListener.marginRightPlanDescription);
        //tablePlanDescription.setMarginLeft(InvoiceConstantListener.planGeneralNumberV);
        tablePlanDescription.setWidth(InvoiceConstantListener.marginWidthPlanDescription);
        return tablePlanDescription;
    }

    public Table planTotalSubDescription(String subTotalSum, String discountSum, String totalSum, final InvoiceUtils utils) {
        float[] pointColumnWidths = {305F, 50F, 100F, 30F, 5F};
        Table tablePlanDescription = new Table(pointColumnWidths);
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_TOTAL")).setBold().setTextAlignment(TextAlignment.LEFT));
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(utils.space(subTotalSum, 17 - subTotalSum.length())).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenCenter(utils.space(discountSum, 32 - discountSum.length())).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenRight(utils.space(totalSum, 7 - totalSum.length())).setBold());
        tablePlanDescription.addCell(cell.cellGeneralSevenLeft(sLInvoice.getParams().get("TABLEDETAIL_LABEL_(T)")).setFontColor(Color.WHITE));
        //sub.addCell("");
        tablePlanDescription.setFixedPosition(40, InvoiceConstantListener.paramYplanTotalSubDescription, InvoiceConstantListener.paramWidthplanTotalSubDescription);
        tablePlanDescription.setMarginTop(150);
        //tablePlanDescription.setMarginRight(InvoiceConstantListener.marginRightPlanDescription);
        //tablePlanDescription.setMarginLeft(InvoiceConstantListener.planGeneralNumberV);
        tablePlanDescription.setWidth(InvoiceConstantListener.marginWidthPlanDescription);
        return tablePlanDescription;
    }

    /**
     * @return the totalPrecioSinIva
     */
    public final Double getTotalPrecioSinIva() {
        return totalPrecioSinIva;
    }

    /**
     * @param totalPrecioSinIva the totalPrecioSinIva to set
     */
    public final void setTotalPrecioSinIva(Double totalPrecioSinIva) {
        this.totalPrecioSinIva = totalPrecioSinIva;
    }

}
