package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.ExcludedListDto;

/**
 * Class ExcludedListEntity.
 * This class is linked to the ACCOUNT_BILL db INVOICE_CONFIG table
 * @author htc
 *
 */
public class ExcludedListEntity extends EntityBase<ExcludedListDto> {

    private final String _coreSelect;
    private final String _coreUpdate;

    public ExcludedListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT B.ACCTCLIENT, A.INTEGRATIONID , A.SELECTED, B.IDGC FROM ACCOUNT_BILL A , GROUP_ACCOUNT B, GROUPS C, CLIENT_BY_GROUP D WHERE A.ID = B.ACCTCLIENT AND b.groupclient = c.id AND D.IDGC = B.IDGC AND C.BILLINGACCOUNT = ?";
        _coreUpdate = "UPDATE ACCOUNT_BILL SET SELECTED = ? WHERE INTEGRATIONID = ?";
    }

    @Override
    protected final ArrayList<ExcludedListDto> fillList(ResultSet r) throws PersistenceException {
        ExcludedListDto dto;
        ArrayList<ExcludedListDto> lista = new ArrayList<ExcludedListDto>();
        try {
            while (r.next()) {
                dto = new ExcludedListDto();
                dto.setClient(r.getString("INTEGRATIONID"));
                dto.setSelected(r.getInt("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //getByBillingAccount Methods: Used to obtain one List of ExcludedListDto filter by billAccount from ACCOUNT_BILL table
    public final List<ExcludedListDto> getByBillingAccount(final String billingAccount) throws PersistenceException {
        List<ExcludedListDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list;
    }

    //updateSelected Methods: Used to update a ExcludedListDto selected on ACCOUNT_BILL table
    public final boolean updateSelected(final int selected,final String client) throws PersistenceException {
        if (executeUpdateStatement(_coreUpdate, selected,  client) != 1) {
            return false;
        } else {
            return true;
        }
    }

}
