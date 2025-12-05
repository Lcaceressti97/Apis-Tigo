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

public class GatewayLogEntity extends EntityBase<GatewayLogDTO> {

    private final String _coreSelect1;
    private final String _coreSelect2;
    private final String _coreSelect3;

    public GatewayLogEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect1 = "Select * from GATEWAY_LOG l , GATEWAY_LOG_DETAIL t where t.transaction_id = l.transaction_id and l.logdate = t.logdate and  l.logdate = ? and t.product_id = ? and t.subscriber_id = ? and t.order_type = ? order by l.REQUEST_DATE_TIME DESC";
        _coreSelect2 = "Select * from GATEWAY_LOG l , GATEWAY_LOG_DETAIL t where t.transaction_id = l.transaction_id and  l.logdate = ? AND L.TRANSACTION_ID='<r>' order by l.REQUEST_DATE_TIME DESC";
        _coreSelect3 = "Select * from GATEWAY_LOG l , GATEWAY_LOG_DETAIL t where t.transaction_id = l.transaction_id and l.logdate = t.logdate and  l.logdate = ? and t.subscriber_id = 'k' order by l.REQUEST_DATE_TIME DESC";
    }

    @Override
    protected List<GatewayLogDTO> fillList(ResultSet rs) throws PersistenceException {
        GatewayLogDTO dto;
        ArrayList<GatewayLogDTO> lista = new ArrayList<GatewayLogDTO>();
        dto = new GatewayLogDTO();
        try {
            while (rs.next()) {
                dto = new GatewayLogDTO();
                dto.setRequestIp(rs.getString("REQUEST_IP"));
                dto.setChannel(rs.getString("CHANNEL"));
                dto.setExtTransactionId(rs.getString("EXT_TRANSACTION_ID"));
                dto.setComments(rs.getString("COMMENTS"));
                dto.setRequestDateTime(rs.getString("REQUEST_DATE_TIME"));
                dto.setResponseCode(rs.getString("RESPONSE_CODE"));
                dto.setResponseMessage(rs.getString("RESPONSE_MESSAGE"));
                dto.setResponseDateTime(rs.getString("RESPONSE_DATE_TIME"));
                dto.setAdditionalInfo(rs.getString("ADDITIONAL_INFO"));
                dto.setRequestUser(rs.getString("REQUEST_USER"));
                dto.setTransactionId(rs.getString("TRANSACTION_ID"));
                dto.setLogdate(rs.getString("LOGDATE"));
                dto.setHostIp(rs.getString("HOST_IP"));
                dto.setDetailId(rs.getString("DETAIL_ID"));
                //dto.setTransactionId1(rs.getString("TRANSACTION_ID_1"));
                dto.setSubscriberId(rs.getString("SUBSCRIBER_ID"));
                dto.setProductId(rs.getString("PRODUCT_ID"));
                dto.setQuantity(rs.getString("QUANTITY"));
                dto.setOrderType(rs.getString("ORDER_TYPE"));
                dto.setDetailRespCode(rs.getString("DETAIL_RESP_CODE"));
                dto.setDetailRespDesc(rs.getString("DETAIL_RESP_DESC"));
                //dto.setAdditionalInfo1(rs.getString("ADDITIONAL_INFO_1"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<GatewayLogDTO> getlogGateway1(final String logDate,final String productId,final long subsId,final String orderType) throws PersistenceException {
        return executeSelectStatement(_coreSelect1,logDate,productId,subsId,orderType);
    }
    
    public final List<GatewayLogDTO> getlogGateway2(final String logDate,final String transId) throws PersistenceException {
        return executeSelectStatement(_coreSelect2.replace("<r>", transId),logDate);
    }
    
    public final List<GatewayLogDTO> getlogGateway3(final String logDate,final long subsId) throws PersistenceException {
        return executeSelectStatement(_coreSelect3.replace("k", String.valueOf(subsId)),logDate);
    }

}
