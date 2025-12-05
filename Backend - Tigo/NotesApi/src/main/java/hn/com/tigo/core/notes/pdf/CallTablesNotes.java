package hn.com.tigo.core.notes.pdf;

/**
 * Class CallTablesNotes.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.layout.element.Table;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.notes.dto.NotasItemsModel;
import hn.com.tigo.notes.dto.NotasModel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;

public class CallTablesNotes {

    Cells cell = new Cells();
    DeviceRgb colorTigo = new DeviceRgb(28,77,172);
    String labelTypeNote = null;
    HashMap<String, String> params= new HashMap<>();
    
    public CallTablesNotes(final HashMap<String, String> params_) {
        this.params=params_;
    }
    
    
    public Table title(final NotasModel request) {
        boolean isNavega = ("NAVEGA S.A. de C.V.".equalsIgnoreCase(request.getCompany()));
        float[] pointColumnWidths = {450F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
        if(isNavega){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorderSize(this.params.get("CALLTABLESNOTES_NAME_COMPANY_NAVEGA")));
        }else{
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorderSize(this.params.get("CALLTABLESNOTES_NAME_COMPANY_TIGO")));
        }
        if(this.params.get("CALLTABLESNOTES_NC").equalsIgnoreCase(request.getTypeDocument())){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorderSize(this.params.get("CALLTABLESNOTES_LABEL_NC")));
            labelTypeNote=this.params.get("CALLTABLESNOTES_PRINT_NC");
        }else if(this.params.get("CALLTABLESNOTES_ND").equalsIgnoreCase(request.getTypeDocument())){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorderSize(this.params.get("CALLTABLESNOTES_LABEL_ND")));
            labelTypeNote=this.params.get("CALLTABLESNOTES_PRINT_ND");
        }
        bodyInformationInvoiceCallsDetail.setFontColor(Color.convertRgbToCmyk(colorTigo));
        bodyInformationInvoiceCallsDetail.setFontSize(50F);
        bodyInformationInvoiceCallsDetail.setWidth(250);
        bodyInformationInvoiceCallsDetail.setMarginLeft(250);
        
        bodyInformationInvoiceCallsDetail.setMarginTop(20);
        return bodyInformationInvoiceCallsDetail;
    }

    /**
    *Invoice information
    * 
    * @param request type NotasModel
    * @return bodyInformationInvoiceCallsDetail body Invoice information
    */
    public Table body(final NotasModel request) {
        boolean isNavega = ("NAVEGA S.A. de C.V.".equalsIgnoreCase(request.getCompany()));
        float[] pointColumnWidths = {120F, 90F, 150F, 75F, 175F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_NAME_OFICINA")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_NAME_COM")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        //NOMBRE COMERCIAL
        if(isNavega){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_NOMBRE_COMERCIAL_NAVEGA")));
        }else{
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_NOMBRE_COMERCIAL_TIGO")));
        }
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_CORRELATIVO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + request.getCorrelativeNote()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_ADDRESS")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_RTN")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        if(isNavega){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_RTN_NAVEGA")));
        }else{
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_RTN_TIGO")));
        }
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_CAI")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + request.getCai()));
        
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_ADDRESS2")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        //RAZON SOCIAL
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_RAZON_S")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        if(isNavega){
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_VALUE_RAZON_S_NAVEGA")));
        }else{
            bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_VALUE_RAZON_S_TIGO")));
        }        
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_FECHA_EMISION")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + df.format(Calendar.getInstance().getTime())));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_PAIS_CAPITAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_RANGO_INICIAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + request.getRangeInit()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_F_LIMITE")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + request.getDeadLine()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_TEL_TIGO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_RANGO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls("   " + request.getRangeEnd()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(".").setFontColor(Color.WHITE, 0));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(".").setFontColor(Color.WHITE, 0));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_LABEL_EMAIL_REP")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_LABEL_REP_LEGAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(".").setFontColor(Color.WHITE, 0));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(".").setFontColor(Color.WHITE, 0));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(".").setFontColor(Color.WHITE, 0));
        
        bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginTop(55);
        return bodyInformationInvoiceCallsDetail;
    }

    /**
    *Invoice Customer information
    * 
    * @param request type NotasModel
    * @return bodyInformationInvoiceCallsDetail Invoice body information customer
    */
    public Table bodyClient(final NotasModel request) {
        float[] pointColumnWidths = {100F, 150F, 75F, 175F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_NAME_CLIENT")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getName()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_EMAIL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getEmail()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_RAZON")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getBusinessName()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_ADR_CLIENT")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getAddress()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_TYPE_CLIENT")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getTypeClient()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_CORRELATIVO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getIdInvoice()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_RTN_CLIENTE/ID")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getCustcode()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_CAI")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getCaiClient()));

        SimpleDateFormat df= new SimpleDateFormat("dd/MM/yyyy");
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_NO_REF")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(df.format(request.getCreated())));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_F_EMISION")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(df.format(request.getCreated())));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_T_DOC")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(labelTypeNote));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_MOTIVO_EMIT")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getReason()));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));

        bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginTop(30);
        return bodyInformationInvoiceCallsDetail;
    }

    /**
     * This title the body invoice calls detail
     *
     * @param call
     * @return Table type Table itext
     */
    public Table bodyTitle(final NotasModel request) {
        float[] pointColumnWidths = {200F, 50F, 50F, 50F, 50F, 50F, 50F};
        Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);

        // title table
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_DESC_SERV")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_P_UNITARIO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_EXENTO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_ISV")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_DESC")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_S_TOTAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleInvoiceCallsDetail.addCell(cell.cellTitleCalls(this.params.get("CALLTABLESNOTES_LABEL_TOTAL_MIN")).setFontColor(Color.convertRgbToCmyk(colorTigo)));

        for (NotasItemsModel item : request.getItems()) {
            bodyTitleInvoiceCallsDetail.addCell(cell.cellCalls(item.getServicio()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getPrecio()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getExento()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getIsv()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getDescuento()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getSubTotal()));
            bodyTitleInvoiceCallsDetail.addCell(cell.cellGeneralEightRight(item.getTotal()));
        }
        
        bodyTitleInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyTitleInvoiceCallsDetail.setMarginTop(20);
        bodyTitleInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

        return bodyTitleInvoiceCallsDetail;
    }
    
    public Table bodyTotal(final NotasModel request) {
        float[] pointColumnWidths = {450F, 50F};
        Table bodyTitleTotal = new Table(pointColumnWidths);
        
        bodyTitleTotal.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_TOTAL_MAY")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleTotal.addCell(cell.cellGeneralEightLeft(this.params.get("TABLEDETAIL_LABEL_DOLAR")+" "+request.getgTotal()).setBold());
        
        bodyTitleTotal.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_TOTAL_LPS")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyTitleTotal.addCell(cell.cellGeneralEightLeft(this.params.get("TABLEDETAIL_LABEL_LPS")+" "+request.getTotalNoteLPS()).setBold());
        
        bodyTitleTotal.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_TOTAL_LETRAS") + request.getTotalLetters()).setFontColor(Color.convertRgbToCmyk(colorTigo)).setBold());
        bodyTitleTotal.addCell(cell.cellGeneralEightLeft(".").setFontColor(Color.WHITE, 0));
        
        bodyTitleTotal.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyTitleTotal.setMarginTop(10);
        bodyTitleTotal.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

        return bodyTitleTotal;
    }

    
    /**
     * This title the body invoice calls detail
     *
     * @param request type NotasModel
     * @return Table type Table itext
     */
    public Table bodyFinal(final NotasModel request) {
        float[] pointColumnWidths = {150F, 175F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_TEL_TIGO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_NOMBRE_COMPL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_ID")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(" "));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_SUCURSAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getBranchOffice()));

        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_ADDRESS_SUCURSAL")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(request.getAddressOffice()));

        bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginTop(20);
        return bodyInformationInvoiceCallsDetail;
    }
    
    public Table bodyFirma(final NotasModel request) {
        float[] pointColumnWidths = {150F, 175F, 100F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
        
        bodyInformationInvoiceCallsDetail.addCell(cell.cellFirmas("         "));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder("-"));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellFirmas("         "));
        
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_FIRMA")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(" "));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCalls(this.params.get("CALLTABLESNOTES_LABEL_APROBADO")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        
        bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
        bodyInformationInvoiceCallsDetail.setMarginTop(10);
        return bodyInformationInvoiceCallsDetail;
    }
    
    public Table bodyCopy(final NotasModel request) {
        float[] pointColumnWidths = {150F};
        Table bodyInformationInvoiceCallsDetail = new Table(pointColumnWidths);
        
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_LABEL_ORIGINAL_CLIENT")).setFontColor(Color.convertRgbToCmyk(colorTigo)));
        bodyInformationInvoiceCallsDetail.addCell(cell.cellCallsNoBorder(this.params.get("CALLTABLESNOTES_LABEL_COPIA_TRIBUTARIO")).setFontColor(Color.convertRgbToCmyk(colorTigo)).setBold());

        bodyInformationInvoiceCallsDetail.setFixedPosition(46, 10, 520);
        //bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
        //bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);
        //bodyInformationInvoiceCallsDetail.setMarginTop(150);
        return bodyInformationInvoiceCallsDetail;
    }
}
