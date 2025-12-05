package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ReProcessNotifyDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class ReProcessNotifyDetailEntity. class that defines the queries of the
 * RE_PROCESS_FILE_NOTIFY table
 *
 * @author Baas
 * @since 16/8/2023
 */
public class ReProcessNotifyDetailEntity extends EntityBase<ReProcessNotifyDetailDTO> {

    // Attributes
    private String _coreSelect;
    private String _coreSelectById;
    private String _coreInsert;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ReProcessNotifyDetailEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,ID_RE_PROCESS_FILE_NOTIFY,CYCLE,SUBSCRIBER,DESCRIPTION_VALIDATION,NOTIFY_STATUS FROM (SELECT * FROM RE_PROCESS_NOTIFY_DETAIL ORDER BY RE_PROCESS_NOTIFY_DETAIL.CYCLE DESC) WHERE ROWNUM <= 100";
        _coreSelectById = "SELECT ID,ID_RE_PROCESS_FILE_NOTIFY,CYCLE,SUBSCRIBER,DESCRIPTION_VALIDATION,NOTIFY_STATUS,BILLMEDIUM FROM RE_PROCESS_NOTIFY_DETAIL WHERE ID_RE_PROCESS_FILE_NOTIFY = ?";
        _coreInsert = "INSERT INTO RE_PROCESS_NOTIFY_DETAIL (ID_RE_PROCESS_FILE_NOTIFY,CYCLE,SUBSCRIBER,DESCRIPTION_VALIDATION,NOTIFY_STATUS,BILLMEDIUM) VALUES (?,?,?,?,?,?)";
    }

    @Override
    protected List<ReProcessNotifyDetailDTO> fillList(ResultSet resultSet) throws PersistenceException {
        ReProcessNotifyDetailDTO dto;

        ArrayList<ReProcessNotifyDetailDTO> list = new ArrayList<ReProcessNotifyDetailDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ReProcessNotifyDetailDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
                dto.setIdReProcessFileNotify(resultSet.getLong("ID_RE_PROCESS_FILE_NOTIFY"));
                dto.setCycle(resultSet.getString("CYCLE"));
                dto.setSubscriber(resultSet.getString("SUBSCRIBER"));
                dto.setDescriptionValidation(resultSet.getString("DESCRIPTION_VALIDATION"));
                dto.setNotifyStatus(resultSet.getLong("NOTIFY_STATUS"));
                dto.setBillmedium(resultSet.getString("BILLMEDIUM"));

                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }
    }

    public final List<ReProcessNotifyDetailDTO> selectById(final long id) throws PersistenceException {
        List<ReProcessNotifyDetailDTO> tempDTO = executeSelectStatement(_coreSelectById, id);

        return tempDTO.isEmpty() ? null : tempDTO;
    }

    public final void insertListReProcessNotifyDetail(final long idProcessFileNotify, final String cycle, final String subscriber, final String bodyValidation,final long status, final String billMedium) throws PersistenceException {
        executeInsertStatement(_coreInsert, idProcessFileNotify, cycle, subscriber, bodyValidation,status,billMedium);
    }

}
