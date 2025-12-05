package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifySinInvoiceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class ReProcessFileNotifyEntity.
 * class that defines the queries of the RE_PROCESS_FILE_NOTIFY table sin InvoiceBase64
 * @author Baas
 * @since 16/8/2023
 */
public class ReProcessFileNotifySinInvoiceEntity extends EntityBase<ReProcessFileNotifySinInvoiceDTO>{
         // Attributes
    private String _coreSelect;
    
             /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ReProcessFileNotifySinInvoiceEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,CYCLE,PROCESS_DATE,PROCESS_USER,FILE_NAME,STATUS FROM (SELECT * FROM RE_PROCESS_FILE_NOTIFY ORDER BY RE_PROCESS_FILE_NOTIFY.PROCESS_DATE DESC) WHERE ROWNUM <= 100";

    }
    
      @Override
    protected List<ReProcessFileNotifySinInvoiceDTO> fillList(ResultSet resultSet) throws PersistenceException {
        
        ReProcessFileNotifySinInvoiceDTO dto;
    
        ArrayList<ReProcessFileNotifySinInvoiceDTO> list = new ArrayList<ReProcessFileNotifySinInvoiceDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ReProcessFileNotifySinInvoiceDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
                dto.setCycle(resultSet.getString("CYCLE"));
                dto.setProcessDate(resultSet.getDate("PROCESS_DATE"));
                dto.setProcessUser(resultSet.getString("PROCESS_USER"));
                dto.setFileName(resultSet.getString("FILE_NAME"));
                dto.setStatus(resultSet.getInt("STATUS"));

                
                
                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }
    
    }
    
    public final List<ReProcessFileNotifySinInvoiceDTO> getAllLog() throws PersistenceException {
        
        return executeSelectStatement(_coreSelect);
    }
}
