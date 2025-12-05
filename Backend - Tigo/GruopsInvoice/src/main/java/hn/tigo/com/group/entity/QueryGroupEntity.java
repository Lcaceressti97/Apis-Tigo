package hn.tigo.com.group.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.group.dto.QueryGroupDto;

 /**
 * this class is linked to the table GROUPS db INVOICE_CONFIG
 * Class QueryGroupEntity. 
 * @author htc
 */
public class QueryGroupEntity extends EntityBase<QueryGroupDto> {

    private final String _coreSelect;

    public QueryGroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM GROUPS ";
    }

    @Override
    protected final ArrayList<QueryGroupDto> fillList(ResultSet r) throws PersistenceException {
        QueryGroupDto dto;
        ArrayList<QueryGroupDto> lista = new ArrayList<QueryGroupDto>();
        try {
            while (r.next()) {
                dto = new QueryGroupDto();
                dto.setIdGroup(r.getString("ID"));
                dto.setIdentifier(r.getString("GRUPO_CUG"));
                dto.setName(r.getString("GRUPO_NAME"));
                dto.setCircleCategory(r.getString("CIRCLECATEGORY"));
                dto.setBillingAccount(r.getString("BILLINGACCOUNT"));
                dto.setServiceAccount(r.getString("SERVICEACCOUNT"));
                dto.setIdCustomer(r.getString("IDCUSTOMER"));
                dto.setSelected(r.getInt("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getGroupByBillingAccount method: Used to get a List of QueryGroupDto by billing account from GROUPS table */
    public final List<QueryGroupDto> getGroupByBillingAccount(final String billingAccount) throws PersistenceException {
        String sql = _coreSelect +  "where BILLINGACCOUNT = ?";
        List<QueryGroupDto> list = executeSelectStatement(sql, billingAccount);
        return list.isEmpty() ? null : list;
    }

    /*getGroupByServiceAccount method: Used to get a List of QueryGroupDto by service account from GROUPS table */
    public final List<QueryGroupDto> getGroupByServiceAccount(final String serviceAccount) throws PersistenceException {
        String sql = _coreSelect +  "where SERVICEACCOUNT = ?";
        List<QueryGroupDto> list = executeSelectStatement(sql, serviceAccount);
        return list.isEmpty() ? null : list;
    }
    
    /*getGroupByClientAccount method: Used to get a List of QueryGroupDto by client account from GROUPS table */
    public final List<QueryGroupDto> getGroupByClientAccount(final String clientAccount) throws PersistenceException {
        String sql = _coreSelect +  "where IDCUSTOMER = ?";
        List<QueryGroupDto> list = executeSelectStatement(sql, clientAccount);
        return list.isEmpty() ? null : list;
    }

}
