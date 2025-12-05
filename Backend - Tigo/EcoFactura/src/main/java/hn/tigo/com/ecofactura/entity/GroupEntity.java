package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.GroupDto;

/**
 * Class GroupEntity.
 * This class is linked to the GROUPS db INVOICE_CONFIG table
 * @author htc
 *
 */
public class GroupEntity extends EntityBase<GroupDto> {

    private final String _coreSelect;
    private final String _coreSelectByCug;

    public GroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM GROUPS where SERVICEACCOUNT = ?";
        _coreSelectByCug = "SELECT * FROM GROUPS where GRUPO_CUG = ?";

    }

    @Override
    protected final ArrayList<GroupDto> fillList(ResultSet r) throws PersistenceException {
        GroupDto dto;
        ArrayList<GroupDto> lista = new ArrayList<GroupDto>();
        try {
            while (r.next()) {
                dto = new GroupDto();
                dto.setBillingaccount(r.getString("BILLINGACCOUNT"));
                dto.setIdcustomer(r.getString("idcustomer"));
                dto.setServiceAccount(r.getString("serviceaccount"));
                dto.setStatus(r.getString("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //getGroupsByService Methods: Used to obtain one List of GroupDto filter by billAccount from GROUPS table
    public final GroupDto getGroupsByService(final String billingAccount) throws PersistenceException {
        List<GroupDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list.get(0);
    }
    
    //getGroupsByGrupoCug Methods: Used to obtain one GroupDto filter by group cug from GROUPS table
    public final GroupDto getGroupsByGrupoCug(final String grupoCug) throws PersistenceException {
        List<GroupDto> list = executeSelectStatement(_coreSelectByCug, grupoCug);
        return list.isEmpty() ? null : list.get(0);
    }

}
