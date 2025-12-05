/**
 * Class PdfInvoice.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.notes.pdf;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import hn.com.tigo.core.notes.pdf.structure.Calls;
import hn.com.tigo.core.notes.pdf.structure.Customers;
import hn.com.tigo.core.notes.pdf.structure.DataInvoice;
import hn.com.tigo.core.notes.pdf.structure.ValuePay;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO;
import hn.com.tigo.notes.dto.DetailInvoiceItemsResponseModel;
import hn.com.tigo.notes.utils.SingletonInvoice;
import hn.com.tigo.notes.utils.SingletonInvoiceLocal;
import javax.ejb.EJB;

public class PdfInvoice {

    final static Logger logger = LoggerFactory.getLogger(PdfInvoice.class);

    private final InvoiceUtils utils;
        
    public PdfInvoice(final InvoiceUtils utils) {
        this.utils = utils;
    }
    
    @EJB
    SingletonInvoiceLocal sLInvoice;

    public String pdf(final BILLINFO objBill, final String numberDEI, final String cai) throws Exception {
        String encodedFile = "";
        final Base64 base64 = new Base64();
        List<Calls> minIcluPlan = new ArrayList<Calls>(), freeInternationalCall = new ArrayList<Calls>(), minAdicionalesTigo = new ArrayList<Calls>(),
                minTigoFijoAdicional = new ArrayList<Calls>(), minAdicionalOtrosOperadores = new ArrayList<Calls>(), minNumerosAsterisco = new ArrayList<Calls>(),
                minDestinosInternacionales = new ArrayList<Calls>();
        Double montoMinIcluPlan = 0.0, montoFreeInternationalCall = 0.0, montoMinAdicionalesTigo = 0.0,
                montoMinTigoFijoAdicional = 0.0, montoMinAdicionalOtrosOperadores = 0.0, montoMinNumerosAsterisco = 0.0, montoMinDestinosInternacionales = 0.0;
        long tiempoMinIcluPlan = 0, tiempoFreeInternationalCall = 0, tiempoMinAdicionalesTigo = 0,
                tiempoMinTigoFijoAdicional = 0, tiempoMinAdicionalOtrosOperadores = 0, tiempoMinNumerosAsterisco = 0, tiempoMinDestinosInternacionales = 0;
        //CLASS CLOSE
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final PdfWriter writer = new PdfWriter(out);
        final PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = null;
        //CLASS INVOICE
        final PageTemplate PageTemplate = new PageTemplate();
        final ResumenInformation coustumer = new ResumenInformation();
        final Customers customersInformation = new Customers(objBill);
        final DataInvoice dateInvoiceInformation = new DataInvoice(objBill, numberDEI, cai);
        final ValuePay value = new ValuePay(objBill, this.utils);
        final PlanTableDetail detail = new PlanTableDetail();
        final CallTables titleHeaderTable = new CallTables();
        final PageContent content = new PageContent(this.utils);
        try {
            if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
                for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY calls : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getDETAILCHARGE().getCDRDISPLAYCATEGORY()) {

                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_RAZON").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minIcluPlan.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinIcluPlan = montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_FREE_INTERNATIONAL_CALL").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"),sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            freeInternationalCall.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoFreeInternationalCall = montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT());
                            tiempoFreeInternationalCall = tiempoFreeInternationalCall + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MINUTOS_ADD_TIGO").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) +sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS")+ utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minAdicionalesTigo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinAdicionalesTigo = montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_TIGO_FIJO_ADICIONAL").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minTigoFijoAdicional.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinTigoFijoAdicional = montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_ADD_OTROS_OPERADORES").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minAdicionalOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinAdicionalOtrosOperadores = montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_NUM_ASTERISCO").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minNumerosAsterisco.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinNumerosAsterisco = montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_DESTINOS_INTERNACIONALES").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"),sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minDestinosInternacionales.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinDestinosInternacionales = montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                }
            } else {
                for (CDRDISPLAYCATEGORY calls : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getDETAILCHARGE().getCDRDISPLAYCATEGORY()) {
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_INCLUIDOS_EN_PLAN").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            if (tiempoMinutos < 10) {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                            } else {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            }
                            minIcluPlan.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinIcluPlan = montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_FREE_INTERNATIONAL_CALL").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            if (tiempoMinutos < 10) {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                            } else {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            }
                            freeInternationalCall.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoFreeInternationalCall = montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT());
                            tiempoFreeInternationalCall = tiempoFreeInternationalCall + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MINUTOS_ADD_TIGO").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            if (tiempoMinutos < 10) {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                            } else {
                                duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            }
                            minAdicionalesTigo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinAdicionalesTigo = montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_TIGO_FIJO_ADICIONAL").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minTigoFijoAdicional.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinTigoFijoAdicional = montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_ADD_OTROS_OPERADORES").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minAdicionalOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinAdicionalOtrosOperadores = montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_NUM_ASTERISCO").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minNumerosAsterisco.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinNumerosAsterisco = montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                    if (sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_DESTINOS_INTERNACIONALES").equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
                        for (CDRINFO cdrs : calls.getCDRINFO()) {
                            String msisdn = "";
                            String duracion = "";
                            Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
                            msisdn = cdrs.getOTHERNUM();
                            
                            String tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            String[] tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                            //TODO
                            
                            tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
                            duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                            minDestinosInternacionales.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(Double.valueOf(cdrs.getCHGAMT()))));
                            montoMinDestinosInternacionales = montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT());
                            tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales + Long.valueOf(cdrs.getVOLUME());
                        }
                    }
                }
            }
            pdfDoc.addNewPage();
            document = new Document(pdfDoc);
            document.setMargins(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginTop,
                    InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginDown);
            PageTemplate.firstPage(document, objBill);
            content.firstPageContent(value, dateInvoiceInformation, customersInformation, document, coustumer, detail, objBill);
            String duracion = "";
            String tiempoBase = "";
            String[] tiempoSeparado;
            long tiempoMinutos = 0;
            if (!minIcluPlan.isEmpty()) {
                tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinIcluPlan - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }
                PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minIcluPlan, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_MIN_INCLUIDOS_EN_PLAN")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinIcluPlan)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!freeInternationalCall.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoFreeInternationalCall) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoFreeInternationalCall - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) +  ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(freeInternationalCall, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_INCLUIDOS_EN_PLAN")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoFreeInternationalCall)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!minAdicionalesTigo.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinAdicionalesTigo) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinAdicionalesTigo - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minAdicionalesTigo, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_ADD_TIGO")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinAdicionalesTigo)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!minTigoFijoAdicional.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinTigoFijoAdicional) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"),sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinTigoFijoAdicional - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minTigoFijoAdicional, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_TIGO_FIJO_ADICIONAL")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinTigoFijoAdicional)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!minAdicionalOtrosOperadores.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinAdicionalOtrosOperadores) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinAdicionalOtrosOperadores - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minAdicionalOtrosOperadores, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_ADD_OTROS_OPERADORES")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinAdicionalOtrosOperadores)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!minNumerosAsterisco.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinNumerosAsterisco) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinNumerosAsterisco - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minNumerosAsterisco, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_NUM_ASTERISCO")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinNumerosAsterisco)), objBill, numberDEI);
            }
                ////////////////////////////////////////////////////////////////////
            if (!minDestinosInternacionales.isEmpty()) {
            	tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinDestinosInternacionales) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = tiempoMinDestinosInternacionales - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS") + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }                //PageTemplate.newPage(document, pdfDoc, objBill, numberDEI);
                content.callPageContent(minDestinosInternacionales, titleHeaderTable, document, pdfDoc, PageTemplate,
                        sLInvoice.getParams().get("PDFINVOICE_LABEL_TOTAL_MIN_DESTINOS_INTERNACIONALES")+" ", duracion, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + String.valueOf(this.utils.formatAmount(montoMinDestinosInternacionales)), objBill, numberDEI);
            }
            if (!minIcluPlan.isEmpty() || !freeInternationalCall.isEmpty() || !minAdicionalesTigo.isEmpty() || !minTigoFijoAdicional.isEmpty() || !minAdicionalOtrosOperadores.isEmpty() || !minNumerosAsterisco.isEmpty()|| !minDestinosInternacionales.isEmpty()) {
                //Final Page
                //PageTemplate.newPageAll(document, pdfDoc, objBill, numberDEI);
                long time = tiempoMinIcluPlan + tiempoFreeInternationalCall + tiempoMinAdicionalesTigo + tiempoMinTigoFijoAdicional + tiempoMinAdicionalOtrosOperadores + tiempoMinNumerosAsterisco + tiempoMinDestinosInternacionales;
                tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(time) / 60)).replace(sLInvoice.getParams().get("CALLTABLESNOTES_PRINT_POINT"), sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoSeparado = tiempoBase.split(sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS"));
                tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                tiempoMinutos = time - tiempoMinutos;
                if (tiempoMinutos < 10) {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0" + tiempoMinutos;
                } else {
                    duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + sLInvoice.getParams().get("PDFINVOICE_TWO_POINTS")+ utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                }
                content.callFinalPageContent(titleHeaderTable, document, pdfDoc, PageTemplate, objBill, numberDEI, sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(montoMinIcluPlan + montoFreeInternationalCall + montoMinAdicionalesTigo + montoMinTigoFijoAdicional + montoMinAdicionalOtrosOperadores + montoMinNumerosAsterisco + montoMinDestinosInternacionales),"$  0.0", sLInvoice.getParams().get("PDFINVOICE_SPACE_DOLAR_SPACE") + utils.formatAmount(montoMinIcluPlan + montoFreeInternationalCall + montoMinAdicionalesTigo + montoMinTigoFijoAdicional + montoMinAdicionalOtrosOperadores + montoMinNumerosAsterisco + montoMinDestinosInternacionales), duracion,"0:0", duracion);
            }
            document.close();
            encodedFile = sLInvoice.getParams().get("PDFINVOICE_MIME_PDF") + base64.encodeToString(out.toByteArray());
        } catch (Exception e) {
            throw new Exception(sLInvoice.getParams().get("PDFINVOICE_LABEL_ERROR_PDF") + e.getMessage(), e);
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

    public List<DetailInvoiceItemsResponseModel> getItems(BILLINFO objBill) throws JsonProcessingException {
        List<DetailInvoiceItemsResponseModel> items = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();
        for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY category : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
            for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM categorychargesumm : category.getCATEGORYCHARGESUMM()) {
                DetailInvoiceItemsResponseModel item = new DetailInvoiceItemsResponseModel();
                item.setChgfeewotax(categorychargesumm.getCHGFEEWOTAX());
                item.setChgfeewtax(categorychargesumm.getCHGFEEWTAX());
                item.setDesc(categorychargesumm.getDESC());
                items.add(item);
            }
        }
        return items;
    }
}
