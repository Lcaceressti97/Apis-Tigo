package hn.com.tigo.invoice.utils;

/**
 * this class validate the input parameters in the api. Class ValidateParam.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
import java.io.UnsupportedEncodingException;
import static java.lang.Integer.parseInt;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import tigo.com.invoice.utils.Constants;
import tigo.com.invoice.utils.ErrorCode;
import tigo.com.invoice.utils.GenericException;
import tigo.com.invoice.validation.ValidateGeneric;

public class ValidateParam {

    public ValidateParam() {
    }

    public static String decodeValue(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException(ex.getCause());
        }
    }

    public void validateGetByNoInvoicePDF(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateGetByNoInvoice(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateQueryGeneralInvoice(final String integrationId, final String document, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("document", document, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateConfigAccount(final String msisdn) throws GenericException {
        ValidateGeneric.validateParameter("msisdn", msisdn, Constants.NUMERIC, true);
    }

    public void validateGetByUUID(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateUpdatePreInvoicePDF(final String idProcess, final String processUpdate) throws GenericException {
        ValidateGeneric.validateParameter("idProcess", idProcess, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("processUpdate", processUpdate, Constants.NUMERIC, true);
    }

    public void validateGetAcctCode(final String acctCode, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("acctCode", acctCode, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateGetIntegrationId(final String type, final String integrationId, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.ALFANUMERIC, true);
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateGetInvoiceStatus(final String subscriber, final String current) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("current", current, Constants.NUMERIC, true);
    }

    public void validateGetBySubscriber(final String subscriber, final String current) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("current", current, Constants.NUMERIC, true);
    }

    public void validateGetCustId(final String custId) throws GenericException {
        ValidateGeneric.validateParameter("custId", custId, Constants.NUMERIC, true);
    }

    public void validateGetCustCode(final String custCode, final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("custCode", custCode, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    /*  
    public void validateGetCustCode(final String custCode) throws GenericException {
        ValidateGeneric.validateParameter("custCode", custCode, Constants.ALFANUMERIC_EXTENDED, true);
    }
     */
    public void validateGetAcctCode(final String acctCode) throws GenericException {
        ValidateGeneric.validateParameter("acctCode", acctCode, Constants.NUMERIC, true);
    }

    public void validateGetStatsByCycle(final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateGetStatsPrintByCycle(final String cycle, final String type) throws GenericException {
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("type", type, Constants.NUMERIC, true);
    }

    public void validateGetStatsByCycleFtp(final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateGetpdfByUUID(final String uuid) throws GenericException {
        ValidateGeneric.validateParameter("uuid", uuid, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateGetNotesByRan(final String integrationId, final String typeDocument, final String fechaInt, final String fechaEnd) throws GenericException {
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("typeDocument", typeDocument, Constants.ALFANUMERIC, true);
        ValidateGeneric.validateParameter("fechaInt", fechaInt, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("fechaEnd", fechaEnd, Constants.NUMERIC, true);
    }

    public void validateCreateNotes(final String name, final String businessName, final String typeClient, final String custcode, final String address, final String email, final String idInvoice, final String dateTime, final String typeDocument, final String reason, final String integrationId, final String charge, final String totalNoteLPS, final String totalLetters, final String branchOffice, final String addressOffice) throws GenericException {
        ValidateGeneric.validateParameter("name", name, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("businessName", businessName, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("typeClient", typeClient, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("custcode", custcode, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("address", address, Constants.ALFANUMERIC_EXTENDED, true);
        //ValidateGeneric.validateParameter("email", email, Constants.EMAIL, true);  
        ValidateGeneric.validateParameter("idInvoice", idInvoice, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("dateTime", dateTime, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("typeDocument", typeDocument, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("reason", reason, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("charge", charge, Constants.DECIMAL, true);
        ValidateGeneric.validateParameter("totalNoteLPS", totalNoteLPS, Constants.DECIMAL, true);
        ValidateGeneric.validateParameter("totalLetters", totalLetters, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("branchOffice", branchOffice, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("addressOffice", addressOffice, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateGetCustCodeAndBillCycle(final String custCode, final String billCycle) throws GenericException {
        ValidateGeneric.validateParameter("custCode", custCode, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("billCycle", billCycle, Constants.NUMERIC, true);
    }

    public void validateGetCustIdAndBillCycle(final String custId, final String billCycle) throws GenericException {
        ValidateGeneric.validateParameter("custId", custId, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("billCycle", billCycle, Constants.NUMERIC, true);
    }

    public void validateGetByUUID(final String subscriber, final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateGetInvoicePDF(final String subscriber, final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
        if (cycle.length() == 6) {
            int mes = parseInt(cycle.substring(4));
            if (mes < 0 || mes > 12) {
                throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                        String.format(Constants.MSG_INVALID_PARAMETER, cycle),
                        String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
            }
        } else {
            throw new GenericException(ErrorCode.PARAMETERS_ERROR,
                    String.format(Constants.MSG_INVALID_PARAMETER, cycle),
                    String.valueOf(ErrorCode.PARAMETERS_ERROR.getError()), null);
        }
    }

    public void validateGetStatsAcusesByPerCycle(final String periodo, final String ciclo) throws GenericException {
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
    }

    public void validateGetStatsMensajerosByPerCycle(final String periodo, final String ciclo) throws GenericException {
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
    }

    public void validateGetAllAcuses(final String periodo, final String ciclo, final String tipo) throws GenericException {
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("tipo", tipo, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateGetExisteCliente(final String periodo, final String ciclo, final String cliente, final String id) throws GenericException {
        ValidateGeneric.validateParameter("periodo", periodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC, true);
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }

    public void validateGetListenerDistFile(final String query, final String ciclo, final String param) throws GenericException {
        ValidateGeneric.validateParameter("query", query, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("ciclo", ciclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("param", param, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateAddNewCycle(final String path, final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateInsertLogInvoiceProcess(final String idInvoice, final String status) throws GenericException {
        ValidateGeneric.validateParameter("idInvoice", idInvoice, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("status", status, Constants.NUMERIC, true);
    }

    public void validateUpdateListProcessFile(final String id, final String status) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("status", status, Constants.NUMERIC, true);
    }

    public void validateListProcessFileAutomatic(final String path, final String cycle, final String nameFile) throws GenericException {
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("nameFile", nameFile, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateAddAcuse(final String idPeriodo, final String idCiclo, final String cliente, final String idMotivo, final String idMensajero, final String observacion, final String entregado) throws GenericException {
        ValidateGeneric.validateParameter("idPeriodo", idPeriodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idCiclo", idCiclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("idMotivo", idMotivo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idMensajero", idMensajero, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("entregado", entregado, Constants.NUMERIC, true);
    }

    public void validateUpdAcuse(final String id, final String idPeriodo, final String idCiclo, final String cliente, final String idMotivo, final String idMensajero, final String observacion, final String entregado) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idPeriodo", idPeriodo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idCiclo", idCiclo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("cliente", cliente, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("idMotivo", idMotivo, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("idMensajero", idMensajero, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("entregado", entregado, Constants.NUMERIC, true);
    }

    public void validateDeleteAcuse(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }

    public void validateSftpParams(final String param, final String path) throws GenericException {
        ValidateGeneric.validateParameter("param", param, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateUrlFileXml(final String path) throws GenericException {
        ValidateGeneric.validateParameter("path", path, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateIdProcessFile(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }

    public void validateStatus(final String status) throws GenericException {
        ValidateGeneric.validateParameter("status", status, Constants.NUMERIC, true);
    }

    public void validateIdProcessFileNotEmpty(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }

    public void validateIdProcessFileFromReProcessNotifyDetail(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.NUMERIC, true);
    }

    public void validateIdForInvoiceProcessPrint(final String id) throws GenericException {
        ValidateGeneric.validateParameter("id", id, Constants.ALFANUMERIC, true);
    }

    public void validateSubcriberFromReProcessNotifyDetail(final String subscriber) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
    }

    public void validateCycleFromReProcessNotifyDetail(final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateCycle(final String cycle) throws GenericException {
        ValidateGeneric.validateParameter("cycle", cycle, Constants.NUMERIC, true);
    }

    public void validateProcessUser(final String processUser) throws GenericException {
        ValidateGeneric.validateParameter("processUser", processUser, Constants.EMPTY, true);
    }

    public void validateFileName(final String fileName) throws GenericException {
        ValidateGeneric.validateParameter("fileName", fileName, Constants.EMPTY, true);
    }

    public void validateGetListenerDistFilePrefactura(final String query, final String param) throws GenericException {
        ValidateGeneric.validateParameter("query", query, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("param", param, Constants.ALFANUMERIC_EXTENDED, true);
    }

    public void validateGetIntegrationId(final String integrationId, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateGetIntegrationId2(final String type, final String integrationId, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("type", type, Constants.ALFANUMERIC_EXTENDED, true);
        ValidateGeneric.validateParameter("integrationId", integrationId, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateExistListenerDistFile(final String subscriber) throws GenericException {
        ValidateGeneric.validateParameter("subscriber", subscriber, Constants.NUMERIC, true);
    }

    public void validateIdProcessCycle(final int typeProcess, final int id) throws GenericException {
        ValidateGeneric.validateParameter("id", id + "", Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("typeProcess", typeProcess + "", Constants.NUMERIC, true);
    }

    public void validateGetLogAnnotation(final String api, final String dateInit, final String dateEnd) throws GenericException {
        ValidateGeneric.validateParameter("api", api, Constants.ALFANUMERIC, true);
        ValidateGeneric.validateParameter("dateInit", dateInit, Constants.NUMERIC, true);
        ValidateGeneric.validateParameter("dateEnd", dateEnd, Constants.NUMERIC, true);
    }

    public void validateGetLogAnnotationData(final String idapp, final String type) throws GenericException {
        ValidateGeneric.validateParameter("idapp", idapp, Constants.ALFANUMERIC, true);
        ValidateGeneric.validateParameter("type", type, Constants.ALFANUMERIC, true);
    }
}
