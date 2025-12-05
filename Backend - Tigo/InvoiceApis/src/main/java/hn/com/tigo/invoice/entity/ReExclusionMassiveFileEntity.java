package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ReExclusionMassiveFileDTO;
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
 * Class ReExclusionMassiveFileEntity. class that defines the queries of the
 * RE_EXCLUSION_MASS_FILE table
 *
 * @author Baas
 * @since 1/9/2023
 */
public class ReExclusionMassiveFileEntity extends EntityBase<ReExclusionMassiveFileDTO> {

    // Attributes
    private String _coreSelect;
    private String _coreSelectById;
    private String _coreSelectByFileName;
    private String _coreInsert;
    private String _coreSelectLikeFileName;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ReExclusionMassiveFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM (SELECT * FROM RE_EXCLUSION_MASS_FILE ORDER BY RE_EXCLUSION_MASS_FILE.PROCESS_DATE DESC) WHERE ROWNUM <= 100";
        _coreSelectById = "SELECT ID,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_EXCLUSION_MASS_FILE WHERE ID = ?";
        _coreSelectByFileName = "SELECT ID,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_EXCLUSION_MASS_FILE WHERE FILE_NAME = ?";
        _coreInsert = "INSERT INTO RE_EXCLUSION_MASS_FILE (PROCESS_USER, FILE_NAME,INVOICEBASE64) VALUES (?,?,?) ";
        _coreSelectLikeFileName = "SELECT ID,PROCESS_DATE,PROCESS_USER,FILE_NAME,INVOICEBASE64,STATUS FROM RE_EXCLUSION_MASS_FILE WHERE FILE_NAME LIKE '%s%%' ORDER BY FILE_NAME DESC";

    }

    @Override
    protected List<ReExclusionMassiveFileDTO> fillList(ResultSet resultSet) throws PersistenceException {

        ReExclusionMassiveFileDTO dto;

        ArrayList<ReExclusionMassiveFileDTO> list = new ArrayList<ReExclusionMassiveFileDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ReExclusionMassiveFileDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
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

    // Methods
    
    public final List<ReExclusionMassiveFileDTO> getAllLog() throws PersistenceException {

        return executeSelectStatement(_coreSelect);
    }

    public final List<ReExclusionMassiveFileDTO> getLikeFileName(final String fileName) throws PersistenceException {
        String query = String.format(_coreSelectLikeFileName, fileName);
        return executeSelectStatement(query);
    }

    public final ReExclusionMassiveFileDTO selectById(final long id) throws PersistenceException {
        List<ReExclusionMassiveFileDTO> tempDTO = executeSelectStatement(_coreSelectById, id);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final ReExclusionMassiveFileDTO selectByFileName(final String fileName) throws PersistenceException {
        List<ReExclusionMassiveFileDTO> tempDTO = executeSelectStatement(_coreSelectByFileName, fileName);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final void insertReExclusionMassiveFile(final String processUser, final String fileName, final String invoiceBase64) throws PersistenceException {
        executeInsertStatement(_coreInsert,  processUser, fileName, invoiceBase64);
    }

}
