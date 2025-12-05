package hn.com.tigo.ussd.api.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ussd.api.dto.ConfigAssesmentUssdDTO;

public class ConfigAssesmentUssdEntity extends EntityBase<ConfigAssesmentUssdDTO> {

    private String _coreSelect;
    private String _coreSelectById;
    private String _coreInsert;
    private String _coreUpdate;

    public ConfigAssesmentUssdEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM CONFIG_ASSESMENT_USSD";
        _coreSelectById = "SELECT * FROM CONFIG_ASSESMENT_USSD WHERE ID=?";
        _coreInsert = "INSERT INTO CONFIG_ASSESMENT_USSD (PRODUCTID,ENDPOINT,TYPE,METHOD,ORDER_TYPE,NAME,STATUS, REQUEST, RESPONSE,USER_NAME) VALUES (?,?,?,?,?,?,?,?,?,?) ";
        _coreUpdate = "UPDATE CONFIG_ASSESMENT_USSD SET PRODUCTID = ?, ENDPOINT = ?,  TYPE = ?, METHOD = ?, ORDER_TYPE = ?, NAME = ?, STATUS = ?, REQUEST = ?, RESPONSE = ?, USER_NAME = ? WHERE ID = ?";
    }

    @Override
    protected final ArrayList<ConfigAssesmentUssdDTO> fillList(ResultSet result) throws PersistenceException {
        ConfigAssesmentUssdDTO dto;
        ArrayList<ConfigAssesmentUssdDTO> lista = new ArrayList<ConfigAssesmentUssdDTO>();
        try {
            while (result.next()) {
                dto = new ConfigAssesmentUssdDTO();
                dto.setId(result.getLong("ID"));
                dto.setProductId(result.getInt("PRODUCTID"));
                dto.setEndpoint(result.getString("ENDPOINT"));
                dto.setTypeEjec(result.getString("TYPE"));
                dto.setMethod(result.getString("METHOD"));
                dto.setOrderType(result.getString("ORDER_TYPE"));
                dto.setName(result.getString("NAME"));
                dto.setRequest(result.getString("REQUEST"));
                dto.setResponse(result.getString("RESPONSE"));
                dto.setUserName(result.getString("USER_NAME"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*listAllParam method: Used for obtain all params from CONFIG_PARAMETERS table */
    public final List<ConfigAssesmentUssdDTO> listAllParam() throws PersistenceException {
        final List<ConfigAssesmentUssdDTO> list = executeSelectStatement(_coreSelect);
        return list;
    }

    public final List<ConfigAssesmentUssdDTO> getConfigAssesmentUssdById(final long id) throws PersistenceException {
        return executeSelectStatement(_coreSelectById, id);
    }

    /*saveDist method: Used to insert ConfigAssesmentUssdDTO to CONFIG_ASSESMENT_USSD table */
    public final void saveConfigAssesmentUssd(final ConfigAssesmentUssdDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getProductId(), dto.getEndpoint(), dto.getTypeEjec(), dto.getMethod(), dto.getOrderType(), dto.getName(), dto.getStatus(), dto.getRequest(), dto.getResponse(), dto.getUserName());
    }
    
      public final void updateConfigAssesmentUssd(final ConfigAssesmentUssdDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdate, dto.getProductId(), dto.getEndpoint(), dto.getTypeEjec(), dto.getMethod(), dto.getOrderType(), dto.getName(), dto.getStatus(), dto.getRequest(), dto.getResponse(), dto.getUserName(), dto.getId());
    }
}
