
package hn.com.tigo.debtcollection.utils;

import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.validation.ValidateGeneric;

public class ValidateParam {
    public ValidateParam(){}
    public void validateGetByNoInvoicePDF(final String id) throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }
    public void validateGetByNoInvoice(final String id) throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }
    public void validateQueryGeneralInvoice(final String integrationId,final String document,final String dateInit,final String dateEnd) throws GenericException{
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.NUMERIC, true);        
        ValidateGeneric.validateParameter("document", document, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }
    public void validateConfigAccount(final String msisdn) throws GenericException{
        ValidateGeneric.validateParameter("msisdn", msisdn, Constants.NUMERIC, true);        
    }
    public void validateGetByUUID(final String id) throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.ALFANUMERIC_EXTENDED, true);        
    }
    public void validateGetAcctCode(final String acctCode,final String dateInit,final String dateEnd) throws GenericException{
        ValidateGeneric.validateParameter("acctCode", acctCode, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true); 
    }
    public void validateGetInvoiceStatus(final String subscriber,final String current) throws GenericException{
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("current", current, Constants.NUMERIC, true);
    }
    public void validateGetBySubscriber(final String subscriber,final String current) throws GenericException{
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("current", current, Constants.NUMERIC, true);       
    }
    public void validateGetCustId(final String custId) throws GenericException{
        ValidateGeneric.validateParameter("custId", custId, Constants.NUMERIC, true);        
    }
    public void validateGetCustCode(final String custCode) throws GenericException{
        ValidateGeneric.validateParameter("custCode", custCode, Constants.ALFANUMERIC_EXTENDED, true);        
    }
    public void validateGetStatsByCycle(final String cycle) throws GenericException{
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);        
    }
    public void validateGetStatsByCycleFtp(final String cycle) throws GenericException{
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);        
    }
    public void validateGetpdfByUUID(final String uuid) throws GenericException{
        ValidateGeneric.validateParameter("uuid", uuid, Constants.ALFANUMERIC_EXTENDED, true);        
    }
    public void validateGetByUUID(final String subscriber,final String cycle) throws GenericException{
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);             
    }
    public void validateGetStatsAcusesByPerCycle(final String periodo,final String ciclo) throws GenericException{
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);             
    }
    public void validateGetStatsMensajerosByPerCycle(final String periodo,final String ciclo) throws GenericException{
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);             
    }
    public void validateGetAllAcuses(final String periodo,final String ciclo,final String tipo) throws GenericException{
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("tipo", tipo, Constants.ALFANUMERIC_EXTENDED, true);  
    }
    public void validateGetExisteCliente(final String periodo,final String ciclo,final String cliente,final String id) throws GenericException{
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC, true); 
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);  
    }
    public void validateGetListenerDistFile(final String query,final String ciclo,final String param) throws GenericException{
        ValidateGeneric.validateParameter("query", query, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("param", param, Constants.ALFANUMERIC_EXTENDED, true); 
    }
    public void validateAddNewCycle(final String path,final String cycle,final String company) throws GenericException{
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("company", company, Constants.NUMERIC, true);
    }
    public void validateInsertLogInvoiceProcess(final String idInvoice,final String status,final String message) throws GenericException{
        ValidateGeneric.validateParameter("idInvoice", idInvoice, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("status", status, Constants.NUMERIC, true); 
        ValidateGeneric.validateParameter("message", message, Constants.ALFANUMERIC_EXTENDED, true);
    }
    public void validateUpdateListProcessFile(final String id,final String status)throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("status", status, Constants.NUMERIC, true); 
    }
    public void validateAddAcuse(final String idPeriodo,final String idCiclo,final String cliente,final String idMotivo,final String idMensajero,final String observacion,final String fecha,final String entregado)throws GenericException{
        ValidateGeneric.validateParameter("idPeriodo", idPeriodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idCiclo", idCiclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("idMotivo", idMotivo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idMensajero", idMensajero, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("observacion", idCiclo, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("fecha", fecha, Constants.NUMERICO_DATE_EXTENDED, true);
        ValidateGeneric.validateParameter("entregado", entregado, Constants.NUMERIC, true);
    }
    public void validateUpdAcuse(final String id,final String idPeriodo,final String idCiclo,final String cliente,final String idMotivo,final String idMensajero,final String observacion,final String fecha,final String entregado)throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idPeriodo", idPeriodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idCiclo", idCiclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("idMotivo", idMotivo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idMensajero", idMensajero, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("observacion", idCiclo, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("fecha", fecha, Constants.NUMERICO_DATE_EXTENDED, true);
        ValidateGeneric.validateParameter("entregado", entregado, Constants.NUMERIC, true);
    }
    public void validateDeleteAcuse(final String id)throws GenericException{
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }
}
