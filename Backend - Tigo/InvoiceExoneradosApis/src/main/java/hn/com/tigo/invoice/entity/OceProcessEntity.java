package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.OceProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OceProcessEntity extends EntityBase<OceProcessDTO> {

    private final String _coreSelectByCycle;
    private final String _coreSelectLastByCycle;
    private final String _coreSelectById;
    private final String _coreSelectCsvById;
    private final String _coreSelectByFileName;
    private final String _coreInsertProcess;
    private final String _coreUpdateProcess;
    private final String _coreUpdateStatusProcess;
    private boolean getCsv=false;

    public OceProcessEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectByCycle = "SELECT ID,FILE_NAME,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED_,TO_CHAR(DATE_INIT, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_END,STATUS,NUM_REGISTER,USER_REGISTER,CYCLE FROM OCE_PROCESS WHERE CYCLE=? ORDER BY CREATED DESC";
        _coreSelectLastByCycle = "SELECT ID,FILE_NAME,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED_,TO_CHAR(DATE_INIT, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_END,STATUS,NUM_REGISTER,USER_REGISTER,CYCLE FROM OCE_PROCESS WHERE CYCLE=? AND ROWNUM=1 ORDER BY CREATED DESC";
        _coreSelectByFileName = "SELECT ID,FILE_NAME,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED_,TO_CHAR(DATE_INIT, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_END,STATUS,FILE_NAME,NUM_REGISTER,USER_REGISTER,CYCLE FROM OCE_PROCESS WHERE CYCLE=? AND FILE_NAME=?";
        _coreSelectById = "SELECT ID,FILE_NAME,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,TO_CHAR(DATE_INIT, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_INIT,TO_CHAR(DATE_END, 'DD/MM/YYYY FMHH:MI:SS AM') AS DATE_END,STATUS,FILE_NAME,NUM_REGISTER,USER_REGISTER,CYCLE FROM OCE_PROCESS WHERE ID=?";
        _coreSelectCsvById = "SELECT B64_FILE FROM OCE_PROCESS WHERE ID=?";
        _coreInsertProcess = "INSERT INTO OCE_PROCESS(ID,STATUS,FILE_NAME,NUM_REGISTER,USER_REGISTER,B64_FILE,CYCLE) VALUES(?,?,?,?,?,?,?) ";
        _coreUpdateProcess = "UPDATE OCE_PROCESS SET DATE_INIT=?,DATE_END=?,STATUS=? WHERE ID =?";
        _coreUpdateStatusProcess = "UPDATE OCE_PROCESS SET STATUS=3 WHERE ID =?";
    }

    @Override
    protected List<OceProcessDTO> fillList(ResultSet rs) throws PersistenceException {
        OceProcessDTO dto;
        ArrayList<OceProcessDTO> lista = new ArrayList<OceProcessDTO>();
        dto = new OceProcessDTO();
        try {
            while (rs.next()) {
                dto = new OceProcessDTO();
                if(getCsv){
                    dto.setCsv(rs.getString("B64_FILE"));
                }else{
                    dto.setId(rs.getString("ID"));
                    dto.setCreated(rs.getString("CREATED_"));
                    dto.setDateInit(rs.getString("DATE_INIT"));
                    dto.setDateEnd(rs.getString("DATE_END"));
                    dto.setStatus(rs.getLong("STATUS"));
                    dto.setFileName(rs.getString("FILE_NAME"));
                    dto.setNumRegister(rs.getLong("NUM_REGISTER"));
                    dto.setUserRegister(rs.getString("USER_REGISTER"));
                    dto.setCycle(rs.getString("CYCLE"));
                    dto.setFileName(rs.getString("FILE_NAME"));
                }
                
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<OceProcessDTO> getProcessById(final String idProcess) throws PersistenceException {
        this.getCsv=false;
        return executeSelectStatement(_coreSelectById,idProcess);
    }
    
    public final List<OceProcessDTO> getCsvProcessById(final String idProcess) throws PersistenceException {
        this.getCsv=true;
        return executeSelectStatement(_coreSelectCsvById,idProcess);
    }
    
    public void setProcess(final OceProcessDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsertProcess,dto.getId(),dto.getStatus(),dto.getFileName(),dto.getNumRegister(),dto.getUserRegister(),dto.getB64File(),dto.getCycle());
    }
    
    public void updateProcess(final OceProcessDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdateProcess,dto.getStatus(),dto.getFileName(),dto.getNumRegister(),dto.getUserRegister());
    }
    
    public void updateStatusOceProcess(final String idProcess) throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatusProcess,idProcess);
    }
    
    public final List<OceProcessDTO> getProcessByCycle(final String cycle) throws PersistenceException {
        this.getCsv=false;
        return executeSelectStatement(_coreSelectByCycle,cycle);
    }
    
    public final List<OceProcessDTO> getLastProcessByCycle(final String cycle) throws PersistenceException {
        this.getCsv=false;
        return executeSelectStatement(_coreSelectLastByCycle,cycle);
    }
    
    public final List<OceProcessDTO> findFileNameOce(final String cycle,final String fileName) throws PersistenceException {
        this.getCsv=false;
        return executeSelectStatement(_coreSelectByFileName,cycle,fileName);
    }
}
