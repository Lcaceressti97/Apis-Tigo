package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CorreosAprobadoresDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class CorreosAprobadoresEntity.
 * @author Kerim Fortin
 * @since 10/2/2022
 */

public class CorreosAprobadoresEntity extends EntityBase<CorreosAprobadoresDTO> {

    private final String _coreSelect;

    public CorreosAprobadoresEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT (SELECT LISTAGG(EMAIL,';')WITHIN GROUP (ORDER BY USUARIO) FROM APROBADORES_CICLOS WHERE STATUS=1)||';'||(SELECT VALUE FROM CONFIG_PARAMETERS WHERE NAME='EMAILS_REPORT_INVOICING') AS EMAILS FROM DUAL";
    }

    @Override
    protected List<CorreosAprobadoresDTO> fillList(ResultSet rs) throws PersistenceException {
        CorreosAprobadoresDTO dto;
        ArrayList<CorreosAprobadoresDTO> lista = new ArrayList<CorreosAprobadoresDTO>();
        dto = new CorreosAprobadoresDTO();
        try {
            while (rs.next()) {
                dto = new CorreosAprobadoresDTO();
                dto.setCorreos(rs.getString("EMAILS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    public final CorreosAprobadoresDTO getCorreosAprobadores() throws PersistenceException {
        List<CorreosAprobadoresDTO> correos = executeSelectStatement(_coreSelect);
        return !correos.isEmpty() ? correos.get(0) : null;
    }
}
