package hn.tigo.com.group.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.GroupDto;
import tigo.com.hn.gruopsinvoice.model.RequestCreateGroup;

 /**
 * this class is linked to the table GRUPO_CUG db INVOICE_CONFIG
 * Class GroupEntity. 
 * @author htc
 */
public class GroupEntity extends EntityBase<GroupDto> {
    
    private final String _coreUpdateGroup;
    private final String _coreDisabledGroup;
    private final String _coreSelect;
    private final String _coreInsert;

    public GroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreDisabledGroup = "UPDATE GROUPS SET STATUS=0 WHERE id=?";
        _coreUpdateGroup = "UPDATE GROUPS SET GRUPO_CUG=?, GRUPO_NAME=?, IDASSET=?, IDCUSTOMER=?, SERVICEACCOUNT=?, IDSERVICEACCOUNT=?, BILLINGACCOUNT=?, IDBILLINGACCOUNT=?, CIRCLECATEGORY=?, STATUS=? WHERE id=?";
        _coreSelect = "SELECT * FROM GROUPS Where GRUPO_CUG = ?";
        _coreInsert = "INSERT INTO GROUPS ( BILLINGACCOUNT, CIRCLECATEGORY, GRUPO_CUG, GRUPO_NAME, IDASSET,"
                + "IDBILLINGACCOUNT, IDCUSTOMER, IDSERVICEACCOUNT, SERVICEACCOUNT)  VALUES ( ?,?,?,?,?,?,?,?,?) ";

    }

    @Override
    protected final ArrayList<GroupDto> fillList(ResultSet r) throws PersistenceException {
        GroupDto dto;
        ArrayList<GroupDto> lista = new ArrayList<GroupDto>();
        try {
            while (r.next()) {
                dto = new GroupDto();
                dto.setIdasset(r.getString("id"));
                dto.setStatus(r.getString("status"));
                dto.setBillingAccount(r.getString("BILLINGACCOUNT"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getConfigGroup method: Used to get a List of GroupDto by group id from GRUPO_CUG table */
    public final List<GroupDto> getConfigGroup(final String idGroup) throws PersistenceException {
        List<GroupDto> list = executeSelectStatement(_coreSelect, idGroup);
        return list.isEmpty() ? null : list;
    }

    /*InsertGroup method: Used to insert a GroupDto on GRUPO_CUG table */
    public final int InsertGroup(final RequestCreateGroup data) throws PersistenceException {
        return executeUpdateStatement(_coreInsert, data.getBillingaccount(), data.getCircleCategory(), data.getGrupoCug(), data.getGrupoName(),
                data.getIdasset(), data.getIdbillingaccount(), data.getIdcustomer(), data.getIdserviceaccount(), data.getServiceaccount());
    }
    
    /*disabledGroup method: Used to disable a GroupDto on GRUPO_CUG table */
    public final int disabledGroup(final RequestCreateGroup data) throws PersistenceException {
        return executeUpdateStatement(_coreDisabledGroup, data.getId());
    }
    
    /*updateGroup method: Used to update a GroupDto on GRUPO_CUG table */
    public final int updateGroup(final RequestCreateGroup data) throws PersistenceException {
        return executeUpdateStatement(_coreDisabledGroup,data.getGrupoCug(), data.getGrupoName(),data.getIdasset(),data.getIdcustomer(),data.getServiceaccount(),data.getIdserviceaccount(),data.getBillingaccount(),data.getIdbillingaccount(),data.getCircleCategory(),data.getStatus(), data.getId());
    }

}
