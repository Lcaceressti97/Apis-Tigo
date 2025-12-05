package hn.com.tigo.invoice.entity;
import hn.com.tigo.invoice.dto.CiclosInvoiceLogsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.util.List;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * this class is linked to the table LOG_INVOICE_PROCESS db INVOICE_CONFIG
 * Class CiclosInvoiceEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class CiclosInvoiceEntity extends EntityBase<CiclosInvoiceLogsDTO> {
    private final String _coreInsert;

    public static String decodeValue(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException(ex.getCause());
        }
    }
    
    public CiclosInvoiceEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO LOG_INVOICE_PROCESS(ID_INVOICE,CREATED,STATUS,MESSAGE) VALUES(?,SYSDATE,?,?)";
    }
    
    @Override
    protected List<CiclosInvoiceLogsDTO> fillList(ResultSet rs) throws PersistenceException {
        return null;
    }
    
    // insertLogCiclos method: it is used to insert the cycle record in the CyclesInvoiceLogsDTO List of the LOG_INVOICE_PROCESS table
    public final void insertLogCiclos(final CiclosInvoiceLogsDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getId_invoice(), dto.getStatus(), decodeValue(dto.getMessage()));
    }
}
