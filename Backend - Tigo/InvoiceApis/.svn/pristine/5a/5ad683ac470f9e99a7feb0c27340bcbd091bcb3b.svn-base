package hn.com.tigo.invoice.entity;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.invoice.dto.InvoiceList;
import hn.com.tigo.invoice.dto.LogAnnotationDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * this class is linked to the table LOG_AUTOCONSUMO db INVOICE_CONFIG
 * Class LogAutoconsumoEntity.
 * 
 */
public class LogAnnotationEntity extends EntityBase<LogAnnotationDTO> {
    private final String _coreSelectLogAnnotation;
    private final String _coreSelectLogAnnotationData;
    
    public LogAnnotationEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectLogAnnotation = "SELECT ID_APP,START_DATE,END_DATE,API_METHOD,HTTP_RESPONSE_CODE FROM LOG_ANNOTATION WHERE API_METHOD LIKE ? AND TO_DATE(START_DATE,'yyyy-MM-dd hh24:mi:ss') BETWEEN ? AND ? AND ROWNUM <= 50 ORDER BY TO_DATE(START_DATE,'yyyy-MM-dd hh24:mi:ss') ASC ";
        _coreSelectLogAnnotationData = "SELECT * FROM LOG_ANNOTATION WHERE ID_APP = ?";
    }

    @Override
    protected final ArrayList<LogAnnotationDTO> fillList(ResultSet result) throws PersistenceException {
        LogAnnotationDTO dto;
        ArrayList<LogAnnotationDTO> lista = new ArrayList<LogAnnotationDTO>();
        final SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.LOG_DATE_FORMAT);
        try {
            while (result.next()) {
                dto = new LogAnnotationDTO();
                dto.setIdApp(result.getLong("ID_APP"));             
                dto.setFechaInicio(df.parse(result.getString("START_DATE")));
                dto.setFechaFin(df.parse(result.getString("END_DATE")));
                dto.setApiMethod(result.getString("API_METHOD"));
                dto.setStatusCode(result.getString("HTTP_RESPONSE_CODE"));
                if(hasColumn(result,"REQUEST"))
                    dto.setRequest(result.getClob("REQUEST"));
                if(hasColumn(result,"RESPONSE"))
                    dto.setResponse(result.getClob("RESPONSE"));

                lista.add(dto);
            }
            return lista;
        } catch (SQLException | ParseException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public static boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData rsmd = rs.getMetaData();
        int columns = rsmd.getColumnCount();
        for (int x = 1; x <= columns; x++) {
            if (columnName.equals(rsmd.getColumnName(x))) {
                return true;
            }
        }
        return false;
    }
    
    public final List<LogAnnotationDTO> getLogAnnotationByDate(final String api, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectLogAnnotation, '/'+api+'%',dateInit,dateEnd);
    }
        
    public final LogAnnotationDTO getLogAnnotationByIdApp(final String idApp) throws PersistenceException {        
        List<LogAnnotationDTO> list = executeSelectStatement(_coreSelectLogAnnotationData, idApp);
        if(list.size() > 0) return list.get(0);
        else return null;
        
    }
}
