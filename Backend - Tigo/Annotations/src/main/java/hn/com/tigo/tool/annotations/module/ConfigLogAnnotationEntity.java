package hn.com.tigo.tool.annotations.module;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * this class is linked to the table CONFIG_LOG_ANNOTATION db INVOICE_CONFIG
 * Class ParametersEntity.
 * 
 * @author HIGHTECH
 * @since 05/11/2021
 */
public class ConfigLogAnnotationEntity extends EntityBase<ConfigLogAnnotationDTO> {
	private String _coreSelect;

	public ConfigLogAnnotationEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CONFIG_LOG_ANNOTATION WHERE PROJECT=? AND METHOD LIKE '<R>'";
	}

	@Override
	protected final ArrayList<ConfigLogAnnotationDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigLogAnnotationDTO dto;
		ArrayList<ConfigLogAnnotationDTO> lista = new ArrayList<ConfigLogAnnotationDTO>();
		try {
			while(result.next()){
				dto = new ConfigLogAnnotationDTO();
				dto.setStatus(result.getString("STATUS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final ConfigLogAnnotationDTO getStatusMethod(final String project, final String method) throws PersistenceException {
            String sql = _coreSelect.replace("<R>", "%"+method+"%");
            List<ConfigLogAnnotationDTO> tempDTO= executeSelectStatement(sql, project);
            return tempDTO.isEmpty()?null:tempDTO.iterator().next();
        }

}