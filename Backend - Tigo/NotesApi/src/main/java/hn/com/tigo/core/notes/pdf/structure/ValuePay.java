/**
 * Class ValuePay.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf.structure;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;

public class ValuePay {

	private String value;
	private String basicPlanCharge;
	private String additionalCharges;
	private String taxes;
        
        public ValuePay() {
        }
        
        @EJB
        SingletonInvoiceLocal sLInvoice;

	public ValuePay(final BILLINFO objBill, final InvoiceUtils utils) {
		Double monto= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
		this.value = sLInvoice.getParams().get("VALUEPAY_LABEL_LPS") + utils.decimalformatAmount(utils.roundOutDecimal(monto, 2));
        if(this.value.split("\\.").length>1) {
			if(this.value.split("\\.")[1].length() == 1){
                this.value = this.value + sLInvoice.getParams().get("VALUEPAY_LABEL_CERO");
            }
		}else {
			this.value = this.value + sLInvoice.getParams().get("TABLEDETAIL_LABEL_.00");
		}
		this.basicPlanCharge = sLInvoice.getParams().get("PAGE_CONTENT_LABEL_DOLAR") + utils.space(sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00"), 30 - sLInvoice.getParams().get("TABLEDETAIL_LABEL_0.00").length());
		Double basicPlan = 0.0;
		for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
			if(sLInvoice.getParams().get("VALUEPAY_LABEL_C_VOICE_PLAN_SERVICE").equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
				for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
					if(sLInvoice.getParams().get("VALUEPAY_LABEL_C_PRIMARY_VOICE").equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
                                                int rest = obj.getCHGFEEWOTAX().split("\\.")[0].length() - 1;
						this.basicPlanCharge = sLInvoice.getParams().get("PAGE_CONTENT_LABEL_DOLAR") + utils.space(obj.getCHGFEEWOTAX(), 30 - obj.getCHGFEEWOTAX().length() - rest);
						basicPlan = Double.valueOf(obj.getCHGFEEWOTAX());
						break;
					}
				}
			}
		}
		Double tax = 0.0;
		Double taxRifas = 0.0;
		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
			if(taxObj.getCHARGECODE().contains(sLInvoice.getParams().get("VALUEPAY_LABEL_C_TAX_IVA"))) {
				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
			if(taxObj.getCHARGECODE().contains(sLInvoice.getParams().get("VALUEPAY_LABEL_C_TAX_RAFFLE"))) {
				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
		}
                int resta = utils.formatAmount(utils.roundOutDecimal(tax, 2)).split("\\.")[0].length() - 1;
		this.taxes = sLInvoice.getParams().get("PAGE_CONTENT_LABEL_DOLAR") +  utils.space(utils.formatAmount(utils.roundOutDecimal(tax, 2)),30 - utils.formatAmount(utils.roundOutDecimal(tax, 2)).length() - resta);
		Double subAdittionalCharges = Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()) - basicPlan;
		subAdittionalCharges = subAdittionalCharges - tax;
		subAdittionalCharges = subAdittionalCharges + taxRifas;
                int restaAdi = utils.formatAmount(utils.roundOutDecimal(subAdittionalCharges, 2)).split("\\.")[0].length() - 1;
		this.additionalCharges = sLInvoice.getParams().get("PAGE_CONTENT_LABEL_DOLAR") + utils.space(utils.formatAmount(utils.roundOutDecimal(subAdittionalCharges, 2)), 30 - utils.formatAmount(utils.roundOutDecimal(subAdittionalCharges, 2)).length() - restaAdi);
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getBasicPlanCharge() {
		return basicPlanCharge;
	}

	public void setBasicPlanCharge(String basicPlanCharge) {
		this.basicPlanCharge = basicPlanCharge;
	}

	public String getAdditionalCharges() {
		return additionalCharges;
	}

	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}

	public String getTaxes() {
		return taxes;
	}

	public void setTaxes(String taxes) {
		this.taxes = taxes;
	}

}
