package hn.com.tigo.notes.service;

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
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherReferenceType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherSYSType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType.Voucher;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.notes.dto.NotasItemsModel;
import hn.com.tigo.notes.dto.NotasModel;
import hn.com.tigo.notes.utils.InvoiceConstantListener;
import java.util.Map.Entry;
import static javassist.runtime.Desc.getParams;

public class DEIServiceProviderAddVoucher extends AbstractDriver<VoucherType> {

    protected HashMap<String, String> parametros;
    private HttpVoucher http;

    private String addVoucherResponse;

    private String addVoucherRequest = null;

    private String gTotal = "";
    public DEIServiceProviderAddVoucher(final String endPoint, final HashMap<String, String> parametros) throws MalformedURLException, SOAPException {
        super();
        this.parametros = parametros;
        final Map<String, String> httpProperties = new HashMap<String, String>();
        httpProperties.put("Content-Type", "application/soap+xml; charset=utf-8");
        httpProperties.put("Connection", "Keep-Alive");
        http = new HttpVoucher(endPoint + "?wsdl", httpProperties);
        this.setHttpVoucher(http);
    }

    public long addVoucher(final NotasModel request, final int documentType, final String accountId, final InvoiceUtils utils,
            final String caiPost, final String numberDeiPost, final Calendar voucherDatePost) throws Exception {
        try {
            boolean isNavega = ("NAVEGA S.A. de C.V.".equalsIgnoreCase(request.getCompany()));
            addVoucherResponse = null;
            SimpleDateFormat formatDoc = new SimpleDateFormat(parametros.get("DEI_SIMPLE_DATE_FORMAT"));//
            VoucherType body = new VoucherType();
            if(isNavega){
                body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY_NAVEGA")));
            }else{
                body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY_TIGO")));//
            }   
            body.setIDSystem(Integer.parseInt(parametros.get("DEI_ID_SYSTEM")));//
            body.setIDReference(Long.valueOf(formatDoc.format(Calendar.getInstance().getTime())));
            SimpleDateFormat formatPeriodo = new SimpleDateFormat(parametros.get("DEI_DT_FORMAT_PERIODO"));//
            Calendar periodo = Calendar.getInstance();
            periodo.set(Calendar.DAY_OF_MONTH, 1);
            Date periodoDate = periodo.getTime();//
            periodo.setTime(periodoDate);
            body.setPeriod(getGregoriam(periodo));
            VoucherType.Reference reference = new VoucherType.Reference();
            VoucherReferenceType postRequest = new VoucherReferenceType();
            postRequest.setCAI(caiPost);
            postRequest.setNumberDEI(numberDeiPost);
            postRequest.setVoucherDate(getGregoriam(voucherDatePost));
            reference.setPost(postRequest);
            body.setReference(reference);
            Voucher voucher = new Voucher();
            VoucherSYSType valueVoucher = new VoucherSYSType();
            valueVoucher.setVoucherDate(getGregoriam(Calendar.getInstance()));
            valueVoucher.setIDPoint(BigInteger.valueOf(Long.parseLong(request.getIdPoint())));//Punto de emision cambio 276
            valueVoucher.setDocumentType(BigInteger.valueOf(documentType));//
            valueVoucher.setAccountId(accountId);
            valueVoucher.setCustomerId(request.getCustcode());
            //valueVoucher.setBillingCycle(objBill.getBILLCYCLEINFO().getBILLCYCLEID());
            voucher.setOriginal(valueVoucher);
            TaxPayerType tax = new TaxPayerType();
            tax.setTaxPayerType(1);//
            if (request.getCustcode() == null) {
                tax.setIDType(Integer.parseInt(parametros.get("DEI_ID_TYPE")));//
                tax.setDocumentID(formatDoc.format(Calendar.getInstance().getTime()) + String.valueOf(parametros.get("DEI_ID_COMPANY")));
            } else {
                tax.setIDType(Integer.parseInt(parametros.get("DEI_ID_TYPE_1")));//
                tax.setDocumentID(request.getCustcode());
                tax.setName(request.getName());
            }
            body.setTaxPayer(tax);
            FieldsType referenceSystem = new FieldsType();
            FieldType system = new FieldType();
            system.setIDField(47);//
            system.setValue(request.getAdjustmentId());//
            referenceSystem.getField().add(system);
            body.setReferenceSystem(referenceSystem);
            ItemsType items = new ItemsType();
            ItemType item;
            ItemAmountsType itemAmount = new ItemAmountsType();
            item = new ItemType();
            ItemAmountType addAmount = new ItemAmountType();
            Double total = 0.0;
            item.setItemCode(InvoiceConstantListener.ITEMS_NOTES);
            item.setDescription(InvoiceConstantListener.ITEMS_NOTES);
            item.setQuantity(BigDecimal.valueOf(1));//
            addAmount.setIDCurrency(1);//
            addAmount.setUnitPrice(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(Double.valueOf(request.getCharge()), 2))));
            addAmount.setTotal(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(Double.valueOf(request.getCharge()), 2))));
            itemAmount.getItemAmount().add(addAmount);
            item.setItemsAmounts(itemAmount);
            items.getItem().add(item);

            body.setItems(items);

            AmountsType amounts = new AmountsType();
            AmountType amount = new AmountType();
            amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_1")));
            amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY_NOTES")));
            amount.setAmount(BigDecimal.valueOf(Double.valueOf(request.getCharge())));
            amount.setPercentage(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
            amount.setTax(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
            amounts.getAmount().add(amount);
            
            HashMap<String, NotasItemsModel> mapIva = new HashMap<>();
            for (NotasItemsModel requestItem : request.getItems()) {
                NotasItemsModel amountItem = new NotasItemsModel();
                if(mapIva.get(requestItem.getPercentage())==null){
                    amountItem.setSubTotal(requestItem.getSubTotal());
                    amountItem.setPercentage(requestItem.getPercentage());//
                    amountItem.setIsv(requestItem.getIsv());
                    mapIva.put(requestItem.getPercentage(), amountItem);
                }else{
                    NotasItemsModel amountOld = mapIva.get(requestItem.getPercentage());
                    amountItem.setSubTotal(formatAmountFour(Double.valueOf(amountOld.getSubTotal()) + Double.valueOf(requestItem.getSubTotal())));
                    amountItem.setPercentage(requestItem.getPercentage());//
                    amountItem.setIsv(formatAmountFour(Double.valueOf(amountOld.getIsv()) + Double.valueOf(requestItem.getIsv())));
                    mapIva.remove(requestItem.getPercentage());
                    mapIva.put(requestItem.getPercentage(), amountItem);
                }
            }
            long fechaInicialMs = voucherDatePost.getTime().getTime();
            long fechaFinalMs = Calendar.getInstance().getTime().getTime();
            long diferencia = fechaFinalMs - fechaInicialMs;
            double dias = Math.floor(diferencia / (1000 * 60 * 60 * 24));
            double iva = 0.0;
            for (Entry<String, NotasItemsModel> objItems : mapIva.entrySet()) {
                amount = new AmountType();
                if(dias > 90){
                    amount.setIDAmount(16);
                }else{
                    amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_3")));
                }
                amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY_NOTES")));
                amount.setAmount(BigDecimal.valueOf(Double.valueOf(objItems.getValue().getSubTotal())));
                amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(objItems.getValue().getPercentage())));//
                amount.setTax(BigDecimal.valueOf(Double.valueOf(objItems.getValue().getIsv())));
                amounts.getAmount().add(amount);
                iva = iva + Double.valueOf(objItems.getValue().getIsv());
            }
            amount = new AmountType();
            amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_5")));
            amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY_NOTES")));
            amount.setAmount(BigDecimal.valueOf(Double.valueOf(formatAmount(redondearDecimales(Double.valueOf(request.getCharge()) + iva,2)))));
            this.gTotal = formatAmount(redondearDecimales(Double.valueOf(request.getCharge()) + iva,2));
            //amount.setPercentage(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
            //amount.setTax(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
            amounts.getAmount().add(amount);
            if("1".equals(parametros.get("NOTES_USD"))){
                amount = new AmountType();
                amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_8")));
                amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY_LPS")));
                amount.setAmount(BigDecimal.valueOf(Double.valueOf(request.getExchangeRate())));
                amount.setPercentage(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
                amount.setTax(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
                amounts.getAmount().add(amount);
            }
            body.setAmounts(amounts);
            body.setUser(parametros.get("USER_CBS"));
            body.setTerminal(parametros.get("DEI_TERMINAL"));
            body.setVoucher(voucher);
            String requestCall = this.getRequest(body, VoucherType.class, InvoiceConstantListener.ADD_VAUCHER, parametros.get("USER_DEI_SERVICE"),parametros.get("PASS_DEI_SERVICE"));
            requestCall = requestCall.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
            addVoucherRequest = requestCall;
            final String response = http.invoke(requestCall, StandardCharsets.UTF_8, utils);
            addVoucherResponse = response;
            if (response.contains("{\"xml:lang\":\"en\"")) {
                System.out.println(response);
                throw new Exception("Error Add Voucher: " + response);
            }
            return body.getIDReference();
        } catch (Exception e) {
            throw new Exception("Error Add Voucher: " + e.getMessage(), e);
        }
    }

    private int randomWithRange(int min, int max) {
        int range = (max - min) + 1;
        return (int) (Math.random() * range) + min;
    }

    @SuppressWarnings("static-access")
    public Calendar getCalendar(XMLGregorianCalendar xmlCalendar) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat(parametros.get("DEI_AMOUNT_DT_FORMAT_CALENDAR"));
        String fechaString = dateFormat.format(xmlCalendar.toGregorianCalendar().getInstance().getTime());
        Date fechaDate = dateFormat.parse(fechaString);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaDate);
        return calendar;
    }

    public XMLGregorianCalendar getGregoriam(Calendar calendar) throws DatatypeConfigurationException {
        DatatypeFactory dtf = DatatypeFactory.newInstance();
        XMLGregorianCalendar xgc = dtf.newXMLGregorianCalendar();
        xgc.setYear(calendar.get(Calendar.YEAR));
        xgc.setDay(calendar.get(Calendar.DAY_OF_MONTH));
        xgc.setMonth(calendar.get(Calendar.MONTH) + 1);
        return xgc;
    }

    public String formatAmount(Double monto) {
        return String.format(parametros.get("DEI_FORMAT_DOUBLE"), monto);
    }
    
    public String formatAmountFour(Double monto) {
        return String.format("%.4f", monto);
    }

    public Double formatAmountDouble(Double monto) {
        return Double.valueOf(String.format(parametros.get("DEI_FORMAT_DOUBLE"), monto));
    }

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

    public String getgTotal() {
        return gTotal;
    }

    public void setgTotal(String gTotal) {
        this.gTotal = gTotal;
    }

    
}
