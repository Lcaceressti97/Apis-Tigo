package hn.com.tigo.invoice.service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.soap.SOAPException;

import com.tigo.electronicbilling.service.voucher.v1.schema.AmountType;
import com.tigo.electronicbilling.service.voucher.v1.schema.AmountsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.FieldType;
import com.tigo.electronicbilling.service.voucher.v1.schema.FieldsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemAmountType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemAmountsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.TaxPayerType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherSYSType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType.Voucher;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.invoice.dto.NotasModel;

/**
 * this class is for connect to DEI add voucher api
 * Class DEIServiceProviderAddVoucher.
 * 
 * @author HIGHTECH
 */
public class DEIServiceProviderAddVoucher extends AbstractDriver<VoucherType> {

    protected HashMap<String, String> parametros;
    private HttpVoucher http;

    private String addVoucherResponse;

    private String addVoucherRequest = null;

    //Constructor for prepare http api
    public DEIServiceProviderAddVoucher(final String endPoint, final HashMap<String, String> parametros) throws MalformedURLException, SOAPException {
        super();
        this.parametros = parametros;
        final Map<String, String> httpProperties = new HashMap<String, String>();
        httpProperties.put("Content-Type", "application/soap+xml; charset=utf-8");
        httpProperties.put("Connection", "Keep-Alive");
        http = new HttpVoucher(endPoint + "?wsdl", httpProperties);
        this.setHttpVoucher(http);
    }

