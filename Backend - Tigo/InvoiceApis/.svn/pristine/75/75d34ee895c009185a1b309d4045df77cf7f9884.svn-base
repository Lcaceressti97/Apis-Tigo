package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.FilesCyclesTempDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables FILES_CYCLES_TEMP db INVOICE_CONFIG
 * Class FilesCyclesTempEntity
 * @author htc
 */
public class FilesCyclesTempEntity extends EntityBase<FilesCyclesTempDTO>{
    private final String _coreSelect;
    private final String _coreInsert;

    public FilesCyclesTempEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM FILES_CYCLES_TEMP";
        _coreInsert = "INSERT INTO FILES_CYCLES_TEMP(PATH,CYCLE,THREAD) VALUES(?,?,?)";
    }

    @Override
    protected List<FilesCyclesTempDTO> fillList(ResultSet rs) throws PersistenceException {
        FilesCyclesTempDTO dto;
        ArrayList<FilesCyclesTempDTO> lista = new ArrayList<FilesCyclesTempDTO>();
        dto = new FilesCyclesTempDTO();
        try {
            while (rs.next()) {
                dto = new FilesCyclesTempDTO();
                dto.setPath(rs.getString("PATH"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setThread(rs.getString("THREAD"));
                dto.setCreated(rs.getDate("CREATED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    /* insertCyclesTemp method: it is used to insert cycles temporary, from the List FilesCyclesTempDTO 
    of the FILES_CYCLES_TEMP table */
    public final List<FilesCyclesTempDTO> insertCyclesTemp(final String path,final String cycle,final String thread) throws PersistenceException {
        return executeSelectStatement(_coreInsert,path,cycle,thread);
    }
}
