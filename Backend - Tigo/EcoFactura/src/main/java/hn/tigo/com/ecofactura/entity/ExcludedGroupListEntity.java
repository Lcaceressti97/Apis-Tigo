package hn.tigo.com.ecofactura.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.ExcludedGroupListDto;

/**
 * Class ExcludedGroupListEntity.
 * This class is linked to the GROUP_ACCOUNT db INVOICE_CONFIG table
 * @author htc
 *
 */
public class ExcludedGroupListEntity extends EntityBase<ExcludedGroupListDto> {

    private final String _coreUpdate;

    public ExcludedGroupListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreUpdate = "UPDATE GROUP_ACCOUNT SET SELECTED = ? WHERE GROUPCLIENT = ?";
    }

    @Override
    protected final ArrayList<ExcludedGroupListDto> fillList(ResultSet r) throws PersistenceException {
        ExcludedGroupListDto dto;
        ArrayList<ExcludedGroupListDto> lista = new ArrayList<ExcludedGroupListDto>();
        try {
            while (r.next()) {
                dto = new ExcludedGroupListDto();
                dto.setId(r.getInt("ID"));
                dto.setIndentify(r.getString("INDENTIFY"));
                dto.setSelected(r.getInt("SELECTED"));
                dto.setName(r.getString("NAME"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    //updateSelected Methods: Used to update status of an ExcludedGroupListDto on GROUP_ACCOUNT table
    public final boolean updateSelected(final int selected,final int idGroup) throws PersistenceException {
        if (executeUpdateStatement(_coreUpdate, selected, idGroup) == 0) {
            return false;
        } else {
            String sql = "UPDATE GROUPS SET STATUS = ? WHERE ID = ?";
            executeUpdateStatement(sql, String.valueOf(selected), idGroup);
            return true;
        }
    }

}
