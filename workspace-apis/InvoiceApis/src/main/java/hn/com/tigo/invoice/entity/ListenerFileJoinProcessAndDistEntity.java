package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerFileJoinProcessAndDistDTO;
import hn.com.tigo.invoice.dto.ListenerProcessFileStatusDTO;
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
public class ListenerFileJoinProcessAndDistEntity extends EntityBase<ListenerFileJoinProcessAndDistDTO> {

    // Attributes
    private String _coreSelectByCycleAndPrimaryIdentity;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ListenerFileJoinProcessAndDistEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelectByCycleAndPrimaryIdentity = "SELECT LISTENER_DIST_FILE.ID_PROCESS_FILE AS ID_PROCESS_FILE, LISTENER_DIST_FILE.PRIMARYIDENTITY AS PRIMARYIDENTITY , LISTENER_DIST_FILE.NOTIFY_STATUS AS NOTIFY_STATUS, LISTENER_PROCESS_FILE.CYCLE AS CYCLE FROM LISTENER_DIST_FILE INNER JOIN LISTENER_PROCESS_FILE ON LISTENER_DIST_FILE.ID_PROCESS_FILE = LISTENER_PROCESS_FILE.ID  WHERE LISTENER_PROCESS_FILE.CYCLE=? AND PRIMARYIDENTITY = ?";

    }

    @Override
    protected List<ListenerFileJoinProcessAndDistDTO> fillList(ResultSet resultSet) throws PersistenceException {

        ListenerFileJoinProcessAndDistDTO dto;

        ArrayList<ListenerFileJoinProcessAndDistDTO> list = new ArrayList<ListenerFileJoinProcessAndDistDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ListenerFileJoinProcessAndDistDTO();

                // Seteamos el dto
                dto.setIdProcessFile(resultSet.getLong("ID_PROCESS_FILE"));
                dto.setPrimaryIdentity(resultSet.getString("PRIMARYIDENTITY"));
                dto.setNotifyStatus(resultSet.getLong("NOTIFY_STATUS"));
                dto.setCycle(resultSet.getString("CYCLE"));

                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }

    }

    public final ListenerFileJoinProcessAndDistDTO selectByCycleAndPrimaryIdentity(final String cycle, final String primaryIdentity) throws PersistenceException {
        List<ListenerFileJoinProcessAndDistDTO> tempDTO = executeSelectStatement(_coreSelectByCycleAndPrimaryIdentity, cycle, primaryIdentity);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
