
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.CyclesCompaniesDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_COMPANIES db INVOICE_CONFIG
 * Class CyclesCompaniesEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class CyclesCompaniesEntity extends EntityBase<CyclesCompaniesDTO> {
    private final String _coreSelect; 
    private final String _coreSelectById;
    
    public CyclesCompaniesEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID,NAME_COMPANY FROM INVOICE_COMPANIES";
        _coreSelectById = _coreSelect + " WHERE ID = ?";
    }
    
    @Override
    protected List<CyclesCompaniesDTO> fillList(ResultSet rs) throws PersistenceException {
        CyclesCompaniesDTO dto;
        ArrayList<CyclesCompaniesDTO> lista = new ArrayList<CyclesCompaniesDTO>();
        dto = new CyclesCompaniesDTO();
        try {
            while (rs.next()) {
                dto = new CyclesCompaniesDTO();
                dto.setId(rs.getLong("ID"));                
                dto.setName_company(rs.getString("NAME_COMPANY"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    //getCompanies method: it is used to obtain the companies, from the List CyclesCompaniesDTO of the INVOICE_COMPANIES table
    public final List<CyclesCompaniesDTO> getCompanies() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
    //getCompanyById method: it is used to obtain the companies by id, from the List CyclesCompaniesDTO of the INVOICE_COMPANIES table 
    public final CyclesCompaniesDTO getCompanyById(Integer id) throws PersistenceException {
        List<CyclesCompaniesDTO> companies = executeSelectStatement(_coreSelectById, id);
        return !companies.isEmpty() ? companies.get(0) : null;
    }
    
}
