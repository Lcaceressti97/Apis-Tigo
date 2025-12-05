package hn.com.josm.entity;

import hn.com.josm.dto.GatewayLogDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the tables REGISTRO_ACUSES, MOTIVOS_ACUSE db INVOICE_CONFIG
 * Class AllStatsAcusesEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class GatewayLog2Entity extends EntityBase<GatewayLogDTO> {

    private final String _coreSelect;
    private final String _coreSelect2;    
    private final String _coreSelect3;

    public GatewayLog2Entity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "Select TRANSACTION_ID,ADDITIONAL_INFO from GATEWAY_LOG_DETAIL WHERE logdate = ? and product_id = ? and subscriber_id = ? and order_type = ?";
        
        _coreSelect2="Select TRANSACTION_ID,ADDITIONAL_INFO from GATEWAY_LOG_DETAIL WHERE logdate = ? AND TRANSACTION_ID='<r>'";
        _coreSelect3 = "Select TRANSACTION_ID,ADDITIONAL_INFO from GATEWAY_LOG_DETAIL WHERE logdate = ? and subscriber_id = 'k'";
        
    }

    @Override
    protected List<GatewayLogDTO> fillList(ResultSet rs) throws PersistenceException {
        GatewayLogDTO dto;
        ArrayList<GatewayLogDTO> lista = new ArrayList<>();
        dto = new GatewayLogDTO();
        try {
            while (rs.next()) {
                dto = new GatewayLogDTO();
                dto.setTransactionId(rs.getString("TRANSACTION_ID"));
                dto.setAdditionalInfo(rs.getString("ADDITIONAL_INFO"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<GatewayLogDTO> getAditional(final String logDate,final String productId,final long subsId,final String orderType) throws PersistenceException {
        return executeSelectStatement(_coreSelect,logDate,productId,subsId,orderType);
    }
    
    public final List<GatewayLogDTO> getAditional2(final String logDate,final String transId) throws PersistenceException {
        return executeSelectStatement(_coreSelect2.replace("<r>", transId),logDate);
    }
    
    public final List<GatewayLogDTO> getAditional3(final String logDate,final long subsId) throws PersistenceException {
        return executeSelectStatement(_coreSelect3.replace("k", String.valueOf(subsId)),logDate);
    }
}
