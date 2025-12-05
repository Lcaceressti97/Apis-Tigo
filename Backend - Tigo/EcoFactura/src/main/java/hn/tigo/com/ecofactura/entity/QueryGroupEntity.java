package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.QueryGroupDto;

/**
 * Class QueryGroupEntity.
 * This class is linked to the GROUPS db INVOICE_CONFIG table
 * @author htc
 *
 */
public class QueryGroupEntity extends EntityBase<QueryGroupDto> {

    private final String _coreSelect;
    private final String _coreSelectType;

    public QueryGroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "select B.ID, B.GRUPO_CUG, B.GRUPO_NAME, C.INTEGRATIONID, A.SELECTED from GROUP_ACCOUNT A ,GROUPS B, ACCOUNT_BILL C where a.groupclient = b.id and c.ID = a.acctclient and c.integrationid = ?";
        _coreSelectType = "SELECT B.ID, B.GRUPO_CUG, B.GRUPO_NAME, CIRCLECATEGORY FROM GROUPS B where B.BILLINGACCOUNT = ? AND B.CIRCLECATEGORY = ? ";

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
                try{
                    dto.setSelected(r.getInt("SELECTED"));
                }catch(Exception e){
                    
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //getGroups Methods: Used to obtain one List of QueryGroupDto finded by billingAccount from GROUPS table
    public final List<QueryGroupDto> getGroups(final String billingAccount) throws PersistenceException {
        List<QueryGroupDto> list = executeSelectStatement(_coreSelect, billingAccount);
        return list.isEmpty() ? null : list;
    }

    //getGroups Methods: Used to obtain one List of QueryGroupDto finded by billingAccount and type from GROUPS table
    public final List<QueryGroupDto> getGroups(final String billingAccount, final String type) throws PersistenceException {
        List<QueryGroupDto> list = executeSelectStatement(_coreSelectType, billingAccount, type);
        return list.isEmpty() ? null : list;
    }

}
