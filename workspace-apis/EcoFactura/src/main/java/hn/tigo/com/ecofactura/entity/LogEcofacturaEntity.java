package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.LogEcofacturaDto;
import hn.tigo.com.ecofactura.request.LogQuery;
import java.util.List;

/**
 * Class LogEcofacturaEntity.
 * This class is linked to the LOGS_ECOFACTURA db INVOICE_CONFIG table
 * @author htc
 *
 */
public class LogEcofacturaEntity extends EntityBase<LogEcofacturaDto> {

    private final String _coreSelect;
    private final String _coreInsert;
    private final String _coreInsert2;
    private final String _coreSelectUser;

    public LogEcofacturaEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM LOGS_ECOFACTURA where ACCOUNT = ? AND TYPE = ? AND USER_NEXUS = ? AND CREATE_DATE  BETWEEN TO_DATE(?, 'DD-MM-YYYY hh:MI') and TO_DATE(?, 'DD-MM-YYYY hh:MI')";
        _coreSelectUser = "SELECT * FROM LOGS_ECOFACTURA where ACCOUNT = ? AND TYPE = ?  AND CREATE_DATE  BETWEEN TO_DATE(?, 'DD-MM-YYYY hh:MI') and TO_DATE(?, 'DD-MM-YYYY hh:MI')";
        _coreInsert = "INSERT INTO LOGS_ECOFACTURA (ACCOUNT,NEW,OLD,USER_NEXUS ,TYPE) VALUES (?,?,?,?,?) ";
        _coreInsert2 = "Insert into LOGS_ECOFACTURA (TYPE,NEW,OLD,USER_NEXUS,ACCOUNT,ID_NOTIFY_SEND_ECOFCT,MESSAGE) values (?,?,?,?,?,?,?)";

    }

    @Override
    protected final ArrayList<LogEcofacturaDto> fillList(ResultSet r) throws PersistenceException {
        LogEcofacturaDto dto;
        ArrayList<LogEcofacturaDto> lista = new ArrayList<LogEcofacturaDto>();
        try {
            while (r.next()) {
                dto = new LogEcofacturaDto();
                dto.setAccount(r.getString("ACCOUNT"));
                dto.setType(r.getString("TYPE"));
                dto.setNEW(r.getString("NEW"));
                dto.setOld(r.getString("OLD"));
                dto.setUser(r.getString("USER_NEXUS"));
                dto.setDate(r.getString("CREATE_DATE"));
                dto.setIdNotifySendEcofct("ID_NOTIFY_SEND_ECOFCT");
                dto.setMessage(r.getString("MESSAGE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //GetLogByDateUser Methods: Used to obtain one List of LogEcofacturaDto finded by query from LOGS_ECOFACTURA table
    public final List<LogEcofacturaDto> GetLogByDateUser(final LogQuery data) throws PersistenceException {
        List<LogEcofacturaDto> list = executeSelectStatement(_coreSelect, data.getAccount(), data.getEvent(), data.getUser(), data.getInit(), data.getEnd());
        return list.isEmpty() ? null : list;
    }

    //GetLogByDate Methods: Used to obtain one List of LogEcofacturaDto finded by query from LOGS_ECOFACTURA table
    public final List<LogEcofacturaDto> GetLogByDate(final LogQuery data) throws PersistenceException {
        List<LogEcofacturaDto> list = executeSelectStatement(_coreSelectUser, data.getAccount(), data.getEvent(), data.getInit(), data.getEnd());
        return list.isEmpty() ? null : list;
    }

    //insertLog Methods: Used to insert one LogEcofacturaDto on LOGS_ECOFACTURA table
    public final void insertLog(final LogEcofacturaDto dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getAccount(), dto.getNEW(), dto.getOld(), dto.getUser(), dto.getType());
    }
    
    public void insertLogEcofactura(final LogEcofacturaDto dto) throws PersistenceException {
		 executeInsertStatement(_coreInsert2, dto.getType(), dto.getNEW(), dto.getOld(), dto.getUser(), dto.getAccount(), dto.getIdNotifySendEcofct(), dto.getMessage());
	}

}
