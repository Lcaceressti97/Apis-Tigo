package hn.com.tigo.invoice.entity;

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
public class ListenerProcessFileStatusEntity extends EntityBase<ListenerProcessFileStatusDTO> {

    // Attributes
    private String _coreSelect;
    private String _coreUpdateStatusByIdProccessFile;
    private String _coreSelectById;
    private String _coreSelectByCycle;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public ListenerProcessFileStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT ID,STATUS, CYCLE,AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE";
        _coreSelectById = "SELECT ID,STATUS,CYCLE,AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE WHERE ID=?";
        _coreSelectByCycle = "SELECT ID,STATUS,CYCLE,AUTOMATIC_PROCESS FROM LISTENER_PROCESS_FILE WHERE STATUS=8 AND AUTOMATIC_PROCESS=0 AND CYCLE=?";

        _coreUpdateStatusByIdProccessFile = "UPDATE LISTENER_PROCESS_FILE SET status = ? WHERE id = ?";

    }

    @Override
    protected List<ListenerProcessFileStatusDTO> fillList(ResultSet resultSet) throws PersistenceException {

        ListenerProcessFileStatusDTO dto;

        ArrayList<ListenerProcessFileStatusDTO> list = new ArrayList<ListenerProcessFileStatusDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new ListenerProcessFileStatusDTO();

                // Seteamos el dto
                dto.setId(resultSet.getLong("ID"));
                dto.setStatus(resultSet.getLong("STATUS"));
                dto.setCycle(resultSet.getString("CYCLE"));
                dto.setAutomaticProcess(resultSet.getLong("AUTOMATIC_PROCESS"));
                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }
    }

    public final ListenerProcessFileStatusDTO selectById(final long id) throws PersistenceException {
        List<ListenerProcessFileStatusDTO> tempDTO = executeSelectStatement(_coreSelectById, id);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final ListenerProcessFileStatusDTO selectByCycle(final String cycle) throws PersistenceException {
        List<ListenerProcessFileStatusDTO> tempDTO = executeSelectStatement(_coreSelectById, cycle);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<ListenerProcessFileStatusDTO> selectByCycleAndEqualEight(final String cycle) throws PersistenceException {
        List<ListenerProcessFileStatusDTO> tempDTO = executeSelectStatement(_coreSelectByCycle, cycle);

        return tempDTO.isEmpty() ? null : tempDTO;
    }

    public final void updateStatus(final ListenerProcessFileStatusDTO listenerDTO) throws PersistenceException {

        executeUpdateStatement(_coreUpdateStatusByIdProccessFile, 7L, listenerDTO.getId());

    }

}
