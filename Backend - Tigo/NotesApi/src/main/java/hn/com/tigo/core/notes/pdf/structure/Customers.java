/**
 * Class Customers.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf.structure;

import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.notes.utils.SingletonInvoice;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;

public class Customers {

	private String fullName;
	private String cellPhoneNumber;
	private String rtn;
	private String email;
	private String address;
	private String titleHeadNumberPhone;
	private String titleHeadNumberbill;

        public Customers() {
        }
        
        @EJB
        SingletonInvoiceLocal sLInvoice;

	public Customers(final BILLINFO objBill) {
		if(!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME())) {
			this.fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME();
		}else {
			this.fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME();
		}
		if(this.fullName == null) {
			this.fullName = sLInvoice.getParams().get("CUSTOMERS_LABEL_N/A");
		}
		if("".equals(this.fullName)) {
			this.fullName = sLInvoice.getParams().get("CUSTOMERS_LABEL_N/A");
		}
		if("".equals(this.fullName.trim())) {
			this.fullName = sLInvoice.getParams().get("CUSTOMERS_LABEL_N/A");
		}
		
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			this.cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER();
		}else {
			this.cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER();
		}
		this.cellPhoneNumber = sLInvoice.getParams().get("TABLEDETAIL_LABEL_PREFIJO") + this.cellPhoneNumber;
		if(!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTVATNO())) {
			this.rtn = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTVATNO();
		}else {
			this.rtn = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
			this.rtn = this.rtn.replace(sLInvoice.getParams().get("TABLEDETAIL_LABEL_CCHN"), "");
			this.rtn = this.rtn.replace(sLInvoice.getParams().get("TABLEDETAIL_LABEL_NIHN"), "");
		}
		this.email = (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR()==null?sLInvoice.getParams().get("CUSTOMERS_LABEL_N/A"):objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().length() >60) {
			this.address = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().substring(0, 60);
		}else {
			this.address = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1();
		}
		this.titleHeadNumberPhone = sLInvoice.getParams().get("TABLEDETAIL_LABEL_N_TEL");
		this.titleHeadNumberbill = sLInvoice.getParams().get("TABLEDETAIL_LABEL_N_FACT");
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getCellPhoneNumber() {
		return cellPhoneNumber;
	}

	public void setCellPhoneNumber(String cellPhoneNumber) {
		this.cellPhoneNumber = cellPhoneNumber;
	}

	public String getRtn() {
		return rtn;
	}

	public void setRtn(String rtn) {
		this.rtn = rtn;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddres() {
		return address;
	}

	public void setAddres(String address) {
		this.address = address;
	}

	public String getTitleHeadNumberPhone() {
		return titleHeadNumberPhone;
	}

	public void setTitleHeadNumberPhone(String titleHeadNumberPhone) {
		this.titleHeadNumberPhone = titleHeadNumberPhone;
	}

	public String getTitleHeadNumberbill() {
		return titleHeadNumberbill;
	}

	public void setTitleHeadNumberbill(String titleHeadNumberbill) {
		this.titleHeadNumberbill = titleHeadNumberbill;
	}

}
