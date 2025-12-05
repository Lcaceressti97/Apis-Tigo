package hn.com.tigo.invoice.entity;

import com.google.gson.Gson;
import hn.com.tigo.invoice.dto.OceProcessDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OceProcessDetail2Entity extends EntityBase<OceProcessDetailDTO> {

   
    private final String _coreSelect;
    private final String _coreUpdate;
    private final String _coreInsert;
    private ArrayList<String> globalLista=null;

    public OceProcessDetail2Entity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID,COD_CLIENTE,FIRST_NAME,ERROR_ACTIVATE,ERROR_DEACTIVATE,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,STATUS,PRIMARYIDENTITY,ACCTCODE,ACCOUNT_INFO1 FROM OCE_PROCESS_DETAIL WHERE ID_OCE_PROCESS=?";
        _coreUpdate = "UPDATE OCE_PROCESS_DETAIL SET STATUS=?,ERROR=? WHERE ID=?";
        _coreInsert = "INSERT INTO OCE_PROCESS_DETAIL(ID_OCE_PROCESS,PRIMARYIDENTITY,ACCTCODE,ACCOUNT_INFO1) VALUES(?,?,?,?)";
    }

    @Override
    protected List<OceProcessDetailDTO> fillList(ResultSet rs) throws PersistenceException {
        OceProcessDetailDTO dto;
        ArrayList<OceProcessDetailDTO> lista = new ArrayList<OceProcessDetailDTO>();
        globalLista = new ArrayList<>();
        dto = new OceProcessDetailDTO();
        try {
            while (rs.next()) {
                ArrayList<String> lista2 = new ArrayList<>();
                lista2.add(String.valueOf(rs.getLong("ID")));
                lista2.add(rs.getString("CREATED"));
                lista2.add(rs.getString("COD_CLIENTE"));
                lista2.add(rs.getString("FIRST_NAME"));
                lista2.add(String.valueOf(rs.getLong("STATUS")));
                lista2.add(rs.getString("PRIMARYIDENTITY"));
                lista2.add(rs.getString("ACCTCODE"));
                lista2.add(rs.getString("ACCOUNT_INFO1"));
                if("OCE Activate Success".equalsIgnoreCase(rs.getString("ERROR_ACTIVATE"))){
                    lista2.add("1");
                }else{
                    lista2.add(rs.getString("ERROR_ACTIVATE"));
                }
                if("OCE Deactivate Success".equalsIgnoreCase(rs.getString("ERROR_DEACTIVATE"))){
                    lista2.add("2");
                }else{
                    lista2.add(rs.getString("ERROR_DEACTIVATE"));
                }
                String json = new Gson().toJson(lista2);
                globalLista.add(json);
                //lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final ArrayList<String> getDetailOceByIdProcess(final String idProcess) throws PersistenceException {
        executeSelectStatement(_coreSelect,idProcess);
        return globalLista;
    }
    
    public final void setDetailOceProcess(final OceProcessDetailDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert,dto.getIdOcepProcess(),dto.getPrimaryIdentity(),dto.getAcctCode(),dto.getAccountInfo1());
    }
    
    public final void updateDetailOceProcess(final OceProcessDetailDTO dto) throws PersistenceException {
        executeInsertStatement(_coreUpdate,dto.getStatus(),dto.getError(),dto.getId());
    }
}
