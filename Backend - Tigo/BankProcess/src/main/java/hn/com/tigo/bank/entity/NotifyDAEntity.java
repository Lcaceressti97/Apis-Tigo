package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.NotifyDADTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NotifyDAEntity extends EntityBase<NotifyDADTO> {

    private final String _coreInsert;

    public NotifyDAEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO NOTIFY_DA (id,status,bank_file_id,type_notify,path) VALUES (?,?,?,?,?) ";
    }

    @Override
    protected final ArrayList<NotifyDADTO> fillList(ResultSet result) throws PersistenceException {
        NotifyDADTO dto;
        ArrayList<NotifyDADTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new NotifyDADTO();
                dto.setId(result.getString("id"));
                dto.setCreated(result.getDate("created"));
                dto.setStatus(result.getInt("status"));
                dto.setBankFileId(result.getString("bank_file_id"));
                dto.setTypeNotify(result.getString("type_notify"));
                dto.setPath(result.getString("path"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final void insertNotifyDA(final NotifyDADTO data) throws PersistenceException {
        executeInsertStatement(_coreInsert, data.getId(),data.getStatus(),data.getBankFileId(),data.getTypeNotify(),data.getPath());
    }
}