    //Method for add voucher to api
    public long addVoucher(final NotasModel request, final int documentType, final String accountId, final InvoiceUtils utils) throws Exception {
        try {
            addVoucherResponse = null;
            SimpleDateFormat formatDoc = new SimpleDateFormat(this.parametros.get("DEI_SIMPLE_DATE_FORMAT"));//
            VoucherType body = new VoucherType();
            body.setIDCompany(Integer.parseInt(this.parametros.get("DEI_ID_COMPANY")));//
            body.setIDSystem(Integer.parseInt(this.parametros.get("DEI_ID_SYSTEM")));//
            body.setIDReference(Long.valueOf(formatDoc.format(Calendar.getInstance().getTime())));
            SimpleDateFormat formatPeriodo = new SimpleDateFormat(this.parametros.get("DEI_DT_FORMAT_PERIODO"));//
            Date periodoDate = formatPeriodo.parse(this.parametros.get("DEI_DT_DATE_PERIODO"));//
            Calendar periodo = Calendar.getInstance();
            periodo.setTime(periodoDate);
            body.setPeriod(getGregoriam(periodo));
            Voucher voucher = new Voucher();
            VoucherSYSType valueVoucher = new VoucherSYSType();
            valueVoucher.setVoucherDate(getGregoriam(Calendar.getInstance()));
            valueVoucher.setIDPoint(BigInteger.valueOf(Long.parseLong(this.parametros.get("DEI_PUNTO_EMISION_CAMBIO"))));//Punto de emision cambio
            valueVoucher.setDocumentType(BigInteger.valueOf(documentType));//
            valueVoucher.setAccountId(accountId);
            valueVoucher.setCustomerId(request.getCustcode());
            //valueVoucher.setBillingCycle(objBill.getBILLCYCLEINFO().getBILLCYCLEID());
            voucher.setOriginal(valueVoucher);
            TaxPayerType tax = new TaxPayerType();
            tax.setTaxPayerType(Integer.parseInt(this.parametros.get("DEI_TAX_PAYER_TYPE")));//
            if (request.getCustcode() == null) {
                tax.setIDType(Integer.parseInt(this.parametros.get("DEI_ID_TYPE_1")));//
                tax.setDocumentID(formatDoc.format(Calendar.getInstance().getTime()) + String.valueOf(parametros.get("DEI_ID_COMPANY")));
            } else {
                tax.setIDType(Integer.parseInt(this.parametros.get("DEI_ID_TYPE_1")));//
                tax.setDocumentID(request.getCustcode());
                tax.setName(request.getName());
            }
            body.setTaxPayer(tax);
            FieldsType referenceSystem = new FieldsType();
            FieldType system = new FieldType();
            system.setIDField(Integer.parseInt(this.parametros.get("DEI_SYSTEM_ID_FIELD")));//
            system.setValue(this.parametros.get("DEI_OT"));//
            referenceSystem.getField().add(system);
            body.setReferenceSystem(referenceSystem);

            ItemsType items = new ItemsType();
            ItemType item;
            ItemAmountsType itemAmount = new ItemAmountsType();
            item = new ItemType();
            ItemAmountType addAmount = new ItemAmountType();
            Double total = 0.0;
            item.setItemCode(this.parametros.get("ITEMS_NOTES"));
            item.setDescription(this.parametros.get("ITEMS_NOTES"));
            item.setQuantity(BigDecimal.valueOf(Integer.parseInt(this.parametros.get("DEI_ID_TYPE_"))));//
            addAmount.setIDCurrency(Integer.parseInt(this.parametros.get("DEI_ID_TYPE_")));//
            addAmount.setUnitPrice(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(Double.valueOf(request.getTotalNoteLPS()), 2))));
            addAmount.setTotal(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(Double.valueOf(request.getTotalNoteLPS()), 2))));
            itemAmount.getItemAmount().add(addAmount);
            item.setItemsAmounts(itemAmount);
            items.getItem().add(item);

            body.setItems(items);

            AmountsType amounts = new AmountsType();
            AmountType amount = new AmountType();
            amount.setIDAmount(Integer.parseInt(this.parametros.get("DEI_AMOUNT_ID_AMOUNT_1")));
            amount.setIDCurrency(Integer.parseInt(this.parametros.get("DEI_AMOUNT_ID_CURRENCY")));
            amount.setAmount(BigDecimal.valueOf(Double.valueOf(request.getTotalNoteLPS())));
            amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(this.parametros.get("DEI_AMOUNT_PORCENTAGE_1"))));//
            amount.setTax(BigDecimal.valueOf(Float.parseFloat(this.parametros.get("DEI_AMOUNT_TAX_1"))));//
            amounts.getAmount().add(amount);

            amount = new AmountType();
            amount.setIDAmount(Integer.parseInt(this.parametros.get("DEI_AMOUNT_ID_AMOUNT_3")));
            amount.setIDCurrency(Integer.parseInt(this.parametros.get("DEI_AMOUNT_ID_CURRENCY")));
            amount.setAmount(BigDecimal.valueOf(Double.valueOf(request.getTotalNoteLPS())));
            amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(this.parametros.get("DEI_AMOUNT_PORCENTAGE_2"))));//
            amount.setTax(BigDecimal.valueOf(Double.valueOf(request.getTotalIvaLPS())));
            amounts.getAmount().add(amount);

            amount = new AmountType();
            amount.setIDAmount(Integer.parseInt(this.parametros.get ("DEI_AMOUNT_ID_AMOUNT_5")));
            amount.setIDCurrency(Integer.parseInt(this.parametros.get ("DEI_AMOUNT_ID_CURRENCY")));
            amount.setAmount(BigDecimal.valueOf(Double.valueOf(formatAmount(Double.valueOf(request.getTotalNoteLPS()) + Double.valueOf(request.getTotalIvaLPS())))));
            amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(this.parametros.get("DEI_AMOUNT_PORCENTAGE_3"))));//
            amount.setTax(BigDecimal.valueOf(Float.parseFloat(this.parametros.get("DEI_AMOUNT_TAX_3"))));//
            amounts.getAmount().add(amount);

            body.setAmounts(amounts);
            body.setUser("CBS");
            body.setTerminal("1");
            body.setVoucher(voucher);
            String requestCall = this.getRequest(body, VoucherType.class, InvoiceConstantListener.ADD_VAUCHER);
            requestCall = requestCall.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
            addVoucherRequest = requestCall;
            final String response = http.invoke(requestCall, StandardCharsets.UTF_8, utils);
            addVoucherResponse = response;
            if (response.contains("{\"xml:lang\":\"en\"")) {
                throw new Exception("Error Add Voucher: " + response);
            }
            return body.getIDReference();
        } catch (Exception e) {
            throw new Exception("Error Add Voucher: " + e.getMessage(), e);
        }
    }

    //Create a number random based on a range
    private int randomWithRange(int min, int max) {
        int range = (max - min) + 1;
        return (int) (Math.random() * range) + min;
    }

    //Get de calendar date from an xml calendar
    @SuppressWarnings("static-access")
    public Calendar getCalendar(XMLGregorianCalendar xmlCalendar) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat(parametros.get("DEI_AMOUNT_DT_FORMAT_CALENDAR"));
        String fechaString = dateFormat.format(xmlCalendar.toGregorianCalendar().getInstance().getTime());
        Date fechaDate = dateFormat.parse(fechaString);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaDate);
        return calendar;
    }

    //Get a gregorian calendat from a simple calendar
    public XMLGregorianCalendar getGregoriam(Calendar calendar) throws DatatypeConfigurationException {
        DatatypeFactory dtf = DatatypeFactory.newInstance();
        XMLGregorianCalendar xgc = dtf.newXMLGregorianCalendar();
        Calendar cal = Calendar.getInstance();
        xgc.setYear(cal.get(Calendar.YEAR));
        xgc.setDay(cal.get(Calendar.DAY_OF_MONTH));
        xgc.setMonth(cal.get(Calendar.MONTH) + 1);
        return xgc;
    }

    //Give 2 decimal format to a number
    public String formatAmount(Double monto) {
        return String.format(parametros.get("DEI_FORMAT_DOUBLE"), monto);
    }

    //Give 2 decimal format to a number and return like number
    public Double formatAmountDouble(Double monto) {
        return Double.valueOf(String.format(parametros.get("DEI_FORMAT_DOUBLE"), monto));
    }

    //method for round to decimals
    public static double redondearDecimales(double valorInicial, int numeroDecimales) {
        double parteEntera, resultado;
        resultado = valorInicial;
        parteEntera = Math.floor(resultado);
        resultado = (resultado - parteEntera) * Math.pow(10, numeroDecimales);
        resultado = Math.round(resultado);
        resultado = (resultado / Math.pow(10, numeroDecimales)) + parteEntera;
        return resultado;
    }

    /**
     * @return the addVoucherResponse
     */
    public final String getAddVoucherResponse() {
        return addVoucherResponse;
    }

    /**
     * @param addVoucherResponse the addVoucherResponse to set
     */
    public final void setAddVoucherResponse(String addVoucherResponse) {
        this.addVoucherResponse = addVoucherResponse;
    }

    /**
     * @return the addVoucherRequest
     */
    public final String getAddVoucherRequest() {
        return addVoucherRequest;
    }

    /**
     * @param addVoucherRequest the addVoucherRequest to set
     */
    public final void setAddVoucherRequest(String addVoucherRequest) {
        this.addVoucherRequest = addVoucherRequest;
    }

}
