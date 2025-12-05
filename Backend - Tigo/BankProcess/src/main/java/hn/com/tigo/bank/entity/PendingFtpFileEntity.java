package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.PendingFtpFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PendingFtpFileEntity extends EntityBase<PendingFtpFileDTO> {
	private final String _coreInsert;
        private final String _coreSelect;

	public PendingFtpFileEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreInsert = "INSERT INTO PENDING_FTP_FILE (UUID,FILENAME,PATH) VALUES (?,?,?) ";
                _coreSelect = "SELECT CREATED,PATH,STATUS,UUID,CASE STATUS WHEN 1 THEN 'Procesado' ELSE 'Error' END STATUS_FILE FROM PENDING_FTP_FILE WHERE FILENAME=?";
	}

	@Override
	protected final ArrayList<PendingFtpFileDTO> fillList(ResultSet result) throws PersistenceException {
            PendingFtpFileDTO dto;
            ArrayList<PendingFtpFileDTO> lista = new ArrayList<PendingFtpFileDTO>();
            try {
		while(result.next()){
		dto = new PendingFtpFileDTO();
		dto.setCreated(result.getDate("CREATED"));
                dto.setStatusFile(result.getString("STATUS_FILE"));
                dto.setPath(result.getString("PATH"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setUuid(result.getString("UUID"));
		lista.add(dto);
                }
		return lista;
            } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL,e);
            }
	}
	
	public final void savePendingFilesProcess(final PendingFtpFileDTO dto) throws PersistenceException {
            executeInsertStatement(_coreInsert, dto.getUuid(), dto.getFileName(), dto.getPath());
	}
        
        public final List<PendingFtpFileDTO> SelectFileStatus(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelect, id);
    } 
}