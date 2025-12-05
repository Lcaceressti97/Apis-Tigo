package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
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
 * class that defines the queries of the RE_PROCESS_FILE_NOTIFY table
 * @author Baas
 * @since 16/8/2023
 */
public class ReProcessFileNotifyEntity extends EntityBase<ReProcessFileNotifyDTO> {

     // Attributes
    private String _coreSelect;
    private String _coreSelectById;
    private String _coreSelectByFileName;
    private String _coreInsert;
    private String _coreSelectLikeFileName;
    private String _coreUpdateStatusById;
    private String _coreUpdateStatusByIdIn;
    
         /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ReProcessFileNotifyEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,CYCLE,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM (SELECT * FROM RE_PROCESS_FILE_NOTIFY ORDER BY RE_PROCESS_FILE_NOTIFY.PROCESS_DATE DESC) WHERE ROWNUM <= 100";
        _coreSelectById = "SELECT ID,CYCLE,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_PROCESS_FILE_NOTIFY WHERE ID = ?";
        _coreSelectByFileName = "SELECT ID,CYCLE,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_PROCESS_FILE_NOTIFY WHERE FILE_NAME = ?";
        _coreInsert = "INSERT INTO RE_PROCESS_FILE_NOTIFY (CYCLE, PROCESS_USER, FILE_NAME,INVOICEBASE64) VALUES (?,?,?,?) ";
        _coreSelectLikeFileName = "SELECT ID,CYCLE,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_PROCESS_FILE_NOTIFY WHERE FILE_NAME LIKE '%s%%' ORDER BY FILE_NAME DESC";
        
        _coreUpdateStatusById="UPDATE RE_PROCESS_FILE_NOTIFY SET status=1 WHERE id=?";
        _coreUpdateStatusByIdIn="UPDATE RE_PROCESS_FILE_NOTIFY SET status=1 WHERE id=?";
    }
    
    
    @Override
    protected List<ReProcessFileNotifyDTO> fillList(ResultSet resultSet) throws PersistenceException {
        
        ReProcessFileNotifyDTO dto;
    
        ArrayList<ReProcessFileNotifyDTO> list = new ArrayList<ReProcessFileNotifyDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ReProcessFileNotifyDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
                dto.setCycle(resultSet.getString("CYCLE"));
                dto.setProcessDate(resultSet.getDate("PROCESS_DATE"));
                dto.setProcessUser(resultSet.getString("PROCESS_USER"));
                dto.setFileName(resultSet.getString("FILE_NAME"));
                dto.setInvoiceBase64(resultSet.getString("INVOICEBASE64"));
                dto.setStatus(resultSet.getInt("STATUS"));

                
                
                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }
    
    }
    
    public final List<ReProcessFileNotifyDTO> getAllLog() throws PersistenceException {
        
        return executeSelectStatement(_coreSelect);
    }
    
    public final List<ReProcessFileNotifyDTO> getLikeFileName(final String fileName) throws PersistenceException {
        String query = String.format(_coreSelectLikeFileName,fileName);
        return executeSelectStatement(query);
    }
    
    public final ReProcessFileNotifyDTO selectById(final long id) throws PersistenceException {
        List<ReProcessFileNotifyDTO> tempDTO = executeSelectStatement(_coreSelectById, id);
                
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ReProcessFileNotifyDTO selectByFileName(final String fileName) throws PersistenceException {
        List<ReProcessFileNotifyDTO> tempDTO = executeSelectStatement(_coreSelectByFileName, fileName);
                
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final void insertReProcessFileNotify(final String cycle, final String processUser, final String fileName,final String invoiceBase64) throws PersistenceException {
        executeInsertStatement(_coreInsert,cycle,processUser,fileName,invoiceBase64);
    }

    public final void updateStatusById(final long id) throws PersistenceException {
       
        executeUpdateStatement(_coreUpdateStatusById,id);
    }

    public final void updateStatusByIdIn(final String id) throws PersistenceException {
       
        executeUpdateStatement(_coreUpdateStatusByIdIn,id);
    }

    
}
