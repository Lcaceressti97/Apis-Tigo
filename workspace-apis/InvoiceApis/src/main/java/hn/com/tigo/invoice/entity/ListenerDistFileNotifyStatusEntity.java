package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerDistFileNotifyStatusDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Antony
 */
public class ListenerDistFileNotifyStatusEntity extends EntityBase<ListenerDistFileNotifyStatusDTO> {

    // Attributes
    private String _coreSelect;
    private String _coreSelectCount;
    private String _coreUpdateByIdProccessFileAndNotifyStatus;
    private String _coreUpdateNotifyStatusByIdProcessFileAndPrimaryIdentity;
    private String _coreUpdateNotifyStatusBtIdProcessFileIn;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @param id_proccess_file
     * @throws PersistenceException
     */
    public ListenerDistFileNotifyStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,ID_PROCESS_FILE, NOTIFY_STATUS FROM LISTENER_DIST_FILE";
        _coreSelectCount = "SELECT ID,ID_PROCESS_FILE, NOTIFY_STATUS FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE = ? AND NOTIFY_STATUS = -1";
        _coreUpdateByIdProccessFileAndNotifyStatus = "UPDATE LISTENER_DIST_FILE SET NOTIFY_STATUS = 0 WHERE ID_PROCESS_FILE = ? AND NOTIFY_STATUS = -1";
        _coreUpdateNotifyStatusByIdProcessFileAndPrimaryIdentity = "UPDATE LISTENER_DIST_FILE SET NOTIFY_STATUS = 0 WHERE ID_PROCESS_FILE = ? AND PRIMARYIDENTITY =?";
        _coreUpdateNotifyStatusBtIdProcessFileIn = "UPDATE LISTENER_DIST_FILE SET NOTIFY_STATUS = 0 WHERE ID_PROCESS_FILE = <ID_PROCESS_FILE> AND PRIMARYIDENTITY IN(<NUMBERS_CLIENT>)";

    }

    @Override
    protected List<ListenerDistFileNotifyStatusDTO> fillList(ResultSet resultSet) throws PersistenceException {
        ListenerDistFileNotifyStatusDTO dto;

        ArrayList<ListenerDistFileNotifyStatusDTO> list = new ArrayList<ListenerDistFileNotifyStatusDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ListenerDistFileNotifyStatusDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
                dto.setIdProcessFile(resultSet.getLong("ID_PROCESS_FILE"));
                dto.setNotifyStatus(resultSet.getLong("NOTIFY_STATUS"));

                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }

    }

    /**
     * Verificamos si existe el id_process_file y si hay datos con notify_status
     * igual a -1
     *
     * @param id
     * @return
     * @throws PersistenceException
     */
    public final List<ListenerDistFileNotifyStatusDTO> selectCountNotifyStatus(final long id) throws PersistenceException {
        List<ListenerDistFileNotifyStatusDTO> tempDTO = executeSelectStatement(this._coreSelectCount, id);

        return tempDTO.isEmpty() ? null : tempDTO;
    }

    /**
     * This method update the NotifyStatus by IdProccessFile and NotifyStatus
     * equal -1
     *
     * @param id_proccess_file string
     * @return int
     * @throws PersistenceException
     */
    public final int updateNotifyStatus(final String id_proccess_file) throws PersistenceException {
        return executeUpdateStatement(this._coreUpdateByIdProccessFileAndNotifyStatus, Long.parseLong(id_proccess_file));
    }

    public final void updateStatus(final long id_proccess_file) throws PersistenceException {
        executeUpdateStatement(_coreUpdateByIdProccessFileAndNotifyStatus, id_proccess_file);
    }

    public final void updateNotifyStatusByIdProcessFileAndPrimaryIdentity(final long id_proccess_file, final String primaryIdentity) throws PersistenceException {
        executeUpdateStatement(_coreUpdateNotifyStatusByIdProcessFileAndPrimaryIdentity, id_proccess_file, primaryIdentity);
    }

    public final void updateNotifyStatusByIdProcessFileAndPrimaryIdentityIn(final String id_proccess_file, final String primaryIdentities) throws PersistenceException {
        String query2 = _coreUpdateNotifyStatusBtIdProcessFileIn;
        query2 = query2.replace("<ID_PROCESS_FILE>", id_proccess_file);
        query2 = query2.replace("<NUMBERS_CLIENT>", ("'" + primaryIdentities.replace(",", "','") + "'"));

        executeUpdateStatement(query2);
    }

}
